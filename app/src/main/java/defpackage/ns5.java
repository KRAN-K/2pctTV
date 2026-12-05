package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ns5 extends kr5 {
    public static final Object[] b0;
    public static final ns5 c0;
    public final transient Object[] W;
    public final transient int X;
    public final transient Object[] Y;
    public final transient int Z;
    public final transient int a0;

    static {
        Object[] objArr = new Object[0];
        b0 = objArr;
        c0 = new ns5(objArr, 0, objArr, 0, 0);
    }

    public ns5(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        super(1);
        this.W = objArr;
        this.X = i;
        this.Y = objArr2;
        this.Z = i2;
        this.a0 = i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.Y;
            if (objArr.length != 0) {
                int iJ = ej5.j(obj.hashCode());
                while (true) {
                    int i = iJ & this.Z;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iJ = i + 1;
                }
            }
        }
        return false;
    }

    @Override // defpackage.ja5
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.W;
        int i = this.a0;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.ja5
    public final int e() {
        return this.a0;
    }

    @Override // defpackage.ja5
    public final int f() {
        return 0;
    }

    @Override // defpackage.ja5
    public final Object[] h() {
        return this.W;
    }

    @Override // defpackage.kr5, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.X;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        yq5 yq5VarJ = this.U;
        if (yq5VarJ == null) {
            yq5VarJ = yq5.j(this.a0, this.W);
            this.U = yq5VarJ;
        }
        return yq5VarJ.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a0;
    }
}
