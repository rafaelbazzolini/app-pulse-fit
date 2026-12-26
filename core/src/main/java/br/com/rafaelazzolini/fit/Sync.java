package br.com.rafaelazzolini.fit;
import android.content.*;import com.google.android.gms.wearable.*;import com.google.android.gms.tasks.Task;
public final class Sync {
 public static final String CHANGED="br.com.rafaelazzolini.fit.CHANGED";
 public static Task<DataItem> publish(Context c,Ledger.Event e){PutDataMapRequest r=PutDataMapRequest.create("/rafaelfit/v1/events/"+e.id);r.getDataMap().putString("event",Store.encode(e).toString());return Wearable.getDataClient(c).putDataItem(r.asPutDataRequest().setUrgent()).addOnFailureListener(x->c.getSharedPreferences("sync",0).edit().putString("error","Aguardando Google Play Services").apply());}
 public static void receive(Context c,DataEventBuffer b){for(DataEvent e:b)if(e.getType()==DataEvent.TYPE_CHANGED)receiveItem(c,e.getDataItem());}
 private static void receiveItem(Context c,DataItem i){if(i.getUri().getPath()==null||!i.getUri().getPath().startsWith("/rafaelfit/v1/events/"))return;String raw=DataMapItem.fromDataItem(i).getDataMap().getString("event");if(raw!=null){if(Store.get(c).accept(raw))c.getSharedPreferences("sync",0).edit().putLong("received",System.currentTimeMillis()).apply();}}
 public static void refresh(Context c,Runnable done){Wearable.getDataClient(c).getDataItems().addOnSuccessListener(b->{try{for(DataItem i:b)receiveItem(c,i);}finally{b.release();}done.run();}).addOnFailureListener(e->done.run());}
 public static void retry(Context c){for(Ledger.Event e:Store.get(c).ledger.all())publish(c,e);}
}
