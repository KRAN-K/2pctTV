package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class s01 implements si0 {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ s01() {
        this.a = 0;
    }

    @Override // defpackage.si0
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                xv1.d((si0) this.b, "Listener is not set.");
                ((si0) this.b).accept(obj);
                return;
            case 1:
                vb1 vb1Var = (vb1) obj;
                if (vb1Var == null) {
                    vb1Var = new vb1(-3);
                }
                ((sp5) this.b).i(vb1Var);
                return;
            default:
                vb1 vb1Var2 = (vb1) obj;
                synchronized (wb1.c) {
                    try {
                        vv3 vv3Var = wb1.d;
                        ArrayList arrayList = (ArrayList) vv3Var.getOrDefault((String) this.b, null);
                        if (arrayList == null) {
                            return;
                        }
                        vv3Var.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((si0) arrayList.get(i)).accept(vb1Var2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }

    public /* synthetic */ s01(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
