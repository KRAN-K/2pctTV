package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s40 implements si0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s40(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.si0
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((k65) this.b).getClass();
                a96.a();
                break;
            case 1:
                tm tmVar = (tm) obj;
                for (Map.Entry entry : ((Map) this.b).entrySet()) {
                    int i = tmVar.b - ((gm) entry.getKey()).f;
                    if (((gm) entry.getKey()).g) {
                        i = -i;
                    }
                    int iF = qj4.f(i);
                    k54 k54Var = (k54) entry.getValue();
                    k54Var.getClass();
                    a96.d(new vv(k54Var, iF, -1, 1));
                }
                break;
            case 2:
                w40 w40Var = (w40) this.b;
                ej5.a("SurfaceViewImpl");
                if (w40Var != null) {
                    w40Var.c();
                }
                break;
            default:
                ((wz) this.b).a((sm) obj);
                break;
        }
    }
}
