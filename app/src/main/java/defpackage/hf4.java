package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hf4 extends zh {
    public String T;
    public String U;
    public boolean V;
    public qi W;
    public String X;
    public final StringBuilder Y;
    public boolean Z;
    public String a0;
    public final StringBuilder b0;
    public boolean c0;
    public boolean d0;

    public hf4(int i, rk4 rk4Var) {
        super(i, 3);
        this.V = false;
        this.Y = new StringBuilder();
        this.Z = false;
        this.b0 = new StringBuilder();
        this.c0 = false;
        this.d0 = false;
        rk4Var.getClass();
    }

    public final void A(String str) {
        String strReplace = str.replace((char) 0, (char) 65533);
        String str2 = this.T;
        this.T = str2 == null ? strReplace : str2.concat(strReplace);
        String strB = y06.b(strReplace);
        String str3 = this.U;
        if (str3 != null) {
            strB = str3.concat(strB);
        }
        this.U = strB;
    }

    public final void B(int i, int i2) {
        this.Z = true;
        String str = this.X;
        if (str != null) {
            this.Y.append(str);
            this.X = null;
        }
    }

    public final void C(int i, int i2) {
        this.c0 = true;
        String str = this.a0;
        if (str != null) {
            this.b0.append(str);
            this.a0 = null;
        }
    }

    public final String D() {
        String str = this.T;
        if (str == null || str.length() == 0) {
            throw new rw4("Must be false");
        }
        return this.T;
    }

    public final void E(String str) {
        this.T = str;
        this.U = y06.b(str);
    }

    public final void F() {
        String string;
        if (this.W == null) {
            this.W = new qi();
        }
        if (this.Z && this.W.R < 512) {
            StringBuilder sb = this.Y;
            String strTrim = (sb.length() > 0 ? sb.toString() : this.X).trim();
            if (strTrim.length() > 0) {
                if (this.c0) {
                    StringBuilder sb2 = this.b0;
                    string = sb2.length() > 0 ? sb2.toString() : this.a0;
                } else {
                    string = this.d0 ? "" : null;
                }
                this.W.g(strTrim, string);
            }
        }
        H();
    }

    @Override // defpackage.zh
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public hf4 v() {
        this.T = null;
        this.U = null;
        this.V = false;
        this.W = null;
        H();
        return this;
    }

    public final void H() {
        zh.w(this.Y);
        this.X = null;
        this.Z = false;
        zh.w(this.b0);
        this.a0 = null;
        this.d0 = false;
        this.c0 = false;
    }

    public final void x(int i, int i2, char c) {
        C(i, i2);
        this.b0.append(c);
    }

    public final void y(int i, int i2, String str) {
        C(i, i2);
        StringBuilder sb = this.b0;
        if (sb.length() == 0) {
            this.a0 = str;
        } else {
            sb.append(str);
        }
    }

    public final void z(int i, int i2, int[] iArr) {
        C(i, i2);
        for (int i3 : iArr) {
            this.b0.appendCodePoint(i3);
        }
    }
}
