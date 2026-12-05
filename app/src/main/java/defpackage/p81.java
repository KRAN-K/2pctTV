package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p81 implements Comparator {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Comparator T;

    public /* synthetic */ p81(Comparator comparator, int i, int i2) {
        this.R = i2;
        this.T = comparator;
        this.S = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                int iCompare = ((bh) this.T).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                int i = this.S;
                return d76.b(Double.valueOf(z81.q(i, (w02) obj)), Double.valueOf(z81.q(i, (w02) obj2)));
            case 1:
                int iCompare2 = ((dx) this.T).compare(obj, obj2);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int i2 = ((h81) obj).b;
                int i3 = this.S;
                Integer numValueOf = i2 > i3 ? Integer.valueOf(i2) : 0;
                int i4 = ((h81) obj2).b;
                return d76.b(numValueOf, i4 > i3 ? Integer.valueOf(i4) : 0);
            default:
                int iCompare3 = ((t81) this.T).compare(obj, obj2);
                if (iCompare3 != 0) {
                    return iCompare3;
                }
                int i5 = ((h81) obj2).b;
                int i6 = this.S;
                return d76.b(Integer.valueOf(Math.min(i5, i6)), Integer.valueOf(Math.min(((h81) obj).b, i6)));
        }
    }
}
