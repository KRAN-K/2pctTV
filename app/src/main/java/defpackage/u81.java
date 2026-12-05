package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class u81 implements Comparator {
    public final /* synthetic */ p81 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ int T;

    public u81(p81 p81Var, boolean z, int i) {
        this.R = p81Var;
        this.S = z;
        this.T = i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer num;
        f81 f81Var;
        f81 f81Var2;
        Integer num2 = 0;
        int iCompare = this.R.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        h81 h81Var = (h81) obj;
        if (this.S && (f81Var2 = h81Var.e) != null && f81Var2.d) {
            z81 z81Var = z81.a;
            if (z81.g(h81Var) >= this.T) {
                num = num2;
            } else {
                num = 1;
            }
        } else {
            num = 1;
        }
        h81 h81Var2 = (h81) obj2;
        if (this.S && (f81Var = h81Var2.e) != null && f81Var.d) {
            z81 z81Var2 = z81.a;
            num2 = z81.g(h81Var2) < this.T ? 1 : 0;
        }
        return d76.b(num, num2);
    }
}
