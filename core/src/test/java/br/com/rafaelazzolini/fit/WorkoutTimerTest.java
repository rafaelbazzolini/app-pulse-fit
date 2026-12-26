package br.com.rafaelazzolini.fit;
import org.junit.Test;import static org.junit.Assert.*;
public class WorkoutTimerTest {
 @Test public void runningTimerSurvivesSerializationAndActivityAbsence(){WorkoutTimer timer=new WorkoutTimer(0,0).toggle(1000);WorkoutTimer restored=WorkoutTimer.parse(timer.value());assertEquals(60000,restored.elapsed(61000));}
 @Test public void pauseResumeDoesNotCountPausedTime(){WorkoutTimer timer=new WorkoutTimer(0,0).toggle(1000).toggle(11000);assertEquals(10000,timer.elapsed(21000));timer=timer.toggle(21000);assertEquals(20000,timer.elapsed(31000));}
 @Test public void backwardClockAndMaximumDurationAreBounded(){assertEquals(0,new WorkoutTimer(2000,0).elapsed(1000));assertEquals(86400000,new WorkoutTimer(1,0).elapsed(200000000));}
}
