package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class p56 {
    public static final a72 u = new a72("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final ss2 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final qc0 i;
    public final Resources j;
    public f26 k;
    public h93 l;
    public fr2 m;
    public fr2 n;
    public fr2 o;
    public fr2 p;
    public fr2 q;
    public fr2 r;
    public fr2 s;
    public fr2 t;

    public p56(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        a72 a72Var = l50.l;
        k26.c();
        l50 l50Var = l50.n;
        k26.h(l50Var);
        k26.c();
        w50 w50Var = l50Var.e;
        k26.h(w50Var);
        v50 v50Var = w50Var.W;
        k26.h(v50Var);
        ss2 ss2Var = v50Var.U;
        k26.h(ss2Var);
        this.c = ss2Var;
        v50Var.d();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), v50Var.R);
        String str = ss2Var.U;
        if (TextUtils.isEmpty(str)) {
            this.e = null;
        } else {
            this.e = new ComponentName(context.getApplicationContext(), str);
        }
        this.h = ss2Var.T;
        int dimensionPixelSize = resources.getDimensionPixelSize(ss2Var.i0);
        this.i = new qc0(context.getApplicationContext(), new qs1(1, dimensionPixelSize, dimensionPixelSize));
        if (y16.d() && notificationManager != null) {
            NotificationChannel notificationChannelA = ai3.a(context.getResources().getString(R.string.media_notification_channel_name));
            notificationChannelA.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannelA);
        }
        u56.a(t26.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final fr2 a(String str) {
        int i;
        int i2;
        int iHashCode = str.hashCode();
        long j = this.h;
        PendingIntent broadcast = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        ss2 ss2Var = this.c;
        switch (iHashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    if (this.r == null) {
                        Intent intent = new Intent(MediaIntentReceiver.ACTION_REWIND);
                        intent.setComponent(componentName);
                        intent.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                        a72 a72Var = mi6.a;
                        int i3 = ss2Var.e0;
                        if (j == ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                            i3 = ss2Var.f0;
                        } else if (j == 30000) {
                            i3 = ss2Var.g0;
                        }
                        int i4 = ss2Var.s0;
                        if (j == ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                            i4 = ss2Var.t0;
                        } else if (j == 30000) {
                            i4 = ss2Var.u0;
                        }
                        this.r = new e00(i3, resources.getString(i4), broadcast2).a();
                    }
                    return this.r;
                }
                break;
            case -945151566:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                    boolean z = this.k.f;
                    if (this.o == null) {
                        if (z) {
                            Intent intent2 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                            intent2.setComponent(componentName);
                            broadcast = PendingIntent.getBroadcast(context, 0, intent2, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
                        }
                        this.o = new e00(ss2Var.Z, resources.getString(ss2Var.n0), broadcast).a();
                    }
                    return this.o;
                }
                break;
            case -945080078:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                    boolean z2 = this.k.g;
                    if (this.p == null) {
                        if (z2) {
                            Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                            intent3.setComponent(componentName);
                            broadcast = PendingIntent.getBroadcast(context, 0, intent3, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
                        }
                        this.p = new e00(ss2Var.a0, resources.getString(ss2Var.o0), broadcast).a();
                    }
                    return this.p;
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    if (this.t == null) {
                        Intent intent4 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                        intent4.setComponent(componentName);
                        this.t = new e00(ss2Var.h0, resources.getString(ss2Var.v0), PendingIntent.getBroadcast(context, 0, intent4, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL)).a();
                    }
                    return this.t;
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    if (this.s == null) {
                        Intent intent5 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                        intent5.setComponent(componentName);
                        this.s = new e00(ss2Var.h0, resources.getString(ss2Var.v0, ""), PendingIntent.getBroadcast(context, 0, intent5, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL)).a();
                    }
                    return this.s;
                }
                break;
            case 235550565:
                if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    f26 f26Var = this.k;
                    int i5 = f26Var.c;
                    if (!f26Var.b) {
                        if (this.m == null) {
                            Intent intent6 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                            intent6.setComponent(componentName);
                            this.m = new e00(ss2Var.Y, resources.getString(ss2Var.m0), PendingIntent.getBroadcast(context, 0, intent6, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL)).a();
                        }
                        return this.m;
                    }
                    if (this.n == null) {
                        if (i5 == 2) {
                            i = ss2Var.W;
                            i2 = ss2Var.k0;
                        } else {
                            i = ss2Var.X;
                            i2 = ss2Var.l0;
                        }
                        Intent intent7 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent7.setComponent(componentName);
                        this.n = new e00(i, resources.getString(i2), PendingIntent.getBroadcast(context, 0, intent7, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL)).a();
                    }
                    return this.n;
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    if (this.q == null) {
                        Intent intent8 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                        intent8.setComponent(componentName);
                        intent8.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                        PendingIntent broadcast3 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                        a72 a72Var2 = mi6.a;
                        int i6 = ss2Var.b0;
                        if (j == ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                            i6 = ss2Var.c0;
                        } else if (j == 30000) {
                            i6 = ss2Var.d0;
                        }
                        int i7 = ss2Var.p0;
                        if (j == ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                            i7 = ss2Var.q0;
                        } else if (j == 30000) {
                            i7 = ss2Var.r0;
                        }
                        this.q = new e00(i6, resources.getString(i7), broadcast3).a();
                    }
                    return this.q;
                }
                break;
        }
        a72 a72Var3 = u;
        Log.e(a72Var3.a, a72Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        PendingIntent activities;
        fr2 fr2VarA;
        NotificationManager notificationManager = this.b;
        if (notificationManager == null || this.k == null) {
            return;
        }
        h93 h93Var = this.l;
        Bitmap bitmap = h93Var == null ? null : (Bitmap) h93Var.T;
        Context context = this.a;
        mr2 mr2Var = new mr2(context, "cast_media_notification");
        mr2Var.d(bitmap);
        ss2 ss2Var = this.c;
        mr2Var.x.icon = ss2Var.V;
        mr2Var.e = mr2.b(this.k.d);
        mr2Var.f = mr2.b(this.j.getString(ss2Var.j0, this.k.e));
        mr2Var.c(2, true);
        int i = 0;
        mr2Var.j = false;
        mr2Var.t = 1;
        ComponentName componentName = this.e;
        if (componentName == null) {
            activities = null;
        } else {
            Intent intent = new Intent();
            intent.putExtra("targetActivity", componentName);
            intent.setAction(componentName.flattenToString());
            intent.setComponent(componentName);
            ArrayList arrayList = new ArrayList();
            ComponentName component = intent.getComponent();
            if (component == null) {
                component = intent.resolveActivity(context.getPackageManager());
            }
            if (component != null) {
                int size = arrayList.size();
                try {
                    for (Intent intentB = q06.b(context, component); intentB != null; intentB = q06.b(context, intentB.getComponent())) {
                        arrayList.add(size, intentB);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            arrayList.add(intent);
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
        }
        if (activities != null) {
            mr2Var.g = activities;
        }
        gn5 gn5Var = ss2Var.w0;
        a72 a72Var = u;
        if (gn5Var != null) {
            a72Var.a("actionsProvider != null", new Object[0]);
            int[] iArrB = mi6.b(gn5Var);
            this.g = iArrB != null ? (int[]) iArrB.clone() : null;
            ArrayList arrayListA = mi6.a(gn5Var);
            this.f = new ArrayList();
            if (arrayListA != null) {
                int size2 = arrayListA.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = arrayListA.get(i2);
                    i2++;
                    cr2 cr2Var = (cr2) obj;
                    String str = cr2Var.R;
                    if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        fr2VarA = a(str);
                    } else {
                        Intent intent2 = new Intent(str);
                        intent2.setComponent(this.d);
                        fr2VarA = new e00(cr2Var.S, cr2Var.T, PendingIntent.getBroadcast(context, 0, intent2, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL)).a();
                    }
                    if (fr2VarA != null) {
                        this.f.add(fr2VarA);
                    }
                }
            }
        } else {
            a72Var.a("actionsProvider == null", new Object[0]);
            this.f = new ArrayList();
            ArrayList arrayList2 = ss2Var.R;
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                fr2 fr2VarA2 = a((String) obj2);
                if (fr2VarA2 != null) {
                    this.f.add(fr2VarA2);
                }
            }
            int[] iArr = ss2Var.S;
            this.g = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        ArrayList arrayList3 = this.f;
        int size4 = arrayList3.size();
        while (i < size4) {
            Object obj3 = arrayList3.get(i);
            i++;
            fr2 fr2Var = (fr2) obj3;
            if (fr2Var != null) {
                mr2Var.b.add(fr2Var);
            }
        }
        ur2 ur2Var = new ur2();
        int[] iArr2 = this.g;
        if (iArr2 != null) {
            ur2Var.a = iArr2;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = this.k.a;
        if (mediaSessionCompat$Token != null) {
            ur2Var.b = mediaSessionCompat$Token;
        }
        mr2Var.e(ur2Var);
        notificationManager.notify("castMediaNotification", 1, mr2Var.a());
    }
}
