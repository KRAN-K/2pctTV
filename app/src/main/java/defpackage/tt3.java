package defpackage;

import android.os.Bundle;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tt3 {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final nt3 d;

    static {
        int i = lw4.a;
        e = Integer.toString(0, 36);
        f = Integer.toString(1, 36);
        g = Integer.toString(2, 36);
        h = Integer.toString(3, 36);
    }

    public tt3(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }

    public static void a(Bundle bundle) {
        nt3 nt3Var;
        int i = bundle.getInt(e, -1);
        Bundle bundle2 = bundle.getBundle(f);
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle3 = bundle.getBundle(h);
        if (bundle3 != null) {
            int i2 = bundle3.getInt(nt3.d, 1000);
            String string = bundle3.getString(nt3.e, "");
            Bundle bundle4 = bundle3.getBundle(nt3.f);
            if (bundle4 == null) {
                bundle4 = Bundle.EMPTY;
            }
            nt3Var = new nt3(i2, bundle4, string);
        } else {
            nt3Var = i != 0 ? new nt3(i) : null;
        }
        nt3 nt3Var2 = nt3Var;
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        new tt3(i, bundle2, j, nt3Var2);
    }

    public tt3(int i, Bundle bundle, long j, nt3 nt3Var) {
        r26.c(nt3Var == null || i < 0);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (nt3Var == null && i < 0) {
            nt3Var = new nt3(i);
        }
        this.d = nt3Var;
    }
}
