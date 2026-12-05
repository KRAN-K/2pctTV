package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class px2 implements x52 {
    public final long R;
    public final in0 S;
    public final int T;
    public final k04 U;
    public final ox2 V;
    public volatile Object W;

    public px2(bn0 bn0Var, Uri uri, int i, ox2 ox2Var) {
        Map map = Collections.EMPTY_MAP;
        r26.i(uri, "The uri must be set.");
        in0 in0Var = new in0(uri, 1, null, map, 0L, -1L, null, 1);
        this.U = new k04(bn0Var);
        this.S = in0Var;
        this.T = i;
        this.V = ox2Var;
        this.R = r52.f.getAndIncrement();
    }

    @Override // defpackage.x52
    public final void load() {
        this.U.S = 0L;
        gn0 gn0Var = new gn0(this.U, this.S);
        try {
            gn0Var.a();
            Uri uri = this.U.R.getUri();
            uri.getClass();
            this.W = this.V.k(uri, gn0Var);
        } finally {
            int i = lw4.a;
            try {
                gn0Var.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.x52
    public final void cancelLoad() {
    }
}
