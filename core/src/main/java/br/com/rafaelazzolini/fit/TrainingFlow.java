package br.com.rafaelazzolini.fit;
import org.json.*;
/** Named blocks run as circuits: all exercises in a round, then the next round. */
public final class TrainingFlow {
 private TrainingFlow(){}
 private static int inBlock(JSONArray entries,Ledger ledger,String sid,String block,int after){int max=0;for(int i=0;i<entries.length();i++)if(entries.optJSONObject(i).optString("block").equals(block))max=Math.max(max,entries.optJSONObject(i).optInt("sets"));for(int round=0;round<max;round++)for(int offset=1;offset<=entries.length();offset++){int i=(after+offset+entries.length())%entries.length();JSONObject e=entries.optJSONObject(i);if(e.optString("block").equals(block)&&round<e.optInt("sets")&&!ledger.done(sid,i,round))return i;}return -1;}
 public static int first(JSONArray entries,Ledger ledger,String sid){for(int i=0;i<entries.length();i++){JSONObject e=entries.optJSONObject(i);String block=e.optString("block");if(!block.isEmpty()){int next=inBlock(entries,ledger,sid,block,i-1);if(next>=0)return next;}else for(int n=0;n<e.optInt("sets");n++)if(!ledger.done(sid,i,n))return i;}return -1;}
 public static int after(JSONArray entries,Ledger ledger,String sid,int current){String block=entries.optJSONObject(current).optString("block");if(block.isEmpty())return current;int next=inBlock(entries,ledger,sid,block,current);if(next>=0)return next;int pending=first(entries,ledger,sid);return pending>=0?pending:current;}
}
