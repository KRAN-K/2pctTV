package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class lh5 extends BasePendingResult {
    public f34 l;
    public final boolean m;
    public final /* synthetic */ sj3 n;

    public lh5(sj3 sj3Var, boolean z) {
        this.n = sj3Var;
        this.m = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ fm3 i(Status status) {
        return new ah5(status, 1);
    }

    public abstract void p();

    public final cf5 q() {
        if (this.l == null) {
            this.l = new f34(this, 13);
        }
        return this.l;
    }

    public final void r() {
        if (!this.m) {
            Iterator it = this.n.h.iterator();
            if (it.hasNext()) {
                throw cd2.k(it);
            }
            Iterator it2 = this.n.i.iterator();
            while (it2.hasNext()) {
                ((rj3) it2.next()).getClass();
            }
        }
        try {
            synchronized (this.n.a) {
                p();
            }
        } catch (qe5 unused) {
            l(new ah5(new Status(2100, null, null, null), 1));
        }
    }
}
