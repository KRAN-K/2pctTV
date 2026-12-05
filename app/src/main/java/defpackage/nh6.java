package defpackage;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.b;
import android.support.v4.media.session.g;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.framework.ReconnectionService;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nh6 {
    public static final a72 v = new a72("MediaSessionManager", null);
    public final Context a;
    public final w50 b;
    public final zg5 c;
    public final ot3 d;
    public final ss2 e;
    public final ComponentName f;
    public final ComponentName g;
    public final qc0 h;
    public final qc0 i;
    public final p56 j;
    public final ui3 k;
    public final ii4 l;
    public final ob6 m;
    public sj3 n;
    public CastDevice o;
    public ah2 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public nh6(Context context, w50 w50Var, zg5 zg5Var) {
        ot3 ot3Var;
        ss2 ss2Var;
        this.a = context;
        this.b = w50Var;
        this.c = zg5Var;
        a72 a72Var = l50.l;
        k26.c();
        l50 l50Var = l50.n;
        p56 p56Var = null;
        if (l50Var != null) {
            k26.c();
            ot3Var = l50Var.c;
        } else {
            ot3Var = null;
        }
        this.d = ot3Var;
        v50 v50Var = w50Var.W;
        this.e = v50Var == null ? null : v50Var.U;
        this.m = new ob6(this, 2);
        String str = v50Var == null ? null : v50Var.S;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = v50Var == null ? null : v50Var.R;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        qc0 qc0Var = new qc0(context);
        this.h = qc0Var;
        qc0Var.W = new f34(this, 17);
        qc0 qc0Var2 = new qc0(context);
        this.i = qc0Var2;
        qc0Var2.W = new yb4(this, 11);
        this.k = new ui3(Looper.getMainLooper(), 4);
        a72 a72Var2 = p56.u;
        v50 v50Var2 = w50Var.W;
        if (v50Var2 != null && (ss2Var = v50Var2.U) != null) {
            gn5 gn5Var = ss2Var.w0;
            if (gn5Var == null) {
                p56Var = new p56(context);
            } else {
                ArrayList arrayListA = mi6.a(gn5Var);
                int[] iArrB = mi6.b(gn5Var);
                int size = arrayListA == null ? 0 : arrayListA.size();
                if (arrayListA == null || arrayListA.isEmpty()) {
                    Log.e(a72Var2.a, a72Var2.d(dr2.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (arrayListA.size() > 5) {
                    Log.e(a72Var2.a, a72Var2.d(dr2.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (iArrB == null || (iArrB.length) == 0) {
                    Log.e(a72Var2.a, a72Var2.d(dr2.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : iArrB) {
                        if (i < 0 || i >= size) {
                            Log.e(a72Var2.a, a72Var2.d(dr2.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                        }
                    }
                    p56Var = new p56(context);
                }
            }
        }
        this.j = p56Var;
        this.l = new ii4(this, 18);
    }

    public final void a(sj3 sj3Var, CastDevice castDevice) {
        ComponentName componentName;
        w50 w50Var = this.b;
        v50 v50Var = w50Var == null ? null : w50Var.W;
        if (this.q || w50Var == null || v50Var == null || this.e == null || sj3Var == null || castDevice == null || (componentName = this.g) == null) {
            v.a("skip attaching media session", new Object[0]);
            return;
        }
        this.n = sj3Var;
        sj3Var.r(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        if (v50Var.W) {
            ah2 ah2Var = new ah2();
            ah2Var.T = new ArrayList();
            if (context == null) {
                throw new IllegalArgumentException("context must not be null");
            }
            if (TextUtils.isEmpty("CastMediaSession")) {
                throw new IllegalArgumentException("tag must not be null or empty");
            }
            if (componentName == null) {
                int i = sj2.b;
                Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
                intent2.setPackage(context.getPackageName());
                List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent2, 0);
                if (listQueryBroadcastReceivers.size() == 1) {
                    ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
                    componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                } else {
                    listQueryBroadcastReceivers.size();
                    componentName = null;
                }
            }
            if (componentName != null && broadcast == null) {
                Intent intent3 = new Intent("android.intent.action.MEDIA_BUTTON");
                intent3.setComponent(componentName);
                broadcast = PendingIntent.getBroadcast(context, 0, intent3, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                ah2Var.R = new tg2(context);
            } else if (i2 >= 28) {
                ah2Var.R = new rg2(context);
            } else {
                ah2Var.R = new pg2(context);
            }
            ah2Var.T(new kg2(1), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
            ((pg2) ah2Var.R).a.setMediaButtonReceiver(broadcast);
            ah2Var.S = new sp5(context, ((pg2) ah2Var.R).c);
            if (ah2.U == 0) {
                ah2.U = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
            }
            this.p = ah2Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.U)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.U);
                tg tgVar = MediaMetadataCompat.U;
                if (tgVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) tgVar.getOrDefault("android.media.metadata.ALBUM_ARTIST", null)).intValue() != 1) {
                    throw new IllegalArgumentException("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                }
                bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                ah2Var.U(new MediaMetadataCompat(bundle));
            }
            ah2Var.T(new vd6(this), null);
            ah2Var.S(true);
            this.c.B0(ah2Var);
        }
        this.q = true;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    public final void b() {
        MediaInfo mediaInfoD;
        ad2 ad2Var;
        boolean z;
        boolean z2;
        pd2 pd2VarC;
        MediaInfo mediaInfo;
        sj3 sj3Var = this.n;
        if (sj3Var == null) {
            return;
        }
        int iU = sj3Var.u();
        MediaInfo mediaInfoD2 = sj3Var.d();
        if (sj3Var.k() && (pd2VarC = sj3Var.c()) != null && (mediaInfo = pd2VarC.R) != null) {
            mediaInfoD2 = mediaInfo;
        }
        j(iU, mediaInfoD2);
        if (!sj3Var.h()) {
            h();
            i();
            return;
        }
        if (iU != 0) {
            p56 p56Var = this.j;
            if (p56Var != null) {
                v.a("Update media notification.", new Object[0]);
                CastDevice castDevice = this.o;
                sj3 sj3Var2 = this.n;
                ah2 ah2Var = this.p;
                if (castDevice != null && sj3Var2 != null && ah2Var != null && (mediaInfoD = sj3Var2.d()) != null && (ad2Var = mediaInfoD.U) != null) {
                    List list = ad2Var.R;
                    pj2 pj2VarE = sj3Var2.e();
                    if (pj2VarE == null) {
                        z = false;
                        z2 = z;
                    } else {
                        int i = pj2VarE.g0;
                        if (i == 1 || i == 2 || i == 3) {
                            z = true;
                            z2 = z;
                        } else {
                            Integer num = (Integer) pj2VarE.o0.get(pj2VarE.T);
                            if (num != null) {
                                boolean z3 = num.intValue() > 0;
                                z = num.intValue() < pj2VarE.h0.size() + (-1);
                                z2 = z3;
                            } else {
                                z = false;
                                z2 = z;
                            }
                        }
                    }
                    boolean z4 = sj3Var2.f() == 2;
                    int i2 = mediaInfoD.S;
                    ad2.d(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = ad2Var.S.getString("com.google.android.gms.cast.metadata.TITLE");
                    String str = castDevice.U;
                    f26 f26Var = new f26(z4, i2, string, str, ((pg2) ah2Var.R).c, z, z2);
                    boolean z5 = z4;
                    boolean z6 = z;
                    boolean z7 = z2;
                    f26 f26Var2 = p56Var.k;
                    if (f26Var2 == null || z5 != f26Var2.b || i2 != f26Var2.c || !z50.d(string, f26Var2.d) || !z50.d(str, f26Var2.e) || z6 != f26Var2.f || z7 != f26Var2.g) {
                        p56Var.k = f26Var;
                        p56Var.b();
                    }
                    h93 h93Var = new h93((list == null || list.isEmpty()) ? null : (k35) list.get(0));
                    Uri uri = (Uri) h93Var.S;
                    h93 h93Var2 = p56Var.l;
                    if (h93Var2 == null || !z50.d(uri, (Uri) h93Var2.S)) {
                        qc0 qc0Var = p56Var.i;
                        qc0Var.W = new sp5((Object) p56Var, (Object) h93Var, false);
                        qc0Var.x(uri);
                    }
                }
            }
            if (sj3Var.k()) {
                return;
            }
            g(true);
        }
    }

    public final long c(int i, Bundle bundle, String str) {
        long j;
        int iHashCode = str.hashCode();
        if (iHashCode != -945151566) {
            if (iHashCode != -945080078) {
                if (iHashCode == 235550565 && str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    if (i == 3) {
                        j = 514;
                        i = 3;
                    } else {
                        j = 512;
                    }
                    if (i != 2) {
                        return j;
                    }
                    return 516L;
                }
            } else if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                sj3 sj3Var = this.n;
                if (sj3Var != null && sj3Var.h()) {
                    pj2 pj2VarE = sj3Var.e();
                    k26.h(pj2VarE);
                    if ((128 & pj2VarE.Y) != 0 || pj2VarE.g0 != 0) {
                        return 16L;
                    }
                    Integer num = (Integer) pj2VarE.o0.get(pj2VarE.T);
                    if (num != null && num.intValue() > 0) {
                        return 16L;
                    }
                }
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
                return 0L;
            }
        } else if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
            sj3 sj3Var2 = this.n;
            if (sj3Var2 != null && sj3Var2.h()) {
                pj2 pj2VarE2 = sj3Var2.e();
                k26.h(pj2VarE2);
                if ((64 & pj2VarE2.Y) != 0 || pj2VarE2.g0 != 0) {
                    return 32L;
                }
                Integer num2 = (Integer) pj2VarE2.o0.get(pj2VarE2.T);
                if (num2 != null && num2.intValue() < pj2VarE2.h0.size() - 1) {
                    return 32L;
                }
            }
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        }
        return 0L;
    }

    public final Uri d(ad2 ad2Var) {
        v50 v50Var = this.b.W;
        if (v50Var != null) {
            v50Var.d();
        }
        List list = ad2Var.R;
        k35 k35Var = (list == null || list.isEmpty()) ? null : (k35) ad2Var.R.get(0);
        if (k35Var == null) {
            return null;
        }
        return k35Var.S;
    }

    public final void e(Bitmap bitmap, int i) {
        MediaMetadata metadata;
        MediaMetadataCompat mediaMetadataCompatCreateFromParcel;
        ah2 ah2Var = this.p;
        if (ah2Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        ah2 ah2Var2 = this.p;
        if (ah2Var2 == null || (metadata = ((b) ((sp5) ah2Var2.S).R).a.getMetadata()) == null) {
            mediaMetadataCompatCreateFromParcel = null;
        } else {
            tg tgVar = MediaMetadataCompat.U;
            Parcel parcelObtain = Parcel.obtain();
            metadata.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            mediaMetadataCompatCreateFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(parcelObtain);
            parcelObtain.recycle();
            mediaMetadataCompatCreateFromParcel.S = metadata;
        }
        dd2 dd2Var = mediaMetadataCompatCreateFromParcel == null ? new dd2() : new dd2(mediaMetadataCompatCreateFromParcel);
        String str = i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART";
        tg tgVar2 = MediaMetadataCompat.U;
        if (tgVar2.containsKey(str) && ((Integer) tgVar2.getOrDefault(str, null)).intValue() != 2) {
            throw new IllegalArgumentException(cd2.p("The ", str, " key cannot be used to put a Bitmap"));
        }
        Bundle bundle = dd2Var.R;
        bundle.putParcelable(str, bitmap);
        ah2Var.U(new MediaMetadataCompat(bundle));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:105:0x016b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x016d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0177  */
    /* JADX WARN: Code duplicated, block: B:110:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x017f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0186  */
    /* JADX WARN: Code duplicated, block: B:114:0x018c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0192  */
    /* JADX WARN: Code duplicated, block: B:119:0x019a  */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void f(g gVar, String str, cr2 cr2Var) {
        String str2;
        int i;
        int iHashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction = null;
        ss2 ss2Var = this.e;
        switch (iHashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    if (this.s == null && ss2Var != null) {
                        long j = ss2Var.T;
                        a72 a72Var = mi6.a;
                        int i2 = ss2Var.s0;
                        if (j == ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                            i2 = ss2Var.t0;
                        } else if (j == 30000) {
                            i2 = ss2Var.u0;
                        }
                        int i3 = ss2Var.e0;
                        if (j == ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                            i3 = ss2Var.f0;
                        } else if (j == 30000) {
                            i3 = ss2Var.g0;
                        }
                        String string = context.getResources().getString(i2);
                        if (TextUtils.isEmpty(MediaIntentReceiver.ACTION_REWIND)) {
                            throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                        }
                        if (TextUtils.isEmpty(string)) {
                            throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                        }
                        if (i3 == 0) {
                            throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                        }
                        this.s = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_REWIND, string, i3, null);
                    }
                    customAction = this.s;
                } else if (cr2Var != null) {
                    str2 = cr2Var.T;
                    i = cr2Var.S;
                    if (TextUtils.isEmpty(str)) {
                        throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                    }
                    if (TextUtils.isEmpty(str2)) {
                        throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                    }
                    if (i == 0) {
                        throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                    }
                    customAction = new PlaybackStateCompat.CustomAction(str, str2, i, null);
                }
                if (customAction != null) {
                    gVar.a.add(customAction);
                    return;
                }
                return;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    if (this.t == null && ss2Var != null) {
                        String string2 = context.getResources().getString(ss2Var.v0);
                        int i4 = ss2Var.h0;
                        if (TextUtils.isEmpty(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                        }
                        if (TextUtils.isEmpty(string2)) {
                            throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                        }
                        if (i4 == 0) {
                            throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                        }
                        this.t = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                    }
                    customAction = this.t;
                } else if (cr2Var != null) {
                    str2 = cr2Var.T;
                    i = cr2Var.S;
                    if (TextUtils.isEmpty(str)) {
                        throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                    }
                    if (TextUtils.isEmpty(str2)) {
                        throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                    }
                    if (i == 0) {
                        throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                    }
                    customAction = new PlaybackStateCompat.CustomAction(str, str2, i, null);
                }
                if (customAction != null) {
                    gVar.a.add(customAction);
                    return;
                }
                return;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    if (this.u == null && ss2Var != null) {
                        String string3 = context.getResources().getString(ss2Var.v0);
                        int i5 = ss2Var.h0;
                        if (TextUtils.isEmpty(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                        }
                        if (TextUtils.isEmpty(string3)) {
                            throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                        }
                        if (i5 == 0) {
                            throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                        }
                        this.u = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                    }
                    customAction = this.u;
                } else if (cr2Var != null) {
                    str2 = cr2Var.T;
                    i = cr2Var.S;
                    if (TextUtils.isEmpty(str)) {
                        throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                    }
                    if (TextUtils.isEmpty(str2)) {
                        throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                    }
                    if (i == 0) {
                        throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                    }
                    customAction = new PlaybackStateCompat.CustomAction(str, str2, i, null);
                }
                if (customAction != null) {
                    gVar.a.add(customAction);
                    return;
                }
                return;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    if (this.r == null && ss2Var != null) {
                        long j2 = ss2Var.T;
                        a72 a72Var2 = mi6.a;
                        int i6 = ss2Var.p0;
                        if (j2 == ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                            i6 = ss2Var.q0;
                        } else if (j2 == 30000) {
                            i6 = ss2Var.r0;
                        }
                        int i7 = ss2Var.b0;
                        if (j2 == ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                            i7 = ss2Var.c0;
                        } else if (j2 == 30000) {
                            i7 = ss2Var.d0;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (TextUtils.isEmpty(MediaIntentReceiver.ACTION_FORWARD)) {
                            throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                        }
                        if (TextUtils.isEmpty(string4)) {
                            throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                        }
                        if (i7 == 0) {
                            throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                        }
                        this.r = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                    }
                    customAction = this.r;
                } else if (cr2Var != null) {
                    str2 = cr2Var.T;
                    i = cr2Var.S;
                    if (TextUtils.isEmpty(str)) {
                        throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                    }
                    if (TextUtils.isEmpty(str2)) {
                        throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                    }
                    if (i == 0) {
                        throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                    }
                    customAction = new PlaybackStateCompat.CustomAction(str, str2, i, null);
                }
                if (customAction != null) {
                    gVar.a.add(customAction);
                    return;
                }
                return;
            default:
                if (cr2Var != null) {
                    str2 = cr2Var.T;
                    i = cr2Var.S;
                    if (TextUtils.isEmpty(str)) {
                        throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                    }
                    if (TextUtils.isEmpty(str2)) {
                        throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                    }
                    if (i == 0) {
                        throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                    }
                    customAction = new PlaybackStateCompat.CustomAction(str, str2, i, null);
                }
                if (customAction != null) {
                    gVar.a.add(customAction);
                    return;
                }
                return;
        }
    }

    public final void g(boolean z) {
        if (this.b.X) {
            ui3 ui3Var = this.k;
            ii4 ii4Var = this.l;
            if (ii4Var != null) {
                ui3Var.removeCallbacks(ii4Var);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    ui3Var.postDelayed(ii4Var, 1000L);
                }
            }
        }
    }

    public final void h() {
        p56 p56Var = this.j;
        if (p56Var != null) {
            v.a("Stopping media notification.", new Object[0]);
            qc0 qc0Var = p56Var.i;
            qc0Var.y();
            qc0Var.W = null;
            NotificationManager notificationManager = p56Var.b;
            if (notificationManager != null) {
                notificationManager.cancel("castMediaNotification", 1);
            }
        }
    }

    public final void i() {
        if (this.b.X) {
            this.k.removeCallbacks(this.l);
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            context.stopService(intent);
        }
    }

    public final void j(int i, MediaInfo mediaInfo) {
        PlaybackStateCompat playbackStateCompatA;
        ah2 ah2Var;
        ad2 ad2Var;
        MediaMetadata metadata;
        MediaMetadataCompat mediaMetadataCompatCreateFromParcel;
        Bitmap bitmap;
        PendingIntent activity;
        ah2 ah2Var2 = this.p;
        if (ah2Var2 == null) {
            return;
        }
        Bundle bundle = new Bundle();
        g gVar = new g();
        sj3 sj3Var = this.n;
        if (sj3Var == null || this.j == null) {
            playbackStateCompatA = gVar.a();
        } else {
            long jA = (sj3Var.u() == 0 || sj3Var.j()) ? 0L : sj3Var.a();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            gVar.b = i;
            gVar.c = jA;
            gVar.f = jElapsedRealtime;
            gVar.d = 1.0f;
            if (i == 0) {
                playbackStateCompatA = gVar.a();
            } else {
                ss2 ss2Var = this.e;
                gn5 gn5Var = ss2Var != null ? ss2Var.w0 : null;
                sj3 sj3Var2 = this.n;
                long jC = (sj3Var2 == null || sj3Var2.j() || this.n.n()) ? 0L : 256L;
                if (gn5Var != null) {
                    ArrayList arrayListA = mi6.a(gn5Var);
                    if (arrayListA != null) {
                        int size = arrayListA.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayListA.get(i2);
                            i2++;
                            cr2 cr2Var = (cr2) obj;
                            String str = cr2Var.R;
                            if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                jC = c(i, bundle, str) | jC;
                            } else {
                                f(gVar, str, cr2Var);
                            }
                        }
                    }
                } else {
                    ss2 ss2Var2 = this.e;
                    if (ss2Var2 != null) {
                        ArrayList arrayList = ss2Var2.R;
                        int size2 = arrayList.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            String str2 = (String) obj2;
                            if (TextUtils.equals(str2, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str2, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str2, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                jC |= c(i, bundle, str2);
                            } else {
                                f(gVar, str2, null);
                            }
                        }
                    }
                }
                gVar.e = jC;
                playbackStateCompatA = gVar.a();
            }
        }
        pg2 pg2Var = (pg2) ah2Var2.R;
        pg2Var.f = playbackStateCompatA;
        synchronized (pg2Var.d) {
            for (int iBeginBroadcast = pg2Var.e.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((oq1) pg2Var.e.getBroadcastItem(iBeginBroadcast)).w0(playbackStateCompatA);
                } catch (RemoteException unused) {
                }
            }
            pg2Var.e.finishBroadcast();
        }
        MediaSession mediaSession = pg2Var.a;
        if (playbackStateCompatA.c0 == null) {
            PlaybackState.Builder builderD = jz2.d();
            jz2.x(builderD, playbackStateCompatA.R, playbackStateCompatA.S, playbackStateCompatA.U, playbackStateCompatA.Y);
            jz2.u(builderD, playbackStateCompatA.T);
            jz2.s(builderD, playbackStateCompatA.V);
            jz2.v(builderD, playbackStateCompatA.X);
            ArrayList arrayList2 = playbackStateCompatA.Z;
            int size3 = arrayList2.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList2.get(i4);
                i4++;
                PlaybackStateCompat.CustomAction customAction = (PlaybackStateCompat.CustomAction) obj3;
                PlaybackState.CustomAction customActionB = customAction.V;
                if (customActionB == null) {
                    PlaybackState.CustomAction.Builder builderE = jz2.e(customAction.R, customAction.S, customAction.T);
                    jz2.w(builderE, customAction.U);
                    customActionB = jz2.b(builderE);
                }
                jz2.a(builderD, customActionB);
            }
            jz2.t(builderD, playbackStateCompatA.a0);
            lz2.b(builderD, playbackStateCompatA.b0);
            playbackStateCompatA.c0 = jz2.c(builderD);
        }
        mediaSession.setPlaybackState(playbackStateCompatA.c0);
        ss2 ss2Var3 = this.e;
        if (ss2Var3 != null && ss2Var3.x0) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        }
        ss2 ss2Var4 = this.e;
        if (ss2Var4 != null && ss2Var4.y0) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        }
        if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
            ((pg2) ah2Var2.R).a.setExtras(bundle);
        }
        if (i == 0) {
            ah2Var2.U(new MediaMetadataCompat(new Bundle()));
            return;
        }
        if (this.n != null) {
            if (this.f == null) {
                activity = null;
            } else {
                Intent intent = new Intent();
                intent.setComponent(this.f);
                activity = PendingIntent.getActivity(this.a, 0, intent, 201326592);
            }
            if (activity != null) {
                ((pg2) ah2Var2.R).a.setSessionActivity(activity);
            }
        }
        sj3 sj3Var3 = this.n;
        if (sj3Var3 == null || (ah2Var = this.p) == null || mediaInfo == null || (ad2Var = mediaInfo.U) == null) {
            return;
        }
        long j = sj3Var3.j() ? 0L : mediaInfo.V;
        ad2.d(1, "com.google.android.gms.cast.metadata.TITLE");
        String string = ad2Var.S.getString("com.google.android.gms.cast.metadata.TITLE");
        ad2.d(1, "com.google.android.gms.cast.metadata.SUBTITLE");
        String string2 = ad2Var.S.getString("com.google.android.gms.cast.metadata.SUBTITLE");
        ah2 ah2Var3 = this.p;
        if (ah2Var3 == null || (metadata = ((b) ((sp5) ah2Var3.S).R).a.getMetadata()) == null) {
            mediaMetadataCompatCreateFromParcel = null;
        } else {
            tg tgVar = MediaMetadataCompat.U;
            Parcel parcelObtain = Parcel.obtain();
            metadata.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            mediaMetadataCompatCreateFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(parcelObtain);
            parcelObtain.recycle();
            mediaMetadataCompatCreateFromParcel.S = metadata;
        }
        dd2 dd2Var = mediaMetadataCompatCreateFromParcel == null ? new dd2() : new dd2(mediaMetadataCompatCreateFromParcel);
        tg tgVar2 = MediaMetadataCompat.U;
        if (tgVar2.containsKey("android.media.metadata.DURATION") && ((Integer) tgVar2.getOrDefault("android.media.metadata.DURATION", null)).intValue() != 0) {
            throw new IllegalArgumentException("The android.media.metadata.DURATION key cannot be used to put a long");
        }
        dd2Var.R.putLong("android.media.metadata.DURATION", j);
        if (string != null) {
            dd2Var.a("android.media.metadata.TITLE", string);
            dd2Var.a("android.media.metadata.DISPLAY_TITLE", string);
        }
        if (string2 != null) {
            dd2Var.a("android.media.metadata.DISPLAY_SUBTITLE", string2);
        }
        ah2Var.U(new MediaMetadataCompat(dd2Var.R));
        Uri uriD = d(ad2Var);
        if (uriD != null) {
            this.h.x(uriD);
            bitmap = null;
        } else {
            bitmap = null;
            e(null, 0);
        }
        Uri uriD2 = d(ad2Var);
        if (uriD2 != null) {
            this.i.x(uriD2);
        } else {
            e(bitmap, 3);
        }
    }
}
