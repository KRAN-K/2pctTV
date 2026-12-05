package defpackage;

import androidx.work.impl.WorkDatabase;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c65 {
    public final i65 a;
    public final hc1 b;
    public final r65 c;

    static {
        z62.e("WMFgUpdater");
    }

    public c65(WorkDatabase workDatabase, eb3 eb3Var, i65 i65Var) {
        this.b = eb3Var;
        this.a = i65Var;
        this.c = workDatabase.t();
    }
}
