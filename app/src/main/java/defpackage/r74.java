package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Size;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.IconCompat;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.crypto.tink.subtle.Base64;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.Inflater;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r74 implements er2, gj2, ry0, g40, sz, q34, y71 {
    public static final byte[] W = new byte[0];
    public static final im0 X = new im0(20);
    public static final qu4 Y = new qu4(2);
    public static r74 Z;
    public final /* synthetic */ int R;
    public Object S;
    public Object T;
    public Object U;
    public Object V;

    public /* synthetic */ r74(int i, boolean z) {
        this.R = i;
    }

    public static r74 U() {
        if (Z == null) {
            Z = new r74(22);
        }
        return Z;
    }

    public static void n0(long j, HashMap map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            map.remove(arrayList.get(i));
        }
    }

    public synchronized ArrayList A(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) this.S;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                rn2 rn2Var = (rn2) obj;
                if (!((HashSet) this.U).contains(rn2Var) && rn2Var.a.isAssignableFrom(cls)) {
                    ((HashSet) this.U).add(rn2Var);
                    arrayList.add(rn2Var.c.S(this));
                    ((HashSet) this.U).remove(rn2Var);
                }
            }
        } catch (Throwable th) {
            ((HashSet) this.U).clear();
            throw th;
        }
        return arrayList;
    }

    public boolean B(dx3 dx3Var, int i) {
        at atVar = (at) dx3Var.a.get();
        if (atVar == null) {
            return false;
        }
        ((Handler) this.T).removeCallbacksAndMessages(dx3Var);
        Handler handler = dt.x;
        handler.sendMessage(handler.obtainMessage(1, i, 0, atVar.a));
        return true;
    }

    public void C(t4 t4Var) {
        al3 al3Var;
        synchronized (this) {
            ((HashMap) this.T).remove(t4Var.a);
            if (t4Var.b && (al3Var = t4Var.c) != null) {
                ((t31) this.V).d(t4Var.a, new a41(al3Var, true, false, t4Var.a, (t31) this.V));
            }
        }
    }

    public void D(ut2 ut2Var) {
        Objects.requireNonNull(ut2Var, "client == null");
        this.S = ut2Var;
    }

    public void E() {
        a96.a();
        k65 k65Var = (k65) this.T;
        k65Var.getClass();
        a96.a();
        nl nlVar = (nl) k65Var.T;
        Objects.requireNonNull(nlVar);
        m40 m40Var = (m40) k65Var.S;
        Objects.requireNonNull(m40Var);
        it1 it1Var = nlVar.a;
        Objects.requireNonNull(it1Var);
        it1Var.a();
        it1 it1Var2 = nlVar.a;
        Objects.requireNonNull(it1Var2);
        di5.f(it1Var2.e).a(new t40(m40Var, 0), a66.d());
        it1 it1Var3 = nlVar.b;
        if (it1Var3 != null) {
            it1Var3.a();
            di5.f(nlVar.b.e).a(new t40(null, 1), a66.d());
        }
        ((ea) this.U).getClass();
    }

    public void F(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((vv3) this.T).getOrDefault(obj, null);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                F(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public ed1 G(String str) {
        ce1 ce1Var = (ce1) ((HashMap) this.T).get(str);
        if (ce1Var != null) {
            return ce1Var.c;
        }
        return null;
    }

    public ed1 H(String str) {
        for (ce1 ce1Var : ((HashMap) this.T).values()) {
            if (ce1Var != null) {
                ed1 ed1VarH = ce1Var.c;
                if (!str.equals(ed1VarH.V)) {
                    ed1VarH = ed1VarH.k0.c.H(str);
                }
                if (ed1VarH != null) {
                    return ed1VarH;
                }
            }
        }
        return null;
    }

    public void I(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        l0();
    }

    public void J(dg3 dg3Var) {
        dg3Var.S.decrementAndGet();
        I((ArrayDeque) this.U, dg3Var);
    }

    public void K(rg0 rg0Var) {
        ih2 ih2Var = (ih2) ((WeakReference) this.V).get();
        if (ih2Var == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        while (atomicBoolean.get()) {
            atomicBoolean.set(false);
            qg0 qg0Var = (qg0) rg0Var.c.poll();
            if (qg0Var == null) {
                rg0Var.f = false;
                return;
            }
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
            rg0 rg0Var2 = rg0Var;
            lw4.U(ih2Var.l, new mz0(ih2Var, R(rg0Var.a), new pg0(this, qg0Var, atomicBoolean2, rg0Var2, atomicBoolean)));
            atomicBoolean2.set(false);
            rg0Var = rg0Var2;
        }
    }

    public void L(final gg2 gg2Var) {
        synchronized (this.S) {
            try {
                rg0 rg0Var = (rg0) ((tg) this.U).getOrDefault(gg2Var, null);
                if (rg0Var == null) {
                    return;
                }
                final oz2 oz2Var = rg0Var.g;
                rg0Var.g = oz2.b;
                rg0Var.c.add(new qg0(gg2Var, oz2Var) { // from class: og0
                    public final /* synthetic */ gg2 b;

                    @Override // defpackage.qg0
                    public final s42 run() {
                        ih2 ih2Var = (ih2) ((WeakReference) this.a.V).get();
                        if (ih2Var != null) {
                            ih2Var.n(this.b);
                        }
                        return ht1.S;
                    }
                });
                if (rg0Var.f) {
                    return;
                }
                rg0Var.f = true;
                K(rg0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public p44 M(o4 o4Var) {
        ArrayList arrayList = (ArrayList) this.U;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            p44 p44Var = (p44) arrayList.get(i);
            if (p44Var != null && p44Var.b == o4Var) {
                return p44Var;
            }
        }
        p44 p44Var2 = new p44((Context) this.T, o4Var);
        arrayList.add(p44Var2);
        return p44Var2;
    }

    public ArrayList N() {
        ArrayList arrayList = new ArrayList();
        for (ce1 ce1Var : ((HashMap) this.T).values()) {
            if (ce1Var != null) {
                arrayList.add(ce1Var);
            }
        }
        return arrayList;
    }

    public ArrayList O() {
        ArrayList arrayList = new ArrayList();
        for (ce1 ce1Var : ((HashMap) this.T).values()) {
            if (ce1Var != null) {
                arrayList.add(ce1Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public oz2 P(gg2 gg2Var) {
        synchronized (this.S) {
            try {
                rg0 rg0Var = (rg0) ((tg) this.U).getOrDefault(gg2Var, null);
                if (rg0Var == null) {
                    return null;
                }
                return rg0Var.e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public st1 Q() {
        st1 st1VarM;
        synchronized (this.S) {
            st1VarM = st1.m(((tg) this.T).values());
        }
        return st1VarM;
    }

    public gg2 R(Object obj) {
        gg2 gg2Var;
        synchronized (this.S) {
            gg2Var = (gg2) ((tg) this.T).getOrDefault(obj, null);
        }
        return gg2Var;
    }

    public synchronized ArrayList S(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) this.S;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            rn2 rn2Var = (rn2) obj;
            if (!arrayList.contains(rn2Var.b) && rn2Var.a.isAssignableFrom(cls)) {
                arrayList.add(rn2Var.b);
            }
        }
        return arrayList;
    }

    public List T() {
        ArrayList arrayList;
        if (((ArrayList) this.S).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.S)) {
            arrayList = new ArrayList((ArrayList) this.S);
        }
        return arrayList;
    }

    public ne1 V(gg2 gg2Var) {
        rg0 rg0Var;
        synchronized (this.S) {
            rg0Var = (rg0) ((tg) this.U).getOrDefault(gg2Var, null);
        }
        if (rg0Var != null) {
            return rg0Var.b;
        }
        return null;
    }

    public p74 W(d65 d65Var) {
        String str = d65Var.a;
        int i = d65Var.b;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.S;
        gn3 gn3VarF = gn3.f(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        if (str == null) {
            gn3VarF.H(1);
        } else {
            gn3VarF.h(1, str);
        }
        gn3VarF.p(2, i);
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(gn3VarF);
        try {
            int iA = h86.a(cursorM, "work_spec_id");
            int iA2 = h86.a(cursorM, "generation");
            int iA3 = h86.a(cursorM, "system_id");
            p74 p74Var = null;
            String string = null;
            if (cursorM.moveToFirst()) {
                if (!cursorM.isNull(iA)) {
                    string = cursorM.getString(iA);
                }
                p74Var = new p74(string, cursorM.getInt(iA2), cursorM.getInt(iA3));
            }
            return p74Var;
        } finally {
            cursorM.close();
            gn3VarF.k();
        }
    }

    public j05 X(xa0 xa0Var, String str) {
        j05 j05Var;
        boolean zIsInstance;
        j05 j05VarA;
        xv1.f(str, "key");
        synchronized (((n34) this.V)) {
            try {
                n05 n05Var = (n05) this.S;
                n05Var.getClass();
                j05Var = (j05) n05Var.a.get(str);
                Class clsB = xa0Var.R;
                xv1.f(clsB, "jClass");
                Map map = xa0.S;
                xv1.d(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
                Integer num = (Integer) map.get(clsB);
                if (num != null) {
                    zIsInstance = ft4.g(num.intValue(), j05Var);
                } else {
                    if (clsB.isPrimitive()) {
                        clsB = mh5.b(bi3.a(clsB));
                    }
                    zIsInstance = clsB.isInstance(j05Var);
                }
                if (zIsInstance) {
                    m05 m05Var = (m05) this.T;
                    if (m05Var instanceof xo3) {
                        xo3 xo3Var = (xo3) m05Var;
                        xv1.c(j05Var);
                        f32 f32Var = xo3Var.U;
                        if (f32Var != null) {
                            t65 t65Var = xo3Var.V;
                            xv1.c(t65Var);
                            hi5.a(j05Var, t65Var, f32Var);
                        }
                    }
                    xv1.d(j05Var, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.internal.ViewModelProviderImpl.getViewModel");
                } else {
                    ao2 ao2Var = new ao2((bl0) this.U);
                    ao2Var.a.put(hn3.W, str);
                    m05 m05Var2 = (m05) this.T;
                    try {
                        try {
                            j05VarA = m05Var2.f(xa0Var, ao2Var);
                        } catch (AbstractMethodError unused) {
                            j05VarA = m05Var2.d(mh5.a(xa0Var), ao2Var);
                        }
                    } catch (AbstractMethodError unused2) {
                        j05VarA = m05Var2.a(mh5.a(xa0Var));
                    }
                    j05Var = j05VarA;
                    n05 n05Var2 = (n05) this.S;
                    n05Var2.getClass();
                    xv1.f(j05Var, "viewModel");
                    j05 j05Var2 = (j05) n05Var2.a.put(str, j05Var);
                    if (j05Var2 != null) {
                        j05Var2.a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return j05Var;
    }

    public void Y(p74 p74Var) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.S;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((qt0) this.T).m(p74Var);
            workDatabase_Impl.o();
        } finally {
            workDatabase_Impl.k();
        }
    }

    public boolean Z(gg2 gg2Var) {
        boolean z;
        synchronized (this.S) {
            z = ((tg) this.U).getOrDefault(gg2Var, null) != null;
        }
        return z;
    }

    @Override // defpackage.ry0
    public void a(int i, aj2 aj2Var, Exception exc) {
        if (g0(i, aj2Var)) {
            ((qy0) this.U).d(exc);
        }
    }

    public boolean a0(at atVar) {
        dx3 dx3Var = (dx3) this.U;
        return (dx3Var == null || atVar == null || dx3Var.a.get() != atVar) ? false : true;
    }

    public synchronized void b(h02 h02Var, a41 a41Var) {
        t4 t4Var = (t4) ((HashMap) this.T).put(h02Var, new t4(h02Var, a41Var, (ReferenceQueue) this.U));
        if (t4Var != null) {
            t4Var.c = null;
            t4Var.clear();
        }
    }

    public boolean b0(gg2 gg2Var, int i) {
        rg0 rg0Var;
        synchronized (this.S) {
            rg0Var = (rg0) ((tg) this.U).getOrDefault(gg2Var, null);
        }
        ih2 ih2Var = (ih2) ((WeakReference) this.V).get();
        return rg0Var != null && rg0Var.e.a(i) && ih2Var != null && ih2Var.s.q().a(i);
    }

    @Override // defpackage.gj2
    public void c(int i, aj2 aj2Var, xc2 xc2Var) {
        if (g0(i, aj2Var)) {
            ((fj2) this.T).b(h0(xc2Var, aj2Var));
        }
    }

    public boolean c0(gg2 gg2Var, int i) {
        rg0 rg0Var;
        synchronized (this.S) {
            rg0Var = (rg0) ((tg) this.U).getOrDefault(gg2Var, null);
        }
        if (rg0Var != null) {
            ct3 ct3Var = rg0Var.d;
            ct3Var.getClass();
            r26.b("Use contains(Command) for custom command", i != 0);
            Iterator<E> it = ct3Var.a.iterator();
            while (it.hasNext()) {
                if (((bt3) it.next()).a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.gj2
    public void d(int i, aj2 aj2Var, xc2 xc2Var) {
        if (g0(i, aj2Var)) {
            ((fj2) this.T).l(h0(xc2Var, aj2Var));
        }
    }

    public boolean d0(gg2 gg2Var, bt3 bt3Var) {
        rg0 rg0Var;
        synchronized (this.S) {
            rg0Var = (rg0) ((tg) this.U).getOrDefault(gg2Var, null);
        }
        if (rg0Var == null) {
            return false;
        }
        wt1 wt1Var = rg0Var.d.a;
        bt3Var.getClass();
        return wt1Var.contains(bt3Var);
    }

    @Override // defpackage.ry0
    public void e(int i, aj2 aj2Var, int i2) {
        if (g0(i, aj2Var)) {
            ((qy0) this.U).c(i2);
        }
    }

    public void e0(ce1 ce1Var) {
        ed1 ed1Var = ce1Var.c;
        String str = ed1Var.V;
        HashMap map = (HashMap) this.T;
        if (map.get(str) != null) {
            return;
        }
        map.put(ed1Var.V, ce1Var);
        if (ud1.F(2)) {
            ed1Var.toString();
        }
    }

    @Override // defpackage.gj2
    public void f(int i, aj2 aj2Var, r52 r52Var, xc2 xc2Var) {
        if (g0(i, aj2Var)) {
            ((fj2) this.T).k(r52Var, h0(xc2Var, aj2Var));
        }
    }

    public void f0(ce1 ce1Var) {
        ed1 ed1Var = ce1Var.c;
        if (ed1Var.r0) {
            ((yd1) this.V).d(ed1Var);
        }
        if (((ce1) ((HashMap) this.T).put(ed1Var.V, null)) != null && ud1.F(2)) {
            ed1Var.toString();
        }
    }

    @Override // defpackage.gj2
    public void g(int i, aj2 aj2Var, r52 r52Var, xc2 xc2Var) {
        if (g0(i, aj2Var)) {
            ((fj2) this.T).d(r52Var, h0(xc2Var, aj2Var));
        }
    }

    public boolean g0(int i, aj2 aj2Var) {
        aj2 mediaPeriodIdForChildMediaPeriodId;
        Object obj = this.S;
        lf0 lf0Var = (lf0) this.V;
        if (aj2Var != null) {
            mediaPeriodIdForChildMediaPeriodId = lf0Var.getMediaPeriodIdForChildMediaPeriodId(obj, aj2Var);
            if (mediaPeriodIdForChildMediaPeriodId == null) {
                return false;
            }
        } else {
            mediaPeriodIdForChildMediaPeriodId = null;
        }
        int windowIndexForChildWindowIndex = lf0Var.getWindowIndexForChildWindowIndex(obj, i);
        fj2 fj2Var = (fj2) this.T;
        if (fj2Var.a != windowIndexForChildWindowIndex || !lw4.a(fj2Var.b, mediaPeriodIdForChildMediaPeriodId)) {
            this.T = lf0Var.createEventDispatcher(windowIndexForChildWindowIndex, mediaPeriodIdForChildMediaPeriodId);
        }
        qy0 qy0Var = (qy0) this.U;
        if (qy0Var.a == windowIndexForChildWindowIndex && lw4.a(qy0Var.b, mediaPeriodIdForChildMediaPeriodId)) {
            return true;
        }
        this.U = lf0Var.createDrmEventDispatcher(windowIndexForChildWindowIndex, mediaPeriodIdForChildMediaPeriodId);
        return true;
    }

    @Override // defpackage.fd3
    public Object get() {
        return new r74((Executor) ((fd3) this.S).get(), (p51) ((fd3) this.T).get(), (ah2) ((l65) this.U).get(), (a74) ((fd3) this.V).get(), 28);
    }

    public xc2 h0(xc2 xc2Var, aj2 aj2Var) {
        lf0 lf0Var = (lf0) this.V;
        Object obj = this.S;
        long j = xc2Var.f;
        long mediaTimeForChildMediaTime = lf0Var.getMediaTimeForChildMediaTime(obj, j, aj2Var);
        long j2 = xc2Var.g;
        long mediaTimeForChildMediaTime2 = lf0Var.getMediaTimeForChildMediaTime(obj, j2, aj2Var);
        return (mediaTimeForChildMediaTime == j && mediaTimeForChildMediaTime2 == j2) ? xc2Var : new xc2(xc2Var.a, xc2Var.b, xc2Var.c, xc2Var.d, xc2Var.e, mediaTimeForChildMediaTime, mediaTimeForChildMediaTime2);
    }

    @Override // defpackage.gj2
    public void i(int i, aj2 aj2Var, r52 r52Var, xc2 xc2Var) {
        if (g0(i, aj2Var)) {
            ((fj2) this.T).f(r52Var, h0(xc2Var, aj2Var));
        }
    }

    public boolean i0(o4 o4Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.S).onActionItemClicked(M(o4Var), new hk2((Context) this.T, (v44) menuItem));
    }

    @Override // defpackage.gj2
    public void j(int i, aj2 aj2Var, r52 r52Var, xc2 xc2Var, IOException iOException, boolean z) {
        if (g0(i, aj2Var)) {
            ((fj2) this.T).i(r52Var, h0(xc2Var, aj2Var), iOException, z);
        }
    }

    public boolean j0(o4 o4Var, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.S;
        p44 p44VarM = M(o4Var);
        vv3 vv3Var = (vv3) this.V;
        Menu tk2Var = (Menu) vv3Var.getOrDefault(menu, null);
        if (tk2Var == null) {
            tk2Var = new tk2((Context) this.T, (zj2) menu);
            vv3Var.put(menu, tk2Var);
        }
        return callback.onCreateActionMode(p44VarM, tk2Var);
    }

    @Override // defpackage.ry0
    public void k(int i, aj2 aj2Var) {
        if (g0(i, aj2Var)) {
            ((qy0) this.U).b();
        }
    }

    public void k0(at atVar) {
        synchronized (this.S) {
            try {
                if (a0(atVar)) {
                    dx3 dx3Var = (dx3) this.U;
                    if (!dx3Var.c) {
                        dx3Var.c = true;
                        ((Handler) this.T).removeCallbacksAndMessages(dx3Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(fr2 fr2Var) {
        IconCompat iconCompatA = fr2Var.a();
        boolean z = fr2Var.d;
        Bundle bundle = fr2Var.a;
        Notification.Action.Builder builderA = fs2.a(iconCompatA != null ? dr1.f(iconCompatA, null) : null, fr2Var.g, fr2Var.h);
        qj3[] qj3VarArr = fr2Var.c;
        if (qj3VarArr != null) {
            RemoteInput[] remoteInputArr = new RemoteInput[qj3VarArr.length];
            if (qj3VarArr.length > 0) {
                qj3 qj3Var = qj3VarArr[0];
                throw null;
            }
            for (RemoteInput remoteInput : remoteInputArr) {
                ds2.c(builderA, remoteInput);
            }
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", z);
        int i = Build.VERSION.SDK_INT;
        gs2.a(builderA, z);
        bundle2.putInt("android.support.action.semanticAction", 0);
        if (i >= 28) {
            is2.b(builderA, 0);
        }
        if (i >= 29) {
            js2.c(builderA, false);
        }
        if (i >= 31) {
            ks2.a(builderA, false);
        }
        bundle2.putBoolean("android.support.action.showsUserInterface", fr2Var.e);
        ds2.b(builderA, bundle2);
        ds2.a((Notification.Builder) this.T, ds2.d(builderA));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    /* JADX WARN: Code duplicated, block: B:24:0x0073 A[Catch: all -> 0x00a5, TryCatch #2 {all -> 0x00a5, blocks: (B:22:0x006d, B:24:0x0073, B:27:0x00a7), top: B:52:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:52:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0073, please report this as an issue */
    public void l0() {
        int size;
        boolean z;
        int i;
        dg3 dg3Var;
        byte[] bArr = kw4.a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = ((ArrayDeque) this.T).iterator();
                xv1.e(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    dg3 dg3Var2 = (dg3) it.next();
                    if (((ArrayDeque) this.U).size() >= 64) {
                        break;
                    }
                    if (dg3Var2.S.get() < 5) {
                        it.remove();
                        dg3Var2.S.incrementAndGet();
                        arrayList.add(dg3Var2);
                        ((ArrayDeque) this.U).add(dg3Var2);
                    }
                }
                synchronized (this) {
                    ((ArrayDeque) this.U).size();
                    ((ArrayDeque) this.V).size();
                }
                size = arrayList.size();
                z = false;
                for (i = 0; i < size; i++) {
                    dg3Var = (dg3) arrayList.get(i);
                    synchronized (this) {
                        try {
                            if (((ThreadPoolExecutor) this.S) == null) {
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                SynchronousQueue synchronousQueue = new SynchronousQueue();
                                String str = kw4.g + " Dispatcher";
                                xv1.f(str, "name");
                                this.S = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new fw4(str, z));
                            }
                            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.S;
                            xv1.c(threadPoolExecutor);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    dg3Var.getClass();
                    gg3 gg3Var = dg3Var.T;
                    byte[] bArr2 = kw4.a;
                    try {
                        try {
                            threadPoolExecutor.execute(dg3Var);
                        } catch (RejectedExecutionException e) {
                            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                            interruptedIOException.initCause(e);
                            gg3Var.l(interruptedIOException);
                            dg3Var.R.x(gg3Var, interruptedIOException);
                            gg3Var.R.R.J(dg3Var);
                        }
                    } catch (Throwable th2) {
                        gg3Var.R.R.J(dg3Var);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        size = arrayList.size();
        z = false;
        while (i < size) {
            dg3Var = (dg3) arrayList.get(i);
            synchronized (this) {
                if (((ThreadPoolExecutor) this.S) == null) {
                    TimeUnit timeUnit2 = TimeUnit.SECONDS;
                    SynchronousQueue synchronousQueue2 = new SynchronousQueue();
                    String str2 = kw4.g + " Dispatcher";
                    xv1.f(str2, "name");
                    this.S = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit2, synchronousQueue2, new fw4(str2, z));
                }
                ThreadPoolExecutor threadPoolExecutor2 = (ThreadPoolExecutor) this.S;
                xv1.c(threadPoolExecutor2);
                dg3Var.getClass();
                gg3 gg3Var2 = dg3Var.T;
                byte[] bArr3 = kw4.a;
                threadPoolExecutor2.execute(dg3Var);
            }
        }
    }

    @Override // defpackage.ry0
    public void m(int i, aj2 aj2Var) {
        if (g0(i, aj2Var)) {
            ((qy0) this.U).a();
        }
    }

    public void m0(gg2 gg2Var) {
        ArrayList arrayList;
        synchronized (this.S) {
            try {
                rg0 rg0Var = (rg0) ((tg) this.U).remove(gg2Var);
                if (rg0Var == null) {
                    return;
                }
                ((tg) this.T).remove(rg0Var.a);
                ne1 ne1Var = rg0Var.b;
                synchronized (ne1Var.T) {
                    arrayList = new ArrayList(((tg) ne1Var.U).values());
                    ((tg) ne1Var.U).clear();
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    throw cd2.k(it);
                }
                ih2 ih2Var = (ih2) ((WeakReference) this.V).get();
                if (ih2Var == null || ih2Var.h()) {
                    return;
                }
                lw4.U(ih2Var.l, new ng0(ih2Var, gg2Var, 0));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n(Object obj, gg2 gg2Var, ct3 ct3Var, oz2 oz2Var) {
        synchronized (this.S) {
            try {
                gg2 gg2VarR = R(obj);
                if (gg2VarR == null) {
                    ((tg) this.T).put(obj, gg2Var);
                    ((tg) this.U).put(gg2Var, new rg0(obj, new ne1(12, (byte) 0), ct3Var, oz2Var));
                } else {
                    rg0 rg0Var = (rg0) ((tg) this.U).getOrDefault(gg2VarR, null);
                    r26.h(rg0Var);
                    rg0Var.d = ct3Var;
                    rg0Var.e = oz2Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ry0
    public void o(int i, aj2 aj2Var) {
        if (g0(i, aj2Var)) {
            ((qy0) this.U).e();
        }
    }

    public void o0(at atVar) {
        synchronized (this.S) {
            try {
                if (a0(atVar)) {
                    dx3 dx3Var = (dx3) this.U;
                    if (dx3Var.c) {
                        dx3Var.c = false;
                        p0(dx3Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.g40
    public void onCancel() {
        View view = (View) this.S;
        view.clearAnimation();
        ((ViewGroup) this.T).endViewTransition(view);
        ((cs0) this.U).d();
        if (ud1.F(2)) {
            Objects.toString((yx3) this.V);
        }
    }

    public void p(wj0 wj0Var) {
        ArrayList arrayList = (ArrayList) this.U;
        Objects.requireNonNull(wj0Var, "factory == null");
        arrayList.add(wj0Var);
    }

    public void p0(dx3 dx3Var) {
        Handler handler = (Handler) this.T;
        int i = dx3Var.b;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? 1500 : 2750;
        }
        handler.removeCallbacksAndMessages(dx3Var);
        handler.sendMessageDelayed(Message.obtain(handler, 0, dx3Var), i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x008c  */
    @Override // defpackage.q34
    public void q(byte[] bArr, int i, int i2, p34 p34Var, ri0 ri0Var) {
        char c;
        jx2 jx2Var;
        fl0 fl0Var;
        int i3;
        int iU;
        jx2 jx2Var2;
        int i4;
        int i5;
        int iX;
        gy2 gy2Var = (gy2) this.U;
        jx2 jx2Var3 = (jx2) this.S;
        jx2Var3.E(i + i2, bArr);
        jx2Var3.G(i);
        jx2 jx2Var4 = (jx2) this.T;
        char c2 = 255;
        if (jx2Var3.a() > 0 && (jx2Var3.a[jx2Var3.b] & 255) == 120) {
            if (((Inflater) this.V) == null) {
                this.V = new Inflater();
            }
            if (lw4.K(jx2Var3, jx2Var4, (Inflater) this.V)) {
                jx2Var3.E(jx2Var4.c, jx2Var4.a);
            }
        }
        int i6 = 0;
        gy2Var.d = 0;
        int[] iArr = gy2Var.b;
        jx2 jx2Var5 = gy2Var.a;
        gy2Var.e = 0;
        gy2Var.f = 0;
        gy2Var.g = 0;
        gy2Var.h = 0;
        gy2Var.i = 0;
        jx2Var5.D(0);
        gy2Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (jx2Var3.a() >= 3) {
            int i7 = jx2Var3.c;
            int iU2 = jx2Var3.u();
            int iA = jx2Var3.A();
            int i8 = jx2Var3.b + iA;
            if (i8 > i7) {
                jx2Var3.G(i7);
                i3 = i6;
                c = c2;
                jx2Var = jx2Var5;
                fl0Var = null;
            } else {
                char c3 = 128;
                if (iU2 != 128) {
                    switch (iU2) {
                        case 20:
                            if (iA % 5 == 2) {
                                jx2Var3.H(2);
                                Arrays.fill(iArr, i6);
                                int i9 = iA / 5;
                                int i10 = i6;
                                while (i10 < i9) {
                                    int iU3 = jx2Var3.u();
                                    char c4 = c3;
                                    double dU = jx2Var3.u();
                                    double dU2 = jx2Var3.u() - 128;
                                    double dU3 = jx2Var3.u() - 128;
                                    iArr[iU3] = (lw4.h((int) ((1.402d * dU2) + dU), 0, 255) << 16) | (jx2Var3.u() << 24) | (lw4.h((int) ((dU - (0.34414d * dU3)) - (dU2 * 0.71414d)), 0, 255) << 8) | lw4.h((int) ((dU3 * 1.772d) + dU), 0, 255);
                                    i10++;
                                    c3 = c4;
                                    c2 = 255;
                                    jx2Var5 = jx2Var5;
                                    gy2Var = gy2Var;
                                }
                                c = c2;
                                jx2Var2 = jx2Var5;
                                gy2Var.c = true;
                            } else {
                                c = c2;
                                jx2Var2 = jx2Var5;
                            }
                            break;
                        case 21:
                            if (iA >= 4) {
                                jx2Var3.H(3);
                                int i11 = iA - 4;
                                if (((128 & jx2Var3.u()) != 0 ? 1 : i6) == 0) {
                                    i4 = jx2Var5.b;
                                    i5 = jx2Var5.c;
                                    if (i4 < i5 && i11 > 0) {
                                        int iMin = Math.min(i11, i5 - i4);
                                        jx2Var3.e(i4, jx2Var5.a, iMin);
                                        jx2Var5.G(i4 + iMin);
                                    }
                                } else if (i11 >= 7 && (iX = jx2Var3.x()) >= 4) {
                                    gy2Var.h = jx2Var3.A();
                                    gy2Var.i = jx2Var3.A();
                                    jx2Var5.D(iX - 4);
                                    i11 = iA - 11;
                                    i4 = jx2Var5.b;
                                    i5 = jx2Var5.c;
                                    if (i4 < i5) {
                                        int iMin2 = Math.min(i11, i5 - i4);
                                        jx2Var3.e(i4, jx2Var5.a, iMin2);
                                        jx2Var5.G(i4 + iMin2);
                                    }
                                }
                            }
                            c = c2;
                            jx2Var2 = jx2Var5;
                            break;
                        case 22:
                            if (iA >= 19) {
                                gy2Var.d = jx2Var3.A();
                                gy2Var.e = jx2Var3.A();
                                jx2Var3.H(11);
                                gy2Var.f = jx2Var3.A();
                                gy2Var.g = jx2Var3.A();
                            }
                            c = c2;
                            jx2Var2 = jx2Var5;
                            break;
                        default:
                            c = c2;
                            jx2Var2 = jx2Var5;
                            break;
                    }
                    jx2Var = jx2Var2;
                    i3 = 0;
                    fl0Var = null;
                } else {
                    c = c2;
                    jx2 jx2Var6 = jx2Var5;
                    if (gy2Var.d == 0 || gy2Var.e == 0 || gy2Var.h == 0 || gy2Var.i == 0) {
                        jx2Var = jx2Var6;
                    } else {
                        jx2Var = jx2Var6;
                        int i12 = jx2Var.c;
                        if (i12 != 0 && jx2Var.b == i12 && gy2Var.c) {
                            jx2Var.G(0);
                            int i13 = gy2Var.h * gy2Var.i;
                            int[] iArr2 = new int[i13];
                            int i14 = 0;
                            while (i14 < i13) {
                                int iU4 = jx2Var.u();
                                if (iU4 != 0) {
                                    iU = i14 + 1;
                                    iArr2[i14] = iArr[iU4];
                                } else {
                                    int iU5 = jx2Var.u();
                                    if (iU5 != 0) {
                                        iU = ((iU5 & 64) == 0 ? iU5 & 63 : ((iU5 & 63) << 8) | jx2Var.u()) + i14;
                                        Arrays.fill(iArr2, i14, iU, (iU5 & 128) == 0 ? iArr[0] : iArr[jx2Var.u()]);
                                    }
                                }
                                i14 = iU;
                            }
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, gy2Var.h, gy2Var.i, Bitmap.Config.ARGB_8888);
                            float f = gy2Var.f;
                            float f2 = gy2Var.d;
                            float f3 = f / f2;
                            float f4 = gy2Var.g;
                            float f5 = gy2Var.e;
                            fl0Var = new fl0(null, null, null, bitmapCreateBitmap, f4 / f5, 0, 0, f3, 0, Integer.MIN_VALUE, -3.4028235E38f, gy2Var.h / f2, gy2Var.i / f5, false, -16777216, Integer.MIN_VALUE, 0.0f);
                        }
                        i3 = 0;
                        gy2Var.d = 0;
                        gy2Var.e = 0;
                        gy2Var.f = 0;
                        gy2Var.g = 0;
                        gy2Var.h = 0;
                        gy2Var.i = 0;
                        jx2Var.D(0);
                        gy2Var.c = false;
                    }
                    fl0Var = null;
                    i3 = 0;
                    gy2Var.d = 0;
                    gy2Var.e = 0;
                    gy2Var.f = 0;
                    gy2Var.g = 0;
                    gy2Var.h = 0;
                    gy2Var.i = 0;
                    jx2Var.D(0);
                    gy2Var.c = false;
                }
                jx2Var3.G(i8);
            }
            if (fl0Var != null) {
                arrayList.add(fl0Var);
            }
            jx2Var5 = jx2Var;
            i6 = i3;
            c2 = c;
        }
        ri0Var.accept(new kl0(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public et q0(List list) {
        et etVar;
        HashMap map = (HashMap) this.U;
        ArrayList arrayListV = v(list);
        if (arrayListV.size() < 2) {
            return (et) ft4.d(arrayListV, null);
        }
        Collections.sort(arrayListV, new ts(1));
        ArrayList arrayList = new ArrayList();
        int i = ((et) arrayListV.get(0)).c;
        for (int i2 = 0; i2 < arrayListV.size(); i2++) {
            et etVar2 = (et) arrayListV.get(i2);
            if (i != etVar2.c) {
                if (arrayList.size() != 1) {
                    break;
                }
                return (et) arrayListV.get(0);
            }
            arrayList.add(new Pair(etVar2.b, Integer.valueOf(etVar2.d)));
        }
        et etVar3 = (et) map.get(arrayList);
        if (etVar3 != null) {
            return etVar3;
        }
        List listSubList = arrayListV.subList(0, arrayList.size());
        int i3 = 0;
        for (int i4 = 0; i4 < listSubList.size(); i4++) {
            i3 += ((et) listSubList.get(i4)).d;
        }
        int iNextInt = ((Random) this.V).nextInt(i3);
        int i5 = 0;
        for (int i6 = 0; i6 < listSubList.size(); i6++) {
            etVar = (et) listSubList.get(i6);
            i5 += etVar.d;
            if (iNextInt < i5) {
                map.put(arrayList, etVar);
                return etVar;
            }
        }
        etVar = (et) ft4.e(listSubList);
        map.put(arrayList, etVar);
        return etVar;
    }

    @Override // defpackage.sz
    public void r(gg3 gg3Var, ul3 ul3Var) {
        yw0.b(ul3Var, (String) this.U, (ArrayList) this.V, (ArrayList) this.S);
        ((CountDownLatch) this.T).countDown();
    }

    public void r0() {
        dx3 dx3Var = (dx3) this.V;
        if (dx3Var != null) {
            this.U = dx3Var;
            this.V = null;
            at atVar = (at) dx3Var.a.get();
            if (atVar == null) {
                this.U = null;
            } else {
                Handler handler = dt.x;
                handler.sendMessage(handler.obtainMessage(0, atVar.a));
            }
        }
    }

    @Override // defpackage.q34
    public int s() {
        return 2;
    }

    public void t(ed1 ed1Var) {
        if (((ArrayList) this.S).contains(ed1Var)) {
            throw new IllegalStateException("Fragment already added: " + ed1Var);
        }
        synchronized (((ArrayList) this.S)) {
            ((ArrayList) this.S).add(ed1Var);
        }
        ed1Var.b0 = true;
    }

    public String toString() {
        switch (this.R) {
            case 27:
                return "horizontal=" + ((q45) this.T) + "; vertical=" + ((q45) this.S);
            default:
                return super.toString();
        }
    }

    public void u(gg2 gg2Var, int i, qg0 qg0Var) {
        synchronized (this.S) {
            try {
                rg0 rg0Var = (rg0) ((tg) this.U).getOrDefault(gg2Var, null);
                if (rg0Var != null) {
                    oz2 oz2Var = rg0Var.g;
                    oz2Var.getClass();
                    SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                    db1 db1Var = oz2Var.a;
                    for (int i2 = 0; i2 < db1Var.a.size(); i2++) {
                        int iB = db1Var.b(i2);
                        r26.g(!false);
                        sparseBooleanArray.append(iB, true);
                    }
                    r26.g(!false);
                    sparseBooleanArray.append(i, true);
                    r26.g(!false);
                    rg0Var.g = new oz2(new db1(sparseBooleanArray));
                    rg0Var.c.add(qg0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ArrayList v(List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = (HashMap) this.S;
        n0(jElapsedRealtime, map);
        HashMap map2 = (HashMap) this.T;
        n0(jElapsedRealtime, map2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            et etVar = (et) list.get(i);
            if (!map.containsKey(etVar.b) && !map2.containsKey(Integer.valueOf(etVar.c))) {
                arrayList.add(etVar);
            }
        }
        return arrayList;
    }

    public void w(String str) {
        Objects.requireNonNull(str, "baseUrl == null");
        bq1 bq1Var = new bq1();
        bq1Var.f(null, str);
        cq1 cq1VarC = bq1Var.c();
        ArrayList arrayList = cq1VarC.f;
        if ("".equals(arrayList.get(arrayList.size() - 1))) {
            this.T = cq1VarC;
        } else {
            throw new IllegalArgumentException("baseUrl must end in /: " + cq1VarC);
        }
    }

    @Override // defpackage.sz
    public void x(gg3 gg3Var, IOException iOException) {
        ArrayList arrayList = (ArrayList) this.S;
        synchronized (arrayList) {
            arrayList.add(iOException);
        }
        ((CountDownLatch) this.T).countDown();
    }

    public synchronized hm2 y(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) this.S;
            int size = arrayList2.size();
            boolean z = false;
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                rn2 rn2Var = (rn2) obj;
                if (((HashSet) this.U).contains(rn2Var)) {
                    z = true;
                } else if (rn2Var.a.isAssignableFrom(cls) && rn2Var.b.isAssignableFrom(cls2)) {
                    ((HashSet) this.U).add(rn2Var);
                    arrayList.add(rn2Var.c.S(this));
                    ((HashSet) this.U).remove(rn2Var);
                }
            }
            if (arrayList.size() > 1) {
                im0 im0Var = (im0) this.T;
                l65 l65Var = (l65) this.V;
                im0Var.getClass();
                return new ih(arrayList, l65Var, 1);
            }
            if (arrayList.size() == 1) {
                return (hm2) arrayList.get(0);
            }
            if (z) {
                return Y;
            }
            throw new bj3("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        } catch (Throwable th) {
            ((HashSet) this.U).clear();
            throw th;
        }
    }

    public nm3 z() {
        ArrayList arrayList = (ArrayList) this.U;
        if (((cq1) this.T) == null) {
            throw new IllegalStateException("Base URL required.");
        }
        ut2 ut2Var = (ut2) this.S;
        if (ut2Var == null) {
            ut2Var = new ut2();
        }
        ut2 ut2Var2 = ut2Var;
        ha haVar = xy2.a;
        jv5 jv5Var = xy2.c;
        ArrayList arrayList2 = new ArrayList((ArrayList) this.V);
        List listF = jv5Var.f(haVar);
        arrayList2.addAll(listF);
        List listG = jv5Var.g();
        ArrayList arrayList3 = new ArrayList(arrayList.size() + 1 + listG.size());
        arrayList3.add(new ux(0));
        arrayList3.addAll(arrayList);
        arrayList3.addAll(listG);
        cq1 cq1Var = (cq1) this.T;
        List listUnmodifiableList = Collections.unmodifiableList(arrayList3);
        List listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
        listF.size();
        return new nm3(ut2Var2, cq1Var, listUnmodifiableList, listUnmodifiableList2, haVar);
    }

    public /* synthetic */ r74(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
        this.V = obj4;
    }

    public r74(WorkDatabase_Impl workDatabase_Impl) {
        this.R = 0;
        this.S = workDatabase_Impl;
        this.T = new qt0(workDatabase_Impl, 2);
        this.U = new q74(workDatabase_Impl, 0);
        this.V = new q74(workDatabase_Impl, 1);
    }

    public r74(int i) {
        this.R = i;
        switch (i) {
            case 7:
                Random random = new Random();
                this.U = new HashMap();
                this.V = random;
                this.S = new HashMap();
                this.T = new HashMap();
                break;
            case 13:
                this.S = new m83(10);
                this.T = new vv3();
                this.U = new ArrayList();
                this.V = new HashSet();
                break;
            case 14:
                this.T = new ArrayDeque();
                this.U = new ArrayDeque();
                this.V = new ArrayDeque();
                break;
            case 16:
                this.S = new ArrayList();
                this.T = new HashMap();
                this.U = new HashMap();
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.S = new jx2();
                this.T = new jx2();
                this.U = new gy2();
                break;
            case 21:
                this.U = new ArrayList();
                this.V = new ArrayList();
                break;
            case 22:
                this.S = new Object();
                this.T = new Handler(Looper.getMainLooper(), new jh1(this, 1));
                break;
            case 25:
                this.S = new tg();
                this.T = new SparseArray();
                this.U = new h72();
                this.V = new tg();
                break;
            case 27:
                q45 q45Var = new q45();
                this.S = q45Var;
                q45 q45Var2 = new q45();
                this.T = q45Var2;
                this.U = q45Var2;
                this.V = q45Var;
                break;
            default:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new r4(0));
                this.T = new HashMap();
                this.U = new ReferenceQueue();
                this.S = executorServiceNewSingleThreadExecutor;
                executorServiceNewSingleThreadExecutor.execute(new s4(this, 0));
                break;
        }
    }

    public r74(n05 n05Var, m05 m05Var, bl0 bl0Var) {
        this.R = 26;
        xv1.f(n05Var, "store");
        xv1.f(bl0Var, "defaultExtras");
        this.S = n05Var;
        this.T = m05Var;
        this.U = bl0Var;
        this.V = new n34();
    }

    public r74(Context context, i65 i65Var) {
        this.R = 24;
        Context applicationContext = context.getApplicationContext();
        xv1.e(applicationContext, "context.applicationContext");
        ot otVar = new ot(applicationContext, i65Var, 0);
        Context applicationContext2 = context.getApplicationContext();
        xv1.e(applicationContext2, "context.applicationContext");
        ot otVar2 = new ot(applicationContext2, i65Var, 1);
        Context applicationContext3 = context.getApplicationContext();
        xv1.e(applicationContext3, "context.applicationContext");
        String str = nq2.a;
        mq2 mq2Var = new mq2(applicationContext3, i65Var);
        Context applicationContext4 = context.getApplicationContext();
        xv1.e(applicationContext4, "context.applicationContext");
        ot otVar3 = new ot(applicationContext4, i65Var, 2);
        this.S = otVar;
        this.T = otVar2;
        this.U = mq2Var;
        this.V = otVar3;
    }

    public r74(l65 l65Var) {
        this.R = 2;
        this.S = new ArrayList();
        this.U = new HashSet();
        this.V = l65Var;
        this.T = X;
    }

    public r74(ArrayList arrayList, gb4 gb4Var, b96 b96Var, ContentResolver contentResolver) {
        this.R = 4;
        this.S = gb4Var;
        this.T = b96Var;
        this.U = contentResolver;
        this.V = arrayList;
    }

    public r74(wy2 wy2Var) {
        this.R = 1;
        this.R = 1;
        this.S = wy2Var;
        this.T = W;
        this.U = new int[32];
    }

    public r74(ih2 ih2Var) {
        this.R = 11;
        this.T = new tg();
        this.U = new tg();
        this.S = new Object();
        this.V = new WeakReference(ih2Var);
    }

    /* JADX WARN: Code duplicated, block: B:132:0x03cf  */
    public r74(mr2 mr2Var) {
        int i;
        Bundle bundle;
        Bundle[] bundleArr;
        ArrayList arrayList;
        fr2 fr2VarC;
        fr2 fr2VarC2;
        this.R = 3;
        new ArrayList();
        this.V = new Bundle();
        this.U = mr2Var;
        Context context = mr2Var.a;
        ArrayList arrayList2 = mr2Var.y;
        ArrayList arrayList3 = mr2Var.c;
        ArrayList arrayList4 = mr2Var.d;
        this.S = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.T = hs2.a(context, mr2Var.u);
        } else {
            this.T = new Notification.Builder(context);
        }
        Notification notification = mr2Var.x;
        int i2 = 2;
        ((Notification.Builder) this.T).setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(mr2Var.e).setContentText(mr2Var.f).setContentInfo(null).setContentIntent(mr2Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        Notification.Builder builder = (Notification.Builder) this.T;
        IconCompat iconCompat = mr2Var.h;
        fs2.b(builder, iconCompat == null ? null : dr1.f(iconCompat, context));
        ((Notification.Builder) this.T).setSubText(mr2Var.m).setUsesChronometer(mr2Var.k).setPriority(mr2Var.i);
        cs2 cs2Var = mr2Var.l;
        if (cs2Var instanceof rr2) {
            rr2 rr2Var = (rr2) cs2Var;
            PendingIntent pendingIntent = rr2Var.d;
            if (pendingIntent == null) {
                fr2VarC = rr2Var.c(R.drawable.ic_call_decline, R.string.call_notification_hang_up_action, rr2Var.h, R.color.call_notification_decline_color, rr2Var.e);
            } else {
                fr2VarC = rr2Var.c(R.drawable.ic_call_decline, R.string.call_notification_decline_action, rr2Var.h, R.color.call_notification_decline_color, pendingIntent);
            }
            PendingIntent pendingIntent2 = rr2Var.c;
            if (pendingIntent2 == null) {
                fr2VarC2 = null;
            } else {
                boolean z = rr2Var.f;
                fr2VarC2 = rr2Var.c(z ? R.drawable.ic_call_answer_video : R.drawable.ic_call_answer, z ? R.string.call_notification_answer_video_action : R.string.call_notification_answer_action, rr2Var.g, R.color.call_notification_answer_color, pendingIntent2);
            }
            ArrayList arrayList5 = new ArrayList(3);
            arrayList5.add(fr2VarC);
            ArrayList arrayList6 = rr2Var.mBuilder.b;
            if (arrayList6 != null) {
                int size = arrayList6.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList6.get(i3);
                    i3++;
                    fr2 fr2Var = (fr2) obj;
                    fr2Var.getClass();
                    if (!fr2Var.a.getBoolean("key_action_priority") && i2 > 1) {
                        arrayList5.add(fr2Var);
                        i2--;
                    }
                    if (fr2VarC2 != null && i2 == 1) {
                        arrayList5.add(fr2VarC2);
                        i2--;
                    }
                }
            }
            if (fr2VarC2 != null && i2 >= 1) {
                arrayList5.add(fr2VarC2);
            }
            int size2 = arrayList5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList5.get(i4);
                i4++;
                l((fr2) obj2);
            }
        } else {
            ArrayList arrayList7 = mr2Var.b;
            int size3 = arrayList7.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList7.get(i5);
                i5++;
                l((fr2) obj3);
            }
        }
        Bundle bundle2 = mr2Var.r;
        if (bundle2 != null) {
            ((Bundle) this.V).putAll(bundle2);
        }
        int i6 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.T).setShowWhen(mr2Var.j);
        ds2.i((Notification.Builder) this.T, mr2Var.o);
        ds2.g((Notification.Builder) this.T, mr2Var.n);
        ds2.j((Notification.Builder) this.T, null);
        ds2.h((Notification.Builder) this.T, false);
        es2.b((Notification.Builder) this.T, null);
        es2.c((Notification.Builder) this.T, mr2Var.s);
        es2.f((Notification.Builder) this.T, mr2Var.t);
        es2.d((Notification.Builder) this.T, null);
        es2.e((Notification.Builder) this.T, notification.sound, notification.audioAttributes);
        if (i6 < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList3.size());
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj4 = arrayList3.get(i7);
                    i7++;
                    dy2 dy2Var = (dy2) obj4;
                    CharSequence charSequence = dy2Var.a;
                    String str = dy2Var.c;
                    if (str == null) {
                        str = charSequence != null ? "name:" + ((Object) charSequence) : "";
                    }
                    arrayList.add(str);
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    vg vgVar = new vg(arrayList2.size() + arrayList.size());
                    vgVar.addAll(arrayList);
                    vgVar.addAll(arrayList2);
                    arrayList2 = new ArrayList(vgVar);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size5 = arrayList2.size();
            int i8 = 0;
            while (i8 < size5) {
                Object obj5 = arrayList2.get(i8);
                i8++;
                es2.a((Notification.Builder) this.T, (String) obj5);
            }
        }
        if (arrayList4.size() > 0) {
            if (mr2Var.r == null) {
                mr2Var.r = new Bundle();
            }
            Bundle bundle3 = mr2Var.r.getBundle("android.car.EXTENSIONS");
            bundle3 = bundle3 == null ? new Bundle() : bundle3;
            Bundle bundle4 = new Bundle(bundle3);
            Bundle bundle5 = new Bundle();
            for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                String string = Integer.toString(i9);
                fr2 fr2Var2 = (fr2) arrayList4.get(i9);
                Bundle bundle6 = new Bundle();
                IconCompat iconCompatA = fr2Var2.a();
                Bundle bundle7 = fr2Var2.a;
                bundle6.putInt("icon", iconCompatA != null ? iconCompatA.e() : 0);
                bundle6.putCharSequence("title", fr2Var2.g);
                bundle6.putParcelable("actionIntent", fr2Var2.h);
                if (bundle7 != null) {
                    bundle = new Bundle(bundle7);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", fr2Var2.d);
                bundle6.putBundle("extras", bundle);
                qj3[] qj3VarArr = fr2Var2.c;
                if (qj3VarArr == null) {
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[qj3VarArr.length];
                    if (qj3VarArr.length > 0) {
                        qj3 qj3Var = qj3VarArr[0];
                        new Bundle();
                        throw null;
                    }
                }
                bundle6.putParcelableArray("remoteInputs", bundleArr);
                bundle6.putBoolean("showsUserInterface", fr2Var2.e);
                bundle6.putInt("semanticAction", 0);
                bundle5.putBundle(string, bundle6);
            }
            bundle3.putBundle("invisible_actions", bundle5);
            bundle4.putBundle("invisible_actions", bundle5);
            if (mr2Var.r == null) {
                mr2Var.r = new Bundle();
            }
            mr2Var.r.putBundle("android.car.EXTENSIONS", bundle3);
            ((Bundle) this.V).putBundle("android.car.EXTENSIONS", bundle4);
        }
        int i10 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.T).setExtras(mr2Var.r);
        gs2.e((Notification.Builder) this.T, null);
        if (i10 >= 26) {
            hs2.b((Notification.Builder) this.T, mr2Var.v);
            hs2.e((Notification.Builder) this.T, null);
            hs2.f((Notification.Builder) this.T, null);
            hs2.g((Notification.Builder) this.T, 0L);
            hs2.d((Notification.Builder) this.T, 0);
            if (mr2Var.q) {
                hs2.c((Notification.Builder) this.T, mr2Var.p);
            }
            if (TextUtils.isEmpty(mr2Var.u)) {
                i = 0;
            } else {
                i = 0;
                ((Notification.Builder) this.T).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        } else {
            i = 0;
        }
        if (i10 >= 28) {
            int size6 = arrayList3.size();
            int i11 = i;
            while (i11 < size6) {
                Object obj6 = arrayList3.get(i11);
                i11++;
                dy2 dy2Var2 = (dy2) obj6;
                Notification.Builder builder2 = (Notification.Builder) this.T;
                dy2Var2.getClass();
                is2.a(builder2, cy2.b(dy2Var2));
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            js2.a((Notification.Builder) this.T, mr2Var.w);
            js2.b((Notification.Builder) this.T, null);
        }
    }

    public r74(Typeface typeface, el2 el2Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.R = 18;
        this.V = typeface;
        this.S = el2Var;
        this.U = new gl2(1024);
        int iA = el2Var.a(6);
        if (iA != 0) {
            int i5 = iA + el2Var.R;
            i = ((ByteBuffer) el2Var.U).getInt(((ByteBuffer) el2Var.U).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.T = new char[i * 2];
        int iA2 = el2Var.a(6);
        if (iA2 != 0) {
            int i6 = iA2 + el2Var.R;
            i2 = ((ByteBuffer) el2Var.U).getInt(((ByteBuffer) el2Var.U).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            nt4 nt4Var = new nt4(this, i7);
            dl2 dl2VarB = nt4Var.b();
            int iA3 = dl2VarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) dl2VarB.U).getInt(iA3 + dl2VarB.R) : 0, (char[]) this.T, i7 * 2);
            dl2 dl2VarB2 = nt4Var.b();
            int iA4 = dl2VarB2.a(16);
            if (iA4 != 0) {
                int i8 = iA4 + dl2VarB2.R;
                i3 = ((ByteBuffer) dl2VarB2.U).getInt(((ByteBuffer) dl2VarB2.U).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            n26.a("invalid metadata codepoint length", i3 > 0);
            gl2 gl2Var = (gl2) this.U;
            dl2 dl2VarB3 = nt4Var.b();
            int iA5 = dl2VarB3.a(16);
            if (iA5 != 0) {
                int i9 = iA5 + dl2VarB3.R;
                i4 = ((ByteBuffer) dl2VarB3.U).getInt(((ByteBuffer) dl2VarB3.U).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            gl2Var.a(nt4Var, 0, i4 - 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0074  */
    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:41:0x011b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0151  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:16:0x0074, please report this as an issue */
    public r74(ls1 ls1Var, Size size, boolean z) {
        int iIntValue;
        int i;
        boolean z2;
        u40 u40Var;
        r40 r40Var;
        zs1 zs1Var;
        List<m10> listAsList;
        ArrayList arrayList;
        boolean z3;
        this.R = 17;
        a96.a();
        this.S = ls1Var;
        c10 c10Var = (c10) ls1Var.b(xv4.I, null);
        if (c10Var != null) {
            m40 m40Var = new m40();
            c10Var.a(ls1Var, m40Var);
            m40Var.d();
            char c = 0;
            k65 k65Var = new k65(5, c);
            this.T = k65Var;
            Executor executor = (Executor) ls1Var.b(iw1.x, a66.c());
            Objects.requireNonNull(executor);
            ea eaVar = new ea(executor);
            this.U = eaVar;
            int iP = ls1Var.p();
            Integer num = (Integer) ls1Var.b(ls1.U, null);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                Integer num2 = (Integer) ls1Var.b(ss1.l, null);
                if (num2 == null || num2.intValue() != 4101) {
                    iIntValue = 256;
                } else {
                    i = 4101;
                }
                if (ls1Var.b(ls1.W, null) == null) {
                    s01 s01Var = new s01();
                    s01 s01Var2 = new s01();
                    nl nlVar = new nl(size, iP, i, z, s01Var, s01Var2);
                    this.V = nlVar;
                    z3 = true;
                    if (((nl) k65Var.T) == null || ((m40) k65Var.S) != null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    n26.f("CaptureNode does not support recreation yet.", z2);
                    k65Var.T = nlVar;
                    u40Var = new u40(k65Var, c);
                    if (!z) {
                        bl2 bl2Var = new bl2(size.getWidth(), size.getHeight(), iP, 4);
                        listAsList = Arrays.asList(u40Var, bl2Var.S);
                        if (!listAsList.isEmpty()) {
                            if (listAsList.size() == 1) {
                            } else {
                                arrayList = new ArrayList();
                                for (m10 m10Var : listAsList) {
                                    if (!(m10Var instanceof o10)) {
                                        arrayList.add(m10Var);
                                    }
                                }
                            }
                        }
                        r40Var = new r40(k65Var, c);
                        zs1Var = bl2Var;
                    } else {
                        qd1 qd1Var = new qd1(xv1.h(size.getWidth(), size.getHeight(), iP, 4), 16);
                        r40Var = new r40(k65Var, z3 ? 1 : 0);
                        zs1Var = qd1Var;
                    }
                    Surface surface = zs1Var.getSurface();
                    Objects.requireNonNull(surface);
                    n26.f("The surface is already set.", nlVar.a == null);
                    nlVar.a = new it1(surface, size, iP);
                    k65Var.S = new m40(zs1Var);
                    zs1Var.E(new i2(k65Var), a66.d());
                    s01Var.b = r40Var;
                    s01Var2.b = new s40(k65Var, c);
                    return;
                }
                throw new ClassCastException();
            }
            i = iIntValue;
            if (ls1Var.b(ls1.W, null) == null) {
                s01 s01Var3 = new s01();
                s01 s01Var4 = new s01();
                nl nlVar2 = new nl(size, iP, i, z, s01Var3, s01Var4);
                this.V = nlVar2;
                z3 = true;
                if (((nl) k65Var.T) == null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                n26.f("CaptureNode does not support recreation yet.", z2);
                k65Var.T = nlVar2;
                u40Var = new u40(k65Var, c);
                if (!z) {
                    bl2 bl2Var2 = new bl2(size.getWidth(), size.getHeight(), iP, 4);
                    listAsList = Arrays.asList(u40Var, bl2Var2.S);
                    if (!listAsList.isEmpty()) {
                        if (listAsList.size() == 1) {
                        } else {
                            arrayList = new ArrayList();
                            while (r13.hasNext()) {
                                if (!(m10Var instanceof o10)) {
                                    arrayList.add(m10Var);
                                }
                            }
                        }
                    }
                    r40Var = new r40(k65Var, c);
                    zs1Var = bl2Var2;
                } else {
                    qd1 qd1Var2 = new qd1(xv1.h(size.getWidth(), size.getHeight(), iP, 4), 16);
                    r40Var = new r40(k65Var, z3 ? 1 : 0);
                    zs1Var = qd1Var2;
                }
                Surface surface2 = zs1Var.getSurface();
                Objects.requireNonNull(surface2);
                n26.f("The surface is already set.", nlVar2.a == null);
                nlVar2.a = new it1(surface2, size, iP);
                k65Var.S = new m40(zs1Var);
                zs1Var.E(new i2(k65Var), a66.d());
                s01Var3.b = r40Var;
                s01Var4.b = new s40(k65Var, c);
                return;
            }
            throw new ClassCastException();
        }
        throw new IllegalStateException("Implementation is missing option unpacker for " + ((String) ls1Var.b(c94.C, ls1Var.toString())));
    }

    public r74(ArrayList arrayList, CountDownLatch countDownLatch, yw0 yw0Var, String str, ArrayList arrayList2) {
        this.R = 15;
        this.S = arrayList;
        this.T = countDownLatch;
        this.U = str;
        this.V = arrayList2;
    }

    public r74(Context context, ActionMode.Callback callback) {
        this.R = 23;
        this.T = context;
        this.S = callback;
        this.U = new ArrayList();
        this.V = new vv3();
    }

    public r74(lf0 lf0Var, Object obj) {
        this.R = 10;
        this.V = lf0Var;
        this.T = lf0Var.createEventDispatcher(null);
        this.U = lf0Var.createDrmEventDispatcher(null);
        this.S = obj;
    }

    public r74(bj4 bj4Var, boolean[] zArr) {
        this.R = 20;
        this.S = bj4Var;
        this.T = zArr;
        int i = bj4Var.a;
        this.U = new boolean[i];
        this.V = new boolean[i];
    }
}
