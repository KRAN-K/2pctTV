package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x55 extends xx {
    public final g65 b;
    public final String c;
    public final int d;
    public final List e;
    public final ArrayList f;
    public final ArrayList g = new ArrayList();
    public boolean h;
    public h93 i;

    static {
        z62.e("WorkContinuationImpl");
    }

    public x55(g65 g65Var, String str, int i, List list, int i2) {
        this.b = g65Var;
        this.c = str;
        this.d = i;
        this.e = list;
        this.f = new ArrayList(list.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (i == 1 && ((o65) list.get(i3)).b.u != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String string = ((o65) list.get(i3)).a.toString();
            xv1.e(string, "id.toString()");
            this.f.add(string);
            this.g.add(string);
        }
    }

    public static HashSet h(x55 x55Var) {
        HashSet hashSet = new HashSet();
        x55Var.getClass();
        return hashSet;
    }

    public final h93 g() {
        if (this.h) {
            z62 z62VarD = z62.d();
            TextUtils.join(", ", this.f);
            z62VarD.getClass();
        } else {
            h93 h93Var = new h93(1);
            this.b.f.a(new d41(this, h93Var));
            this.i = h93Var;
        }
        return this.i;
    }
}
