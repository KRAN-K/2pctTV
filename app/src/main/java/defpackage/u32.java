package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u32 extends AbstractSet {
    public final /* synthetic */ int R;
    public final /* synthetic */ x32 S;

    public /* synthetic */ u32(x32 x32Var, int i) {
        this.R = i;
        this.S = x32Var;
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
        w32 w32VarA;
        switch (this.R) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                x32 x32Var = this.S;
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                w32 w32Var = null;
                if (key != null) {
                    try {
                        w32VarA = x32Var.a(key, false);
                    } catch (ClassCastException unused) {
                        w32VarA = null;
                    }
                    break;
                } else {
                    w32VarA = null;
                }
                if (w32VarA != null && Objects.equals(w32VarA.Y, entry.getValue())) {
                    w32Var = w32VarA;
                }
                return w32Var != null;
            default:
                return this.S.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.R) {
            case 0:
                return new t32(this.S, 0);
            default:
                return new t32(this.S, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        w32 w32VarA;
        switch (this.R) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                x32 x32Var = this.S;
                w32 w32Var = null;
                if (key != null) {
                    try {
                        w32VarA = x32Var.a(key, false);
                    } catch (ClassCastException unused) {
                        w32VarA = null;
                    }
                    break;
                } else {
                    w32VarA = null;
                }
                if (w32VarA != null && Objects.equals(w32VarA.Y, entry.getValue())) {
                    w32Var = w32VarA;
                }
                if (w32Var == null) {
                    return false;
                }
                x32Var.c(w32Var, true);
                return true;
            default:
                x32 x32Var2 = this.S;
                w32 w32VarA2 = null;
                if (obj != null) {
                    try {
                        w32VarA2 = x32Var2.a(obj, false);
                        break;
                    } catch (ClassCastException unused2) {
                    }
                }
                if (w32VarA2 != null) {
                    x32Var2.c(w32VarA2, true);
                }
                return w32VarA2 != null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.R) {
            case 0:
                break;
        }
        return this.S.U;
    }
}
