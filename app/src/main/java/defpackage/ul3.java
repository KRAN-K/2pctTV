package defpackage;

import com.google.mlkit.common.MlKitException;
import java.io.Closeable;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ul3 implements Closeable {
    public final dk3 R;
    public final ed3 S;
    public final String T;
    public final int U;
    public final ck1 V;
    public final sk1 W;
    public final wl3 X;
    public final ul3 Y;
    public final ul3 Z;
    public final ul3 a0;
    public final long b0;
    public final long c0;
    public final dy d0;
    public ez e0;

    public ul3(dk3 dk3Var, ed3 ed3Var, String str, int i, ck1 ck1Var, sk1 sk1Var, wl3 wl3Var, ul3 ul3Var, ul3 ul3Var2, ul3 ul3Var3, long j, long j2, dy dyVar) {
        xv1.f(dk3Var, "request");
        xv1.f(ed3Var, "protocol");
        xv1.f(str, "message");
        this.R = dk3Var;
        this.S = ed3Var;
        this.T = str;
        this.U = i;
        this.V = ck1Var;
        this.W = sk1Var;
        this.X = wl3Var;
        this.Y = ul3Var;
        this.Z = ul3Var2;
        this.a0 = ul3Var3;
        this.b0 = j;
        this.c0 = j2;
        this.d0 = dyVar;
    }

    public final ez a() {
        ez ezVar = this.e0;
        if (ezVar != null) {
            return ezVar;
        }
        int i = ez.n;
        ez ezVarB = b56.b(this.W);
        this.e0 = ezVarB;
        return ezVarB;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        wl3 wl3Var = this.X;
        if (wl3Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        wl3Var.close();
    }

    public final boolean d() {
        int i = this.U;
        if (i == 307 || i == 308) {
            return true;
        }
        switch (i) {
            case MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE /* 300 */:
            case MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE /* 301 */:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    public final boolean f() {
        int i = this.U;
        return 200 <= i && i < 300;
    }

    public final sl3 k() {
        sl3 sl3Var = new sl3();
        sl3Var.a = this.R;
        sl3Var.b = this.S;
        sl3Var.c = this.U;
        sl3Var.d = this.T;
        sl3Var.e = this.V;
        sl3Var.f = this.W.f();
        sl3Var.g = this.X;
        sl3Var.h = this.Y;
        sl3Var.i = this.Z;
        sl3Var.j = this.a0;
        sl3Var.k = this.b0;
        sl3Var.l = this.c0;
        sl3Var.m = this.d0;
        return sl3Var;
    }

    public final lg3 n(long j) throws EOFException {
        wl3 wl3Var = this.X;
        xv1.c(wl3Var);
        cg3 cg3VarPeek = wl3Var.n().peek();
        hx hxVar = new hx();
        cg3VarPeek.F(j);
        long jMin = Math.min(j, cg3VarPeek.S.S);
        while (jMin > 0) {
            long jS = cg3VarPeek.s(hxVar, jMin);
            if (jS == -1) {
                throw new EOFException();
            }
            jMin -= jS;
        }
        return new lg3(wl3Var.k(), hxVar.S, hxVar, 1);
    }

    public final String toString() {
        return "Response{protocol=" + this.S + ", code=" + this.U + ", message=" + this.T + ", url=" + this.R.a + '}';
    }
}
