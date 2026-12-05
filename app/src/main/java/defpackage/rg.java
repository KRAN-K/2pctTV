package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rg implements Iterator, Map.Entry {
    public int R;
    public int S = -1;
    public boolean T;
    public final /* synthetic */ tg U;

    public rg(tg tgVar) {
        this.U = tgVar;
        this.R = tgVar.T - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.T) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i = this.S;
        tg tgVar = this.U;
        Object objJ = tgVar.j(i);
        if (key != objJ && (key == null || !key.equals(objJ))) {
            return false;
        }
        Object value = entry.getValue();
        Object objN = tgVar.n(this.S);
        if (value != objN) {
            return value != null && value.equals(objN);
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.T) {
            return this.U.j(this.S);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.T) {
            return this.U.n(this.S);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.S < this.R;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.T) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i = this.S;
        tg tgVar = this.U;
        Object objJ = tgVar.j(i);
        Object objN = tgVar.n(this.S);
        return (objJ == null ? 0 : objJ.hashCode()) ^ (objN != null ? objN.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.S++;
        this.T = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.T) {
            throw new IllegalStateException();
        }
        this.U.l(this.S);
        this.S--;
        this.R--;
        this.T = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.T) {
            return this.U.m(this.S, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
