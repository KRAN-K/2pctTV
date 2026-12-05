package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fc5 {
    public static final void a(Object obj, Object obj2) {
        bc5 bc5Var = (bc5) obj;
        if (obj2 != null) {
            throw new ClassCastException();
        }
        if (bc5Var.isEmpty()) {
            return;
        }
        Iterator it = bc5Var.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw null;
        }
    }

    public static final bc5 b(Object obj, Object obj2) {
        bc5 bc5VarA = (bc5) obj;
        bc5 bc5Var = (bc5) obj2;
        if (!bc5Var.isEmpty()) {
            if (!bc5VarA.R) {
                bc5VarA = bc5VarA.a();
            }
            bc5VarA.c();
            if (!bc5Var.isEmpty()) {
                bc5VarA.putAll(bc5Var);
            }
        }
        return bc5VarA;
    }
}
