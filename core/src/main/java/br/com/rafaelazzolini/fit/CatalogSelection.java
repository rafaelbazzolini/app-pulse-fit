package br.com.rafaelazzolini.fit;
public final class CatalogSelection {
 /** Legacy sessions deliberately use the immutable bundled v1 catalogue. */
 public static String hashFor(Ledger ledger,String session){if(session==null&&!ProgramSelection.active(ledger).equals(ProgramSelection.ORIGINAL))return ProgramSelection.hash(ledger,ProgramSelection.active(ledger))==null?"missing":ProgramSelection.hash(ledger,ProgramSelection.active(ledger));Ledger.Event ref=session==null?ledger.latest("global","config","catalog"):ledger.latest(session,"plan",null);return ref==null?null:ref.value;}
 public static boolean canUseBundled(Ledger ledger,String session){Ledger.Event begin=session==null?null:ledger.latest(session,"start",null);return begin==null||!begin.value.equals("custom");}
 public static Ledger.Event dataFor(Ledger ledger,String hash){return hash==null?null:ledger.latest("global","catalog",hash);}
}
