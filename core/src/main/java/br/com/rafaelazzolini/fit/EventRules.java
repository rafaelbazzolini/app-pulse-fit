package br.com.rafaelazzolini.fit;
import java.util.*;
public final class EventRules {
 private EventRules(){}
 public static boolean valid(Ledger.Event e){try{
  UUID.fromString(e.id);if(e.clock<=0||e.wall<=0||e.key.length()>80||e.value.length()>CatalogRules.MAX_BYTES)return false;
  if(e.type.equals("catalog")){if(!e.session.equals("global")||!e.key.equals(CatalogRules.hash(e.value)))return false;CatalogRules.validate(e.value);return true;}
  if(e.type.equals("program"))return e.session.equals("global")&&ProgramRules.id(e.key)&&e.value.matches("[a-f0-9]{64}");
  if(e.type.equals("archive"))return e.session.equals("global")&&ProgramRules.id(e.key)&&(e.value.equals("true")||e.value.equals("false"));
  if(e.type.equals("config"))return e.session.equals("global")&&((e.key.equals("catalog")&&e.value.matches("[a-f0-9]{64}"))||(e.key.equals("activeProgram")&&(e.value.equals(ProgramSelection.ORIGINAL)||ProgramRules.id(e.value)))||(e.key.equals("days")&&(e.value.equals("3")||e.value.equals("4")))||(e.key.equals("adapt")&&(e.value.equals("true")||e.value.equals("false"))));
  UUID.fromString(e.session);switch(e.type){
   case "scope":return e.key.isEmpty()&&(e.value.equals(ProgramSelection.ORIGINAL)||ProgramRules.id(e.value));
   case "plan":return e.key.isEmpty()&&e.value.matches("[a-f0-9]{64}");
   case "start":return e.key.matches("[0-9]|1[01]")&&(e.value.equals("adapt")||e.value.equals("full")||e.value.equals("custom"));
   case "timer":if(!e.key.matches("[0-9]|[12][0-9]"))return false;WorkoutTimer.parse(e.value);return true;
   case "result":if(!e.key.matches("(?:[0-9]|[12][0-9]):(?:[0-9]|1[0-9])"))return false;TrainingResult.parse(e.value);return true;
   case "set":String[] a=e.value.split(";");if(!e.key.matches("[0-5]:[0-2]")||a.length!=3)return false;double kg=Double.parseDouble(a[0]);int reps=Integer.parseInt(a[1]);return Double.isFinite(kg)&&kg>=0&&kg<=1500&&reps>=1&&reps<=200&&(a[2].equals("0")||a[2].equals("1"));
   case "finish":case "cancel":return e.key.isEmpty()&&e.value.isEmpty();
   case "rest":return e.key.isEmpty()&&Long.parseLong(e.value)>=0;
   default:return false;
  }
 }catch(Exception ex){return false;}}
}
