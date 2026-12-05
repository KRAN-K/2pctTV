package defpackage;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z01 implements Function {
    public final /* synthetic */ int a;

    public /* synthetic */ z01(int i) {
        this.a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return ha4.class.cast((rq2) obj);
            case 1:
                return Collections.unmodifiableList((List) obj);
            case 2:
                rq2 rq2Var = (rq2) obj;
                if (rq2Var instanceof ha4) {
                    return ((ha4) rq2Var).M();
                }
                return rq2Var.x("br") ? "\n" : "";
            case 3:
                return ((c11) obj).V();
            case 4:
                return ((c11) obj).d0();
            case 5:
                return ((c11) obj).B();
            case 6:
                return new IdentityHashMap();
            default:
                z14 z14Var = (z14) obj;
                String strI = a24.i(z14Var.a);
                z14Var.a = null;
                return strI;
        }
    }
}
