package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pl2 {
    public final dm2 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ l65 e;

    public pl2(l65 l65Var, dm2 dm2Var, int i, int i2, int i3) {
        this.e = l65Var;
        this.a = dm2Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        dm2 dm2Var = this.a;
        dm2 dm2Var2 = dm2.BYTE;
        int i = this.d;
        if (dm2Var != dm2Var2) {
            return i;
        }
        qa1 qa1Var = (qa1) this.e.U;
        o01 o01Var = (o01) qa1Var.d;
        String str = (String) qa1Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(o01Var.a[this.c].charset()).length;
    }

    public final String toString() {
        qa1 qa1Var = (qa1) this.e.U;
        StringBuilder sb = new StringBuilder();
        dm2 dm2Var = this.a;
        sb.append(dm2Var);
        sb.append('(');
        if (dm2Var == dm2.ECI) {
            o01 o01Var = (o01) qa1Var.d;
            sb.append(o01Var.a[this.c].charset().displayName());
        } else {
            String str = (String) qa1Var.b;
            int i = this.d;
            int i2 = this.b;
            String strSubstring = str.substring(i2, i + i2);
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = 0; i3 < strSubstring.length(); i3++) {
                if (strSubstring.charAt(i3) < ' ' || strSubstring.charAt(i3) > '~') {
                    sb2.append('.');
                } else {
                    sb2.append(strSubstring.charAt(i3));
                }
            }
            sb.append(sb2.toString());
        }
        sb.append(')');
        return sb.toString();
    }
}
