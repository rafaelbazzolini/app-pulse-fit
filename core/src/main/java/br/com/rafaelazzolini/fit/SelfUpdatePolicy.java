package br.com.rafaelazzolini.fit;
/** Android's documented self-update requirements; device policy can still require confirmation. */
public final class SelfUpdatePolicy {
 private SelfUpdatePolicy() {}
 public static boolean nativeWatchUpdate(boolean watch,int sdk,int target,boolean permission){
  if(!watch||sdk<31||!permission)return false;
  int minimum=sdk>=37?35:sdk>=36?34:sdk>=35?33:sdk>=34?31:sdk>=33?30:29;
  return target>=minimum;
 }
}
