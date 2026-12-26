#!/usr/bin/env python3
"""Fetch immutable CC BY 4.0 GIFs and verify bytes/frames before Android packaging.
No images are synthesized or interpolated. No user files or workout records are read.
"""
import concurrent.futures,hashlib,json,pathlib,re,struct,urllib.request
ROOT=pathlib.Path(__file__).resolve().parents[1]
INDEX=ROOT/'core/src/main/assets/demo-index.json'
OUT=ROOT/'core/build/generated/demoAssets'

def gif_info(data):
    if data[:6] not in (b'GIF87a',b'GIF89a') or len(data)<13: raise ValueError('Invalid GIF')
    width,height=struct.unpack_from('<HH',data,6);packed=data[10];at=13+(3*(2**((packed&7)+1)) if packed&128 else 0)
    frames=0;duration=0;delay=0
    def subblocks(offset):
        while True:
            size=data[offset];offset+=1
            if not size:return offset
            offset+=size
            if offset>len(data):raise ValueError('Truncated GIF')
    while at<len(data):
        marker=data[at];at+=1
        if marker==0x3b:break
        if marker==0x21:
            label=data[at];at+=1
            if label==0xf9:
                if data[at]!=4:raise ValueError('Invalid control block')
                delay=struct.unpack_from('<H',data,at+2)[0]*10
            at=subblocks(at)
        elif marker==0x2c:
            flags=data[at+8];at+=9
            if flags&128:at+=3*(2**((flags&7)+1))
            at+=1;at=subblocks(at);frames+=1;duration+=delay;delay=0
        else:raise ValueError('Invalid GIF block')
    return width,height,frames,duration

def fetch(entry,commit):
    asset=entry['asset'];identifier=entry['sourceExerciseId']
    if not re.fullmatch(r'[A-Za-z0-9_-]{1,80}',identifier) or asset!='demos/'+entry['id']+'.gif' or not re.fullmatch(r'[A-Za-z0-9_-]{1,32}',entry['id']):raise ValueError('Invalid asset path')
    url='https://raw.githubusercontent.com/laurentwu/open-exercises-dataset/'+commit+'/media/'+identifier+'.gif'
    if entry['sourceUrl']!=url:raise ValueError('Untrusted media source')
    target=OUT/asset
    def verified(data):
        return len(data)==entry['sizeBytes'] and len(data)<=2_000_000 and hashlib.sha256(data).hexdigest()==entry['sha256'] and gif_info(data)==(entry['width'],entry['height'],entry['frames'],entry['durationMs']) and entry['frames']>=12
    if target.is_file() and verified(target.read_bytes()):return entry['id']+' cached'
    request=urllib.request.Request(url,headers={'User-Agent':'PulseFit-build/0.4.2'})
    with urllib.request.urlopen(request,timeout=60) as response:data=response.read(2_000_001)
    if not verified(data):raise ValueError('Media integrity failed: '+entry['id'])
    target.parent.mkdir(parents=True,exist_ok=True);temporary=target.with_suffix('.tmp');temporary.write_bytes(data);temporary.replace(target)
    return entry['id']+' verified'

if __name__=='__main__':
    index=json.loads(INDEX.read_text());commit=index['sourceCommit']
    if not re.fullmatch(r'[a-f0-9]{40}',commit) or index['sourceRepository']!='https://github.com/laurentwu/open-exercises-dataset':raise ValueError('Invalid source pin')
    entries=index['entries']
    if len(entries)!=16 or len({e['id'] for e in entries})!=16:raise ValueError('Incomplete demo catalog')
    with concurrent.futures.ThreadPoolExecutor(max_workers=6) as pool:
        futures=[pool.submit(fetch,e,commit) for e in entries]
        for future in futures:print(future.result(),flush=True)
