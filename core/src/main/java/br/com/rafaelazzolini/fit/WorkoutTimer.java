package br.com.rafaelazzolini.fit;
/** Wall-clock stopwatch, independent of activity lifetime. No background alarm is implied. */
public final class WorkoutTimer {
 public final long started,accumulated;
 public WorkoutTimer(long started,long accumulated){if(started<0||accumulated<0||accumulated>86400000L)throw new IllegalArgumentException("Cronômetro inválido");this.started=started;this.accumulated=accumulated;}
 public static WorkoutTimer parse(String value){String[] parts=value.split(";");if(parts.length!=2)throw new IllegalArgumentException("Cronômetro inválido");return new WorkoutTimer(Long.parseLong(parts[0]),Long.parseLong(parts[1]));}
 public long elapsed(long now){return Math.min(86400000L,accumulated+(started==0?0:Math.max(0,now-started)));}
 public WorkoutTimer toggle(long now){return started==0?new WorkoutTimer(now,accumulated):new WorkoutTimer(0,elapsed(now));}
 public String value(){return started+";"+accumulated;}
 public static WorkoutTimer current(Ledger ledger,String sid,int index){Ledger.Event event=ledger.latest(sid,"timer",String.valueOf(index));return event==null?new WorkoutTimer(0,0):parse(event.value);}
}
