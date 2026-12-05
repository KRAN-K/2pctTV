package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fm2 {
    public static final ArrayDeque b;
    public Object a;

    static {
        char[] cArr = jw4.a;
        b = new ArrayDeque(0);
    }

    public static fm2 a(Object obj) {
        fm2 fm2Var;
        ArrayDeque arrayDeque = b;
        synchronized (arrayDeque) {
            fm2Var = (fm2) arrayDeque.poll();
        }
        if (fm2Var == null) {
            fm2Var = new fm2();
        }
        fm2Var.a = obj;
        return fm2Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof fm2) && this.a.equals(((fm2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
