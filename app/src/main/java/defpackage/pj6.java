package defpackage;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pj6 {
    public static final a72 n = new a72("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final fj0 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final gs5 f;
    public final String g;
    public final long h;
    public final long i;
    public y50 j;
    public String k;
    public String l;
    public String m;

    public pj6(gs5 gs5Var, String str) {
        rv5 rv5Var = rv5.h0;
        fj0 fj0Var = new fj0(3);
        fj0Var.T = rv5Var;
        this.a = fj0Var;
        this.b = Collections.synchronizedList(new ArrayList());
        this.c = Collections.synchronizedList(new ArrayList());
        this.d = Collections.synchronizedList(new ArrayList());
        this.e = Collections.synchronizedMap(new HashMap());
        this.f = gs5Var;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(y50 y50Var) {
        if (y50Var == null) {
            b(2);
            return;
        }
        k26.c();
        CastDevice castDevice = y50Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        String str = castDevice.c0;
        this.j = y50Var;
        String str2 = this.l;
        if (str2 == null) {
            this.l = str;
            this.m = castDevice.V;
            y50Var.c();
        } else {
            if (TextUtils.equals(str2, str)) {
                return;
            }
            b(5);
        }
    }

    public final void b(int i) {
        Integer numValueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        jb5 jb5Var = (jb5) map.get(numValueOf);
        if (jb5Var != null) {
            jb5Var.d.incrementAndGet();
            jb5Var.b = System.currentTimeMillis();
        } else {
            jb5 jb5Var2 = new jb5(new z62(i, false));
            jb5Var2.c = this.h;
            map.put(numValueOf, jb5Var2);
        }
    }
}
