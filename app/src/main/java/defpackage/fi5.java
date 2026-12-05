package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fi5 extends fh5 {
    public static final Object[] Y;
    public static final fi5 Z;
    public final transient Object[] T;
    public final transient int U;
    public final transient Object[] V;
    public final transient int W;
    public final transient int X;

    static {
        Object[] objArr = new Object[0];
        Y = objArr;
        Z = new fi5(objArr, 0, objArr, 0, 0);
    }

    public fi5(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.T = objArr;
        this.U = i;
        this.V = objArr2;
        this.W = i2;
        this.X = i3;
    }

    @Override // defpackage.kg5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.V;
            if (objArr.length != 0) {
                int iB = bi5.b(obj.hashCode());
                while (true) {
                    int i = iB & this.W;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iB = i + 1;
                }
            }
        }
        return false;
    }

    @Override // defpackage.kg5
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.T;
        int i = this.X;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.kg5
    public final int e() {
        return this.X;
    }

    @Override // defpackage.kg5
    public final int f() {
        return 0;
    }

    @Override // defpackage.fh5, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.U;
    }

    @Override // defpackage.kg5
    public final Object[] i() {
        return this.T;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return g().listIterator(0);
    }

    @Override // defpackage.fh5
    public final uu4 j() {
        return g().listIterator(0);
    }

    @Override // defpackage.fh5
    public final wg5 l() {
        return wg5.k(this.X, this.T);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.X;
    }
}
