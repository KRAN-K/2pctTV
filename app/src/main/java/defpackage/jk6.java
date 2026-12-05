package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jk6 extends kk6 implements Iterable {
    public final ArrayList R = new ArrayList();

    @Override // defpackage.kk6
    public final int d() {
        ArrayList arrayList = this.R;
        if (arrayList.size() == 1) {
            return ((kk6) arrayList.get(0)).d();
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.kk6
    public final String e() {
        ArrayList arrayList = this.R;
        if (arrayList.size() == 1) {
            return ((kk6) arrayList.get(0)).e();
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof jk6) && ((jk6) obj).R.equals(this.R);
        }
        return true;
    }

    public final int hashCode() {
        return this.R.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.R.iterator();
    }
}
