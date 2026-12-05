package defpackage;

import android.content.Context;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ln0 {
    public final Context a;
    public final String b;
    public final x44 c;
    public final ze1 d;
    public final List e;
    public final boolean f;
    public final int g;
    public final Executor h;
    public final Executor i;
    public final boolean j;
    public final boolean k;
    public final Set l;
    public final List m;
    public final List n;

    public ln0(Context context, String str, x44 x44Var, ze1 ze1Var, List list, boolean z, int i, Executor executor, Executor executor2, boolean z2, boolean z3, Set set, List list2, List list3) {
        xv1.f(ze1Var, "migrationContainer");
        sc0.o(i, "journalMode");
        xv1.f(executor, "queryExecutor");
        xv1.f(executor2, "transactionExecutor");
        xv1.f(list2, "typeConverters");
        xv1.f(list3, "autoMigrationSpecs");
        this.a = context;
        this.b = str;
        this.c = x44Var;
        this.d = ze1Var;
        this.e = list;
        this.f = z;
        this.g = i;
        this.h = executor;
        this.i = executor2;
        this.j = z2;
        this.k = z3;
        this.l = set;
        this.m = list2;
        this.n = list3;
    }
}
