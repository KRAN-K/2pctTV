package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import java.lang.reflect.Field;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y50 extends at3 {
    public static final a72 m = new a72("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final me5 e;
    public final w50 f;
    public final zg5 g;
    public final nh6 h;
    public mi5 i;
    public sj3 j;
    public CastDevice k;
    public f34 l;

    public y50(Context context, String str, String str2, w50 w50Var, zg5 zg5Var, nh6 nh6Var) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = w50Var;
        this.g = zg5Var;
        this.h = nh6Var;
        zq1 zq1VarD = d();
        gh5 gh5Var = new gh5(this);
        a72 a72Var = jd5.a;
        me5 me5VarG0 = null;
        if (zq1VarD != null) {
            try {
                me5VarG0 = jd5.b(context).G0(w50Var, zq1VarD, gh5Var);
            } catch (RemoteException | nm2 unused) {
                jd5.a.b("Unable to call %s on %s.", "newCastSessionImpl", ae5.class.getSimpleName());
            }
        }
        this.e = me5VarG0;
    }

    public static void f(y50 y50Var, int i) {
        nh6 nh6Var = y50Var.h;
        if (nh6Var.q) {
            nh6Var.q = false;
            sj3 sj3Var = nh6Var.n;
            if (sj3Var != null) {
                ob6 ob6Var = nh6Var.m;
                k26.c();
                if (ob6Var != null) {
                    sj3Var.i.remove(ob6Var);
                }
            }
            nh6Var.c.B0(null);
            qc0 qc0Var = nh6Var.h;
            if (qc0Var != null) {
                qc0Var.y();
                qc0Var.W = null;
            }
            qc0 qc0Var2 = nh6Var.i;
            if (qc0Var2 != null) {
                qc0Var2.y();
                qc0Var2.W = null;
            }
            ah2 ah2Var = nh6Var.p;
            if (ah2Var != null) {
                ah2Var.T(null, null);
                nh6Var.p.U(new MediaMetadataCompat(new Bundle()));
                nh6Var.j(0, null);
            }
            ah2 ah2Var2 = nh6Var.p;
            if (ah2Var2 != null) {
                ah2Var2.S(false);
                pg2 pg2Var = (pg2) nh6Var.p.R;
                MediaSession mediaSession = pg2Var.a;
                pg2Var.e.kill();
                if (Build.VERSION.SDK_INT == 27) {
                    try {
                        Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                        declaredField.setAccessible(true);
                        Handler handler = (Handler) declaredField.get(mediaSession);
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                    } catch (Exception unused) {
                    }
                }
                mediaSession.setCallback(null);
                pg2Var.b.e.set(null);
                mediaSession.release();
                nh6Var.p = null;
            }
            nh6Var.n = null;
            nh6Var.o = null;
            nh6Var.h();
            if (i == 0) {
                nh6Var.i();
            }
        }
        mi5 mi5Var = y50Var.i;
        if (mi5Var != null) {
            cv cvVarA = h94.a();
            cvVarA.d = v01.n0;
            cvVarA.b = 8403;
            mi5Var.doWrite(cvVarA.a());
            mi5Var.e();
            y42 y42Var = mi5Var.registerListener(mi5Var.a, "castDeviceControllerListenerKey").b;
            k26.i(y42Var, "Key must not be null");
            mi5Var.doUnregisterEventListener(y42Var, 8415);
            y50Var.i = null;
        }
        y50Var.k = null;
        sj3 sj3Var2 = y50Var.j;
        if (sj3Var2 != null) {
            sj3Var2.x(null);
            y50Var.j = null;
        }
    }

    public static void g(y50 y50Var, String str, g94 g94Var) {
        a72 a72Var = m;
        me5 me5Var = y50Var.e;
        if (me5Var == null) {
            return;
        }
        try {
            if (!g94Var.l()) {
                Exception excI = g94Var.i();
                if (!(excI instanceof nc)) {
                    ge5 ge5Var = (ge5) me5Var;
                    Parcel parcelA0 = ge5Var.A0();
                    parcelA0.writeInt(2476);
                    ge5Var.C0(5, parcelA0);
                    return;
                }
                int i = ((nc) excI).R.R;
                ge5 ge5Var2 = (ge5) me5Var;
                Parcel parcelA1 = ge5Var2.A0();
                parcelA1.writeInt(i);
                ge5Var2.C0(5, parcelA1);
                return;
            }
            q96 q96Var = (q96) g94Var.j();
            Status status = q96Var.R;
            if (!(status.R <= 0)) {
                a72Var.a("%s() -> failure result", str);
                int i2 = status.R;
                ge5 ge5Var3 = (ge5) me5Var;
                Parcel parcelA2 = ge5Var3.A0();
                parcelA2.writeInt(i2);
                ge5Var3.C0(5, parcelA2);
                return;
            }
            a72Var.a("%s() -> success result", str);
            sj3 sj3Var = new sj3(new xe5());
            y50Var.j = sj3Var;
            sj3Var.x(y50Var.i);
            y50Var.j.r(new ob6(y50Var, 0));
            y50Var.j.w();
            nh6 nh6Var = y50Var.h;
            sj3 sj3Var2 = y50Var.j;
            k26.c();
            nh6Var.a(sj3Var2, y50Var.k);
            bg bgVar = q96Var.S;
            k26.h(bgVar);
            String str2 = q96Var.T;
            String str3 = q96Var.U;
            k26.h(str3);
            boolean z = q96Var.V;
            ge5 ge5Var4 = (ge5) me5Var;
            Parcel parcelA3 = ge5Var4.A0();
            bj5.c(parcelA3, bgVar);
            parcelA3.writeString(str2);
            parcelA3.writeString(str3);
            parcelA3.writeInt(z ? 1 : 0);
            ge5Var4.C0(4, parcelA3);
        } catch (RemoteException unused) {
            a72Var.b("Unable to call %s on %s.", "methods", me5.class.getSimpleName());
        }
    }

    public final void e(final double d) {
        k26.c();
        final mi5 mi5Var = this.i;
        if (mi5Var == null || !mi5Var.g()) {
            return;
        }
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            throw new IllegalArgumentException("Volume cannot be " + d);
        }
        cv cvVarA = h94.a();
        cvVarA.d = new lj3() { // from class: bg5
            @Override // defpackage.lj3
            public final void accept(Object obj, Object obj2) {
                mi5 mi5Var2 = mi5Var;
                mi5Var2.getClass();
                md5 md5Var = (md5) ((nj6) obj).getService();
                double d2 = mi5Var2.l;
                boolean z = mi5Var2.m;
                Parcel parcelA0 = md5Var.A0();
                parcelA0.writeDouble(d);
                parcelA0.writeDouble(d2);
                int i = bj5.a;
                parcelA0.writeInt(z ? 1 : 0);
                md5Var.D0(7, parcelA0);
                ((i94) obj2).b(null);
            }
        };
        cvVarA.b = 8411;
        mi5Var.doWrite(cvVarA.a());
    }

    /* JADX WARN: Type inference failed for: r13v10, types: [g91[], java.io.Serializable] */
    public final void h(Bundle bundle) {
        a72 a72Var = at3.b;
        rf5 rf5Var = this.a;
        CastDevice castDeviceD = CastDevice.d(bundle);
        this.k = castDeviceD;
        boolean z = true;
        boolean z2 = false;
        if (castDeviceD == null) {
            k26.c();
            if (rf5Var != null) {
                try {
                    if5 if5Var = (if5) rf5Var;
                    Parcel parcelB0 = if5Var.B0(9, if5Var.A0());
                    int i = bj5.a;
                    if (parcelB0.readInt() == 0) {
                        z = false;
                    }
                    parcelB0.recycle();
                    z2 = z;
                } catch (RemoteException unused) {
                    a72Var.b("Unable to call %s on %s.", "isResuming", rf5.class.getSimpleName());
                }
            }
            if (z2) {
                if (rf5Var == null) {
                    return;
                }
                try {
                    if5 if5Var2 = (if5) rf5Var;
                    Parcel parcelA0 = if5Var2.A0();
                    parcelA0.writeInt(2153);
                    if5Var2.C0(15, parcelA0);
                    return;
                } catch (RemoteException unused2) {
                    a72Var.b("Unable to call %s on %s.", "notifyFailedToResumeSession", rf5.class.getSimpleName());
                    return;
                }
            }
            if (rf5Var == null) {
                return;
            }
            try {
                if5 if5Var3 = (if5) rf5Var;
                Parcel parcelA1 = if5Var3.A0();
                parcelA1.writeInt(2151);
                if5Var3.C0(12, parcelA1);
                return;
            } catch (RemoteException unused3) {
                a72Var.b("Unable to call %s on %s.", "notifyFailedToStartSession", rf5.class.getSimpleName());
                return;
            }
        }
        mi5 mi5Var = this.i;
        if (mi5Var != null) {
            cv cvVarA = h94.a();
            cvVarA.d = v01.n0;
            cvVarA.b = 8403;
            mi5Var.doWrite(cvVarA.a());
            mi5Var.e();
            y42 y42Var = mi5Var.registerListener(mi5Var.a, "castDeviceControllerListenerKey").b;
            k26.i(y42Var, "Key must not be null");
            mi5Var.doUnregisterEventListener(y42Var, 8415);
            this.i = null;
        }
        m.a("Acquiring a connection to Google Play Services for %s", this.k);
        CastDevice castDevice = this.k;
        k26.h(castDevice);
        Bundle bundle2 = new Bundle();
        w50 w50Var = this.f;
        v50 v50Var = w50Var == null ? null : w50Var.W;
        ss2 ss2Var = v50Var != null ? v50Var.U : null;
        boolean z3 = v50Var != null && v50Var.V;
        bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", ss2Var != null);
        bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z3);
        bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.k);
        l65 l65Var = new l65(castDevice, new bk6(this));
        l65Var.U = bundle2;
        f50 f50Var = new f50(l65Var);
        Context context = this.c;
        int i2 = h50.a;
        mi5 mi5Var2 = new mi5(context, f50Var);
        mi5Var2.u.add(new fa5(this));
        this.i = mi5Var2;
        z42 z42VarRegisterListener = mi5Var2.registerListener(mi5Var2.a, "castDeviceControllerListenerKey");
        eo2 eo2Var = new eo2();
        eo2Var.R = true;
        j85 j85Var = new j85(mi5Var2, 4);
        oi1 oi1Var = oi1.i0;
        eo2Var.V = z42VarRegisterListener;
        eo2Var.T = j85Var;
        eo2Var.U = oi1Var;
        eo2Var.W = new g91[]{u06.a};
        eo2Var.S = 8428;
        k26.a("Must set unregister function", ((oi1) eo2Var.U) != null);
        k26.a("Must set holder", ((z42) eo2Var.V) != null);
        y42 y42Var2 = ((z42) eo2Var.V).b;
        k26.i(y42Var2, "Key must not be null");
        mi5Var2.doRegisterEventListener(new aj3(new x85(eo2Var, (z42) eo2Var.V, (g91[]) eo2Var.W, eo2Var.R, eo2Var.S), new y85(eo2Var, y42Var2)));
    }
}
