package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oz1 extends jz1 {
    public static final lz1 k0 = new lz1();
    public static final Object l0 = new Object();
    public Object[] g0;
    public int h0;
    public String[] i0;
    public int[] j0;

    public oz1(ky1 ky1Var) {
        super(k0);
        this.g0 = new Object[32];
        this.h0 = 0;
        this.i0 = new String[32];
        this.j0 = new int[32];
        p0(ky1Var);
    }

    @Override // defpackage.jz1
    public final String E() {
        return k0(true);
    }

    @Override // defpackage.jz1
    public final boolean G() {
        kz1 kz1VarB0 = b0();
        return (kz1VarB0 == kz1.U || kz1VarB0 == kz1.S || kz1VarB0 == kz1.a0) ? false : true;
    }

    @Override // defpackage.jz1
    public final boolean L() {
        j0(kz1.Y);
        boolean zE = ((hz1) o0()).e();
        int i = this.h0;
        if (i > 0) {
            int[] iArr = this.j0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return zE;
    }

    @Override // defpackage.jz1
    public final double Q() throws u72 {
        kz1 kz1VarB0 = b0();
        kz1 kz1Var = kz1.X;
        if (kz1VarB0 != kz1Var && kz1VarB0 != kz1.W) {
            throw new IllegalStateException("Expected " + kz1Var + " but was " + kz1VarB0 + l0());
        }
        double dF = ((hz1) n0()).f();
        if (!this.S && (Double.isNaN(dF) || Double.isInfinite(dF))) {
            throw new u72("JSON forbids NaN and infinities: " + dF);
        }
        o0();
        int i = this.h0;
        if (i > 0) {
            int[] iArr = this.j0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return dF;
    }

    @Override // defpackage.jz1
    public final int T() {
        kz1 kz1VarB0 = b0();
        kz1 kz1Var = kz1.X;
        if (kz1VarB0 != kz1Var && kz1VarB0 != kz1.W) {
            throw new IllegalStateException("Expected " + kz1Var + " but was " + kz1VarB0 + l0());
        }
        hz1 hz1Var = (hz1) n0();
        int iIntValue = hz1Var.R instanceof Number ? hz1Var.k().intValue() : Integer.parseInt(hz1Var.l());
        o0();
        int i = this.h0;
        if (i > 0) {
            int[] iArr = this.j0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return iIntValue;
    }

    @Override // defpackage.jz1
    public final long U() {
        kz1 kz1VarB0 = b0();
        kz1 kz1Var = kz1.X;
        if (kz1VarB0 != kz1Var && kz1VarB0 != kz1.W) {
            throw new IllegalStateException("Expected " + kz1Var + " but was " + kz1VarB0 + l0());
        }
        long j = ((hz1) n0()).j();
        o0();
        int i = this.h0;
        if (i > 0) {
            int[] iArr = this.j0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return j;
    }

    @Override // defpackage.jz1
    public final String V() {
        return m0(false);
    }

    @Override // defpackage.jz1
    public final void X() {
        j0(kz1.Z);
        o0();
        int i = this.h0;
        if (i > 0) {
            int[] iArr = this.j0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // defpackage.jz1
    public final String Z() {
        kz1 kz1VarB0 = b0();
        kz1 kz1Var = kz1.W;
        if (kz1VarB0 != kz1Var && kz1VarB0 != kz1.X) {
            throw new IllegalStateException("Expected " + kz1Var + " but was " + kz1VarB0 + l0());
        }
        String strL = ((hz1) o0()).l();
        int i = this.h0;
        if (i > 0) {
            int[] iArr = this.j0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return strL;
    }

    @Override // defpackage.jz1
    public final void a() {
        j0(kz1.R);
        p0(((ux1) n0()).R.iterator());
        this.j0[this.h0 - 1] = 0;
    }

    @Override // defpackage.jz1
    public final kz1 b0() {
        if (this.h0 == 0) {
            return kz1.a0;
        }
        Object objN0 = n0();
        if (objN0 instanceof Iterator) {
            boolean z = this.g0[this.h0 - 2] instanceof bz1;
            Iterator it = (Iterator) objN0;
            if (!it.hasNext()) {
                return z ? kz1.U : kz1.S;
            }
            if (z) {
                return kz1.V;
            }
            p0(it.next());
            return b0();
        }
        if (objN0 instanceof bz1) {
            return kz1.T;
        }
        if (objN0 instanceof ux1) {
            return kz1.R;
        }
        if (objN0 instanceof hz1) {
            Serializable serializable = ((hz1) objN0).R;
            if (serializable instanceof String) {
                return kz1.W;
            }
            if (serializable instanceof Boolean) {
                return kz1.Y;
            }
            if (serializable instanceof Number) {
                return kz1.X;
            }
            throw new AssertionError();
        }
        if (objN0 instanceof xy1) {
            return kz1.Z;
        }
        if (objN0 == l0) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new u72("Custom JsonElement subclass " + objN0.getClass().getName() + " is not supported");
    }

    @Override // defpackage.jz1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.g0 = new Object[]{l0};
        this.h0 = 1;
    }

    @Override // defpackage.jz1
    public final void d() {
        j0(kz1.T);
        p0(((u32) ((bz1) n0()).R.entrySet()).iterator());
    }

    @Override // defpackage.jz1
    public final void h0() {
        int iOrdinal = b0().ordinal();
        if (iOrdinal == 1) {
            n();
            return;
        }
        if (iOrdinal != 9) {
            if (iOrdinal == 3) {
                q();
                return;
            }
            if (iOrdinal == 4) {
                m0(true);
                return;
            }
            o0();
            int i = this.h0;
            if (i > 0) {
                int[] iArr = this.j0;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
        }
    }

    public final void j0(kz1 kz1Var) {
        if (b0() == kz1Var) {
            return;
        }
        throw new IllegalStateException("Expected " + kz1Var + " but was " + b0() + l0());
    }

    public final String k0(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.h0;
            if (i >= i2) {
                return sb.toString();
            }
            Object[] objArr = this.g0;
            Object obj = objArr[i];
            if (obj instanceof ux1) {
                i++;
                if (i < i2 && (objArr[i] instanceof Iterator)) {
                    int i3 = this.j0[i];
                    if (z && i3 > 0 && (i == i2 - 1 || i == i2 - 2)) {
                        i3--;
                    }
                    sb.append('[');
                    sb.append(i3);
                    sb.append(']');
                }
            } else if ((obj instanceof bz1) && (i = i + 1) < i2 && (objArr[i] instanceof Iterator)) {
                sb.append('.');
                String str = this.i0[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    public final String l0() {
        return " at path " + k0(false);
    }

    public final String m0(boolean z) {
        j0(kz1.V);
        Map.Entry entry = (Map.Entry) ((Iterator) n0()).next();
        String str = (String) entry.getKey();
        this.i0[this.h0 - 1] = z ? "<skipped>" : str;
        p0(entry.getValue());
        return str;
    }

    @Override // defpackage.jz1
    public final void n() {
        j0(kz1.S);
        o0();
        o0();
        int i = this.h0;
        if (i > 0) {
            int[] iArr = this.j0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    public final Object n0() {
        return this.g0[this.h0 - 1];
    }

    public final Object o0() {
        Object[] objArr = this.g0;
        int i = this.h0 - 1;
        this.h0 = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    public final void p0(Object obj) {
        int i = this.h0;
        Object[] objArr = this.g0;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.g0 = Arrays.copyOf(objArr, i2);
            this.j0 = Arrays.copyOf(this.j0, i2);
            this.i0 = (String[]) Arrays.copyOf(this.i0, i2);
        }
        Object[] objArr2 = this.g0;
        int i3 = this.h0;
        this.h0 = i3 + 1;
        objArr2[i3] = obj;
    }

    @Override // defpackage.jz1
    public final void q() {
        j0(kz1.U);
        this.i0[this.h0 - 1] = null;
        o0();
        o0();
        int i = this.h0;
        if (i > 0) {
            int[] iArr = this.j0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // defpackage.jz1
    public final String toString() {
        return oz1.class.getSimpleName() + l0();
    }

    @Override // defpackage.jz1
    public final String v() {
        return k0(false);
    }
}
