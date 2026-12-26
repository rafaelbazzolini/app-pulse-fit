package br.com.rafaelazzolini.fit;
import android.content.Context;import org.json.*;import java.util.*;
public final class ProgramTemplates {
 public static final String[] TYPES={"Livre","Hipertrofia","Força","Resistência","Funcional","Cardio","Mobilidade"};
 public static JSONArray library(Context c)throws Exception{JSONArray out=new JSONObject(Catalog.read(c,"catalog.json")).getJSONArray("exercises");JSONArray extra=new JSONArray(Catalog.read(c,"exercise-library.json"));for(int n=0;n<extra.length();n++)out.put(extra.getJSONObject(n));return out;}
 public static JSONObject create(Context c,int type)throws Exception{return create(Programs.original(c),library(c),type);}
 public static JSONObject create(JSONObject original,JSONArray library,int type)throws Exception{
  if(type==0)return Programs.blank("Meu plano","Livre",3);
  if(type==1)return Programs.copy(original,"Hipertrofia");
  String category=TYPES[type];JSONObject j=Programs.blank(category,category,3);j.put("routines",new JSONArray());
  String[][] groups=type==2?new String[][]{{"legpress","bench","row","plank"},{"rdl","ohpress","pulldown","carry"},{"goblet","dbbench","dbrow","bridge"}}:type==3?new String[][]{{"goblet","chest","row","curl"},{"legpress","flexion","lateral","rope"},{"lunge","pushup","pulldown","calf"}}:type==4?new String[][]{{"stepup","pushup","row","plank"},{"goblet","bridge","jacks","birdDog"},{"lunge","carry","mountain","deadbug"}}:type==5?new String[][]{{"walk","bike"},{"elliptical","walk"},{"bike","rowing"}}:new String[][]{{"ankle","hipstretch","hamstretch"},{"catcow","thoracic","cheststretch"},{"ankle","birdDog","hipstretch"}};
  Set<String> used=new HashSet<>();for(int w=0;w<groups.length;w++){JSONArray entries=new JSONArray();for(String id:groups[w]){JSONObject ex=null;for(int n=0;n<library.length();n++)if(library.getJSONObject(n).getString("id").equals(id))ex=library.getJSONObject(n);if(ex==null)throw new JSONException("Exercício não encontrado");if(used.add(id))j.getJSONArray("exercises").put(new JSONObject(ex.toString()));boolean timed=type>=4||id.equals("plank");boolean distance=id.equals("carry");entries.put(new JSONObject().put("id",id).put("sets",type>=5?1:3).put("mode",distance?"distance":timed?"time":"reps").put("reps",distance?"20":timed?(type==5?"600":"30"):type==2?"3–5":"12–20").put("rest",type==2?120:type>=5?15:45).put("notes","").put("block",type==4?"Circuito":""));}j.getJSONArray("routines").put(new JSONObject().put("name","Treino "+(char)('A'+w)).put("subtitle",category).put("exercises",entries));}
  return j;
 }
}
