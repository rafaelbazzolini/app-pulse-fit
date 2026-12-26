package br.com.rafaelazzolini.fit;
import android.content.*;
import org.json.*;
import java.util.*;
public final class Store {
 private static Store instance; public final Ledger ledger=new Ledger(); private final Context ctx;
 public static synchronized Store get(Context c){if(instance==null)instance=new Store(c.getApplicationContext());return instance;}
 private Store(Context c){ctx=c;try{JSONArray a=new JSONArray(prefs().getString("events","[]"));for(int i=0;i<a.length();i++)ledger.merge(decode(a.getJSONObject(i)));}catch(Exception e){throw new IllegalStateException("Não foi possível ler os registros locais. Exporte um backup antes de reinstalar.",e);}}
 private android.content.SharedPreferences prefs(){return ctx.getSharedPreferences("rafaelfit",0);}
 public static JSONObject encode(Ledger.Event e){JSONObject j=new JSONObject();try{j.put("id",e.id);j.put("session",e.session);j.put("type",e.type);j.put("key",e.key);j.put("value",e.value);j.put("clock",e.clock);j.put("wall",e.wall);}catch(JSONException x){throw new RuntimeException(x);}return j;}
 public static Ledger.Event decode(JSONObject j)throws JSONException{return new Ledger.Event(j.getString("id"),j.getString("session"),j.getString("type"),j.getString("key"),j.getString("value"),j.getLong("clock"),j.getLong("wall"));}
 public synchronized String export(){JSONArray a=new JSONArray();for(Ledger.Event e:ledger.all())a.put(encode(e));return a.toString();}
 private void save(){if(!prefs().edit().putString("events",export()).commit())throw new IllegalStateException("Não foi possível salvar no aparelho.");}
 public synchronized Ledger.Event add(String sid,String type,String key,String value){Ledger.Event e=new Ledger.Event(UUID.randomUUID().toString(),sid,type,key,value,Math.max(System.currentTimeMillis(),ledger.maxClock()+1),System.currentTimeMillis());if(!valid(e))throw new IllegalArgumentException("Registro inválido");ledger.merge(e);save();Sync.publish(ctx,e);ctx.sendBroadcast(new Intent(Sync.CHANGED).setPackage(ctx.getPackageName()));return e;}
 public synchronized boolean accept(String json){try{Ledger.Event e=decode(new JSONObject(json));if(!valid(e))return false;if(ledger.merge(e)){save();ctx.sendBroadcast(new Intent(Sync.CHANGED).setPackage(ctx.getPackageName()));return true;}}catch(JSONException ignored){}return false;}
 private boolean valid(Ledger.Event e){return EventRules.valid(e);}
 public synchronized int importBackup(String text)throws JSONException{JSONArray a=new JSONArray(text);List<Ledger.Event> staged=new ArrayList<>();for(int i=0;i<a.length();i++){Ledger.Event e=decode(a.getJSONObject(i));if(!valid(e))throw new JSONException("Registro inválido");staged.add(e);}int n=0;for(Ledger.Event e:staged)if(ledger.merge(e)){n++;Sync.publish(ctx,e);}save();return n;}
 public String setting(String key,String fallback){Ledger.Event e=ledger.latest("global","config",key);return e==null?fallback:e.value;}
}
