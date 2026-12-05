package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.annotation.Keep;
import defpackage.a72;
import defpackage.at3;
import defpackage.cg2;
import defpackage.k26;
import defpackage.l50;
import defpackage.ot3;
import defpackage.sj3;
import defpackage.wa5;
import defpackage.y50;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class MediaIntentReceiver extends BroadcastReceiver {
    public static final String ACTION_DISCONNECT = "com.google.android.gms.cast.framework.action.DISCONNECT";
    public static final String ACTION_FORWARD = "com.google.android.gms.cast.framework.action.FORWARD";
    public static final String ACTION_REWIND = "com.google.android.gms.cast.framework.action.REWIND";
    public static final String ACTION_SKIP_NEXT = "com.google.android.gms.cast.framework.action.SKIP_NEXT";
    public static final String ACTION_SKIP_PREV = "com.google.android.gms.cast.framework.action.SKIP_PREV";
    public static final String ACTION_STOP_CASTING = "com.google.android.gms.cast.framework.action.STOP_CASTING";
    public static final String ACTION_TOGGLE_PLAYBACK = "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK";
    public static final String EXTRA_SKIP_STEP_MS = "googlecast-extra_skip_step_ms";
    private static final String TAG = "MediaIntentReceiver";
    private static final a72 log = new a72(TAG, null);

    private static sj3 getRemoteMediaClient(y50 y50Var) {
        if (y50Var == null || !y50Var.a()) {
            return null;
        }
        k26.c();
        return y50Var.j;
    }

    private void seek(y50 y50Var, long j) {
        sj3 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(y50Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.s(new cg2(remoteMediaClient.a() + j));
    }

    private void togglePlayback(y50 y50Var) {
        sj3 remoteMediaClient = getRemoteMediaClient(y50Var);
        if (remoteMediaClient == null) {
            return;
        }
        remoteMediaClient.t();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        log.a("onReceive action: %s", action);
        if (action == null) {
            return;
        }
        l50 l50VarA = l50.a(context);
        l50VarA.getClass();
        k26.c();
        ot3 ot3Var = l50VarA.c;
        at3 at3VarD = ot3Var.d();
        if (at3VarD != null) {
            switch (action.hashCode()) {
                case -1699820260:
                    if (action.equals(ACTION_REWIND)) {
                        onReceiveActionRewind(at3VarD, intent.getLongExtra(EXTRA_SKIP_STEP_MS, 0L));
                        return;
                    }
                    break;
                case -945151566:
                    if (action.equals(ACTION_SKIP_NEXT)) {
                        onReceiveActionSkipNext(at3VarD);
                        return;
                    }
                    break;
                case -945080078:
                    if (action.equals(ACTION_SKIP_PREV)) {
                        onReceiveActionSkipPrev(at3VarD);
                        return;
                    }
                    break;
                case -668151673:
                    if (action.equals(ACTION_STOP_CASTING)) {
                        ot3Var.b(true);
                        return;
                    }
                    break;
                case -124479363:
                    if (action.equals(ACTION_DISCONNECT)) {
                        ot3Var.b(false);
                        return;
                    }
                    break;
                case 235550565:
                    if (action.equals(ACTION_TOGGLE_PLAYBACK)) {
                        onReceiveActionTogglePlayback(at3VarD);
                        return;
                    }
                    break;
                case 1362116196:
                    if (action.equals(ACTION_FORWARD)) {
                        onReceiveActionForward(at3VarD, intent.getLongExtra(EXTRA_SKIP_STEP_MS, 0L));
                        return;
                    }
                    break;
                case 1997055314:
                    if (action.equals("android.intent.action.MEDIA_BUTTON")) {
                        onReceiveActionMediaButton(at3VarD, intent);
                        return;
                    }
                    break;
            }
            onReceiveOtherAction(context, action, intent);
        }
    }

    public void onReceiveActionForward(at3 at3Var, long j) {
        if (at3Var instanceof y50) {
            seek((y50) at3Var, j);
        }
    }

    public void onReceiveActionMediaButton(at3 at3Var, Intent intent) {
        if ((at3Var instanceof y50) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            k26.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((y50) at3Var);
            }
        }
    }

    public void onReceiveActionRewind(at3 at3Var, long j) {
        if (at3Var instanceof y50) {
            seek((y50) at3Var, -j);
        }
    }

    public void onReceiveActionSkipNext(at3 at3Var) {
        sj3 remoteMediaClient;
        if (!(at3Var instanceof y50) || (remoteMediaClient = getRemoteMediaClient((y50) at3Var)) == null || remoteMediaClient.n()) {
            return;
        }
        k26.c();
        if (remoteMediaClient.y()) {
            sj3.z(new wa5(remoteMediaClient, 2));
        } else {
            sj3.v();
        }
    }

    public void onReceiveActionSkipPrev(at3 at3Var) {
        sj3 remoteMediaClient;
        if (!(at3Var instanceof y50) || (remoteMediaClient = getRemoteMediaClient((y50) at3Var)) == null || remoteMediaClient.n()) {
            return;
        }
        k26.c();
        if (remoteMediaClient.y()) {
            sj3.z(new wa5(remoteMediaClient, 1));
        } else {
            sj3.v();
        }
    }

    public void onReceiveActionTogglePlayback(at3 at3Var) {
        if (at3Var instanceof y50) {
            togglePlayback((y50) at3Var);
        }
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }
}
