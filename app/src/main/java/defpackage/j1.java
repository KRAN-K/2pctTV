package defpackage;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class j1 implements Iterator {
    public final /* synthetic */ int R = 0;
    public final Iterator S;
    public Object T;
    public final /* synthetic */ Object U;

    public j1(s1 s1Var) {
        this.U = s1Var;
        Collection collection = s1Var.S;
        this.T = collection;
        this.S = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        s1 s1Var = (s1) this.U;
        s1Var.e();
        if (s1Var.S != ((Collection) this.T)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
            default:
                a();
                break;
        }
        return this.S.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.R) {
            case 0:
                Map.Entry entry = (Map.Entry) this.S.next();
                this.T = (Collection) entry.getValue();
                return ((k1) this.U).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.S.next();
                this.T = entry2;
                return entry2.getKey();
            default:
                a();
                return this.S.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.R) {
            case 0:
                if (!(((Collection) this.T) != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                this.S.remove();
                ((k1) this.U).U.V -= ((Collection) this.T).size();
                ((Collection) this.T).clear();
                this.T = null;
                return;
            case 1:
                Map.Entry entry = (Map.Entry) this.T;
                if (!(entry != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                Collection collection = (Collection) entry.getValue();
                this.S.remove();
                ((l1) this.U).S.V -= collection.size();
                collection.clear();
                this.T = null;
                return;
            default:
                this.S.remove();
                s1 s1Var = (s1) this.U;
                s1Var.V.V--;
                s1Var.f();
                return;
        }
    }

    public j1(s1 s1Var, ListIterator listIterator) {
        this.U = s1Var;
        this.T = s1Var.S;
        this.S = listIterator;
    }

    public j1(l1 l1Var, Iterator it) {
        this.U = l1Var;
        this.S = it;
    }

    public j1(k1 k1Var) {
        this.U = k1Var;
        this.S = k1Var.T.entrySet().iterator();
    }
}
