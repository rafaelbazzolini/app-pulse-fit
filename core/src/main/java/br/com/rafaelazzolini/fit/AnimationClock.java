package br.com.rafaelazzolini.fit;
/** Playback clock only: it never changes workout/rest timers or recorded series. */
public final class AnimationClock {
 private final long duration;private long last;private double position=0,speed=1;private boolean playing=true;
 public AnimationClock(long duration,long now){if(duration<=0)throw new IllegalArgumentException("Duração inválida");this.duration=duration;last=now;}
 private void advance(long now){if(playing)position=(position+Math.max(0,now-last)*speed)%duration;last=now;}
 public int frame(long now){advance(now);return (int)position;}
 public void play(boolean value,long now){advance(now);playing=value;}
 public boolean playing(){return playing;}
 public double speed(){return speed;}
 public void speed(double value,long now){if(value!=0.5&&value!=1)throw new IllegalArgumentException("Velocidade inválida");advance(now);speed=value;}
}
