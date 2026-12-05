package defpackage;

import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wm {
    public final String a;
    public final byte[] b;
    public final ra3 c;

    public wm(String str, byte[] bArr, ra3 ra3Var) {
        this.a = str;
        this.b = bArr;
        this.c = ra3Var;
    }

    public static l65 a() {
        l65 l65Var = new l65(4, false);
        l65Var.U = ra3.R;
        return l65Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wm) {
            wm wmVar = (wm) obj;
            if (this.a.equals(wmVar.a) && Arrays.equals(this.b, wmVar.b) && this.c.equals(wmVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return sc0.i(sb, strEncodeToString, ")");
    }
}
