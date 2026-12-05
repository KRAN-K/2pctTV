package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class c51 extends e51 {
    public final int a;
    public final int b;
    public final /* synthetic */ int c;

    public c51(int i, int i2, int i3) {
        this.c = i3;
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.e51
    public final boolean b(c11 c11Var, c11 c11Var2) {
        int iS;
        c11 c11Var3 = (c11) c11Var2.R;
        if (c11Var3 == null || (c11Var3 instanceof bx0)) {
            return false;
        }
        switch (this.c) {
            case 0:
                iS = c11Var2.S() + 1;
                break;
            case 1:
                c11 c11Var4 = (c11) c11Var2.R;
                iS = c11Var4 == null ? 0 : c11Var4.O().size() - c11Var2.S();
                break;
            case 2:
                iS = 0;
                if (((c11) c11Var2.R) != null) {
                    for (c11 c11VarW = c11Var2; c11VarW != null; c11VarW = c11VarW.W()) {
                        if (c11VarW.U.S.equals(c11Var2.U.S)) {
                            iS++;
                        }
                    }
                }
                break;
            default:
                c11 c11Var5 = (c11) c11Var2.R;
                iS = 0;
                if (c11Var5 != null) {
                    int size = c11Var5.W.size();
                    int i = 0;
                    while (iS < size) {
                        rq2 rq2VarM = c11Var5.m(iS);
                        if (rq2VarM.A().equals(c11Var2.U.S)) {
                            i++;
                        }
                        if (rq2VarM == c11Var2) {
                            iS = i;
                        } else {
                            iS++;
                        }
                        break;
                    }
                    iS = i;
                }
                break;
        }
        int i2 = this.b;
        int i3 = this.a;
        if (i3 == 0) {
            return iS == i2;
        }
        int i4 = iS - i2;
        return i4 * i3 >= 0 && i4 % i3 == 0;
    }

    public String toString() {
        String str;
        String str2;
        int i = this.b;
        int i2 = this.a;
        if (i2 == 0) {
            str = ":%s(%3$d)";
        } else {
            str = i == 0 ? ":%s(%2$dn)" : ":%s(%2$dn%3$+d)";
        }
        switch (this.c) {
            case 0:
                str2 = "nth-child";
                break;
            case 1:
                str2 = "nth-last-child";
                break;
            case 2:
                str2 = "nth-last-of-type";
                break;
            default:
                str2 = "nth-of-type";
                break;
        }
        return String.format(str, str2, Integer.valueOf(i2), Integer.valueOf(i));
    }
}
