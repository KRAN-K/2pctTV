package defpackage;

import java.lang.reflect.Array;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class uw2 extends l16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ l16 b;

    public /* synthetic */ uw2(l16 l16Var, int i) {
        this.a = i;
        this.b = l16Var;
    }

    @Override // defpackage.l16
    public final void e(ik3 ik3Var, Object obj) {
        switch (this.a) {
            case 0:
                Iterable iterable = (Iterable) obj;
                if (iterable != null) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.b.e(ik3Var, it.next());
                    }
                    break;
                }
                break;
            default:
                if (obj != null) {
                    int length = Array.getLength(obj);
                    for (int i = 0; i < length; i++) {
                        this.b.e(ik3Var, Array.get(obj, i));
                    }
                    break;
                }
                break;
        }
    }
}
