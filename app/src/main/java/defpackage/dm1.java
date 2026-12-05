package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dm1 extends im1 {
    public final int d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final int j;
    public final long k;
    public final int l;
    public final long m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final ly0 q;
    public final st1 r;
    public final st1 s;
    public final ut1 t;
    public final long u;
    public final cm1 v;

    public dm1(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, ly0 ly0Var, List list2, List list3, cm1 cm1Var, Map map) {
        super(str, list, z3);
        this.d = i;
        this.h = j2;
        this.g = z;
        this.i = z2;
        this.j = i2;
        this.k = j3;
        this.l = i3;
        this.m = j4;
        this.n = j5;
        this.o = z4;
        this.p = z5;
        this.q = ly0Var;
        this.r = st1.m(list2);
        this.s = st1.m(list3);
        this.t = ut1.a(map);
        if (!list3.isEmpty()) {
            yl1 yl1Var = (yl1) ft4.e(list3);
            this.u = yl1Var.V + yl1Var.T;
        } else if (list2.isEmpty()) {
            this.u = 0L;
        } else {
            am1 am1Var = (am1) ft4.e(list2);
            this.u = am1Var.V + am1Var.T;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(this.u, j) : Math.max(0L, this.u + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = cm1Var;
    }

    @Override // defpackage.la1
    public final Object a(List list) {
        return this;
    }
}
