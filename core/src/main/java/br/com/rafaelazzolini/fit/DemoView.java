package br.com.rafaelazzolini.fit;
import android.content.Context;import android.graphics.*;import android.os.SystemClock;import android.view.View;import java.io.*;
/** Native, silent GIF player, including Android 8/9 without the static Drawable fallback. */
@SuppressWarnings("deprecation")
public final class DemoView extends View {
 private Movie movie;private AnimationClock clock;private boolean resumeVisible;
 public DemoView(Context context,String asset)throws IOException{super(context);try(InputStream input=context.getAssets().open(asset)){movie=Movie.decodeStream(input);}if(movie==null||movie.width()<=0||movie.height()<=0||movie.duration()<=0)throw new IOException("Demonstração indisponível");clock=new AnimationClock(movie.duration(),SystemClock.uptimeMillis());setLayerType(View.LAYER_TYPE_SOFTWARE,null);setBackgroundColor(Color.WHITE);}
 public boolean playing(){return clock.playing();}
 public void playing(boolean value){clock.play(value,SystemClock.uptimeMillis());invalidate();}
 public double speed(){return clock.speed();}
 public void speed(double speed){clock.speed(speed,SystemClock.uptimeMillis());invalidate();}
 public void stop(){clock.play(false,SystemClock.uptimeMillis());resumeVisible=false;}
 @Override protected void onDraw(Canvas canvas){super.onDraw(canvas);if(movie==null||clock==null)return;movie.setTime(clock.frame(SystemClock.uptimeMillis()));float scale=Math.min((float)getWidth()/movie.width(),(float)getHeight()/movie.height());int save=canvas.save();canvas.translate((getWidth()-movie.width()*scale)/2,(getHeight()-movie.height()*scale)/2);canvas.scale(scale,scale);movie.draw(canvas,0,0);canvas.restoreToCount(save);if(clock.playing()&&isShown()&&getWindowVisibility()==VISIBLE)postInvalidateDelayed(50);}
 @Override protected void onWindowVisibilityChanged(int visibility){super.onWindowVisibilityChanged(visibility);if(clock==null)return;if(visibility!=VISIBLE){resumeVisible=clock.playing();clock.play(false,SystemClock.uptimeMillis());}else if(resumeVisible){clock.play(true,SystemClock.uptimeMillis());resumeVisible=false;invalidate();}}
 @Override protected void onDetachedFromWindow(){if(clock!=null)stop();super.onDetachedFromWindow();}
}
