package defpackage;

import android.content.Context;
import android.os.Handler;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mi5 extends ei1 implements tb6 {
    public static final a72 w = new a72("CastClient", null);
    public static final mc x = new mc("Cast.API_CXLESS", new c85(4), ee5.a);
    public final ii5 a;
    public ui3 b;
    public boolean c;
    public boolean d;
    public i94 e;
    public i94 f;
    public final AtomicLong g;
    public final Object h;
    public final Object i;
    public bg j;
    public String k;
    public double l;
    public boolean m;
    public int n;
    public int o;
    public qf5 p;
    public final CastDevice q;
    public final HashMap r;
    public final HashMap s;
    public final bk6 t;
    public final List u;
    public int v;

    public mi5(Context context, f50 f50Var) {
        super(context, x, f50Var, di1.c);
        this.a = new ii5(this);
        this.h = new Object();
        this.i = new Object();
        this.u = Collections.synchronizedList(new ArrayList());
        this.t = f50Var.c;
        this.q = f50Var.b;
        this.r = new HashMap();
        this.s = new HashMap();
        this.g = new AtomicLong(0L);
        this.v = 1;
        h();
    }

    public static void b(mi5 mi5Var, long j, int i) {
        i94 i94Var;
        synchronized (mi5Var.r) {
            HashMap map = mi5Var.r;
            Long lValueOf = Long.valueOf(j);
            i94Var = (i94) map.get(lValueOf);
            mi5Var.r.remove(lValueOf);
        }
        if (i94Var != null) {
            if (i == 0) {
                i94Var.b(null);
            } else {
                i94Var.a(j26.d(new Status(i, null, null, null)));
            }
        }
    }

    public static void c(mi5 mi5Var, int i) {
        synchronized (mi5Var.i) {
            try {
                i94 i94Var = mi5Var.f;
                if (i94Var == null) {
                    return;
                }
                if (i == 0) {
                    i94Var.b(new Status(0, null, null, null));
                } else {
                    i94Var.a(j26.d(new Status(i, null, null, null)));
                }
                mi5Var.f = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* bridge */ /* synthetic */ Handler i(mi5 mi5Var) {
        if (mi5Var.b == null) {
            mi5Var.b = new ui3(mi5Var.getLooper(), 4);
        }
        return mi5Var.b;
    }

    public final void d() {
        k26.j("Not connected to device", g());
    }

    public final void e() {
        w.a("removing all MessageReceivedCallbacks", new Object[0]);
        synchronized (this.s) {
            this.s.clear();
        }
    }

    public final void f(int i) {
        synchronized (this.h) {
            try {
                i94 i94Var = this.e;
                if (i94Var != null) {
                    i94Var.a(j26.d(new Status(i, null, null, null)));
                }
                this.e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g() {
        return this.v == 2;
    }

    public final void h() {
        CastDevice castDevice = this.q;
        if (castDevice.e(2048) || !castDevice.e(4) || castDevice.e(1)) {
            return;
        }
        "Chromecast Audio".equals(castDevice.V);
    }
}
