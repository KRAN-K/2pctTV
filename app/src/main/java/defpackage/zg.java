package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zg implements vr3 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ zg(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [cm3, rf1] */
    @Override // defpackage.vr3
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return n26.g((Object[]) this.b);
            case 1:
                return ((Iterable) this.b).iterator();
            case 2:
                return new q32(this);
            case 3:
                ?? r0 = (cm3) this.b;
                wr3 wr3Var = new wr3();
                wr3Var.U = bv2.a(wr3Var, wr3Var, r0);
                return wr3Var;
            case 4:
                return (Iterator) this.b;
            case 5:
                List listP = as3.p((uw0) this.b);
                nc0.D(listP);
                return ((ArrayList) listP).iterator();
            default:
                return new c1((ViewGroup) this.b, 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zg(rf1 rf1Var) {
        this.a = 3;
        this.b = (cm3) rf1Var;
    }
}
