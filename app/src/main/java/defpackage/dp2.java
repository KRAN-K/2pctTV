package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dp2 implements Comparator {
    public static final dp2 S = new dp2(0);
    public static final dp2 T = new dp2(1);
    public final /* synthetic */ int R;

    public /* synthetic */ dp2(int i) {
        this.R = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                xv1.f(comparable, "a");
                xv1.f(comparable2, "b");
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                xv1.f(comparable3, "a");
                xv1.f(comparable4, "b");
                return comparable4.compareTo(comparable3);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.R) {
            case 0:
                return T;
            default:
                return S;
        }
    }
}
