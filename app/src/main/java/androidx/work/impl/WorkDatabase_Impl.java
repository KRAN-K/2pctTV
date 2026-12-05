package androidx.work.impl;

import defpackage.f34;
import defpackage.fw1;
import defpackage.h93;
import defpackage.k65;
import defpackage.l65;
import defpackage.ln0;
import defpackage.ml2;
import defpackage.ne1;
import defpackage.r65;
import defpackage.r74;
import defpackage.rt0;
import defpackage.t65;
import defpackage.w80;
import defpackage.y44;
import defpackage.yf3;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    public volatile r65 l;
    public volatile rt0 m;
    public volatile t65 n;
    public volatile r74 o;
    public volatile k65 p;
    public volatile l65 q;
    public volatile h93 r;

    @Override // androidx.work.impl.WorkDatabase
    public final fw1 d() {
        return new fw1(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.work.impl.WorkDatabase
    public final y44 e(ln0 ln0Var) {
        return ln0Var.c.a(new w80(ln0Var.a, ln0Var.b, new ne1(ln0Var, new f34(this, 8)), false, false));
    }

    @Override // androidx.work.impl.WorkDatabase
    public final rt0 f() {
        rt0 rt0Var;
        if (this.m != null) {
            return this.m;
        }
        synchronized (this) {
            try {
                if (this.m == null) {
                    this.m = new rt0(this);
                }
                rt0Var = this.m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rt0Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final List g(Map map) {
        int i = 13;
        int i2 = 14;
        int i3 = 17;
        int i4 = 18;
        return Arrays.asList(new ml2(i, i2, 10), new ml2(11), new ml2(16, i3, 12), new ml2(i3, i4, i), new ml2(i4, 19, i2), new ml2(15));
    }

    @Override // androidx.work.impl.WorkDatabase
    public final Set i() {
        return new HashSet();
    }

    @Override // androidx.work.impl.WorkDatabase
    public final Map j() {
        HashMap map = new HashMap();
        List list = Collections.EMPTY_LIST;
        map.put(r65.class, list);
        map.put(rt0.class, list);
        map.put(t65.class, list);
        map.put(r74.class, list);
        map.put(k65.class, list);
        map.put(l65.class, list);
        map.put(h93.class, list);
        map.put(yf3.class, list);
        return map;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final h93 l() {
        h93 h93Var;
        if (this.r != null) {
            return this.r;
        }
        synchronized (this) {
            try {
                if (this.r == null) {
                    this.r = new h93(this);
                }
                h93Var = this.r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return h93Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final r74 p() {
        r74 r74Var;
        if (this.o != null) {
            return this.o;
        }
        synchronized (this) {
            try {
                if (this.o == null) {
                    this.o = new r74(this);
                }
                r74Var = this.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return r74Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final k65 r() {
        k65 k65Var;
        if (this.p != null) {
            return this.p;
        }
        synchronized (this) {
            try {
                if (this.p == null) {
                    this.p = new k65(this);
                }
                k65Var = this.p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return k65Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final l65 s() {
        l65 l65Var;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    this.q = new l65(this);
                }
                l65Var = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return l65Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final r65 t() {
        r65 r65Var;
        if (this.l != null) {
            return this.l;
        }
        synchronized (this) {
            try {
                if (this.l == null) {
                    this.l = new r65(this);
                }
                r65Var = this.l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return r65Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final t65 u() {
        t65 t65Var;
        if (this.n != null) {
            return this.n;
        }
        synchronized (this) {
            try {
                if (this.n == null) {
                    this.n = new t65(this);
                }
                t65Var = this.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return t65Var;
    }
}
