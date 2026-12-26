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
   message="O sistema exige uma confirmação adicional. Toque em Confirmar no sistema. Se o Watch não oferecer essa tela, ele bloqueou a autoatualização nesta configuração.";
  }else{
   confirmation=null;
   if(result==PackageInstaller.STATUS_SUCCESS){message="Atualização instalada. Seus treinos foram mantidos.";c.getSharedPreferences("pulse_updates",0).edit().remove("pending_version").apply();}
   else {message="Atualização não instalada (código "+result+"). Verifique a autorização de instalação e o espaço disponível; tente novamente.";c.getSharedPreferences("pulse_updates",0).edit().remove("pending_version").apply();}
  }
  c.getSharedPreferences("pulse_updates",0).edit().putString("status",message).apply();
  c.sendBroadcast(new Intent(CHANGED).setPackage(c.getPackageName()));
 }
}
