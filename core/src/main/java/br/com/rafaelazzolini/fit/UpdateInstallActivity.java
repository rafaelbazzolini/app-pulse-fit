package br.com.rafaelazzolini.fit;
import android.app.*;import android.os.*;import android.content.*;import android.content.pm.PackageInstaller;import android.widget.Toast;
public final class UpdateInstallActivity extends Activity {
 @Override public void onCreate(Bundle state){super.onCreate(state);handle(getIntent());}
 @Override protected void onNewIntent(Intent i){super.onNewIntent(i);handle(i);}
 @SuppressWarnings("deprecation") private void handle(Intent i){int status=i.getIntExtra(PackageInstaller.EXTRA_STATUS,PackageInstaller.STATUS_FAILURE);if(status==PackageInstaller.STATUS_PENDING_USER_ACTION){Intent confirm=i.getParcelableExtra(Intent.EXTRA_INTENT);try{if(confirm!=null){startActivity(confirm);finish();return;}}catch(ActivityNotFoundException|SecurityException ignored){}}
  String message=status==PackageInstaller.STATUS_SUCCESS?"Atualização instalada":"A instalação não foi concluída. No Watch, pode ser necessário usar o instalador pelo celular.";getSharedPreferences("pulse_updates",0).edit().putString("install_status",message).apply();Toast.makeText(this,message,Toast.LENGTH_LONG).show();finish();
 }
}
