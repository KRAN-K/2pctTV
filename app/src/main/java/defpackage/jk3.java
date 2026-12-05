package defpackage;

import android.content.Context;
import android.util.Log;
import com.bumptech.glide.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jk3 extends ns {
    public final Context h0;
    public final nk3 i0;
    public final Class j0;
    public final qh1 k0;
    public ah1 l0;
    public Object m0;
    public boolean n0;

    static {
    }

    public jk3(a aVar, nk3 nk3Var, Class cls, Context context) {
        sk3 sk3Var;
        this.i0 = nk3Var;
        this.j0 = cls;
        this.h0 = context;
        tg tgVar = nk3Var.R.T.e;
        ah1 ah1Var = (ah1) tgVar.getOrDefault(cls, null);
        if (ah1Var == null) {
            for (Map.Entry entry : (td0) tgVar.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    ah1Var = (ah1) entry.getValue();
                }
            }
        }
        this.l0 = ah1Var == null ? qh1.i : ah1Var;
        this.k0 = aVar.T;
        Iterator it = nk3Var.a0.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
        }
        synchronized (nk3Var) {
            sk3Var = nk3Var.b0;
        }
        a(sk3Var);
    }

    @Override // defpackage.ns
    /* JADX INFO: renamed from: b */
    public final ns clone() {
        jk3 jk3Var = (jk3) super.clone();
        jk3Var.l0 = jk3Var.l0.clone();
        return jk3Var;
    }

    @Override // defpackage.ns
    public final Object clone() {
        jk3 jk3Var = (jk3) super.clone();
        jk3Var.l0 = jk3Var.l0.clone();
        return jk3Var;
    }

    @Override // defpackage.ns
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final jk3 a(ns nsVar) {
        j26.b(nsVar);
        return (jk3) super.a(nsVar);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00ea A[Catch: all -> 0x0100, TryCatch #0 {, blocks: (B:54:0x00d6, B:56:0x00ea, B:57:0x00ee), top: B:69:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ee A[Catch: all -> 0x0100, TRY_LEAVE, TryCatch #0 {, blocks: (B:54:0x00d6, B:56:0x00ea, B:57:0x00ee), top: B:69:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void u(a94 a94Var) {
        int i;
        int i2;
        Object obj;
        Class cls;
        jk3 jk3Var;
        sa3 sa3Var;
        int size;
        int i3;
        int i4;
        Object obj2;
        aw3 aw3Var;
        Class cls2;
        jk3 jk3Var2;
        ek3 ek3Var;
        sa3 sa3Var2;
        int size2;
        boolean zEquals;
        boolean z;
        aw3 aw3Var2;
        nk3 nk3Var;
        ea eaVar;
        ha haVar = b61.a;
        j26.b(a94Var);
        if (!this.n0) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        Object obj3 = new Object();
        ah1 ah1Var = this.l0;
        sa3 sa3Var3 = this.T;
        int i5 = this.X;
        int i6 = this.W;
        Context context = this.h0;
        qh1 qh1Var = this.k0;
        aw3 aw3Var3 = new aw3(context, qh1Var, obj3, this.m0, this.j0, this, i5, i6, sa3Var3, a94Var, null, qh1Var.f, ah1Var.R, haVar);
        ek3 ek3VarH = a94Var.h();
        if (ek3VarH instanceof aw3) {
            synchronized (aw3Var3.b) {
                try {
                    i = aw3Var3.g;
                    i2 = aw3Var3.h;
                    obj = aw3Var3.d;
                    cls = aw3Var3.e;
                    jk3Var = aw3Var3.f;
                    sa3Var = aw3Var3.i;
                    List list = aw3Var3.k;
                    size = list != null ? list.size() : 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
            aw3 aw3Var4 = (aw3) ek3VarH;
            synchronized (aw3Var4.b) {
                try {
                    i3 = aw3Var4.g;
                    i4 = aw3Var4.h;
                    obj2 = aw3Var4.d;
                    aw3Var = aw3Var3;
                    cls2 = aw3Var4.e;
                    jk3Var2 = aw3Var4.f;
                    ek3Var = ek3VarH;
                    sa3Var2 = aw3Var4.i;
                    List list2 = aw3Var4.k;
                    size2 = list2 != null ? list2.size() : 0;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (i == i3 && i2 == i4) {
                char[] cArr = jw4.a;
                if (obj == null) {
                    zEquals = obj2 == null;
                } else {
                    zEquals = obj.equals(obj2);
                }
                if (zEquals && cls.equals(cls2) && jk3Var.equals(jk3Var2) && sa3Var == sa3Var2 && size == size2) {
                    z = true;
                }
            }
            if (!z && (this.V || !((aw3) ek3Var).e())) {
                ek3 ek3Var2 = ek3Var;
                j26.c(ek3Var2, "Argument must not be null");
                aw3 aw3Var5 = (aw3) ek3Var2;
                if (aw3Var5.f()) {
                    return;
                }
                aw3Var5.a();
                return;
            }
            this.i0.k(a94Var);
            aw3Var2 = aw3Var;
            a94Var.f(aw3Var2);
            nk3Var = this.i0;
            synchronized (nk3Var) {
                nk3Var.W.R.add(a94Var);
                eaVar = nk3Var.U;
                ((Set) eaVar.T).add(aw3Var2);
                if (eaVar.S) {
                    aw3Var2.c();
                    Log.isLoggable("RequestTracker", 2);
                    ((ArrayList) eaVar.U).add(aw3Var2);
                } else {
                    aw3Var2.a();
                }
            }
        }
        aw3Var = aw3Var3;
        ek3Var = ek3VarH;
        z = false;
        if (!z) {
        }
        this.i0.k(a94Var);
        aw3Var2 = aw3Var;
        a94Var.f(aw3Var2);
        nk3Var = this.i0;
        synchronized (nk3Var) {
            nk3Var.W.R.add(a94Var);
            eaVar = nk3Var.U;
            ((Set) eaVar.T).add(aw3Var2);
            if (eaVar.S) {
                aw3Var2.a();
            } else {
                aw3Var2.c();
                Log.isLoggable("RequestTracker", 2);
                ((ArrayList) eaVar.U).add(aw3Var2);
            }
        }
    }
}
