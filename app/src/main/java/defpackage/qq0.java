package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qq0 implements mm1 {
    public final /* synthetic */ sq0 R;

    public qq0(sq0 sq0Var) {
        this.R = sq0Var;
    }

    @Override // defpackage.mm1
    public final void a() {
        this.R.V.remove(this);
    }

    @Override // defpackage.mm1
    public final boolean b(Uri uri, jf4 jf4Var, boolean z) {
        rq0 rq0Var;
        sq0 sq0Var = this.R;
        HashMap map = sq0Var.U;
        if (sq0Var.c0 == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            hm1 hm1Var = sq0Var.a0;
            int i = lw4.a;
            List list = hm1Var.e;
            int i2 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                rq0 rq0Var2 = (rq0) map.get(((gm1) list.get(i3)).a);
                if (rq0Var2 != null && jElapsedRealtime < rq0Var2.Y) {
                    i2++;
                }
            }
            p52 p52VarO = ((im0) sq0Var.T).o(new o52(1, 0, sq0Var.a0.e.size(), i2), jf4Var);
            if (p52VarO != null && p52VarO.a == 2 && (rq0Var = (rq0) map.get(uri)) != null) {
                rq0.a(rq0Var, p52VarO.b);
            }
        }
        return false;
    }
}
