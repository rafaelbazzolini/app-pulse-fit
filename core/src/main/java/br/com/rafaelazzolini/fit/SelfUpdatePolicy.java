package br.com.rafaelazzolini.fit;
/** Public Android self-update API. Device policy and installation authorization still apply. */
public final class SelfUpdatePolicy {
 private SelfUpdatePolicy(){}
 public static boolean nativeSelfUpdate(int sdk,int target,boolean permission){
  if(sdk<31||sdk>37||!permission)return false;
  int minimum=sdk>=37?35:sdk>=36?34:sdk>=35?33:sdk>=34?31:sdk>=33?30:29;
  return target>=minimum;
 }
 public static boolean resumeAfterPermission(long requestedAt,long now,boolean permitted,long downloaded,long installed,boolean exists){return requestedAt>0&&now>=requestedAt&&now-requestedAt<=15*60*1000L&&permitted&&exists&&downloaded>installed;}
}
