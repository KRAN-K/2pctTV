package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pc3 implements x52 {
    public final Uri S;
    public final k04 T;
    public final l65 U;
    public final sc3 V;
    public final dg0 W;
    public volatile boolean Y;
    public long a0;
    public dj4 c0;
    public boolean d0;
    public final /* synthetic */ sc3 e0;
    public final za1 X = new za1();
    public boolean Z = true;
    public final long R = r52.f.getAndIncrement();
    public in0 b0 = a(0);

    public pc3(sc3 sc3Var, Uri uri, bn0 bn0Var, l65 l65Var, sc3 sc3Var2, dg0 dg0Var) {
        this.e0 = sc3Var;
        this.S = uri;
        this.T = new k04(bn0Var);
        this.U = l65Var;
        this.V = sc3Var2;
        this.W = dg0Var;
    }

    public final in0 a(long j) {
        Map map = Collections.EMPTY_MAP;
        String str = this.e0.Z;
        Map map2 = sc3.F0;
        Uri uri = this.S;
        r26.i(uri, "The uri must be set.");
        return new in0(uri, 1, null, map2, j, -1L, str, 6);
    }

    @Override // defpackage.x52
    public final void cancelLoad() {
        this.Y = true;
    }

    @Override // defpackage.x52
    public final void load() {
        bn0 hr1Var;
        u71 u71Var;
        int i;
        int iD = 0;
        while (iD == 0 && !this.Y) {
            try {
                long j = this.X.a;
                in0 in0VarA = a(j);
                this.b0 = in0VarA;
                long jE = this.T.e(in0VarA);
                if (this.Y) {
                    if (iD != 1 && this.U.m() != -1) {
                        this.X.a = this.U.m();
                    }
                    q86.c(this.T);
                    return;
                }
                if (jE != -1) {
                    jE += j;
                    sc3 sc3Var = this.e0;
                    sc3Var.h0.post(new nc3(sc3Var, 0));
                }
                long j2 = jE;
                this.e0.j0 = jr1.d(this.T.R.o());
                k04 k04Var = this.T;
                jr1 jr1Var = this.e0.j0;
                if (jr1Var == null || (i = jr1Var.W) == -1) {
                    hr1Var = k04Var;
                } else {
                    hr1Var = new hr1(k04Var, i, this);
                    dj4 dj4VarX = this.e0.x(new rc3(0, true));
                    this.c0 = dj4VarX;
                    dj4VarX.d(sc3.G0);
                }
                this.U.A(hr1Var, this.S, this.T.R.o(), j, j2, this.V);
                if (this.e0.j0 != null && (u71Var = (u71) this.U.T) != null) {
                    u71 u71VarB = u71Var.b();
                    if (u71VarB instanceof en2) {
                        ((en2) u71VarB).q = true;
                    }
                }
                if (this.Z) {
                    l65 l65Var = this.U;
                    long j3 = this.a0;
                    u71 u71Var2 = (u71) l65Var.T;
                    u71Var2.getClass();
                    u71Var2.g(j, j3);
                    this.Z = false;
                }
                while (iD == 0 && !this.Y) {
                    try {
                        this.W.a();
                        l65 l65Var2 = this.U;
                        za1 za1Var = this.X;
                        u71 u71Var3 = (u71) l65Var2.T;
                        u71Var3.getClass();
                        mq0 mq0Var = (mq0) l65Var2.U;
                        mq0Var.getClass();
                        iD = u71Var3.d(mq0Var, za1Var);
                        long jM = this.U.m();
                        if (jM > this.e0.a0 + j) {
                            this.W.b();
                            sc3 sc3Var2 = this.e0;
                            sc3Var2.h0.post(sc3Var2.g0);
                            j = jM;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (iD == 1) {
                    iD = 0;
                } else if (this.U.m() != -1) {
                    this.X.a = this.U.m();
                }
                q86.c(this.T);
            } catch (Throwable th) {
                if (iD != 1 && this.U.m() != -1) {
                    this.X.a = this.U.m();
                }
                q86.c(this.T);
                throw th;
            }
        }
    }
}
