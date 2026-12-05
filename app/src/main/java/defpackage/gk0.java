package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gk0 implements Iterable {
    public final Object R = new Object();
    public final HashMap S = new HashMap();
    public Set T = Collections.EMPTY_SET;
    public List U = Collections.EMPTY_LIST;

    public final int d(qy0 qy0Var) {
        int iIntValue;
        synchronized (this.R) {
            try {
                iIntValue = this.S.containsKey(qy0Var) ? ((Integer) this.S.get(qy0Var)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it;
        synchronized (this.R) {
            it = this.U.iterator();
        }
        return it;
    }
}
