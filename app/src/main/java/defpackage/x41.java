package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class x41 extends w41 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x41(String str, int i, String str2, boolean z) {
        super(str, str2, z);
        this.d = i;
    }

    @Override // defpackage.e51
    public final int a() {
        switch (this.d) {
            case 0:
                return 3;
            case 1:
                return 6;
            case 2:
                return 4;
            case 3:
                return 3;
            default:
                return 4;
        }
    }

    @Override // defpackage.e51
    public final boolean b(c11 c11Var, c11 c11Var2) {
        switch (this.d) {
            case 0:
                String str = (String) this.b;
                return c11Var2.u(str) && ((String) this.c).equalsIgnoreCase(c11Var2.h(str).trim());
            case 1:
                String str2 = (String) this.b;
                return c11Var2.u(str2) && y06.a(c11Var2.h(str2)).contains((String) this.c);
            case 2:
                String str3 = (String) this.b;
                return c11Var2.u(str3) && y06.a(c11Var2.h(str3)).endsWith((String) this.c);
            case 3:
                return !((String) this.c).equalsIgnoreCase(c11Var2.h((String) this.b));
            default:
                String str4 = (String) this.b;
                return c11Var2.u(str4) && y06.a(c11Var2.h(str4)).startsWith((String) this.c);
        }
    }

    public final String toString() {
        switch (this.d) {
            case 0:
                return cd2.B("[", (String) this.b, "=", (String) this.c, "]");
            case 1:
                return cd2.B("[", (String) this.b, "*=", (String) this.c, "]");
            case 2:
                return cd2.B("[", (String) this.b, "$=", (String) this.c, "]");
            case 3:
                return cd2.B("[", (String) this.b, "!=", (String) this.c, "]");
            default:
                return cd2.B("[", (String) this.b, "^=", (String) this.c, "]");
        }
    }
}
