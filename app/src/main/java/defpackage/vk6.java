package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vk6 extends AbstractSet {
    public final /* synthetic */ int R;
    public final /* synthetic */ xk6 S;

    public /* synthetic */ vk6(xk6 xk6Var, int i) {
        this.R = i;
        this.S = xk6Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.R) {
            case 0:
                this.S.clear();
                break;
            default:
                this.S.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        wk6 wk6VarA;
        Object obj2;
        Object value;
        switch (this.R) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                xk6 xk6Var = this.S;
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                wk6 wk6Var = null;
                if (key != null) {
                    try {
                        wk6VarA = xk6Var.a(key, false);
                    } catch (ClassCastException unused) {
                        wk6VarA = null;
                    }
                    break;
                } else {
                    wk6VarA = null;
                }
                if (wk6VarA != null && ((obj2 = wk6VarA.X) == (value = entry.getValue()) || (obj2 != null && obj2.equals(value)))) {
                    wk6Var = wk6VarA;
                }
                return wk6Var != null;
            default:
                return this.S.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.R) {
            case 0:
                return new uk6(this.S, 0);
            default:
                return new uk6(this.S, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        wk6 wk6VarA;
        Object obj2;
        Object value;
        switch (this.R) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                xk6 xk6Var = this.S;
                wk6 wk6Var = null;
                if (key != null) {
                    try {
                        wk6VarA = xk6Var.a(key, false);
                    } catch (ClassCastException unused) {
                        wk6VarA = null;
                    }
                    break;
                } else {
                    wk6VarA = null;
                }
                if (wk6VarA != null && ((obj2 = wk6VarA.X) == (value = entry.getValue()) || (obj2 != null && obj2.equals(value)))) {
                    wk6Var = wk6VarA;
                }
                if (wk6Var == null) {
                    return false;
                }
                xk6Var.b(wk6Var, true);
                return true;
            default:
                xk6 xk6Var2 = this.S;
                wk6 wk6VarA2 = null;
                if (obj != null) {
                    try {
                        wk6VarA2 = xk6Var2.a(obj, false);
                        break;
                    } catch (ClassCastException unused2) {
                    }
                }
                if (wk6VarA2 != null) {
                    xk6Var2.b(wk6VarA2, true);
                }
                return wk6VarA2 != null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.R) {
            case 0:
                break;
        }
        return this.S.T;
    }
}
