package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hh1 implements a94 {
    public final int R;
    public final int S;
    public ek3 T;
    public final Handler U;
    public final int V;
    public final long W;
    public Bitmap X;

    public hh1(Handler handler, int i, long j) {
        if (!jw4.g(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
        }
        this.R = Integer.MIN_VALUE;
        this.S = Integer.MIN_VALUE;
        this.U = handler;
        this.V = i;
        this.W = j;
    }

    @Override // defpackage.a94
    public final void b(aw3 aw3Var) throws Throwable {
        aw3Var.j(this.R, this.S);
    }

    @Override // defpackage.a94
    public final void c(Object obj) {
        this.X = (Bitmap) obj;
        Handler handler = this.U;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.W);
    }

    @Override // defpackage.a94
    public final void f(aw3 aw3Var) {
        this.T = aw3Var;
    }

    @Override // defpackage.a94
    public final ek3 h() {
        return this.T;
    }

    @Override // defpackage.a94
    public final void i(Drawable drawable) {
        this.X = null;
    }

    @Override // defpackage.b32
    public final void d() {
    }

    @Override // defpackage.b32
    public final void e() {
    }

    @Override // defpackage.a94
    public final void g() {
    }

    @Override // defpackage.b32
    public final void j() {
    }

    @Override // defpackage.a94
    public final void a(aw3 aw3Var) {
    }
}
