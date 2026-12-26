package br.com.rafaelazzolini.fit;
import org.json.*;import org.junit.Test;import static org.junit.Assert.*;
public class TrainingFlowTest {
 private JSONArray circuit()throws Exception{return new JSONArray().put(new JSONObject().put("sets",2).put("block","A")).put(new JSONObject().put("sets",2).put("block","A")).put(new JSONObject().put("sets",1).put("block",""));}
 private void done(Ledger l,int i,int set,long n){l.merge(new Ledger.Event("event"+n,"session","result",i+":"+set,new TrainingResult("time",0,0,30,0,0,"",true).json(true),n,n));}
 @Test public void circuitMovesAcrossExercisesBeforeNextRound()throws Exception{JSONArray entries=circuit();Ledger l=new Ledger();done(l,0,0,1);assertEquals(1,TrainingFlow.after(entries,l,"session",0));assertEquals(1,TrainingFlow.first(entries,l,"session"));done(l,1,0,2);assertEquals(0,TrainingFlow.after(entries,l,"session",1));done(l,0,1,3);assertEquals(1,TrainingFlow.after(entries,l,"session",0));done(l,1,1,4);assertEquals(2,TrainingFlow.after(entries,l,"session",1));}
 @Test public void exercisesWithoutBlockKeepManualNavigation()throws Exception{JSONArray entries=circuit();assertEquals(2,TrainingFlow.after(entries,new Ledger(),"session",2));}
 @Test public void unevenSetsAndOutOfOrderResultsRemainCompletable()throws Exception{JSONArray entries=circuit();entries.getJSONObject(0).put("sets",1);Ledger l=new Ledger();done(l,1,1,1);done(l,0,0,2);assertEquals(1,TrainingFlow.first(entries,l,"session"));done(l,1,0,3);assertEquals(2,TrainingFlow.first(entries,l,"session"));}
 @Test public void completedCircuitDoesNotJumpBackToFinishedExercise()throws Exception{JSONArray entries=circuit();Ledger l=new Ledger();done(l,0,0,1);done(l,0,1,2);done(l,1,0,3);done(l,1,1,4);done(l,2,0,5);assertEquals(-1,TrainingFlow.first(entries,l,"session"));assertEquals(1,TrainingFlow.after(entries,l,"session",1));}

}
