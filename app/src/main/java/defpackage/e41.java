package defpackage;

import java.util.IdentityHashMap;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e41 extends ThreadLocal {
    public final /* synthetic */ int a;
    public final /* synthetic */ Supplier b;

    public /* synthetic */ e41(Supplier supplier, int i) {
        this.a = i;
        this.b = supplier;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.a) {
            case 0:
                ((r80) this.b).getClass();
                return new char[2];
            case 1:
                return ((r80) this.b).get();
            default:
                ((r80) this.b).getClass();
                return new IdentityHashMap();
        }
    }
}
