package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cf4 extends zh {
    public final StringBuilder T;
    public String U;
    public boolean V;

    public cf4() {
        super(4, 3);
        this.T = new StringBuilder();
        this.V = false;
    }

    @Override // defpackage.zh
    public final String toString() {
        StringBuilder sb = new StringBuilder("<!--");
        String string = this.U;
        if (string == null) {
            string = this.T.toString();
        }
        return sc0.i(sb, string, "-->");
    }

    @Override // defpackage.zh
    public final void v() {
        zh.w(this.T);
        this.U = null;
        this.V = false;
    }

    public final void x(char c) {
        String str = this.U;
        StringBuilder sb = this.T;
        if (str != null) {
            sb.append(str);
            this.U = null;
        }
        sb.append(c);
    }

    public final void y(String str) {
        String str2 = this.U;
        StringBuilder sb = this.T;
        if (str2 != null) {
            sb.append(str2);
            this.U = null;
        }
        if (sb.length() == 0) {
            this.U = str;
        } else {
            sb.append(str);
        }
    }
}
