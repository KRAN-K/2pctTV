package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fn3 {
    public final Context a;
    public final String b;
    public Executor f;
    public Executor g;
    public li2 h;
    public boolean i;
    public boolean l;
    public HashSet p;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final int j = 1;
    public boolean k = true;
    public final long m = -1;
    public final ze1 n = new ze1(18);
    public final LinkedHashSet o = new LinkedHashSet();

    public fn3(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    public final void a(ll2... ll2VarArr) {
        if (this.p == null) {
            this.p = new HashSet();
        }
        for (ll2 ll2Var : ll2VarArr) {
            HashSet hashSet = this.p;
            xv1.c(hashSet);
            hashSet.add(Integer.valueOf(ll2Var.a));
            HashSet hashSet2 = this.p;
            xv1.c(hashSet2);
            hashSet2.add(Integer.valueOf(ll2Var.b));
        }
        this.n.a((ll2[]) Arrays.copyOf(ll2VarArr, ll2VarArr.length));
    }
}
