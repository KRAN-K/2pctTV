package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ov0 extends tt0 {
    public int m;

    public ov0(p45 p45Var) {
        super(p45Var);
        if (p45Var instanceof hn1) {
            this.e = 2;
        } else {
            this.e = 3;
        }
    }

    @Override // defpackage.tt0
    public final void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ot0 ot0Var = (ot0) obj;
            ot0Var.a(ot0Var);
        }
    }
}
