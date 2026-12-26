package br.com.rafaelazzolini.fit;
import org.json.*;import java.util.*;
/** Only bundled, reviewed demonstrations are playable. No external URL is opened at runtime. */
public final class DemoCatalog {
 public static final class Entry {
  public final String id,asset,name,author,license,licenseUrl,note,reference;public final int frames,duration;
  Entry(JSONObject j)throws JSONException{
   id=j.getString("id");asset=j.getString("asset");name=j.getString("name");author=j.getString("author");license=j.getString("license");licenseUrl=j.getString("licenseUrl");note=j.optString("variationNote");reference=j.optString("referenceAsset");frames=j.getInt("frames");duration=j.getInt("durationMs");
   if(!id.matches("[A-Za-z0-9_-]{1,32}")||!asset.equals("demos/"+id+".gif")||frames<12||frames>300||duration<1000||duration>15000||!j.getString("sha256").matches("[a-f0-9]{64}")||!license.equals("CC BY 4.0")||!licenseUrl.equals("https://creativecommons.org/licenses/by/4.0/")||(!reference.isEmpty()&&!reference.equals("references/0291.gif")&&!reference.equals("references/0047.gif")))throw new JSONException("Demonstração inválida");
  }
 }
 private final Map<String,Entry> entries=new LinkedHashMap<>();
 public DemoCatalog(String raw)throws JSONException{JSONObject root=new JSONObject(raw);if(root.getInt("schemaVersion")!=1)throw new JSONException("Formato de mídia inválido");JSONArray a=root.getJSONArray("entries");for(int i=0;i<a.length();i++){Entry entry=new Entry(a.getJSONObject(i));if(entries.put(entry.id,entry)!=null)throw new JSONException("Demonstração duplicada");}}
 public static String cueFor(String media,String cue){String original="A demonstração usa o modelo com apoio nos antebraços. Se o seu aparelho usar alças, confirme a regulagem.";return media.equals("0047")&&cue.equals(original)?"":cue;}
 public Entry get(String id){return entries.get(id);}
 public Collection<Entry> entries(){return Collections.unmodifiableCollection(entries.values());}
}
