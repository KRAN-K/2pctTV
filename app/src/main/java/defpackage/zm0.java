package defpackage;

import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zm0 extends or {
    public in0 V;
    public byte[] W;
    public int X;
    public int Y;

    @Override // defpackage.bn0
    public final void close() {
        if (this.W != null) {
            this.W = null;
            c();
        }
        this.V = null;
    }

    @Override // defpackage.bn0
    public final long e(in0 in0Var) throws fn0, nx2 {
        g();
        this.V = in0Var;
        Uri uri = in0Var.a;
        long j = in0Var.f;
        Uri uriNormalizeScheme = uri.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        r26.b("Unsupported scheme: " + scheme, "data".equals(scheme));
        String schemeSpecificPart = uriNormalizeScheme.getSchemeSpecificPart();
        int i = lw4.a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            throw new nx2("Unexpected URI format: " + uriNormalizeScheme, null, true, 0);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.W = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                throw new nx2(t00.z("Error while parsing Base64 encoded string: ", str), e, true, 0);
            }
        } else {
            this.W = URLDecoder.decode(str, v80.a.name()).getBytes(v80.c);
        }
        long j2 = in0Var.e;
        byte[] bArr = this.W;
        if (j2 > bArr.length) {
            this.W = null;
            throw new fn0(2008);
        }
        int i2 = (int) j2;
        this.X = i2;
        int length = bArr.length - i2;
        this.Y = length;
        if (j != -1) {
            this.Y = (int) Math.min(length, j);
        }
        h(in0Var);
        return j != -1 ? j : this.Y;
    }

    @Override // defpackage.bn0
    public final Uri getUri() {
        in0 in0Var = this.V;
        if (in0Var != null) {
            return in0Var.a;
        }
        return null;
    }

    @Override // defpackage.um0
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.Y;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        byte[] bArr2 = this.W;
        int i4 = lw4.a;
        System.arraycopy(bArr2, this.X, bArr, i, iMin);
        this.X += iMin;
        this.Y -= iMin;
        a(iMin);
        return iMin;
    }
}
