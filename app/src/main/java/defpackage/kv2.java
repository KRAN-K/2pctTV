package defpackage;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kv2 extends f1 implements RandomAccess {
    public final uy[] R;
    public final int[] S;

    public kv2(uy[] uyVarArr, int[] iArr) {
        this.R = uyVarArr;
        this.S = iArr;
    }

    @Override // defpackage.z, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof uy) {
            return super.contains((uy) obj);
        }
        return false;
    }

    @Override // defpackage.z
    public final int d() {
        return this.R.length;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.R[i];
    }

    @Override // defpackage.f1, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof uy) {
            return super.indexOf((uy) obj);
        }
        return -1;
    }

    @Override // defpackage.f1, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof uy) {
            return super.lastIndexOf((uy) obj);
        }
        return -1;
    }
}
