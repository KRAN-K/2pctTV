package defpackage;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sx3 implements sm0, rm0 {
    public final un0 R;
    public final wn0 S;
    public int T;
    public nm0 U;
    public Object V;
    public volatile gm2 W;
    public om0 X;

    public sx3(un0 un0Var, wn0 wn0Var) {
        this.R = un0Var;
        this.S = wn0Var;
    }

    @Override // defpackage.sm0
    public final boolean a() {
        Object obj = this.V;
        if (obj != null) {
            this.V = null;
            int i = x62.a;
            SystemClock.elapsedRealtimeNanos();
            try {
                j31 j31VarD = this.R.d(obj);
                l65 l65Var = new l65(j31VarD, obj, this.R.i, 9);
                h02 h02Var = this.W.a;
                un0 un0Var = this.R;
                this.X = new om0(h02Var, un0Var.n);
                un0Var.h.b().l(this.X, l65Var);
                if (Log.isLoggable("SourceGenerator", 2)) {
                    Objects.toString(this.X);
                    obj.toString();
                    j31VarD.toString();
                    SystemClock.elapsedRealtimeNanos();
                }
                this.W.c.c();
                this.U = new nm0(Collections.singletonList(this.W.a), this.R, this);
            } catch (Throwable th) {
                this.W.c.c();
                throw th;
            }
        }
        nm0 nm0Var = this.U;
        if (nm0Var != null && nm0Var.a()) {
            return true;
        }
        this.U = null;
        this.W = null;
        boolean z = false;
        while (!z && this.T < this.R.b().size()) {
            ArrayList arrayListB = this.R.b();
            int i2 = this.T;
            this.T = i2 + 1;
            this.W = (gm2) arrayListB.get(i2);
            if (this.W != null && (this.R.p.a(this.W.c.e()) || this.R.c(this.W.c.a()) != null)) {
                this.W.c.d(this.R.o, new h93(this, this.W, 15));
                z = true;
            }
        }
        return z;
    }

    @Override // defpackage.rm0
    public final void b(h02 h02Var, Object obj, qm0 qm0Var, int i, h02 h02Var2) {
        this.S.b(h02Var, obj, qm0Var, this.W.c.e(), h02Var);
    }

    @Override // defpackage.rm0
    public final void c(h02 h02Var, Exception exc, qm0 qm0Var, int i) {
        this.S.c(h02Var, exc, qm0Var, this.W.c.e());
    }

    @Override // defpackage.sm0
    public final void cancel() {
        gm2 gm2Var = this.W;
        if (gm2Var != null) {
            gm2Var.c.cancel();
        }
    }
}
