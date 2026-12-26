package br.com.rafaelazzolini.fit;
import android.content.*;
import android.content.pm.PackageInstaller;
/** Receives results even if Android stops the activity while replacing this package. */
public final class UpdateInstallReceiver extends BroadcastReceiver {
 static final String CHANGED="br.com.rafaelazzolini.fit.UPDATE_STATUS";
 static volatile Intent confirmation;
 @Override @SuppressWarnings("deprecation") public void onReceive(Context c,Intent i){
  int result=i.getIntExtra(PackageInstaller.EXTRA_STATUS,PackageInstaller.STATUS_FAILURE);
  String message;
  if(result==PackageInstaller.STATUS_PENDING_USER_ACTION){
   confirmation=i.getParcelableExtra(Intent.EXTRA_INTENT);
   message="Confirme a instalação no sistema.";
  }else{
   confirmation=null;
   if(result==PackageInstaller.STATUS_SUCCESS){message="Atualização instalada.";c.getSharedPreferences("pulse_updates",0).edit().remove("pending_version").apply();}
   else {message=result==PackageInstaller.STATUS_FAILURE_BLOCKED?"Atualização bloqueada pelo sistema. Consulte Ajuda.":"Falha na instalação ("+result+"). Tente novamente.";c.getSharedPreferences("pulse_updates",0).edit().remove("pending_version").apply();}
  }
  c.getSharedPreferences("pulse_updates",0).edit().putString("status",message).apply();
  c.sendBroadcast(new Intent(CHANGED).setPackage(c.getPackageName()));
 }
}
