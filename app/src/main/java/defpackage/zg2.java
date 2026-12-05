package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.TypedValue;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zg2 {
    public static int d;
    public final og2 a;
    public final ze1 b;
    public final ArrayList c = new ArrayList();

    public zg2(PlayerActivity playerActivity, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        if (playerActivity == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("tag must not be null or empty");
        }
        if (componentName == null) {
            int i = sj2.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(playerActivity.getPackageName());
            List<ResolveInfo> listQueryBroadcastReceivers = playerActivity.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
                componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else {
                listQueryBroadcastReceivers.size();
                componentName = null;
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(playerActivity, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            this.a = new sg2(playerActivity, bundle, str);
        } else if (i2 >= 28) {
            this.a = new qg2(playerActivity, bundle, str);
        } else {
            this.a = new og2(playerActivity, bundle, str);
        }
        Looper looperMyLooper = Looper.myLooper();
        this.a.e(new jg2(0), new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper));
        this.a.a.setMediaButtonReceiver(pendingIntent);
        this.b = new ze1(playerActivity, this);
        if (d == 0) {
            d = (int) (TypedValue.applyDimension(1, 320.0f, playerActivity.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static void a(Bundle bundle) {
        if (bundle != null) {
            ClassLoader classLoader = zg2.class.getClassLoader();
            classLoader.getClass();
            bundle.setClassLoader(classLoader);
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.AbstractCollection, java.util.List] */
    public final void b(nz2 nz2Var) {
        og2 og2Var = this.a;
        og2Var.g = nz2Var;
        synchronized (og2Var.d) {
            for (int iBeginBroadcast = og2Var.f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((nq1) og2Var.f.getBroadcastItem(iBeginBroadcast)).K(nz2Var);
                } catch (RemoteException unused) {
                }
            }
            og2Var.f.finishBroadcast();
        }
        MediaSession mediaSession = og2Var.a;
        if (nz2Var.c0 == null) {
            PlaybackState.Builder builderD = iz2.d();
            iz2.x(builderD, nz2Var.R, nz2Var.S, nz2Var.U, nz2Var.Y);
            iz2.u(builderD, nz2Var.T);
            iz2.s(builderD, nz2Var.V);
            iz2.v(builderD, nz2Var.X);
            for (mz2 mz2Var : nz2Var.Z) {
                PlaybackState.CustomAction.Builder builderE = iz2.e(mz2Var.R, mz2Var.S, mz2Var.T);
                iz2.w(builderE, mz2Var.U);
                PlaybackState.CustomAction customActionB = iz2.b(builderE);
                if (customActionB != null) {
                    iz2.a(builderD, customActionB);
                }
            }
            iz2.t(builderD, nz2Var.a0);
            kz2.b(builderD, nz2Var.b0);
            nz2Var.c0 = iz2.c(builderD);
        }
        mediaSession.setPlaybackState(nz2Var.c0);
    }
}
