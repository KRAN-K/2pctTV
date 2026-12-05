package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class t81 implements Comparator {
    public final /* synthetic */ int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ Comparator T;

    public /* synthetic */ t81(Comparator comparator, boolean z, int i) {
        this.R = i;
        this.T = comparator;
        this.S = z;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                Integer num = 1;
                int iCompare = ((bh) this.T).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                h81 h81Var = (h81) obj;
                Integer num2 = (h81Var.e == null || z81.B(this.S, h81Var)) ? num : 0;
                h81 h81Var2 = (h81) obj2;
                if (h81Var2.e != null && !z81.B(this.S, h81Var2)) {
                    num = 0;
                }
                return d76.b(num2, num);
            default:
                Integer num3 = 1;
                boolean z = this.S;
                int iCompare2 = ((dx) this.T).compare(obj, obj2);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                return d76.b(((i33) obj).d == z ? 0 : num3, ((i33) obj2).d == z ? 0 : 1);
        }
    }
}
