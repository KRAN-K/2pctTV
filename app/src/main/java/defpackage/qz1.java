package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qz1 extends tz1 {
    public static final pz1 f0 = new pz1();
    public static final hz1 g0 = new hz1("closed");
    public final ArrayList c0;
    public String d0;
    public ky1 e0;

    public qz1() {
        super(f0);
        this.c0 = new ArrayList();
        this.e0 = xy1.R;
    }

    @Override // defpackage.tz1
    public final void J(double d) {
        if (this.V || !(Double.isNaN(d) || Double.isInfinite(d))) {
            X(new hz1(Double.valueOf(d)));
        } else {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d);
        }
    }

    @Override // defpackage.tz1
    public final void K(long j) {
        X(new hz1(Long.valueOf(j)));
    }

    @Override // defpackage.tz1
    public final void L(Boolean bool) {
        if (bool == null) {
            X(xy1.R);
        } else {
            X(new hz1(bool));
        }
    }

    @Override // defpackage.tz1
    public final void Q(Number number) {
        if (number == null) {
            X(xy1.R);
            return;
        }
        if (!this.V) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        X(new hz1(number));
    }

    @Override // defpackage.tz1
    public final void T(String str) {
        if (str == null) {
            X(xy1.R);
        } else {
            X(new hz1(str));
        }
    }

    @Override // defpackage.tz1
    public final void U(boolean z) {
        X(new hz1(Boolean.valueOf(z)));
    }

    public final ky1 W() {
        return (ky1) t00.h(1, this.c0);
    }

    public final void X(ky1 ky1Var) {
        if (this.d0 != null) {
            if (!(ky1Var instanceof xy1) || this.Y) {
                ((bz1) W()).m(this.d0, ky1Var);
            }
            this.d0 = null;
            return;
        }
        if (this.c0.isEmpty()) {
            this.e0 = ky1Var;
            return;
        }
        ky1 ky1VarW = W();
        if (!(ky1VarW instanceof ux1)) {
            throw new IllegalStateException();
        }
        ((ux1) ky1VarW).m(ky1Var);
    }

    @Override // defpackage.tz1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ArrayList arrayList = this.c0;
        if (!arrayList.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        arrayList.add(g0);
    }

    @Override // defpackage.tz1
    public final void d() {
        ux1 ux1Var = new ux1();
        X(ux1Var);
        this.c0.add(ux1Var);
    }

    @Override // defpackage.tz1
    public final void f() {
        bz1 bz1Var = new bz1();
        X(bz1Var);
        this.c0.add(bz1Var);
    }

    @Override // defpackage.tz1
    public final void n() {
        ArrayList arrayList = this.c0;
        if (arrayList.isEmpty() || this.d0 != null) {
            throw new IllegalStateException();
        }
        if (!(W() instanceof ux1)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // defpackage.tz1
    public final void q() {
        ArrayList arrayList = this.c0;
        if (arrayList.isEmpty() || this.d0 != null) {
            throw new IllegalStateException();
        }
        if (!(W() instanceof bz1)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // defpackage.tz1
    public final void r(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.c0.isEmpty() || this.d0 != null) {
            throw new IllegalStateException();
        }
        if (!(W() instanceof bz1)) {
            throw new IllegalStateException();
        }
        this.d0 = str;
    }

    @Override // defpackage.tz1
    public final tz1 z() {
        X(xy1.R);
        return this;
    }

    @Override // defpackage.tz1, java.io.Flushable
    public final void flush() {
    }
}
