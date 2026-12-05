package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class az extends wl3 {
    public final bw0 S;
    public final String T;
    public final String U;
    public final cg3 V;

    public az(bw0 bw0Var, String str, String str2) {
        this.S = bw0Var;
        this.T = str;
        this.U = str2;
        this.V = d16.b(new zy((rx3) bw0Var.T.get(1), this));
    }

    @Override // defpackage.wl3
    public final long f() {
        String str = this.U;
        if (str == null) {
            return -1L;
        }
        byte[] bArr = kw4.a;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @Override // defpackage.wl3
    public final tj2 k() {
        String str = this.T;
        if (str == null) {
            return null;
        }
        Pattern pattern = tj2.d;
        return ok5.c(str);
    }

    @Override // defpackage.wl3
    public final rx n() {
        return this.V;
    }
}
