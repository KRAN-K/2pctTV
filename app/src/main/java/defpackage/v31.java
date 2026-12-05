package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class v31 implements Iterable {
    public final ArrayList R;

    public v31(ArrayList arrayList) {
        this.R = arrayList;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.R.iterator();
    }
}
