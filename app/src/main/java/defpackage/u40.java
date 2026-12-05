package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u40 extends m10 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u40(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.m10
    public void b(int i, s10 s10Var) {
        switch (this.a) {
            case 1:
                bl2 bl2Var = (bl2) this.b;
                synchronized (bl2Var.R) {
                    try {
                        if (bl2Var.V) {
                            return;
                        }
                        bl2Var.Z.put(s10Var.b(), new t10(s10Var));
                        bl2Var.e();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 2:
                Iterator it = ((v15) this.b).R.iterator();
                while (it.hasNext()) {
                    it3 it3Var = ((uv4) it.next()).m;
                    Iterator it2 = it3Var.g.d.iterator();
                    while (it2.hasNext()) {
                        ((m10) it2.next()).b(i, new b8(s10Var, -1L, it3Var.g.f));
                    }
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.m10
    public void d(int i) {
        switch (this.a) {
            case 0:
                a66.d().execute(new d3(this, 16));
                break;
        }
    }
}
