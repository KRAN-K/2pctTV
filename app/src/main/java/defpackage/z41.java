package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z41 extends e51 {
    public final int a;
    public final /* synthetic */ int b;

    public z41(int i, int i2) {
        this.b = i2;
        this.a = i;
    }

    @Override // defpackage.e51
    public final boolean b(c11 c11Var, c11 c11Var2) {
        switch (this.b) {
            case 0:
                return c11Var2.S() == this.a;
            case 1:
                return c11Var2.S() > this.a;
            default:
                return c11Var != c11Var2 && c11Var2.S() < this.a;
        }
    }

    public final String toString() {
        switch (this.b) {
            case 0:
                return String.format(":eq(%d)", Integer.valueOf(this.a));
            case 1:
                return String.format(":gt(%d)", Integer.valueOf(this.a));
            default:
                return String.format(":lt(%d)", Integer.valueOf(this.a));
        }
    }
}
