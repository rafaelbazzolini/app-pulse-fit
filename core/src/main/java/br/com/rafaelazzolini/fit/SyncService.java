package br.com.rafaelazzolini.fit;
import com.google.android.gms.wearable.*;
public final class SyncService extends WearableListenerService { @Override public void onDataChanged(DataEventBuffer events){Sync.receive(this,events);} }
