package br.com.rafaelazzolini.fit;
import android.app.*;import android.os.*;import android.content.*;import android.content.pm.PackageInstaller;import android.net.Uri;import android.provider.Settings;import android.graphics.Color;import android.graphics.drawable.GradientDrawable;import android.widget.*;import org.json.*;import java.io.*;import java.util.concurrent.*;
public final class UpdateActivity extends Activity {
 private final BroadcastReceiver updates=new BroadcastReceiver(){@Override public void onReceive(Context c,Intent i){if(!isFinishing()&&!isDestroyed()){render();if(resumed&&UpdateInstallReceiver.confirmation!=null)confirmSystem();}}};
 private final ExecutorService worker=Executors.newSingleThreadExecutor();private LinearLayout root;private TextView status;private boolean watch,busy=false,resumed=false;private JSONObject manifest;private File apk;private long apkVersion;private String apkHash="";
 @Override public void onCreate(Bundle state){super.onCreate(state);watch=getResources().getBoolean(R.bool.is_watch);IntentFilter filter=new IntentFilter(UpdateInstallReceiver.CHANGED);if(Build.VERSION.SDK_INT>=33)registerReceiver(updates,filter,Context.RECEIVER_NOT_EXPORTED);else registerReceiver(updates,filter);restoreDownload();render();}
 @Override protected void onDestroy(){unregisterReceiver(updates);worker.shutdownNow();super.onDestroy();}
 @Override protected void onResume(){super.onResume();resumed=true;android.content.SharedPreferences prefs=getSharedPreferences("pulse_updates",0);long pending=prefs.getLong("pending_version",0);if(pending>0&&GitHubUpdates.installed(this)>=pending){prefs.edit().remove("pending_version").putString("status","Atualização instalada.").apply();clearDownload();}if(apk!=null&&apkVersion<=GitHubUpdates.installed(this))clearDownload();render();long requestedAt=prefs.getLong("awaiting_permission_at",0);if(requestedAt>0){prefs.edit().remove("awaiting_permission_at").commit();if(!busy&&SelfUpdatePolicy.resumeAfterPermission(requestedAt,System.currentTimeMillis(),getPackageManager().canRequestPackageInstalls(),apkVersion,GitHubUpdates.installed(this),apk!=null&&apk.isFile()))install();else showStatus("Instalação não autorizada. Toque em Atualizar para tentar novamente.");}}
 @Override protected void onPause(){resumed=false;super.onPause();}
 private void restoreDownload(){android.content.SharedPreferences prefs=getSharedPreferences("pulse_updates",0);File cached=new File(getCacheDir(),"pulse-fit-update.apk");long version=prefs.getLong("downloaded_version",0);String hash=prefs.getString("downloaded_sha256","");if(cached.isFile()&&version>GitHubUpdates.installed(this)&&hash.matches("[a-f0-9]{64}")){apk=cached;apkVersion=version;apkHash=hash;}}
 private void clearDownload(){apk=null;apkVersion=0;apkHash="";getSharedPreferences("pulse_updates",0).edit().remove("downloaded_version").remove("downloaded_sha256").remove("awaiting_permission_at").apply();}
 private void showStatus(String message){status.setVisibility(message.isEmpty()?android.view.View.GONE:android.view.View.VISIBLE);status.setText(message);}
 private int dp(int n){return Math.round(n*getResources().getDisplayMetrics().density);}
 private void text(String t,int size){TextView v=new TextView(this);v.setText(t);v.setTextColor(0xfff5f7fa);v.setTextSize(size);v.setPadding(0,dp(6),0,dp(7));root.addView(v);}
 private void button(String title,Runnable action){Button b=new Button(this);b.setText(title);b.setAllCaps(false);b.setTextColor(0xff0b1018);GradientDrawable g=new GradientDrawable();g.setColor(0xffff6b00);g.setCornerRadius(dp(18));b.setBackground(g);b.setMinHeight(dp(48));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.topMargin=dp(10);root.addView(b,lp);b.setOnClickListener(v->{if(!busy)action.run();});}
 private void render(){ScrollView scroll=new ScrollView(this);scroll.setBackgroundColor(0xff0b1018);root=new LinearLayout(this);root.setOrientation(1);root.setPadding(dp(watch?26:22),dp(watch?32:22),dp(watch?26:22),dp(36));scroll.addView(root);setContentView(scroll);
  text("Atualizações",watch?23:30);text("v"+GitHubUpdates.installedName(this),14);
  status=new TextView(this);status.setTextColor(0xffff6b00);status.setTextSize(15);String message=getSharedPreferences("pulse_updates",0).getString("status","");showStatus(message);root.addView(status);
  if(UpdateInstallReceiver.confirmation!=null)button("Confirmar no sistema",this::confirmSystem);
  button("Verificar",this::check);
  if(manifest!=null){JSONObject target=manifest.optJSONObject(watch?"wear":"mobile");if(target!=null&&target.optLong("versionCode")>GitHubUpdates.installed(this)){text("Nova versão: "+manifest.optString("versionName"),17);button("Atualizar",()->update(target));}else text("App atualizado.",15);
   JSONObject content=manifest.optJSONObject("content");if(content!=null)button("Atualizar fichas",()->new AlertDialog.Builder(this).setTitle("Atualizar fichas?").setMessage("Aplicar aos próximos treinos? O histórico e o treino atual mantêm a ficha original.").setPositiveButton("Atualizar",(d,w)->applyContent(content)).setNegativeButton("Voltar",null).show());
   if(!watch){JSONObject wear=manifest.optJSONObject("wear");if(wear!=null)button("APK do relógio",()->open(wear.optString("url")));}
  }
  if(manifest==null&&apk!=null)button("Atualizar (baixado)",this::install);
  if(manifest!=null&&!manifest.optString("releaseNotes").isEmpty())button("Novidades",()->new AlertDialog.Builder(this).setTitle("Novidades").setMessage(manifest.optString("releaseNotes")).setPositiveButton("Fechar",null).show());
  button("Ajuda",()->new AlertDialog.Builder(this).setTitle("Atualização do app").setMessage("Atualizar baixa, verifica e solicita a instalação. Seus registros são mantidos. O Android pode exigir autorização ou confirmação. O Bloqueador Automático da Samsung pode impedir a atualização por APK; o app não modifica essa proteção.").setPositiveButton("Fechar",null).setNeutralButton("Guia",(d,w)->open("https://github.com/"+UpdatePolicy.REPOSITORY+"/blob/main/ATUALIZACOES.md")).show());button("Voltar",this::finish);
 }
 private void operation(String message,Callable<String> job){operation(message,job,null);}
 private void operation(String message,Callable<String> job,Runnable next){busy=true;showStatus(message);worker.submit(()->{try{String result=job.call();getSharedPreferences("pulse_updates",0).edit().putString("status",result).apply();runOnUiThread(()->{if(isFinishing()||isDestroyed())return;busy=false;render();if(next!=null&&resumed)next.run();});}catch(Exception e){String result=e.getMessage()==null?"Não foi possível consultar. Verifique a conexão e tente novamente.":e.getMessage();getSharedPreferences("pulse_updates",0).edit().putString("status",result).apply();runOnUiThread(()->{if(isFinishing()||isDestroyed())return;busy=false;render();});}});}
 private void check(){operation("Consultando GitHub…",()->{manifest=GitHubUpdates.check();JSONObject target=manifest.getJSONObject(watch?"wear":"mobile");if(apkVersion!=target.optLong("versionCode")||!apkHash.equals(target.optString("sha256")))clearDownload();return "Consulta concluída.";});}
 private void update(JSONObject entry){if(apk!=null&&apkVersion==entry.optLong("versionCode")&&apkHash.equals(entry.optString("sha256"))){install();return;}operation("Baixando atualização…",()->{File file=GitHubUpdates.downloadApk(this,entry,watch);apkVersion=entry.getLong("versionCode");apkHash=entry.getString("sha256");apk=file;getSharedPreferences("pulse_updates",0).edit().putLong("downloaded_version",apkVersion).putString("downloaded_sha256",apkHash).commit();return "Download verificado.";},this::install);}
 private void applyContent(JSONObject entry){operation("Baixando fichas…",()->{String raw=GitHubUpdates.downloadContent(entry);Store s=Store.get(this);String hash=CatalogRules.hash(raw);if(s.setting("catalog","").equals(hash))return "Fichas atualizadas.";if(s.ledger.latest("global","catalog",hash)==null)s.add("global","catalog",hash,raw);s.add("global","config","catalog",hash);return "Fichas atualizadas.";});}
 private void authorize(){android.content.SharedPreferences prefs=getSharedPreferences("pulse_updates",0);try{prefs.edit().putLong("awaiting_permission_at",System.currentTimeMillis()).commit();showStatus("Autorize instalações do Pulse Fit e volte.");startActivity(new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,Uri.parse("package:"+getPackageName())));}catch(ActivityNotFoundException|SecurityException e){prefs.edit().remove("awaiting_permission_at").apply();showStatus("O sistema não disponibiliza a autorização. Consulte Ajuda.");}}
 private void confirmSystem(){Intent confirmation=UpdateInstallReceiver.confirmation;if(confirmation==null)return;try{startActivity(confirmation);UpdateInstallReceiver.confirmation=null;}catch(ActivityNotFoundException|SecurityException e){showStatus("O sistema bloqueou a confirmação. Consulte Ajuda.");}}
 private void install(){try{
  if(apk==null||!apk.isFile())throw new IOException("Baixe novamente o instalador.");
  if(!apkHash.matches("[a-f0-9]{64}"))throw new IOException("Verifique as atualizações novamente.");
  GitHubUpdates.verifyApk(this,apk,apkVersion,watch);
  if(!getPackageManager().canRequestPackageInstalls()){authorize();return;}
  final File selected=apk;final long selectedVersion=apkVersion;final String selectedHash=apkHash;
  final boolean nativeUpdate=SelfUpdatePolicy.nativeSelfUpdate(Build.VERSION.SDK_INT,getApplicationInfo().targetSdkVersion,checkSelfPermission("android.permission.UPDATE_PACKAGES_WITHOUT_USER_ACTION")==android.content.pm.PackageManager.PERMISSION_GRANTED);
  operation("Enviando atualização ao Android…",()->{
   byte[] downloaded;try(FileInputStream in=new FileInputStream(selected);ByteArrayOutputStream out=new ByteArrayOutputStream()){byte[] data=new byte[8192];int n;while((n=in.read(data))!=-1){if(out.size()+n>40*1024*1024)throw new IOException("Instalador muito grande");out.write(data,0,n);}downloaded=out.toByteArray();}if(!GitHubUpdates.hash(downloaded).equals(selectedHash)){clearDownload();selected.delete();throw new IOException("O instalador foi alterado. Toque em Atualizar para baixar novamente.");}
   GitHubUpdates.verifyApk(this,selected,selectedVersion,watch);
   PackageInstaller installer=getPackageManager().getPackageInstaller();PackageInstaller.SessionParams params=new PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL);
   params.setAppPackageName(getPackageName());params.setSize(selected.length());
   if(Build.VERSION.SDK_INT>=31)params.setRequireUserAction(nativeUpdate?PackageInstaller.SessionParams.USER_ACTION_NOT_REQUIRED:PackageInstaller.SessionParams.USER_ACTION_REQUIRED);
   int id=installer.createSession(params);boolean committed=false;
   try(PackageInstaller.Session session=installer.openSession(id)){
    try(InputStream in=new FileInputStream(selected);OutputStream out=session.openWrite("base.apk",0,selected.length())){byte[] bytes=new byte[8192];int n;while((n=in.read(bytes))!=-1)out.write(bytes,0,n);session.fsync(out);}
    Intent callback=new Intent(this,UpdateInstallReceiver.class);
    int flags=PendingIntent.FLAG_UPDATE_CURRENT;if(Build.VERSION.SDK_INT>=31)flags|=PendingIntent.FLAG_MUTABLE;
    PendingIntent pi=PendingIntent.getBroadcast(this,id,callback,flags);
    getSharedPreferences("pulse_updates",0).edit().putLong("pending_version",selectedVersion).putString("status","Instalação solicitada. Reabra o app para conferir a versão.").commit();
    session.commit(pi.getIntentSender());committed=true;
   }finally{if(!committed){installer.abandonSession(id);getSharedPreferences("pulse_updates",0).edit().remove("pending_version").apply();}}
   return getSharedPreferences("pulse_updates",0).getString("status","");
  });
 }catch(Exception e){clearDownload();showStatus("Instalação indisponível: "+e.getMessage()+". Toque em Atualizar para tentar novamente.");}}
 private void open(String url){try{startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(url)));}catch(ActivityNotFoundException e){showStatus("Abra no celular: "+url);}}
}
