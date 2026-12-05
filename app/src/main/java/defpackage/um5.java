package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class um5 extends hj5 implements RandomAccess, xm5 {
    public final List S;

    static {
        new um5();
    }

    public um5(int i) {
        ArrayList arrayList = new ArrayList(i);
        super(true);
        this.S = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        d();
        this.S.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.hj5, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        d();
        if (collection instanceof xm5) {
            collection = ((xm5) collection).zzh();
        }
        boolean zAddAll = this.S.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.xm5
    public final Object b(int i) {
        return this.S.get(i);
    }

    @Override // defpackage.hj5, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.S.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        List list = this.S;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof rj5) {
            rj5 rj5Var = (rj5) obj;
            String str = rj5Var.f() == 0 ? "" : new String(rj5Var.S, 0, rj5Var.f(), im5.a);
            byte[] bArr = rj5Var.S;
            int iF = rj5Var.f();
            ps5.a.getClass();
            if (n34.h(iF, bArr)) {
                list.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, im5.a);
        n34 n34Var = ps5.a;
        int length = bArr2.length;
        n34Var.getClass();
        if (n34.h(length, bArr2)) {
            list.set(i, str2);
        }
        return str2;
    }

    @Override // defpackage.hj5, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        d();
        Object objRemove = this.S.remove(i);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof rj5)) {
            return new String((byte[]) objRemove, im5.a);
        }
        rj5 rj5Var = (rj5) objRemove;
        return rj5Var.f() == 0 ? "" : new String(rj5Var.S, 0, rj5Var.f(), im5.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        d();
        Object obj2 = this.S.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof rj5)) {
            return new String((byte[]) obj2, im5.a);
        }
        rj5 rj5Var = (rj5) obj2;
        return rj5Var.f() == 0 ? "" : new String(rj5Var.S, 0, rj5Var.f(), im5.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.S.size();
    }

    @Override // defpackage.xm5
    public final xm5 zzd() {
        return this.R ? new mr5(this) : this;
    }

    @Override // defpackage.fm5
    public final fm5 zzg(int i) {
        List list = this.S;
        if (i < list.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new um5(arrayList);
    }

    @Override // defpackage.xm5
    public final List zzh() {
        return Collections.unmodifiableList(this.S);
    }

    public um5(ArrayList arrayList) {
        super(true);
        this.S = arrayList;
    }

    public um5() {
        super(false);
        this.S = Collections.EMPTY_LIST;
    }

    @Override // defpackage.hj5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.S.size(), collection);
    }
}
