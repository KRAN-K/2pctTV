package defpackage;

import android.hardware.camera2.CaptureRequest;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g10 implements s71, wv4 {
    public final /* synthetic */ int R;
    public final co2 S;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g10(int i) {
        this(co2.j(), 3);
        this.R = i;
        switch (i) {
            case 1:
                this(co2.j(), 1);
                break;
            case 2:
                this(co2.j(), 2);
                break;
            case 3:
                break;
            default:
                this.S = co2.j();
                break;
        }
    }

    @Override // defpackage.s71
    public final zn2 a() {
        switch (this.R) {
            case 0:
                throw null;
            case 1:
                return this.S;
            case 2:
                return this.S;
            default:
                return this.S;
        }
    }

    public void b(CaptureRequest.Key key, Object obj) {
        this.S.l(h10.L(key), fg0.S, obj);
    }

    @Override // defpackage.wv4
    public xv4 e() {
        switch (this.R) {
            case 1:
                return new ds1(mv2.d(this.S));
            case 2:
                return new ls1(mv2.d(this.S));
            default:
                return new z93(mv2.d(this.S));
        }
    }

    public g10(co2 co2Var, int i) {
        Object objE;
        Object objE2;
        Object objE3;
        this.R = i;
        switch (i) {
            case 2:
                this.S = co2Var;
                Object objE4 = null;
                try {
                    objE = co2Var.e(c94.D);
                    break;
                } catch (IllegalArgumentException unused) {
                    objE = null;
                }
                Class cls = (Class) objE;
                if (cls != null && !cls.equals(ks1.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
                }
                this.S.m(xv4.N, zv4.R);
                co2 co2Var2 = this.S;
                co2Var2.m(c94.D, ks1.class);
                try {
                    objE4 = co2Var2.e(c94.C);
                    break;
                } catch (IllegalArgumentException unused2) {
                }
                if (objE4 == null) {
                    this.S.m(c94.C, ks1.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            case 3:
                this.S = co2Var;
                Object objE5 = null;
                try {
                    objE2 = co2Var.e(c94.D);
                    break;
                } catch (IllegalArgumentException unused3) {
                    objE2 = null;
                }
                Class cls2 = (Class) objE2;
                if (cls2 != null && !cls2.equals(y93.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls2);
                }
                this.S.m(xv4.N, zv4.S);
                co2 co2Var3 = this.S;
                co2Var3.m(c94.D, y93.class);
                try {
                    objE5 = co2Var3.e(c94.C);
                    break;
                } catch (IllegalArgumentException unused4) {
                }
                if (objE5 == null) {
                    this.S.m(c94.C, y93.class.getCanonicalName() + "-" + UUID.randomUUID());
                }
                Object objE6 = -1;
                try {
                    objE6 = co2Var.e(us1.q);
                    break;
                } catch (IllegalArgumentException unused5) {
                }
                if (((Integer) objE6).intValue() == -1) {
                    co2Var.m(us1.q, 2);
                    return;
                }
                return;
            default:
                this.S = co2Var;
                Object objE7 = null;
                try {
                    objE3 = co2Var.e(c94.D);
                    break;
                } catch (IllegalArgumentException unused6) {
                    objE3 = null;
                }
                Class cls3 = (Class) objE3;
                if (cls3 != null && !cls3.equals(yr1.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls3);
                }
                this.S.m(xv4.N, zv4.T);
                co2 co2Var4 = this.S;
                co2Var4.m(c94.D, yr1.class);
                try {
                    objE7 = co2Var4.e(c94.C);
                    break;
                } catch (IllegalArgumentException unused7) {
                }
                if (objE7 == null) {
                    co2Var4.m(c94.C, yr1.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
        }
    }
}
