package br.com.rafaelazzolini.fit;
public final class CatalogSelection {
 /** Legacy sessions deliberately use the immutable bundled v1 catalogue. */
 public static String hashFor(Ledger ledger,String session){Ledger.Event ref=session==null?ledger.latest("global","config","catalog"):ledger.latest(session,"plan",null);return ref==null?null:ref.value;}
 public static Ledger.Event dataFor(Ledger ledger,String hash){return hash==null?null:ledger.latest("global","catalog",hash);}
}
