package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k04 implements bn0 {
    public final bn0 R;
    public long S;
    public Uri T;
    public Map U;

    public k04(bn0 bn0Var) {
        bn0Var.getClass();
        this.R = bn0Var;
        this.T = Uri.EMPTY;
        this.U = Collections.EMPTY_MAP;
    }

    @Override // defpackage.bn0
    public final void close() {
        this.R.close();
    }

    @Override // defpackage.bn0
    public final long e(in0 in0Var) {
        this.T = in0Var.a;
        this.U = Collections.EMPTY_MAP;
        bn0 bn0Var = this.R;
        long jE = bn0Var.e(in0Var);
        Uri uri = bn0Var.getUri();
        uri.getClass();
        this.T = uri;
        this.U = bn0Var.o();
        return jE;
    }

    @Override // defpackage.bn0
    public final void f(pj4 pj4Var) {
        pj4Var.getClass();
        this.R.f(pj4Var);
    }

    @Override // defpackage.bn0
    public final Uri getUri() {
        return this.R.getUri();
    }

    @Override // defpackage.bn0
    public final Map o() {
        return this.R.o();
    }

    @Override // defpackage.um0
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.R.read(bArr, i, i2);
        if (i3 != -1) {
            this.S += (long) i3;
        }
        return i3;
    }
}
