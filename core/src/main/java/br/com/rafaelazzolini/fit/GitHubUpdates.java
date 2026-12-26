package br.com.rafaelazzolini.fit;
import android.content.*;import android.content.pm.*;import android.os.Build;import org.json.*;import java.io.*;import java.net.*;import java.security.MessageDigest;import java.util.*;
public final class GitHubUpdates {
 public static String installedName(android.content.Context c){try{return c.getPackageManager().getPackageInfo(c.getPackageName(),0).versionName;}catch(Exception e){return "?";}}
 public static byte[] fetch(String original,int max)throws Exception{
  if(!UpdatePolicy.allowed(original))throw new IOException("Endereço de atualização não autorizado");String url=original;
  for(int hop=0;hop<6;hop++){
   if(!UpdatePolicy.redirectAllowed(url))throw new IOException("Redirecionamento não autorizado");
   HttpsURLConnectionCompat response=new HttpsURLConnectionCompat(url);
   try{int code=response.connection.getResponseCode();if(code>=300&&code<400){String to=response.connection.getHeaderField("Location");if(to==null)throw new IOException("Redirecionamento inválido");url=new URL(new URL(url),to).toString();continue;}
    if(code==404)throw new IOException("Atualização ainda não publicada no repositório");if(code!=200)throw new IOException("GitHub respondeu HTTP "+code);
    if(response.connection.getContentLengthLong()>max)throw new IOException("Arquivo acima do limite permitido");
    try(InputStream in=response.connection.getInputStream();ByteArrayOutputStream out=new ByteArrayOutputStream()){byte[] b=new byte[8192];int n;while((n=in.read(b))!=-1){if(out.size()+n>max)throw new IOException("Arquivo acima do limite permitido");out.write(b,0,n);}return out.toByteArray();}
   }finally{response.connection.disconnect();}
  }throw new IOException("Muitos redirecionamentos");
 }
 private static final class HttpsURLConnectionCompat {final HttpURLConnection connection;HttpsURLConnectionCompat(String u)throws Exception{connection=(HttpURLConnection)new URL(u).openConnection();connection.setConnectTimeout(15000);connection.setReadTimeout(20000);connection.setInstanceFollowRedirects(false);connection.setRequestProperty("User-Agent","PulseFit-Android/0.2.0");connection.setRequestProperty("Cache-Control","no-cache");}}
 public static String hash(byte[] bytes)throws Exception{StringBuilder b=new StringBuilder();for(byte x:MessageDigest.getInstance("SHA-256").digest(bytes))b.append(String.format(Locale.US,"%02x",x&255));return b.toString();}
 public static JSONObject check()throws Exception{JSONObject j=new JSONObject(new String(fetch(UpdatePolicy.MANIFEST,40000),java.nio.charset.StandardCharsets.UTF_8));if(j.getInt("schemaVersion")!=1)throw new IOException("Formato de atualização incompatível");for(String target:new String[]{"mobile","wear"}){JSONObject e=j.getJSONObject(target);if(e.getLong("versionCode")<1||!UpdatePolicy.allowed(e.getString("url"))||!e.getString("sha256").matches("[a-f0-9]{64}"))throw new IOException("Manifesto de atualização inválido");}JSONObject data=j.optJSONObject("content");if(data!=null&&(!UpdatePolicy.allowed(data.getString("url"))||!data.getString("sha256").matches("[a-f0-9]{64}")))throw new IOException("Manifesto de conteúdo inválido");return j;}
 public static String downloadContent(JSONObject data)throws Exception{byte[] bytes=fetch(data.getString("url"),CatalogRules.MAX_BYTES);if(!hash(bytes).equals(data.getString("sha256")))throw new IOException("O conteúdo recebido não corresponde ao publicado");String raw=new JSONObject(new String(bytes,java.nio.charset.StandardCharsets.UTF_8)).toString();CatalogRules.validate(raw);return raw;}
 public static File downloadApk(Context c,JSONObject e,boolean watch)throws Exception{byte[] bytes=fetch(e.getString("url"),40*1024*1024);if(!hash(bytes).equals(e.getString("sha256")))throw new IOException("O instalador recebido não corresponde ao publicado");File file=new File(c.getCacheDir(),"pulse-fit-update.apk");try(FileOutputStream out=new FileOutputStream(file)){out.write(bytes);}verifyApk(c,file,e.getLong("versionCode"),watch);return file;}
 @SuppressWarnings("deprecation") public static void verifyApk(Context c,File file,long expected,boolean watch)throws Exception{
  PackageManager pm=c.getPackageManager();int flags=PackageManager.GET_SIGNATURES|PackageManager.GET_CONFIGURATIONS;if(Build.VERSION.SDK_INT>=28)flags|=PackageManager.GET_SIGNING_CERTIFICATES;
  PackageInfo incoming=pm.getPackageArchiveInfo(file.getAbsolutePath(),flags),installed=pm.getPackageInfo(c.getPackageName(),flags);
  if(incoming==null||!c.getPackageName().equals(incoming.packageName)||version(incoming)!=expected||version(incoming)<=version(installed))throw new IOException("Versão ou identificador incompatível");
  Signature[] a=Build.VERSION.SDK_INT>=28?incoming.signingInfo.getApkContentsSigners():incoming.signatures;Signature[] b=Build.VERSION.SDK_INT>=28?installed.signingInfo.getApkContentsSigners():installed.signatures;
  if(a==null||b==null||a.length!=b.length)throw new IOException("Assinatura incompatível");Set<String> first=new HashSet<>(),second=new HashSet<>();for(Signature x:a)first.add(hash(x.toByteArray()));for(Signature x:b)second.add(hash(x.toByteArray()));if(!first.equals(second))throw new IOException("Este APK não foi assinado com a chave original");
  boolean isWatch=false;if(incoming.reqFeatures!=null)for(FeatureInfo f:incoming.reqFeatures)if("android.hardware.type.watch".equals(f.name))isWatch=true;if(watch!=isWatch)throw new IOException("Instalador destinado a outro aparelho");if(incoming.applicationInfo.minSdkVersion>Build.VERSION.SDK_INT)throw new IOException("Versão do Android incompatível");
 }
 @SuppressWarnings("deprecation") public static long version(PackageInfo p){return Build.VERSION.SDK_INT>=28?p.getLongVersionCode():p.versionCode;}
 public static long installed(Context c){try{return version(c.getPackageManager().getPackageInfo(c.getPackageName(),0));}catch(Exception e){return 0;}}
}
