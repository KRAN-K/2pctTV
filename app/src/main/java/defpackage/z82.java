package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z82 extends f1 {
    public final /* synthetic */ int R;
    public final Object S;

    public /* synthetic */ z82(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.z, java.util.Collection
    public /* bridge */ boolean contains(Object obj) {
        switch (this.R) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // defpackage.z
    public final int d() {
        switch (this.R) {
            case 0:
                return ((b92) this.S).a.groupCount() + 1;
            default:
                return ((List) this.S).size();
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        switch (this.R) {
            case 0:
                String strGroup = ((b92) this.S).a.group(i);
                return strGroup == null ? "" : strGroup;
            default:
                return ((List) this.S).get(ic0.J(i, this));
        }
    }

    @Override // defpackage.f1, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.R) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // defpackage.f1, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.R) {
            case 1:
                return new rm3(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // defpackage.f1, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.R) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // defpackage.f1, java.util.List
    public ListIterator listIterator() {
        switch (this.R) {
            case 1:
                return new rm3(this, 0);
            default:
                return super.listIterator();
        }
    }

    @Override // defpackage.f1, java.util.List
    public ListIterator listIterator(int i) {
        switch (this.R) {
            case 1:
                return new rm3(this, i);
            default:
                return super.listIterator(i);
        }
    }
}
