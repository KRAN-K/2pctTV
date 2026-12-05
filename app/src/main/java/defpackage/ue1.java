package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ue1 implements y44 {
    public final Context R;
    public final String S;
    public final ne1 T;
    public final boolean U;
    public final boolean V;
    public final f74 W;
    public boolean X;

    public ue1(Context context, String str, ne1 ne1Var, boolean z, boolean z2) {
        xv1.f(ne1Var, "callback");
        this.R = context;
        this.S = str;
        this.T = ne1Var;
        this.U = z;
        this.V = z2;
        this.W = di5.e(new a7(this, 5));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.W.S != v01.m0) {
            ((te1) this.W.getValue()).close();
        }
    }

    @Override // defpackage.y44
    public final void setWriteAheadLoggingEnabled(boolean z) {
        if (this.W.S != v01.m0) {
            te1 te1Var = (te1) this.W.getValue();
            xv1.f(te1Var, "sQLiteOpenHelper");
            te1Var.setWriteAheadLoggingEnabled(z);
        }
        this.X = z;
    }

    @Override // defpackage.y44
    public final qe1 x() {
        return ((te1) this.W.getValue()).a(true);
    }
}
