package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class m24 extends w41 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m24(e51 e51Var, int i) {
        super(e51Var);
        this.d = i;
    }

    @Override // defpackage.e51
    public final int a() {
        switch (this.d) {
            case 0:
                return ((e51) this.b).a() * 8;
            case 1:
                return ((e51) this.b).a() + 2;
            default:
                return ((e51) this.b).a() + 2;
        }
    }

    @Override // defpackage.e51
    public final boolean b(c11 c11Var, c11 c11Var2) {
        switch (this.d) {
            case 0:
                if (c11Var == c11Var2) {
                    return false;
                }
                rq2 rq2Var = c11Var2.R;
                while (true) {
                    c11 c11Var3 = (c11) rq2Var;
                    if (c11Var3 == null) {
                        return false;
                    }
                    if (d(c11Var, c11Var3)) {
                        return true;
                    }
                    if (c11Var3 == c11Var) {
                        return false;
                    }
                    rq2Var = c11Var3.R;
                }
                break;
            case 1:
                return ((e51) this.b).b(c11Var, c11Var2);
            default:
                return !d(c11Var, c11Var2);
        }
    }

    public final String toString() {
        switch (this.d) {
            case 0:
                return String.format("%s ", (e51) this.b);
            case 1:
                return String.format(":is(%s)", (e51) this.b);
            default:
                return String.format(":not(%s)", (e51) this.b);
        }
    }
}
