#!/usr/bin/env python3
"""Publish metadata for signed APK assets. No credentials or workout logs are read."""
import argparse,hashlib,json,pathlib,re
p=argparse.ArgumentParser();p.add_argument('--repository',default='rafaelbazzolini/app-pulse-fit');p.add_argument('--tag',required=True);p.add_argument('--directory',default='dist');p.add_argument('--output',default='updates/latest.json');a=p.parse_args()
root=pathlib.Path(__file__).resolve().parents[1];dist=root/a.directory;version=a.tag.removeprefix('v');base=f'https://github.com/{a.repository}/releases/download/{a.tag}'
def sha(f):return hashlib.sha256(f.read_bytes()).hexdigest()
out={'schemaVersion':1,'versionName':version,'releaseNotes':'Pulse Fit: consulte o histórico da release para ver as mudanças.'}
for module,label in [('mobile','Celular'),('wear','Watch')]:
 gradle=(root/module/'build.gradle').read_text();code=int(re.search(r'versionCode (\d+)',gradle)[1]);name=f'Pulse_Fit_{label}_{version}.apk';file=dist/name
 if not file.exists():raise SystemExit('Falta o APK assinado: '+str(file))
 out[module]={'versionCode':code,'url':base+'/'+name,'sha256':sha(file)}
catalog=dist/'catalog.json'
if not catalog.exists():catalog.write_bytes((root/'content/catalog.json').read_bytes())
out['content']={'url':base+'/catalog.json','sha256':sha(catalog)}
file=root/a.output;file.parent.mkdir(exist_ok=True);file.write_text(json.dumps(out,ensure_ascii=False,indent=2)+'\n');print('Manifesto gerado para '+a.tag)
