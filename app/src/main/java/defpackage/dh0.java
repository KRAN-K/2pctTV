package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dh0 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public final sq1 a;
    public final ct3 b;
    public final oz2 c;
    public final oz2 d;
    public final Bundle e;
    public final Bundle f;
    public final e73 g;
    public final st1 h;

    static {
        int i2 = lw4.a;
        i = Integer.toString(0, 36);
        j = Integer.toString(1, 36);
        k = Integer.toString(2, 36);
        l = Integer.toString(9, 36);
        m = Integer.toString(3, 36);
        n = Integer.toString(4, 36);
        o = Integer.toString(5, 36);
        p = Integer.toString(6, 36);
        q = Integer.toString(11, 36);
        r = Integer.toString(7, 36);
        s = Integer.toString(8, 36);
        Integer.toString(10, 36);
    }

    public dh0(sq1 sq1Var, st1 st1Var, ct3 ct3Var, oz2 oz2Var, oz2 oz2Var2, Bundle bundle, Bundle bundle2, e73 e73Var) {
        this.a = sq1Var;
        this.h = st1Var;
        this.b = ct3Var;
        this.c = oz2Var;
        this.d = oz2Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = e73Var;
    }

    public final Bundle a(int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt(i, 1004000300);
        yi2 yi2Var = (yi2) this.a;
        yi2Var.getClass();
        bundle.putBinder(j, yi2Var);
        bundle.putParcelable(k, null);
        st1 st1Var = this.h;
        if (!st1Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(st1Var.size());
            Iterator<E> it = st1Var.iterator();
            if (it.hasNext()) {
                cd2.z(it.next());
                throw null;
            }
            bundle.putParcelableArrayList(l, arrayList);
        }
        ct3 ct3Var = this.b;
        ct3Var.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        uu4 it2 = ct3Var.a.iterator();
        while (it2.hasNext()) {
            bt3 bt3Var = (bt3) it2.next();
            bt3Var.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putInt(bt3.f, bt3Var.a);
            bundle3.putString(bt3.g, bt3Var.b);
            bundle3.putBundle(bt3.h, bt3Var.c);
            arrayList2.add(bundle3);
        }
        bundle2.putParcelableArrayList(ct3.b, arrayList2);
        bundle.putBundle(m, bundle2);
        String str = n;
        oz2 oz2Var = this.c;
        bundle.putBundle(str, oz2Var.b());
        String str2 = o;
        oz2 oz2Var2 = this.d;
        bundle.putBundle(str2, oz2Var2.b());
        bundle.putBundle(p, this.e);
        bundle.putBundle(q, this.f);
        bundle.putBundle(r, this.g.e(k06.h(oz2Var, oz2Var2), false, false).f(i2));
        bundle.putInt(s, 4);
        return bundle;
    }
}
