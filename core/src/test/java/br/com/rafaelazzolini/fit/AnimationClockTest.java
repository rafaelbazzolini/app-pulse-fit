package br.com.rafaelazzolini.fit;
import org.junit.Test;import static org.junit.Assert.*;
public class AnimationClockTest {
 @Test public void fullMovementLoopsWithoutResettingWorkoutTimers(){AnimationClock clock=new AnimationClock(2880,0);assertEquals(1500,clock.frame(1500));assertEquals(120,clock.frame(3000));}
 @Test public void pausedAnimationKeepsItsPoseAndResumesFromThere(){AnimationClock clock=new AnimationClock(3000,0);clock.play(false,1000);assertEquals(1000,clock.frame(5000));clock.play(true,6000);assertEquals(1500,clock.frame(6500));}
 @Test public void halfSpeedPreservesPositionAndSlowsOnlyFurtherPlayback(){AnimationClock clock=new AnimationClock(3000,0);clock.speed(0.5,1000);assertEquals(1500,clock.frame(2000));clock.speed(1,2000);assertEquals(2500,clock.frame(3000));}
 @Test public void invalidTimingOrSpeedCannotCreateBrokenPlayback(){try{new AnimationClock(0,0);fail();}catch(IllegalArgumentException expected){}AnimationClock clock=new AnimationClock(3000,0);try{clock.speed(0,0);fail();}catch(IllegalArgumentException expected){}}
}
