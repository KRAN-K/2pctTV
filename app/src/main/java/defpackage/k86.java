package defpackage;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k86 {
    public static final k86 b = new k86();
    public final AtomicReference a;

    public k86() {
        i65 i65Var = new i65();
        i65Var.a = new HashMap();
        i65Var.b = new HashMap();
        i65Var.c = new HashMap();
        i65Var.d = new HashMap();
        this.a = new AtomicReference(new x96(i65Var));
    }
}
