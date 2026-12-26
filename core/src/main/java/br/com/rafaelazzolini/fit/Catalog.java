package br.com.rafaelazzolini.fit;
import android.content.Context;import org.json.*;import java.util.*;
public final class Catalog {
 public final JSONArray routines;public final String raw,hash,programId,programName;public final int days;public final boolean custom;public final boolean ready;private final Map<String,JSONObject> exercises=new HashMap<>();
 public Catalog(Context c){this(c,null);}
 public Catalog(Context c,String session){try{Store store=Store.get(c);String selected=read(c,"catalog.json");boolean found=true;
  String wanted=CatalogSelection.hashFor(store.ledger,session);if(wanted!=null){Ledger.Event data=CatalogSelection.dataFor(store.ledger,wanted);if(data==null)found=false;else selected=data.value;}
  JSONObject j=new JSONObject(selected);if(!CatalogSelection.canUseBundled(store.ledger,session)&&j.optInt("schemaVersion",1)!=2)found=false;if(session!=null){Ledger.Event begin=store.ledger.latest(session,"start",null),scope=store.ledger.latest(session,"scope",null);if(begin!=null&&Integer.parseInt(begin.key)>=j.getJSONArray("routines").length())found=false;if(scope!=null&&!scope.value.equals(j.optString("programId",ProgramSelection.ORIGINAL)))found=false;}if(session==null&&!ProgramSelection.active(store.ledger).equals(ProgramSelection.ORIGINAL)&&!ProgramSelection.active(store.ledger).equals(j.optString("programId")))found=false;raw=j.toString();hash=CatalogRules.hash(raw);custom=j.optInt("schemaVersion",1)==2;programId=j.optString("programId",ProgramSelection.ORIGINAL);programName=j.optString("programName","Plano original");days=j.optInt("days",4);ready=found;routines=j.getJSONArray("routines");JSONArray a=j.getJSONArray("exercises");for(int i=0;i<a.length();i++)exercises.put(a.getJSONObject(i).getString("id"),a.getJSONObject(i));
 }catch(Exception e){throw new RuntimeException(e);}}
 public void pin(Context c,String session){Store s=Store.get(c);if(s.ledger.latest("global","catalog",hash)==null)s.add("global","catalog",hash,raw);s.add(session,"plan","",hash);s.add(session,"scope","",programId);}
 public static String read(Context c,String name)throws java.io.IOException{try(java.io.InputStream in=c.getAssets().open(name);java.io.ByteArrayOutputStream out=new java.io.ByteArrayOutputStream()){byte[] b=new byte[8192];int n;while((n=in.read(b))!=-1)out.write(b,0,n);return out.toString("UTF-8");}}
 public int next(Ledger l){return ProgramSelection.next(l,programId,routines.length());}
 public String mode(int w,int i){return entries(w).optJSONObject(i).optString("mode","reps");}
 public int rest(int w,int i){return entries(w).optJSONObject(i).optInt("rest",exercise(w,i).optInt("rest",60));}
 public String target(int w,int i,boolean adapt){String mode=mode(w,i);return sets(w,i,adapt)+" × "+entries(w).optJSONObject(i).optString("reps")+(mode.equals("time")?" s":mode.equals("distance")?" m":" reps");}
 public JSONObject routine(int i){return routines.optJSONObject(i);}public JSONArray entries(int i){return routine(i).optJSONArray("exercises");}
 public JSONObject exercise(int w,int i){return exercises.get(entries(w).optJSONObject(i).optString("id"));}
 public int sets(int w,int i,boolean adapt){int n=entries(w).optJSONObject(i).optInt("sets");return adapt?Math.min(2,n):n;}
 public int total(int w,boolean adapt){int n=0;for(int i=0;i<entries(w).length();i++)n+=sets(w,i,adapt);return n;}
}
