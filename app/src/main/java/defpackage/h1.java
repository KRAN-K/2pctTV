package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h1 implements Iterator {
    public final Iterator R;
    public Object S = null;
    public Collection T = null;
    public Iterator U = nw1.R;
    public final /* synthetic */ g1 V;

    public h1(g1 g1Var) {
        this.V = g1Var;
        this.R = g1Var.U.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.R.hasNext() || this.U.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.U.hasNext()) {
            Map.Entry entry = (Map.Entry) this.R.next();
            this.S = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.T = collection;
            this.U = collection.iterator();
        }
        return this.U.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.U.remove();
        Collection collection = this.T;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.R.remove();
        }
        this.V.V--;
    }
}
