package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class cn implements vq3 {
    public final /* synthetic */ int a;
    public final long b;
    public final Object c;

    public /* synthetic */ cn(Object obj, long j, int i) {
        this.a = i;
        this.c = obj;
        this.b = j;
    }

    @Override // defpackage.vq3
    public final boolean e() {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.vq3
    public final uq3 i(long j) {
        switch (this.a) {
            case 0:
                dn dnVar = (dn) this.c;
                uq3 uq3VarB = dnVar.i[0].b(j);
                int i = 1;
                while (true) {
                    r90[] r90VarArr = dnVar.i;
                    if (i >= r90VarArr.length) {
                        return uq3VarB;
                    }
                    uq3 uq3VarB2 = r90VarArr[i].b(j);
                    if (uq3VarB2.a.b < uq3VarB.a.b) {
                        uq3VarB = uq3VarB2;
                    }
                    i++;
                }
                break;
            case 1:
                bb1 bb1Var = (bb1) this.c;
                r26.h(bb1Var.k);
                sp5 sp5Var = bb1Var.k;
                long[] jArr = (long[]) sp5Var.R;
                long[] jArr2 = (long[]) sp5Var.S;
                int iE = lw4.e(jArr, lw4.i((((long) bb1Var.e) * j) / 1000000, 0L, bb1Var.j - 1), false);
                long j2 = iE == -1 ? 0L : jArr[iE];
                long j3 = iE != -1 ? jArr2[iE] : 0L;
                int i2 = bb1Var.e;
                long j4 = (j2 * 1000000) / ((long) i2);
                long j5 = this.b;
                xq3 xq3Var = new xq3(j4, j3 + j5);
                if (j4 == j || iE == jArr.length - 1) {
                    return new uq3(xq3Var, xq3Var);
                }
                int i3 = iE + 1;
                return new uq3(xq3Var, new xq3((jArr[i3] * 1000000) / ((long) i2), j5 + jArr2[i3]));
            default:
                return (uq3) this.c;
        }
    }

    @Override // defpackage.vq3
    public final long k() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((bb1) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cn(long j) {
        this(j, 0L);
        this.a = 2;
    }

    public cn(long j, long j2) {
        this.a = 2;
        this.b = j;
        xq3 xq3Var = j2 == 0 ? xq3.c : new xq3(0L, j2);
        this.c = new uq3(xq3Var, xq3Var);
    }
}
