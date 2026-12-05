package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cx0 extends f22 {
    public cx0(String str, String str2, String str3) {
        super(str);
        qw4.h(str2);
        qw4.h(str3);
        i("name", str);
        i("publicId", str2);
        i("systemId", str3);
        if (O("publicId")) {
            i("pubSysKey", "PUBLIC");
        } else if (O("systemId")) {
            i("pubSysKey", "SYSTEM");
        }
    }

    @Override // defpackage.rq2
    public final void C(Appendable appendable, int i, ax0 ax0Var) throws IOException {
        if (this.S > 0 && ax0Var.T) {
            appendable.append('\n');
        }
        if (ax0Var.W != 1 || O("publicId") || O("systemId")) {
            appendable.append("<!DOCTYPE");
        } else {
            appendable.append("<!doctype");
        }
        if (O("name")) {
            appendable.append(" ").append(h("name"));
        }
        if (O("pubSysKey")) {
            appendable.append(" ").append(h("pubSysKey"));
        }
        if (O("publicId")) {
            appendable.append(" \"").append(h("publicId")).append('\"');
        }
        if (O("systemId")) {
            appendable.append(" \"").append(h("systemId")).append('\"');
        }
        appendable.append('>');
    }

    public final boolean O(String str) {
        return !a24.e(h(str));
    }

    @Override // defpackage.rq2
    public final String z() {
        return "#doctype";
    }

    @Override // defpackage.rq2
    public final void D(Appendable appendable, int i, ax0 ax0Var) {
    }
}
