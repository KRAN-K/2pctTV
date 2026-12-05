package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class y41 extends e51 {
    public final String a;
    public final Pattern b;

    public y41(String str, Pattern pattern) {
        this.a = y06.b(str);
        this.b = pattern;
    }

    @Override // defpackage.e51
    public final int a() {
        return 8;
    }

    @Override // defpackage.e51
    public final boolean b(c11 c11Var, c11 c11Var2) {
        String str = this.a;
        return c11Var2.u(str) && this.b.matcher(c11Var2.h(str)).find();
    }

    public final String toString() {
        return cd2.B("[", this.a, "~=", this.b.toString(), "]");
    }
}
