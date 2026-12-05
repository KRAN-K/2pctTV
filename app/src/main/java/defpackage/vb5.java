package defpackage;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vb5 extends ra5 implements RandomAccess, wb5 {
    public final ArrayList S;

    static {
        new vb5(10).R = false;
    }

    public vb5(int i) {
        this.S = new ArrayList(i);
    }

    @Override // defpackage.wb5
    public final void a(ua5 ua5Var) {
        d();
        this.S.add(ua5Var);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        d();
        this.S.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.ra5, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        d();
        if (collection instanceof wb5) {
            collection = ((wb5) collection).zzh();
        }
        boolean zAddAll = this.S.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.ra5, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.S.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        String str;
        ArrayList arrayList = this.S;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof va5)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, rb5.a);
            n34 n34Var = id5.a;
            int length = bArr.length;
            n34Var.getClass();
            if (n34.i(bArr, 0, length)) {
                arrayList.set(i, str2);
            }
            return str2;
        }
        va5 va5Var = (va5) obj;
        Charset charset = rb5.a;
        if (va5Var.f() == 0) {
            str = "";
        } else {
            ua5 ua5Var = (ua5) va5Var;
            str = new String(ua5Var.T, 0, ua5Var.f(), charset);
        }
        ua5 ua5Var2 = (ua5) va5Var;
        byte[] bArr2 = ua5Var2.T;
        int iF = ua5Var2.f();
        id5.a.getClass();
        if (n34.i(bArr2, 0, iF)) {
            arrayList.set(i, str);
        }
        return str;
    }

    @Override // defpackage.ra5, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        d();
        Object objRemove = this.S.remove(i);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof va5)) {
            return new String((byte[]) objRemove, rb5.a);
        }
        va5 va5Var = (va5) objRemove;
        Charset charset = rb5.a;
        if (va5Var.f() == 0) {
            return "";
        }
        ua5 ua5Var = (ua5) va5Var;
        return new String(ua5Var.T, 0, ua5Var.f(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        d();
        Object obj2 = this.S.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof va5)) {
            return new String((byte[]) obj2, rb5.a);
        }
        va5 va5Var = (va5) obj2;
        Charset charset = rb5.a;
        if (va5Var.f() == 0) {
            return "";
        }
        ua5 ua5Var = (ua5) va5Var;
        return new String(ua5Var.T, 0, ua5Var.f(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.S.size();
    }

    @Override // defpackage.qb5
    public final qb5 zzd(int i) {
        ArrayList arrayList = this.S;
        if (i < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new vb5(arrayList2);
    }

    @Override // defpackage.wb5
    public final wb5 zze() {
        return this.R ? new cd5(this) : this;
    }

    @Override // defpackage.wb5
    public final Object zzf(int i) {
        return this.S.get(i);
    }

    @Override // defpackage.wb5
    public final List zzh() {
        return Collections.unmodifiableList(this.S);
    }

    public vb5(ArrayList arrayList) {
        this.S = arrayList;
    }

    @Override // defpackage.ra5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.S.size(), collection);
    }
}
