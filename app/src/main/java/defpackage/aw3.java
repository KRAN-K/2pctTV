package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class aw3 implements ek3, pw3 {
    public static final boolean x = Log.isLoggable("Request", 2);
    public final h04 a;
    public final Object b;
    public final qh1 c;
    public final Object d;
    public final Class e;
    public final jk3 f;
    public final int g;
    public final int h;
    public final sa3 i;
    public final a94 j;
    public final List k;
    public final hl0 l;
    public final Executor m;
    public al3 n;
    public ah2 o;
    public volatile t31 p;
    public Drawable q;
    public Drawable r;
    public Drawable s;
    public int t;
    public int u;
    public boolean v;
    public int w;

    public aw3(Context context, qh1 qh1Var, Object obj, Object obj2, Class cls, jk3 jk3Var, int i, int i2, sa3 sa3Var, a94 a94Var, ArrayList arrayList, t31 t31Var, hl0 hl0Var, Executor executor) {
        if (x) {
            String.valueOf(hashCode());
        }
        this.a = new h04();
        this.b = obj;
        this.c = qh1Var;
        this.d = obj2;
        this.e = cls;
        this.f = jk3Var;
        this.g = i;
        this.h = i2;
        this.i = sa3Var;
        this.j = a94Var;
        this.k = arrayList;
        this.p = t31Var;
        this.l = hl0Var;
        this.m = executor;
        this.w = 1;
        qh1Var.getClass();
    }

    public final void a() {
        synchronized (this.b) {
            try {
                if (this.v) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.a.a();
                int i = x62.a;
                SystemClock.elapsedRealtimeNanos();
                if (this.d == null) {
                    if (jw4.g(this.g, this.h)) {
                        this.t = this.g;
                        this.u = this.h;
                    }
                    if (this.s == null) {
                        this.f.getClass();
                        this.s = null;
                    }
                    g(new sh1("Received null model"), this.s == null ? 5 : 3);
                    return;
                }
                int i2 = this.w;
                if (i2 == 2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (i2 == 4) {
                    h(this.n, 5);
                    return;
                }
                this.w = 3;
                if (jw4.g(this.g, this.h)) {
                    j(this.g, this.h);
                } else {
                    this.j.b(this);
                }
                int i3 = this.w;
                if (i3 == 2 || i3 == 3) {
                    a94 a94Var = this.j;
                    d();
                    a94Var.getClass();
                }
                if (x) {
                    SystemClock.elapsedRealtimeNanos();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        if (this.v) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
        this.a.a();
        this.j.a(this);
        ah2 ah2Var = this.o;
        if (ah2Var != null) {
            synchronized (((t31) ah2Var.T)) {
                ((w31) ah2Var.R).h((aw3) ah2Var.S);
            }
            this.o = null;
        }
    }

    public final void c() {
        synchronized (this.b) {
            try {
                if (this.v) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.a.a();
                if (this.w == 6) {
                    return;
                }
                b();
                al3 al3Var = this.n;
                if (al3Var != null) {
                    this.n = null;
                } else {
                    al3Var = null;
                }
                this.j.i(d());
                this.w = 6;
                if (al3Var != null) {
                    this.p.getClass();
                    t31.e(al3Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Drawable d() {
        if (this.r == null) {
            this.r = this.f.U;
        }
        return this.r;
    }

    public final boolean e() {
        boolean z;
        synchronized (this.b) {
            z = this.w == 4;
        }
        return z;
    }

    public final boolean f() {
        boolean z;
        synchronized (this.b) {
            int i = this.w;
            z = i == 2 || i == 3;
        }
        return z;
    }

    public final void g(sh1 sh1Var, int i) {
        Drawable drawable;
        this.a.a();
        synchronized (this.b) {
            try {
                sh1Var.getClass();
                int i2 = this.c.g;
                if (i2 <= i) {
                    Objects.toString(this.d);
                    if (i2 <= 4) {
                        ArrayList arrayList = new ArrayList();
                        sh1.a(sh1Var, arrayList);
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            int i4 = i3 + 1;
                            i3 = i4;
                        }
                    }
                }
                this.o = null;
                this.w = 5;
                this.v = true;
                try {
                    List list = this.k;
                    if (list != null) {
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            if (it.next() != null) {
                                throw new ClassCastException();
                            }
                            throw null;
                        }
                    }
                    if (this.d == null) {
                        if (this.s == null) {
                            this.f.getClass();
                            this.s = null;
                        }
                        drawable = this.s;
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        if (this.q == null) {
                            this.f.getClass();
                            this.q = null;
                        }
                        drawable = this.q;
                    }
                    if (drawable == null) {
                        d();
                    }
                    this.j.g();
                    this.v = false;
                } catch (Throwable th) {
                    this.v = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h(al3 al3Var, int i) {
        this.a.a();
        al3 al3Var2 = null;
        try {
            synchronized (this.b) {
                try {
                    this.o = null;
                    if (al3Var == null) {
                        g(new sh1("Expected to receive a Resource<R> with an object of " + this.e + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = al3Var.get();
                    if (obj != null && this.e.isAssignableFrom(obj.getClass())) {
                        i(al3Var, obj, i);
                        return;
                    }
                    try {
                        this.n = null;
                        StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                        sb.append(this.e);
                        sb.append(" but instead got ");
                        sb.append(obj != null ? obj.getClass() : "");
                        sb.append("{");
                        sb.append(obj);
                        sb.append("} inside Resource{");
                        sb.append(al3Var);
                        sb.append("}.");
                        sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        g(new sh1(sb.toString()), 5);
                        this.p.getClass();
                        t31.e(al3Var);
                    } catch (Throwable th) {
                        al3Var2 = al3Var;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (al3Var2 != null) {
                this.p.getClass();
                t31.e(al3Var2);
            }
            throw th3;
        }
    }

    public final void i(al3 al3Var, Object obj, int i) {
        this.w = 4;
        this.n = al3Var;
        if (this.c.g <= 3) {
            Objects.toString(this.d);
            int i2 = x62.a;
            SystemClock.elapsedRealtimeNanos();
        }
        this.v = true;
        try {
            List list = this.k;
            if (list != null) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            }
            this.l.getClass();
            this.j.c(obj);
            this.v = false;
        } catch (Throwable th) {
            this.v = false;
            throw th;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void j(int i, int i2) throws Throwable {
        Object obj;
        aw3 aw3Var = this;
        int iRound = i;
        aw3Var.a.a();
        Object obj2 = aw3Var.b;
        synchronized (obj2) {
            try {
                try {
                    boolean z = x;
                    if (z) {
                        int i3 = x62.a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                    if (aw3Var.w == 3) {
                        aw3Var.w = 2;
                        aw3Var.f.getClass();
                        if (iRound != Integer.MIN_VALUE) {
                            iRound = Math.round(iRound * 1.0f);
                        }
                        aw3Var.t = iRound;
                        aw3Var.u = i2 == Integer.MIN_VALUE ? i2 : Math.round(1.0f * i2);
                        if (z) {
                            int i4 = x62.a;
                            SystemClock.elapsedRealtimeNanos();
                        }
                        t31 t31Var = aw3Var.p;
                        try {
                            qh1 qh1Var = aw3Var.c;
                            Object obj3 = aw3Var.d;
                            jk3 jk3Var = aw3Var.f;
                            try {
                                h02 h02Var = jk3Var.Y;
                                int i5 = aw3Var.t;
                                try {
                                    int i6 = aw3Var.u;
                                    Class cls = jk3Var.c0;
                                    try {
                                        Class cls2 = aw3Var.e;
                                        sa3 sa3Var = aw3Var.i;
                                        try {
                                            uv0 uv0Var = jk3Var.S;
                                            hz hzVar = jk3Var.b0;
                                            try {
                                                boolean z2 = jk3Var.Z;
                                                boolean z3 = jk3Var.f0;
                                                try {
                                                    lv2 lv2Var = jk3Var.a0;
                                                    boolean z4 = jk3Var.V;
                                                    boolean z5 = jk3Var.g0;
                                                    Executor executor = aw3Var.m;
                                                    Object obj4 = obj2;
                                                    try {
                                                        aw3Var.o = t31Var.a(qh1Var, obj3, h02Var, i5, i6, cls, cls2, sa3Var, uv0Var, hzVar, z2, z3, lv2Var, z4, z5, aw3Var, executor);
                                                        if (aw3Var.w != 2) {
                                                            aw3Var.o = null;
                                                        }
                                                        if (z) {
                                                            int i7 = x62.a;
                                                            SystemClock.elapsedRealtimeNanos();
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        obj = obj4;
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    obj = obj2;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                obj = obj2;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            obj = obj2;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        obj = obj2;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    obj = obj2;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                obj = obj2;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            obj = obj2;
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    obj = aw3Var;
                }
            } catch (Throwable th10) {
                th = th10;
                obj = obj2;
            }
        }
    }
}
