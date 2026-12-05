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
public final class qg6 extends ke6 implements RandomAccess, sg6 {
    public final List S;

    static {
        new qg6();
    }

    public qg6(int i) {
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

    @Override // defpackage.ke6, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        d();
        if (collection instanceof sg6) {
            collection = ((sg6) collection).zzh();
        }
        boolean zAddAll = this.S.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.sg6
    public final Object b(int i) {
        return this.S.get(i);
    }

    @Override // defpackage.ke6, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.S.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        String str;
        List list = this.S;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof we6)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, ig6.a);
            s14 s14Var = hj6.a;
            int length = bArr.length;
            s14Var.getClass();
            if (s14.l(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        we6 we6Var = (we6) obj;
        Charset charset = ig6.a;
        if (we6Var.f() == 0) {
            str = "";
        } else {
            str = new String(we6Var.S, 0, we6Var.f(), charset);
        }
        int iF = we6Var.f();
        byte[] bArr2 = we6Var.S;
        hj6.a.getClass();
        if (s14.l(iF, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // defpackage.ke6, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        d();
        Object objRemove = this.S.remove(i);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof we6)) {
            return new String((byte[]) objRemove, ig6.a);
        }
        we6 we6Var = (we6) objRemove;
        Charset charset = ig6.a;
        if (we6Var.f() == 0) {
            return "";
        }
        return new String(we6Var.S, 0, we6Var.f(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        d();
        Object obj2 = this.S.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof we6)) {
            return new String((byte[]) obj2, ig6.a);
        }
        we6 we6Var = (we6) obj2;
        Charset charset = ig6.a;
        if (we6Var.f() == 0) {
            return "";
        }
        return new String(we6Var.S, 0, we6Var.f(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.S.size();
    }

    @Override // defpackage.sg6
    public final sg6 zzd() {
        return this.R ? new wi6(this) : this;
    }

    @Override // defpackage.gg6
    public final gg6 zzg(int i) {
        List list = this.S;
        if (i < list.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new qg6(arrayList);
    }

    @Override // defpackage.sg6
    public final List zzh() {
        return Collections.unmodifiableList(this.S);
    }

    public qg6(ArrayList arrayList) {
        super(true);
        this.S = arrayList;
    }

    public qg6() {
        super(false);
        this.S = Collections.EMPTY_LIST;
    }

    @Override // defpackage.ke6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.S.size(), collection);
    }
}
