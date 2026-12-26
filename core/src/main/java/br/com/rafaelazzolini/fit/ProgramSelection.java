package br.com.rafaelazzolini.fit;
/** Independent sequence per program; untagged sessions belong to the original program. */
public final class ProgramSelection {
 public static final String ORIGINAL="original";
 private ProgramSelection(){}
 public static String active(Ledger l){Ledger.Event e=l.latest("global","config","activeProgram");return e==null?ORIGINAL:e.value;}
 public static String session(Ledger l,String sid){Ledger.Event e=l.latest(sid,"scope",null);if(e!=null)return e.value;Ledger.Event begin=l.latest(sid,"start",null);return begin!=null&&begin.value.equals("custom")?"pending":ORIGINAL;}
 public static int next(Ledger l,String program,int count){if(count<1)return 0;Ledger.Event best=null,start=null;for(Ledger.Event e:l.all())if(e.type.equals("finish")&&!l.cancelled(e.session)&&session(l,e.session).equals(program)){Ledger.Event s=l.latest(e.session,"start",null);if(s!=null&&(best==null||Ledger.compare(e,best)>0)){best=e;start=s;}}return start==null?0:(Integer.parseInt(start.key)+1)%count;}
 public static boolean archived(Ledger l,String id){Ledger.Event e=l.latest("global","archive",id);return e!=null&&e.value.equals("true");}
 public static String hash(Ledger l,String id){Ledger.Event e=l.latest("global","program",id);return e==null?null:e.value;}
}
