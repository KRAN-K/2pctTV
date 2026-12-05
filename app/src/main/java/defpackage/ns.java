package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ns implements Cloneable {
    public int R;
    public Drawable U;
    public boolean Z;
    public boolean d0;
    public boolean e0;
    public boolean g0;
    public uv0 S = uv0.d;
    public sa3 T = sa3.R;
    public boolean V = true;
    public int W = -1;
    public int X = -1;
    public h02 Y = o21.b;
    public lv2 a0 = new lv2();
    public hz b0 = new hz();
    public Class c0 = Object.class;
    public boolean f0 = true;

    public static boolean g(int i, int i2) {
        return (i & i2) != 0;
    }

    public ns a(ns nsVar) {
        if (this.e0) {
            return clone().a(nsVar);
        }
        int i = nsVar.R;
        if (g(nsVar.R, 1048576)) {
            this.g0 = nsVar.g0;
        }
        if (g(nsVar.R, 4)) {
            this.S = nsVar.S;
        }
        if (g(nsVar.R, 8)) {
            this.T = nsVar.T;
        }
        if (g(nsVar.R, 16)) {
            this.R &= -33;
        }
        if (g(nsVar.R, 32)) {
            this.R &= -17;
        }
        if (g(nsVar.R, 64)) {
            this.U = nsVar.U;
            this.R &= -129;
        }
        if (g(nsVar.R, 128)) {
            this.U = null;
            this.R &= -65;
        }
        if (g(nsVar.R, 256)) {
            this.V = nsVar.V;
        }
        if (g(nsVar.R, 512)) {
            this.X = nsVar.X;
            this.W = nsVar.W;
        }
        if (g(nsVar.R, 1024)) {
            this.Y = nsVar.Y;
        }
        if (g(nsVar.R, 4096)) {
            this.c0 = nsVar.c0;
        }
        if (g(nsVar.R, 8192)) {
            this.R &= -16385;
        }
        if (g(nsVar.R, 16384)) {
            this.R &= -8193;
        }
        if (g(nsVar.R, 131072)) {
            this.Z = nsVar.Z;
        }
        if (g(nsVar.R, 2048)) {
            this.b0.putAll(nsVar.b0);
            this.f0 = nsVar.f0;
        }
        this.R |= nsVar.R;
        this.a0.b.k(nsVar.a0.b);
        l();
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ns clone() {
        try {
            ns nsVar = (ns) super.clone();
            lv2 lv2Var = new lv2();
            nsVar.a0 = lv2Var;
            lv2Var.b.k(this.a0.b);
            hz hzVar = new hz();
            nsVar.b0 = hzVar;
            hzVar.putAll(this.b0);
            nsVar.d0 = false;
            nsVar.e0 = false;
            return nsVar;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final ns c(Class cls) {
        if (this.e0) {
            return clone().c(cls);
        }
        this.c0 = cls;
        this.R |= 4096;
        l();
        return this;
    }

    public final ns e(uv0 uv0Var) {
        if (this.e0) {
            return clone().e(uv0Var);
        }
        this.S = uv0Var;
        this.R |= 4;
        l();
        return this;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ns)) {
            return false;
        }
        ns nsVar = (ns) obj;
        if (Float.compare(1.0f, 1.0f) != 0) {
            return false;
        }
        char[] cArr = jw4.a;
        return jw4.a(this.U, nsVar.U) && this.V == nsVar.V && this.W == nsVar.W && this.X == nsVar.X && this.Z == nsVar.Z && this.S.equals(nsVar.S) && this.T == nsVar.T && this.a0.equals(nsVar.a0) && this.b0.equals(nsVar.b0) && this.c0.equals(nsVar.c0) && this.Y.equals(nsVar.Y);
    }

    public final ns h(int i, int i2) {
        if (this.e0) {
            return clone().h(i, i2);
        }
        this.X = i;
        this.W = i2;
        this.R |= 512;
        l();
        return this;
    }

    public final int hashCode() {
        char[] cArr = jw4.a;
        return jw4.f(jw4.f(jw4.f(jw4.f(jw4.f(jw4.f(jw4.f(jw4.e(0, jw4.e(0, jw4.e(1, jw4.e(this.Z ? 1 : 0, jw4.e(this.X, jw4.e(this.W, jw4.e(this.V ? 1 : 0, jw4.f(jw4.e(0, jw4.f(jw4.e(0, jw4.f(jw4.e(0, jw4.e(Float.floatToIntBits(1.0f), 17)), null)), this.U)), null)))))))), this.S), this.T), this.a0), this.b0), this.c0), this.Y), null);
    }

    public final ns i(Drawable drawable) {
        if (this.e0) {
            return clone().i(drawable);
        }
        this.U = drawable;
        this.R = (this.R | 64) & (-129);
        l();
        return this;
    }

    public final ns j() {
        if (this.e0) {
            return clone().j();
        }
        this.T = sa3.S;
        this.R |= 8;
        l();
        return this;
    }

    public final void l() {
        if (this.d0) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    public final ns m(hv2 hv2Var) {
        jx0 jx0Var = jx0.b;
        if (this.e0) {
            return clone().m(hv2Var);
        }
        j26.b(hv2Var);
        this.a0.b.put(hv2Var, jx0Var);
        l();
        return this;
    }

    public final ns n(ct2 ct2Var) {
        if (this.e0) {
            return clone().n(ct2Var);
        }
        this.Y = ct2Var;
        this.R |= 1024;
        l();
        return this;
    }

    public final ns o() {
        if (this.e0) {
            return clone().o();
        }
        this.V = false;
        this.R |= 256;
        l();
        return this;
    }

    public final ns p(ra1 ra1Var) {
        jx0 jx0Var = jx0.b;
        if (this.e0) {
            return clone().p(ra1Var);
        }
        m(jx0.e);
        return q(ra1Var, true);
    }

    public final ns q(rj4 rj4Var, boolean z) {
        if (this.e0) {
            return clone().q(rj4Var, z);
        }
        px0 px0Var = new px0(rj4Var, z);
        r(Bitmap.class, rj4Var, z);
        r(Drawable.class, px0Var, z);
        r(BitmapDrawable.class, px0Var, z);
        r(dh1.class, new fh1(rj4Var), z);
        l();
        return this;
    }

    public final ns r(Class cls, rj4 rj4Var, boolean z) {
        if (this.e0) {
            return clone().r(cls, rj4Var, z);
        }
        j26.b(rj4Var);
        this.b0.put(cls, rj4Var);
        int i = this.R;
        this.R = 67584 | i;
        this.f0 = false;
        if (z) {
            this.R = i | 198656;
            this.Z = true;
        }
        l();
        return this;
    }

    public final ns s() {
        if (this.e0) {
            return clone().s();
        }
        this.g0 = true;
        this.R |= 1048576;
        l();
        return this;
    }
}
