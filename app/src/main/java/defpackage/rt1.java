package defpackage;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rt1 extends st1 {
    public final transient int T;
    public final transient int U;
    public final /* synthetic */ st1 V;

    public rt1(st1 st1Var, int i, int i2) {
        this.V = st1Var;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.mt1
    public final Object[] f() {
        return this.V.f();
    }

    @Override // defpackage.mt1
    public final int g() {
        return this.V.h() + this.T + this.U;
    }

    @Override // java.util.List
    public final Object get(int i) {
        l26.d(i, this.U);
        return this.V.get(i + this.T);
    }

    @Override // defpackage.mt1
    public final int h() {
        return this.V.h() + this.T;
    }

    @Override // defpackage.mt1
    public final boolean i() {
        return true;
    }

    @Override // defpackage.st1, defpackage.mt1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.st1, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.U;
    }

    @Override // defpackage.st1, java.util.List
    /* JADX INFO: renamed from: t */
    public final st1 subList(int i, int i2) {
        l26.g(i, i2, this.U);
        int i3 = this.T;
        return this.V.subList(i + i3, i2 + i3);
    }

    @Override // defpackage.st1, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
