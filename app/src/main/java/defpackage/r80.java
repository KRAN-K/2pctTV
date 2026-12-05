package defpackage;

import java.lang.ref.SoftReference;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r80 implements Supplier {
    public final /* synthetic */ int a;

    public /* synthetic */ r80(int i) {
        this.a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.a) {
            case 0:
                return new String[512];
            case 1:
                return new char[2048];
            case 2:
                return new f11();
            case 3:
                return new char[2];
            case 4:
                return new byte[8192];
            case 5:
                return new SoftReference(new ArrayDeque());
            case 6:
                return new StringBuilder(1024);
            case 7:
                return new IdentityHashMap();
            default:
                HashMap map = w84.b0;
                return new sq2(new c11(w84.b("html", y06.b("html"), "http://www.w3.org/1999/xhtml", lx2.d), "", null), c11.class);
        }
    }
}
