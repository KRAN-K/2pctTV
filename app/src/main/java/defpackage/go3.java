package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class go3 implements Iterable {
    public do3 R;
    public do3 S;
    public final WeakHashMap T = new WeakHashMap();
    public int U = 0;

    public do3 d(Object obj) {
        do3 do3Var = this.R;
        while (do3Var != null && !do3Var.R.equals(obj)) {
            do3Var = do3Var.T;
        }
        return do3Var;
    }

    public Object e(Object obj) {
        do3 do3VarD = d(obj);
        if (do3VarD == null) {
            return null;
        }
        this.U--;
        WeakHashMap weakHashMap = this.T;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((fo3) it.next()).a(do3VarD);
            }
        }
        do3 do3Var = do3VarD.U;
        if (do3Var != null) {
            do3Var.T = do3VarD.T;
        } else {
            this.R = do3VarD.T;
        }
        do3 do3Var2 = do3VarD.T;
        if (do3Var2 != null) {
            do3Var2.U = do3Var;
        } else {
            this.S = do3Var;
        }
        do3VarD.T = null;
        do3VarD.U = null;
        return do3VarD.S;
    }

    public final boolean equals(Object obj) {
        co3 co3Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof go3)) {
            return false;
        }
        go3 go3Var = (go3) obj;
        if (this.U != go3Var.U) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = go3Var.iterator();
        while (true) {
            co3Var = (co3) it;
            if (!co3Var.hasNext()) {
                break;
            }
            co3 co3Var2 = (co3) it2;
            if (!co3Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) co3Var.next();
            Object next = co3Var2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (co3Var.hasNext() || ((co3) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            co3 co3Var = (co3) it;
            if (!co3Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) co3Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        co3 co3Var = new co3(this.R, this.S, 0);
        this.T.put(co3Var, Boolean.FALSE);
        return co3Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            co3 co3Var = (co3) it;
            if (!co3Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) co3Var.next()).toString());
            if (co3Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
