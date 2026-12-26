package br.com.rafaelazzolini.fit;
import java.util.*;
/** Immutable event union, deterministic LWW per field, independent of arrival order. */
public final class Ledger {
 public static final class Event {
  public final String id,session,type,key,value; public final long clock,wall;
  public Event(String id,String session,String type,String key,String value,long clock,long wall){this.id=id;this.session=session;this.type=type;this.key=key;this.value=value;this.clock=clock;this.wall=wall;}
 }
 private final Map<String,Event> events=new HashMap<>();
 public synchronized boolean merge(Event e){if(events.containsKey(e.id))return false;events.put(e.id,e);return true;}
 public static int compare(Event a,Event b){int c=Long.compare(a.clock,b.clock);return c!=0?c:a.id.compareTo(b.id);}
 public synchronized List<Event> all(){List<Event> out=new ArrayList<>(events.values());out.sort(Ledger::compare);return out;}
 public synchronized Event latest(String session,String type,String key){Event best=null;for(Event e:events.values())if(e.session.equals(session)&&e.type.equals(type)&&(key==null||e.key.equals(key))&&(best==null||compare(e,best)>0))best=e;return best;}
 public synchronized List<Event> starts(){List<Event> out=new ArrayList<>();for(Event e:events.values())if(e.type.equals("start"))out.add(e);out.sort((a,b)->compare(b,a));return out;}
 public synchronized boolean finished(String sid){return latest(sid,"finish",null)!=null;}
 public synchronized boolean cancelled(String sid){return latest(sid,"cancel",null)!=null;}
 public synchronized Event active(){for(Event e:starts())if(!finished(e.session)&&!cancelled(e.session))return e;return null;}
 public synchronized int nextWorkout(){Event finish=latestFinish();if(finish==null)return 0;Event start=latest(finish.session,"start",null);return start==null?0:(Integer.parseInt(start.key)+1)%4;}
 public synchronized Event latestFinish(){Event best=null;for(Event e:events.values())if(e.type.equals("finish")&&(best==null||compare(e,best)>0))best=e;return best;}
 public synchronized int finishedCount(){Set<String>s=new HashSet<>();for(Event e:events.values())if(e.type.equals("finish"))s.add(e.session);return s.size();}
 public synchronized long maxClock(){long m=0;for(Event e:events.values())m=Math.max(m,e.clock);return m;}
 public synchronized boolean done(String sid,int exercise,int set){TrainingResult result=TrainingResult.latest(this,sid,exercise+":"+set);return result!=null&&result.done;}
}
