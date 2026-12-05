package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sq0 implements u52 {
    public static final wo0 f0 = new wo0(24);
    public final m35 R;
    public final lm1 S;
    public final q52 T;
    public fj2 W;
    public a62 X;
    public Handler Y;
    public em1 Z;
    public hm1 a0;
    public Uri b0;
    public dm1 c0;
    public boolean d0;
    public final CopyOnWriteArrayList V = new CopyOnWriteArrayList();
    public final HashMap U = new HashMap();
    public long e0 = -9223372036854775807L;

    public sq0(m35 m35Var, q52 q52Var, lm1 lm1Var) {
        this.R = m35Var;
        this.S = lm1Var;
        this.T = q52Var;
    }

    public final dm1 a(Uri uri, boolean z) {
        HashMap map = this.U;
        dm1 dm1Var = ((rq0) map.get(uri)).U;
        if (dm1Var != null && z) {
            if (!uri.equals(this.b0)) {
                List list = this.a0.e;
                for (int i = 0; i < list.size(); i++) {
                    if (uri.equals(((gm1) list.get(i)).a)) {
                        dm1 dm1Var2 = this.c0;
                        if (dm1Var2 != null && dm1Var2.o) {
                            break;
                        }
                        this.b0 = uri;
                        rq0 rq0Var = (rq0) map.get(uri);
                        dm1 dm1Var3 = rq0Var.U;
                        if (dm1Var3 != null && dm1Var3.o) {
                            this.c0 = dm1Var3;
                            this.Z.l(dm1Var3);
                            break;
                        }
                        rq0Var.e(b(uri));
                        break;
                    }
                }
            }
            rq0 rq0Var2 = (rq0) map.get(uri);
            dm1 dm1Var4 = rq0Var2.U;
            if (!rq0Var2.b0) {
                rq0Var2.b0 = true;
                if (dm1Var4 != null && !dm1Var4.o) {
                    rq0Var2.c(true);
                }
            }
        }
        return dm1Var;
    }

    public final Uri b(Uri uri) {
        zl1 zl1Var;
        dm1 dm1Var = this.c0;
        if (dm1Var == null || !dm1Var.v.e || (zl1Var = (zl1) dm1Var.t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(zl1Var.b));
        int i = zl1Var.c;
        if (i != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
        }
        return builderBuildUpon.build();
    }

    public final boolean c(Uri uri) {
        int i;
        rq0 rq0Var = (rq0) this.U.get(uri);
        if (rq0Var.U == null) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jMax = Math.max(30000L, lw4.e0(rq0Var.U.u));
        dm1 dm1Var = rq0Var.U;
        return dm1Var.o || (i = dm1Var.d) == 2 || i == 1 || rq0Var.V + jMax > jElapsedRealtime;
    }

    @Override // defpackage.u52
    public final void onLoadCanceled(x52 x52Var, long j, long j2, boolean z) {
        px2 px2Var = (px2) x52Var;
        long j3 = px2Var.R;
        k04 k04Var = px2Var.U;
        r52 r52Var = new r52(j3, k04Var.T, k04Var.U, j2, k04Var.S);
        this.T.getClass();
        this.W.c(r52Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // defpackage.u52
    public final void onLoadCompleted(x52 x52Var, long j, long j2) {
        hm1 hm1Var;
        px2 px2Var = (px2) x52Var;
        im1 im1Var = (im1) px2Var.W;
        boolean z = im1Var instanceof dm1;
        if (z) {
            String str = im1Var.a;
            hm1 hm1Var2 = hm1.n;
            Uri uri = Uri.parse(str);
            lc1 lc1Var = new lc1();
            lc1Var.a = "0";
            lc1Var.k = nl2.n("application/x-mpegURL");
            List listSingletonList = Collections.singletonList(new gm1(uri, new mc1(lc1Var), null, null, null, null));
            List list = Collections.EMPTY_LIST;
            hm1Var = new hm1("", list, listSingletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list);
        } else {
            hm1Var = (hm1) im1Var;
        }
        this.a0 = hm1Var;
        this.b0 = ((gm1) hm1Var.e.get(0)).a;
        this.V.add(new qq0(this));
        List list2 = hm1Var.d;
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            Uri uri2 = (Uri) list2.get(i);
            this.U.put(uri2, new rq0(this, uri2));
        }
        long j3 = px2Var.R;
        k04 k04Var = px2Var.U;
        r52 r52Var = new r52(j3, k04Var.T, k04Var.U, j2, k04Var.S);
        rq0 rq0Var = (rq0) this.U.get(this.b0);
        if (z) {
            rq0Var.f((dm1) im1Var, r52Var);
        } else {
            rq0Var.c(false);
        }
        this.T.getClass();
        this.W.e(r52Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // defpackage.u52
    public final v52 onLoadError(x52 x52Var, long j, long j2, IOException iOException, int i) {
        px2 px2Var = (px2) x52Var;
        long j3 = px2Var.R;
        k04 k04Var = px2Var.U;
        r52 r52Var = new r52(j3, k04Var.T, k04Var.U, j2, k04Var.S);
        int i2 = px2Var.T;
        long j4 = this.T.j(new jf4(iOException, i, 7));
        boolean z = j4 == -9223372036854775807L;
        this.W.h(r52Var, i2, iOException, z);
        return z ? a62.f : new v52(0, j4);
    }
}
