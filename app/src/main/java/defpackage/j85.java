package defpackage;

import android.content.SharedPreferences;
import android.os.Parcel;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class j85 implements sr, lj3, uu2, qu2, pt3, rj0 {
    public final /* synthetic */ int R;
    public final Object S;

    public /* synthetic */ j85(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.pt3
    public void B(at3 at3Var, boolean z) {
        jz5.j.a("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        jz5 jz5Var = (jz5) this.S;
        jz5Var.h = (y50) at3Var;
        jz5Var.c();
        k26.h(jz5Var.g);
        n46 n46VarB = jz5Var.c.b(jz5Var.g);
        z36 z36VarM = b46.m(n46VarB.e());
        z36VarM.c();
        b46.p((b46) z36VarM.S, z);
        n46VarB.c();
        p46.p((p46) n46VarB.S, (b46) z36VarM.a());
        jz5Var.a.a((p46) n46VarB.a(), 227);
        jz5.b(jz5Var);
        jz5Var.e();
    }

    @Override // defpackage.pt3
    public void G(at3 at3Var, String str) {
        jz5.j.a("onSessionStarted with sessionId = %s", str);
        jz5 jz5Var = (jz5) this.S;
        jz5Var.h = (y50) at3Var;
        jz5Var.c();
        w06 w06Var = jz5Var.g;
        w06Var.f = str;
        jz5Var.a.a((p46) jz5Var.c.b(w06Var).a(), 222);
        jz5.b(jz5Var);
        jz5Var.e();
    }

    @Override // defpackage.pt3
    public void H(at3 at3Var) {
        a72 a72Var = jz5.j;
        a72Var.a("onSessionStarting", new Object[0]);
        jz5 jz5Var = (jz5) this.S;
        jz5Var.h = (y50) at3Var;
        if (jz5Var.g != null) {
            a72Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]);
        }
        jz5Var.d();
        i26 i26Var = jz5Var.c;
        w06 w06Var = jz5Var.g;
        n46 n46VarB = i26Var.b(w06Var);
        if (w06Var.j == 1) {
            z36 z36VarM = b46.m(n46VarB.e());
            z36VarM.c();
            b46.r((b46) z36VarM.S, 17);
            n46VarB.g((b46) z36VarM.a());
        }
        jz5Var.a.a((p46) n46VarB.a(), 221);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c1  */
    @Override // defpackage.pt3
    public void L(at3 at3Var, String str) {
        w06 w06Var;
        y50 y50Var;
        a72 a72Var = jz5.j;
        a72Var.a("onSessionResuming with sessionId = %s", str);
        jz5 jz5Var = (jz5) this.S;
        jz5Var.h = (y50) at3Var;
        SharedPreferences sharedPreferences = jz5Var.f;
        boolean zG = jz5Var.g(str);
        sc5 sc5Var = jz5Var.b;
        boolean z = false;
        if (zG) {
            a72Var.a("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            k26.h(jz5Var.g);
        } else {
            if (sharedPreferences == null) {
                a72 a72Var2 = w06.k;
            } else {
                w06Var = new w06(sc5Var);
                w06Var.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    w06Var.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        w06Var.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            w06Var.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                w06Var.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    w06Var.f = sharedPreferences.getString("receiver_session_id", "");
                                    w06Var.g = sharedPreferences.getInt("device_capabilities", 0);
                                    w06Var.h = sharedPreferences.getString("device_model_name", "");
                                    w06Var.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                }
                            }
                        }
                    }
                }
                jz5Var.g = w06Var;
                if (jz5Var.g(str)) {
                    a72Var.a("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                    k26.h(jz5Var.g);
                    w06.l = jz5Var.g.d + 1;
                } else {
                    a72Var.a("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                    w06 w06Var2 = new w06(sc5Var);
                    w06.l++;
                    jz5Var.g = w06Var2;
                    y50Var = jz5Var.h;
                    if (y50Var != null && y50Var.g.k) {
                        z = true;
                    }
                    w06Var2.i = z;
                    a72 a72Var3 = l50.l;
                    k26.c();
                    l50 l50Var = l50.n;
                    k26.h(l50Var);
                    k26.c();
                    w06Var2.b = l50Var.e.R;
                    w06 w06Var3 = jz5Var.g;
                    k26.h(w06Var3);
                    w06Var3.f = str;
                }
            }
            w06Var = null;
            jz5Var.g = w06Var;
            if (jz5Var.g(str)) {
                a72Var.a("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                k26.h(jz5Var.g);
                w06.l = jz5Var.g.d + 1;
            } else {
                a72Var.a("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                w06 w06Var4 = new w06(sc5Var);
                w06.l++;
                jz5Var.g = w06Var4;
                y50Var = jz5Var.h;
                if (y50Var != null) {
                    z = true;
                }
                w06Var4.i = z;
                a72 a72Var4 = l50.l;
                k26.c();
                l50 l50Var2 = l50.n;
                k26.h(l50Var2);
                k26.c();
                w06Var4.b = l50Var2.e.R;
                w06 w06Var5 = jz5Var.g;
                k26.h(w06Var5);
                w06Var5.f = str;
            }
        }
        k26.h(jz5Var.g);
        n46 n46VarB = jz5Var.c.b(jz5Var.g);
        z36 z36VarM = b46.m(n46VarB.e());
        z36VarM.c();
        b46.r((b46) z36VarM.S, 10);
        n46VarB.g((b46) z36VarM.a());
        z36 z36VarM2 = b46.m(n46VarB.e());
        z36VarM2.c();
        b46.p((b46) z36VarM2.S, true);
        n46VarB.c();
        p46.p((p46) n46VarB.S, (b46) z36VarM2.a());
        jz5Var.a.a((p46) n46VarB.a(), 226);
    }

    @Override // defpackage.pt3
    public void Q(at3 at3Var, int i) {
        jz5.j.a("onSessionSuspended with reason = %d", Integer.valueOf(i));
        jz5 jz5Var = (jz5) this.S;
        jz5Var.h = (y50) at3Var;
        jz5Var.c();
        k26.h(jz5Var.g);
        jz5Var.a.a(jz5Var.c.a(jz5Var.g, i), 225);
        jz5.b(jz5Var);
        jz5Var.e.removeCallbacks(jz5Var.d);
    }

    public void a(int i, long j) {
        ((ek5) this.S).l(i, (j >> 63) ^ (j + j));
    }

    @Override // defpackage.lj3
    public void accept(Object obj, Object obj2) {
        int i = this.R;
        Object obj3 = this.S;
        switch (i) {
            case 1:
                q95 q95Var = new q95(0, (i94) obj2);
                f95 f95Var = (f95) ((t95) obj).getService();
                f95Var.getClass();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(f95Var.g);
                int i2 = p85.a;
                parcelObtain.writeStrongBinder(q95Var);
                p85.c(parcelObtain, (rc) obj3);
                f95Var.m0(1, parcelObtain);
                break;
            default:
                nj6 nj6Var = (nj6) obj;
                md5 md5Var = (md5) nj6Var.getService();
                ii5 ii5Var = ((mi5) obj3).a;
                Parcel parcelA0 = md5Var.A0();
                bj5.d(parcelA0, ii5Var);
                md5Var.D0(18, parcelA0);
                md5 md5Var2 = (md5) nj6Var.getService();
                md5Var2.D0(17, md5Var2.A0());
                ((i94) obj2).b(null);
                break;
        }
    }

    public void b(int i, Object obj, mp5 mp5Var) {
        ek5 ek5Var = (ek5) this.S;
        ek5Var.j(i, 3);
        mp5Var.e((fj5) obj, ek5Var.M);
        ek5Var.j(i, 4);
    }

    public void c(int i, Object obj, ci6 ci6Var) {
        hf6 hf6Var = (hf6) this.S;
        hf6Var.l(i, 3);
        ci6Var.g((je6) obj, hf6Var.b);
        hf6Var.l(i, 4);
    }

    public void d(int i, Object obj, mp5 mp5Var) {
        ek5 ek5Var = (ek5) this.S;
        fj5 fj5Var = (fj5) obj;
        ek5Var.k((i << 3) | 2);
        ek5Var.k(fj5Var.a(mp5Var));
        mp5Var.e(fj5Var, ek5Var.M);
    }

    public void e(int i, Object obj, ci6 ci6Var) {
        je6 je6Var = (je6) obj;
        hf6 hf6Var = (hf6) this.S;
        hf6Var.m((i << 3) | 2);
        hf6Var.m(je6Var.a(ci6Var));
        ci6Var.g(je6Var, hf6Var.b);
    }

    public void f(int i, int i2) {
        int i3 = (i2 >> 31) ^ (i2 + i2);
        ek5 ek5Var = (ek5) this.S;
        ek5Var.k(i << 3);
        ek5Var.k(i3);
    }

    @Override // defpackage.pt3
    public /* bridge */ /* synthetic */ void g(at3 at3Var, int i) {
        jz5 jz5Var = (jz5) this.S;
        jz5Var.h = (y50) at3Var;
        jz5.a(jz5Var, i);
    }

    @Override // defpackage.qu2
    public void onFailure(Exception exc) {
        th5 th5Var = (th5) this.S;
        th5Var.getClass();
        th5.i.d("Fail to store SessionState", new Object[0]);
        th5Var.b(100);
    }

    @Override // defpackage.uu2
    public void onSuccess(Object obj) {
        ((i94) ((j85) this.S).S).a.o();
    }

    @Override // defpackage.pt3
    public /* bridge */ /* synthetic */ void t(at3 at3Var, int i) {
        jz5 jz5Var = (jz5) this.S;
        jz5Var.h = (y50) at3Var;
        jz5.a(jz5Var, i);
    }

    @Override // defpackage.rj0
    public Object then(g94 g94Var) {
        sp5 sp5Var = (sp5) this.S;
        if (g94Var.l() || ((pi6) g94Var).d) {
            return g94Var;
        }
        Exception excI = g94Var.i();
        if (!(excI instanceof nc)) {
            return g94Var;
        }
        int i = ((nc) excI).R.R;
        if (i != 43001 && i != 43002 && i != 43003 && i != 17) {
            if (i == 43000) {
                return q86.d(new Exception("Failed to get app set ID due to an internal error. Please try again later."));
            }
            return i != 15 ? g94Var : q86.d(new Exception("The operation to get app set ID timed out. Please try again later."));
        }
        v06 v06Var = (v06) sp5Var.S;
        v06Var.getClass();
        i94 i94Var = new i94();
        ((ExecutorService) v06Var.T).execute(new kg1(v06Var, i94Var, 17));
        return i94Var.a;
    }

    @Override // defpackage.pt3
    public /* synthetic */ void x(at3 at3Var) {
        ((jz5) this.S).h = (y50) at3Var;
    }

    @Override // defpackage.pt3
    public /* bridge */ /* synthetic */ void y(at3 at3Var, int i) {
        jz5 jz5Var = (jz5) this.S;
        jz5Var.h = (y50) at3Var;
        jz5.a(jz5Var, i);
    }

    public /* synthetic */ j85(n95 n95Var, rc rcVar) {
        this.R = 1;
        this.S = rcVar;
    }

    public j85(ek5 ek5Var) {
        this.R = 6;
        Charset charset = im5.a;
        this.S = ek5Var;
        ek5Var.M = this;
    }

    public j85(hf6 hf6Var) {
        this.R = 10;
        Charset charset = ig6.a;
        this.S = hf6Var;
        hf6Var.b = this;
    }

    public j85(byte[] bArr) {
        this.R = 3;
        this.S = new byte[256];
        for (int i = 0; i < 256; i++) {
            ((byte[]) this.S)[i] = (byte) i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            byte[] bArr2 = (byte[]) this.S;
            byte b = bArr2[i3];
            i2 = (i2 + b + bArr[i3 % bArr.length]) & 255;
            bArr2[i3] = bArr2[i2];
            bArr2[i2] = b;
        }
    }
}
