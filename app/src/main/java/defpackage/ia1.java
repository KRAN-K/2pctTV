package defpackage;

import java.io.File;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ia1 implements vr3 {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final Object c;

    public ia1(File file) {
        ja1 ja1Var = ja1.R;
        this.b = file;
        this.c = ja1Var;
    }

    @Override // defpackage.vr3
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new ga1(this);
            case 1:
                return new xg1(this);
            default:
                List listP = as3.p((vr3) this.b);
                nc0.E(listP, (Comparator) this.c);
                return listP.iterator();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ia1(bf1 bf1Var, df1 df1Var) {
        xv1.f(df1Var, "getNextValue");
        this.b = (u02) bf1Var;
        this.c = df1Var;
    }

    public ia1(vr3 vr3Var, Comparator comparator) {
        this.b = vr3Var;
        this.c = comparator;
    }
}
