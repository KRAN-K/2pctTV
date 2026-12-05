package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class f32 {
    public hn3 a = new hn3(8);
    public final boolean b = true;
    public b91 c = new b91();
    public r22 d;
    public final WeakReference e;
    public int f;
    public boolean g;
    public boolean h;
    public final ArrayList i;
    public final e04 j;

    public f32(d32 d32Var) {
        r22 r22Var = r22.S;
        this.d = r22Var;
        this.i = new ArrayList();
        this.e = new WeakReference(d32Var);
        this.j = new e04(r22Var);
    }

    public final void a(c32 c32Var) {
        z22 ir0Var;
        Object obj;
        d32 d32Var;
        q22 q22Var;
        c("addObserver");
        r22 r22Var = this.d;
        r22 r22Var2 = r22.R;
        if (r22Var != r22Var2) {
            r22Var2 = r22.S;
        }
        e32 e32Var = new e32();
        HashMap map = h32.a;
        boolean z = c32Var instanceof z22;
        boolean z2 = c32Var instanceof o11;
        int i = 2;
        Object obj2 = null;
        int i2 = 0;
        if (z && z2) {
            ir0Var = new ir0((o11) c32Var, (z22) c32Var, i2);
        } else if (z2) {
            ir0Var = new ir0((o11) c32Var, obj2, i2);
        } else if (z) {
            ir0Var = (z22) c32Var;
        } else {
            Class<?> cls = c32Var.getClass();
            if (h32.b(cls) == 2) {
                Object obj3 = h32.b.get(cls);
                xv1.c(obj3);
                List list = (List) obj3;
                if (list.size() == 1) {
                    h32.a((Constructor) list.get(0), c32Var);
                    throw null;
                }
                int size = list.size();
                vg1[] vg1VarArr = new vg1[size];
                if (size > 0) {
                    h32.a((Constructor) list.get(0), c32Var);
                    throw null;
                }
                ir0Var = new sg3(vg1VarArr, i);
            } else {
                ir0Var = new ir0(c32Var);
            }
        }
        e32Var.b = ir0Var;
        e32Var.a = r22Var2;
        b91 b91Var = this.c;
        do3 do3VarD = b91Var.d(c32Var);
        if (do3VarD != null) {
            obj = do3VarD.S;
        } else {
            HashMap map2 = b91Var.V;
            do3 do3Var = new do3(c32Var, e32Var);
            b91Var.U++;
            do3 do3Var2 = b91Var.S;
            if (do3Var2 == null) {
                b91Var.R = do3Var;
                b91Var.S = do3Var;
            } else {
                do3Var2.T = do3Var;
                do3Var.U = do3Var2;
                b91Var.S = do3Var;
            }
            map2.put(c32Var, do3Var);
            obj = null;
        }
        if (((e32) obj) == null && (d32Var = (d32) this.e.get()) != null) {
            i2 = (this.f != 0 || this.g) ? 1 : 0;
            r22 r22VarB = b(c32Var);
            this.f++;
            while (e32Var.a.compareTo(r22VarB) < 0 && this.c.V.containsKey(c32Var)) {
                r22 r22Var3 = e32Var.a;
                ArrayList arrayList = this.i;
                arrayList.add(r22Var3);
                o22 o22Var = q22.Companion;
                r22 r22Var4 = e32Var.a;
                o22Var.getClass();
                xv1.f(r22Var4, "state");
                int iOrdinal = r22Var4.ordinal();
                if (iOrdinal == 1) {
                    q22Var = q22.ON_CREATE;
                } else if (iOrdinal != 2) {
                    q22Var = iOrdinal != 3 ? null : q22.ON_RESUME;
                } else {
                    q22Var = q22.ON_START;
                }
                if (q22Var == null) {
                    throw new IllegalStateException("no event up from " + e32Var.a);
                }
                e32Var.a(d32Var, q22Var);
                arrayList.remove(arrayList.size() - 1);
                r22VarB = b(c32Var);
            }
            if (i2 == 0) {
                h();
            }
            this.f--;
        }
    }

    public final r22 b(c32 c32Var) {
        HashMap map = this.c.V;
        do3 do3Var = map.containsKey(c32Var) ? ((do3) map.get(c32Var)).U : null;
        r22 r22Var = do3Var != null ? ((e32) do3Var.S).a : null;
        ArrayList arrayList = this.i;
        r22 r22Var2 = arrayList.isEmpty() ? null : (r22) t00.h(1, arrayList);
        r22 r22Var3 = this.d;
        xv1.f(r22Var3, "state1");
        if (r22Var == null || r22Var.compareTo(r22Var3) >= 0) {
            r22Var = r22Var3;
        }
        return (r22Var2 == null || r22Var2.compareTo(r22Var) >= 0) ? r22Var : r22Var2;
    }

    public final void c(String str) {
        if (this.b) {
            cg.b().a.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(cd2.p("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void d(q22 q22Var) {
        xv1.f(q22Var, "event");
        c("handleLifecycleEvent");
        e(q22Var.a());
    }

    public final void e(r22 r22Var) {
        if (this.d == r22Var) {
            return;
        }
        d32 d32Var = (d32) this.e.get();
        r22 r22Var2 = this.d;
        xv1.f(r22Var2, "current");
        if (r22Var2 == r22.S && r22Var == r22.R) {
            throw new IllegalStateException(("State must be at least '" + r22.T + "' to be moved to '" + r22Var + "' in component " + d32Var).toString());
        }
        r22 r22Var3 = r22.R;
        if (r22Var2 == r22Var3 && r22Var2 != r22Var) {
            throw new IllegalStateException(("State is '" + r22Var3 + "' and cannot be moved to `" + r22Var + "` in component " + d32Var).toString());
        }
        this.d = r22Var;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        h();
        this.g = false;
        if (this.d == r22Var3) {
            this.c = new b91();
        }
    }

    public final void f(c32 c32Var) {
        xv1.f(c32Var, "observer");
        c("removeObserver");
        this.c.e(c32Var);
    }

    public final void g() {
        r22 r22Var = r22.T;
        c("setCurrentState");
        e(r22Var);
    }

    public final void h() {
        q22 q22Var;
        q22 q22Var2;
        d32 d32Var = (d32) this.e.get();
        if (d32Var == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            b91 b91Var = this.c;
            if (b91Var.U != 0) {
                do3 do3Var = b91Var.R;
                xv1.c(do3Var);
                r22 r22Var = ((e32) do3Var.S).a;
                do3 do3Var2 = this.c.S;
                xv1.c(do3Var2);
                r22 r22Var2 = ((e32) do3Var2.S).a;
                if (r22Var == r22Var2 && this.d == r22Var2) {
                    break;
                }
                this.h = false;
                r22 r22Var3 = this.d;
                do3 do3Var3 = this.c.R;
                xv1.c(do3Var3);
                int iCompareTo = r22Var3.compareTo(((e32) do3Var3.S).a);
                ArrayList arrayList = this.i;
                if (iCompareTo < 0) {
                    b91 b91Var2 = this.c;
                    co3 co3Var = new co3(b91Var2.S, b91Var2.R, 1);
                    b91Var2.T.put(co3Var, Boolean.FALSE);
                    while (co3Var.hasNext() && !this.h) {
                        Map.Entry entry = (Map.Entry) co3Var.next();
                        xv1.c(entry);
                        c32 c32Var = (c32) entry.getKey();
                        e32 e32Var = (e32) entry.getValue();
                        while (e32Var.a.compareTo(this.d) > 0 && !this.h && this.c.V.containsKey(c32Var)) {
                            o22 o22Var = q22.Companion;
                            r22 r22Var4 = e32Var.a;
                            o22Var.getClass();
                            xv1.f(r22Var4, "state");
                            int iOrdinal = r22Var4.ordinal();
                            if (iOrdinal == 2) {
                                q22Var2 = q22.ON_DESTROY;
                            } else if (iOrdinal != 3) {
                                q22Var2 = iOrdinal != 4 ? null : q22.ON_PAUSE;
                            } else {
                                q22Var2 = q22.ON_STOP;
                            }
                            if (q22Var2 == null) {
                                throw new IllegalStateException("no event down from " + e32Var.a);
                            }
                            arrayList.add(q22Var2.a());
                            e32Var.a(d32Var, q22Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                do3 do3Var4 = this.c.S;
                if (!this.h && do3Var4 != null && this.d.compareTo(((e32) do3Var4.S).a) > 0) {
                    b91 b91Var3 = this.c;
                    b91Var3.getClass();
                    eo3 eo3Var = new eo3(b91Var3);
                    b91Var3.T.put(eo3Var, Boolean.FALSE);
                    while (eo3Var.hasNext() && !this.h) {
                        Map.Entry entry2 = (Map.Entry) eo3Var.next();
                        c32 c32Var2 = (c32) entry2.getKey();
                        e32 e32Var2 = (e32) entry2.getValue();
                        while (e32Var2.a.compareTo(this.d) < 0 && !this.h && this.c.V.containsKey(c32Var2)) {
                            arrayList.add(e32Var2.a);
                            o22 o22Var2 = q22.Companion;
                            r22 r22Var5 = e32Var2.a;
                            o22Var2.getClass();
                            xv1.f(r22Var5, "state");
                            int iOrdinal2 = r22Var5.ordinal();
                            if (iOrdinal2 == 1) {
                                q22Var = q22.ON_CREATE;
                            } else if (iOrdinal2 != 2) {
                                q22Var = iOrdinal2 != 3 ? null : q22.ON_RESUME;
                            } else {
                                q22Var = q22.ON_START;
                            }
                            if (q22Var == null) {
                                throw new IllegalStateException("no event up from " + e32Var2.a);
                            }
                            e32Var2.a(d32Var, q22Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.h = false;
        this.j.b(this.d);
    }
}
