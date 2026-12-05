package defpackage;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ud1 {
    public q5 A;
    public q5 B;
    public q5 C;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public yd1 M;
    public boolean b;
    public ArrayList d;
    public ArrayList e;
    public hu2 g;
    public final ld1 o;
    public final ld1 p;
    public final ld1 q;
    public final ld1 r;
    public gd1 u;
    public ac6 v;
    public ed1 w;
    public ed1 x;
    public final ArrayList a = new ArrayList();
    public final r74 c = new r74(16);
    public final jd1 f = new jd1(this);
    public final p h = new p(this);
    public final AtomicInteger i = new AtomicInteger();
    public final Map j = Collections.synchronizedMap(new HashMap());
    public final Map k = Collections.synchronizedMap(new HashMap());
    public final Map l = Collections.synchronizedMap(new HashMap());
    public final k65 m = new k65(this);
    public final CopyOnWriteArrayList n = new CopyOnWriteArrayList();
    public final nd1 s = new nd1(this);
    public int t = -1;
    public final od1 y = new od1(this);
    public final im0 z = new im0(10);
    public ArrayDeque D = new ArrayDeque();
    public final s4 N = new s4(this, 9);

    /* JADX WARN: Type inference failed for: r0v13, types: [ld1] */
    /* JADX WARN: Type inference failed for: r0v14, types: [ld1] */
    /* JADX WARN: Type inference failed for: r0v15, types: [ld1] */
    /* JADX WARN: Type inference failed for: r0v16, types: [ld1] */
    public ud1() {
        final int i = 0;
        this.o = new si0(this) { // from class: ld1
            public final /* synthetic */ ud1 b;

            {
                this.b = this;
            }

            @Override // defpackage.si0
            public final void accept(Object obj) {
                switch (i) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        ud1 ud1Var = this.b;
                        if (ud1Var.H()) {
                            ud1Var.h(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        ud1 ud1Var2 = this.b;
                        if (ud1Var2.H() && num.intValue() == 80) {
                            ud1Var2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        sn2 sn2Var = (sn2) obj;
                        ud1 ud1Var3 = this.b;
                        if (ud1Var3.H()) {
                            boolean z = sn2Var.a;
                            ud1Var3.n(false);
                        }
                        break;
                    default:
                        oy2 oy2Var = (oy2) obj;
                        ud1 ud1Var4 = this.b;
                        if (ud1Var4.H()) {
                            boolean z2 = oy2Var.a;
                            ud1Var4.s(false);
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        this.p = new si0(this) { // from class: ld1
            public final /* synthetic */ ud1 b;

            {
                this.b = this;
            }

            @Override // defpackage.si0
            public final void accept(Object obj) {
                switch (i2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        ud1 ud1Var = this.b;
                        if (ud1Var.H()) {
                            ud1Var.h(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        ud1 ud1Var2 = this.b;
                        if (ud1Var2.H() && num.intValue() == 80) {
                            ud1Var2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        sn2 sn2Var = (sn2) obj;
                        ud1 ud1Var3 = this.b;
                        if (ud1Var3.H()) {
                            boolean z = sn2Var.a;
                            ud1Var3.n(false);
                        }
                        break;
                    default:
                        oy2 oy2Var = (oy2) obj;
                        ud1 ud1Var4 = this.b;
                        if (ud1Var4.H()) {
                            boolean z2 = oy2Var.a;
                            ud1Var4.s(false);
                        }
                        break;
                }
            }
        };
        final int i3 = 2;
        this.q = new si0(this) { // from class: ld1
            public final /* synthetic */ ud1 b;

            {
                this.b = this;
            }

            @Override // defpackage.si0
            public final void accept(Object obj) {
                switch (i3) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        ud1 ud1Var = this.b;
                        if (ud1Var.H()) {
                            ud1Var.h(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        ud1 ud1Var2 = this.b;
                        if (ud1Var2.H() && num.intValue() == 80) {
                            ud1Var2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        sn2 sn2Var = (sn2) obj;
                        ud1 ud1Var3 = this.b;
                        if (ud1Var3.H()) {
                            boolean z = sn2Var.a;
                            ud1Var3.n(false);
                        }
                        break;
                    default:
                        oy2 oy2Var = (oy2) obj;
                        ud1 ud1Var4 = this.b;
                        if (ud1Var4.H()) {
                            boolean z2 = oy2Var.a;
                            ud1Var4.s(false);
                        }
                        break;
                }
            }
        };
        final int i4 = 3;
        this.r = new si0(this) { // from class: ld1
            public final /* synthetic */ ud1 b;

            {
                this.b = this;
            }

            @Override // defpackage.si0
            public final void accept(Object obj) {
                switch (i4) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        ud1 ud1Var = this.b;
                        if (ud1Var.H()) {
                            ud1Var.h(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        ud1 ud1Var2 = this.b;
                        if (ud1Var2.H() && num.intValue() == 80) {
                            ud1Var2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        sn2 sn2Var = (sn2) obj;
                        ud1 ud1Var3 = this.b;
                        if (ud1Var3.H()) {
                            boolean z = sn2Var.a;
                            ud1Var3.n(false);
                        }
                        break;
                    default:
                        oy2 oy2Var = (oy2) obj;
                        ud1 ud1Var4 = this.b;
                        if (ud1Var4.H()) {
                            boolean z2 = oy2Var.a;
                            ud1Var4.s(false);
                        }
                        break;
                }
            }
        };
    }

    public static boolean F(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean G(ed1 ed1Var) {
        ed1Var.getClass();
        ArrayList arrayListO = ed1Var.k0.c.O();
        int size = arrayListO.size();
        boolean zG = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayListO.get(i);
            i++;
            ed1 ed1Var2 = (ed1) obj;
            if (ed1Var2 != null) {
                zG = G(ed1Var2);
            }
            if (zG) {
                return true;
            }
        }
        return false;
    }

    public static boolean I(ed1 ed1Var) {
        if (ed1Var == null) {
            return true;
        }
        if (ed1Var.s0) {
            return ed1Var.i0 == null || I(ed1Var.l0);
        }
        return false;
    }

    public static boolean J(ed1 ed1Var) {
        if (ed1Var == null) {
            return true;
        }
        ud1 ud1Var = ed1Var.i0;
        return ed1Var.equals(ud1Var.x) && J(ud1Var.w);
    }

    public final ed1 A(int i) {
        r74 r74Var = this.c;
        ArrayList arrayList = (ArrayList) r74Var.S;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ed1 ed1Var = (ed1) arrayList.get(size);
            if (ed1Var != null && ed1Var.m0 == i) {
                return ed1Var;
            }
        }
        for (ce1 ce1Var : ((HashMap) r74Var.T).values()) {
            if (ce1Var != null) {
                ed1 ed1Var2 = ce1Var.c;
                if (ed1Var2.m0 == i) {
                    return ed1Var2;
                }
            }
        }
        return null;
    }

    public final ed1 B(String str) {
        r74 r74Var = this.c;
        ArrayList arrayList = (ArrayList) r74Var.S;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ed1 ed1Var = (ed1) arrayList.get(size);
            if (ed1Var != null && str.equals(ed1Var.o0)) {
                return ed1Var;
            }
        }
        for (ce1 ce1Var : ((HashMap) r74Var.T).values()) {
            if (ce1Var != null) {
                ed1 ed1Var2 = ce1Var.c;
                if (str.equals(ed1Var2.o0)) {
                    return ed1Var2;
                }
            }
        }
        return null;
    }

    public final ViewGroup C(ed1 ed1Var) {
        ViewGroup viewGroup = ed1Var.u0;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (ed1Var.n0 <= 0 || !this.v.g()) {
            return null;
        }
        View viewF = this.v.f(ed1Var.n0);
        if (viewF instanceof ViewGroup) {
            return (ViewGroup) viewF;
        }
        return null;
    }

    public final od1 D() {
        ed1 ed1Var = this.w;
        return ed1Var != null ? ed1Var.i0.D() : this.y;
    }

    public final im0 E() {
        ed1 ed1Var = this.w;
        return ed1Var != null ? ed1Var.i0.E() : this.z;
    }

    public final boolean H() {
        ed1 ed1Var = this.w;
        if (ed1Var == null) {
            return true;
        }
        return ed1Var.m() && this.w.j().H();
    }

    public final void K(int i, boolean z) {
        gd1 gd1Var;
        if (this.u == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.t) {
            this.t = i;
            r74 r74Var = this.c;
            HashMap map = (HashMap) r74Var.T;
            ArrayList arrayList = (ArrayList) r74Var.S;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ce1 ce1Var = (ce1) map.get(((ed1) obj).V);
                if (ce1Var != null) {
                    ce1Var.k();
                }
            }
            for (ce1 ce1Var2 : map.values()) {
                if (ce1Var2 != null) {
                    ce1Var2.k();
                    ed1 ed1Var = ce1Var2.c;
                    if (ed1Var.c0 && !ed1Var.o()) {
                        r74Var.f0(ce1Var2);
                    }
                }
            }
            Y();
            if (this.E && (gd1Var = this.u) != null && this.t == 7) {
                gd1Var.V.invalidateOptionsMenu();
                this.E = false;
            }
        }
    }

    public final void L() {
        if (this.u == null) {
            return;
        }
        this.F = false;
        this.G = false;
        this.M.g = false;
        for (ed1 ed1Var : this.c.T()) {
            if (ed1Var != null) {
                ed1Var.k0.L();
            }
        }
    }

    public final boolean M() {
        return N(-1, 0);
    }

    public final boolean N(int i, int i2) {
        y(false);
        x(true);
        ed1 ed1Var = this.x;
        if (ed1Var != null && i < 0 && ed1Var.g().M()) {
            return true;
        }
        boolean zO = O(this.J, this.K, i, i2);
        if (zO) {
            this.b = true;
            try {
                Q(this.J, this.K);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        a0();
        if (this.I) {
            this.I = false;
            Y();
        }
        ((HashMap) this.c.T).values().removeAll(Collections.singleton(null));
        return zO;
    }

    public final boolean O(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        ArrayList arrayList3 = this.d;
        int size = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i < 0) {
                size = z ? 0 : this.d.size() - 1;
            } else {
                int size2 = this.d.size() - 1;
                while (size2 >= 0) {
                    ln lnVar = (ln) this.d.get(size2);
                    if (i >= 0 && i == lnVar.t) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z) {
                    size = size2;
                    while (size > 0) {
                        ln lnVar2 = (ln) this.d.get(size - 1);
                        if (i < 0 || i != lnVar2.t) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.d.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.d.size() - 1; size3 >= size; size3--) {
            arrayList.add((ln) this.d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void P(ed1 ed1Var) {
        if (F(2)) {
            Objects.toString(ed1Var);
        }
        boolean zO = ed1Var.o();
        if (ed1Var.q0 && zO) {
            return;
        }
        r74 r74Var = this.c;
        synchronized (((ArrayList) r74Var.S)) {
            ((ArrayList) r74Var.S).remove(ed1Var);
        }
        ed1Var.b0 = false;
        if (G(ed1Var)) {
            this.E = true;
        }
        ed1Var.c0 = true;
        X(ed1Var);
    }

    public final void Q(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((ln) arrayList.get(i)).q) {
                if (i2 != i) {
                    z(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((ln) arrayList.get(i2)).q) {
                        i2++;
                    }
                }
                z(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            z(arrayList, arrayList2, i2, size);
        }
    }

    public final void R(Parcelable parcelable) {
        k65 k65Var;
        int i;
        int i2;
        ce1 ce1Var;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.u.S.getClassLoader());
                this.k.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.u.S.getClassLoader());
                arrayList.add((be1) bundle.getParcelable("state"));
            }
        }
        r74 r74Var = this.c;
        HashMap map = (HashMap) r74Var.U;
        HashMap map2 = (HashMap) r74Var.T;
        map.clear();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            be1 be1Var = (be1) obj;
            map.put(be1Var.S, be1Var);
        }
        wd1 wd1Var = (wd1) bundle3.getParcelable("state");
        if (wd1Var == null) {
            return;
        }
        map2.clear();
        ArrayList arrayList2 = wd1Var.R;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (true) {
            k65Var = this.m;
            i = 2;
            if (i4 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i4);
            i4++;
            be1 be1Var2 = (be1) ((HashMap) r74Var.U).remove((String) obj2);
            if (be1Var2 != null) {
                ed1 ed1Var = (ed1) this.M.b.get(be1Var2.S);
                if (ed1Var != null) {
                    if (F(2)) {
                        ed1Var.toString();
                    }
                    ce1Var = new ce1(k65Var, r74Var, ed1Var, be1Var2);
                } else {
                    ce1Var = new ce1(this.m, this.c, this.u.S.getClassLoader(), D(), be1Var2);
                }
                ed1 ed1Var2 = ce1Var.c;
                ed1Var2.i0 = this;
                if (F(2)) {
                    ed1Var2.toString();
                }
                ce1Var.m(this.u.S.getClassLoader());
                r74Var.e0(ce1Var);
                ce1Var.e = this.t;
            }
        }
        yd1 yd1Var = this.M;
        yd1Var.getClass();
        ArrayList arrayList3 = new ArrayList(yd1Var.b.values());
        int size3 = arrayList3.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList3.get(i5);
            i5++;
            ed1 ed1Var3 = (ed1) obj3;
            if (map2.get(ed1Var3.V) == null) {
                if (F(2)) {
                    ed1Var3.toString();
                    Objects.toString(wd1Var.R);
                }
                this.M.d(ed1Var3);
                ed1Var3.i0 = this;
                ce1 ce1Var2 = new ce1(k65Var, r74Var, ed1Var3);
                ce1Var2.e = 1;
                ce1Var2.k();
                ed1Var3.c0 = true;
                ce1Var2.k();
            }
        }
        ArrayList arrayList4 = wd1Var.S;
        ((ArrayList) r74Var.S).clear();
        if (arrayList4 != null) {
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                String str3 = (String) obj4;
                ed1 ed1VarG = r74Var.G(str3);
                if (ed1VarG == null) {
                    throw new IllegalStateException(cd2.p("No instantiated fragment for (", str3, ")"));
                }
                if (F(2)) {
                    ed1VarG.toString();
                }
                r74Var.t(ed1VarG);
            }
        }
        if (wd1Var.T != null) {
            this.d = new ArrayList(wd1Var.T.length);
            int i7 = 0;
            while (true) {
                mn[] mnVarArr = wd1Var.T;
                if (i7 >= mnVarArr.length) {
                    break;
                }
                mn mnVar = mnVarArr[i7];
                ArrayList arrayList5 = mnVar.S;
                ln lnVar = new ln(this);
                int[] iArr = mnVar.R;
                int i8 = 0;
                int i9 = 0;
                while (i8 < iArr.length) {
                    fe1 fe1Var = new fe1();
                    int i10 = i8 + 1;
                    fe1Var.a = iArr[i8];
                    if (F(i)) {
                        Objects.toString(lnVar);
                        int i11 = iArr[i10];
                    }
                    int i12 = i;
                    fe1Var.h = r22.values()[mnVar.T[i9]];
                    fe1Var.i = r22.values()[mnVar.U[i9]];
                    int i13 = i8 + 2;
                    fe1Var.c = iArr[i10] != 0;
                    int i14 = iArr[i13];
                    fe1Var.d = i14;
                    int i15 = iArr[i8 + 3];
                    fe1Var.e = i15;
                    int i16 = i8 + 5;
                    int i17 = iArr[i8 + 4];
                    fe1Var.f = i17;
                    i8 += 6;
                    int i18 = iArr[i16];
                    fe1Var.g = i18;
                    lnVar.d = i14;
                    lnVar.e = i15;
                    lnVar.f = i17;
                    lnVar.g = i18;
                    lnVar.b(fe1Var);
                    i9++;
                    i = i12;
                }
                int i19 = i;
                lnVar.h = mnVar.V;
                lnVar.j = mnVar.W;
                lnVar.i = true;
                lnVar.k = mnVar.Y;
                lnVar.l = mnVar.Z;
                lnVar.m = mnVar.a0;
                lnVar.n = mnVar.b0;
                lnVar.o = mnVar.c0;
                lnVar.p = mnVar.d0;
                lnVar.q = mnVar.e0;
                lnVar.t = mnVar.X;
                for (int i20 = 0; i20 < arrayList5.size(); i20++) {
                    String str4 = (String) arrayList5.get(i20);
                    if (str4 != null) {
                        ((fe1) lnVar.c.get(i20)).b = r74Var.G(str4);
                    }
                }
                lnVar.c(1);
                if (F(i19)) {
                    lnVar.toString();
                    PrintWriter printWriter = new PrintWriter(new y62());
                    lnVar.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(lnVar);
                i7++;
                i = i19;
            }
            i2 = 0;
        } else {
            i2 = 0;
            this.d = null;
        }
        this.i.set(wd1Var.U);
        String str5 = wd1Var.V;
        if (str5 != null) {
            ed1 ed1VarG2 = r74Var.G(str5);
            this.x = ed1VarG2;
            r(ed1VarG2);
        }
        ArrayList arrayList6 = wd1Var.W;
        if (arrayList6 != null) {
            for (int i21 = i2; i21 < arrayList6.size(); i21++) {
                this.j.put((String) arrayList6.get(i21), (nn) wd1Var.X.get(i21));
            }
        }
        this.D = new ArrayDeque(wd1Var.Y);
    }

    public final Bundle S() {
        int i;
        ArrayList arrayList;
        mn[] mnVarArr;
        int size;
        Bundle bundle = new Bundle();
        Iterator it = e().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            es0 es0Var = (es0) it.next();
            if (es0Var.e) {
                F(2);
                es0Var.e = false;
                es0Var.c();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((es0) it2.next()).e();
        }
        y(true);
        this.F = true;
        this.M.g = true;
        r74 r74Var = this.c;
        r74Var.getClass();
        HashMap map = (HashMap) r74Var.T;
        ArrayList arrayList2 = new ArrayList(map.size());
        Iterator it3 = map.values().iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            ce1 ce1Var = (ce1) it3.next();
            if (ce1Var != null) {
                ed1 ed1Var = ce1Var.c;
                be1 be1Var = new be1(ed1Var);
                if (ed1Var.R <= -1 || be1Var.d0 != null) {
                    be1Var.d0 = ed1Var.S;
                } else {
                    Bundle bundle2 = new Bundle();
                    ed1Var.y(bundle2);
                    ed1Var.G0.k(bundle2);
                    bundle2.putParcelable("android:support:fragments", ed1Var.k0.S());
                    ce1Var.a.v(false);
                    Bundle bundle3 = bundle2.isEmpty() ? null : bundle2;
                    if (ed1Var.v0 != null) {
                        ce1Var.o();
                    }
                    if (ed1Var.T != null) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putSparseParcelableArray("android:view_state", ed1Var.T);
                    }
                    if (ed1Var.U != null) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putBundle("android:view_registry_state", ed1Var.U);
                    }
                    if (!ed1Var.x0) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putBoolean("android:user_visible_hint", ed1Var.x0);
                    }
                    be1Var.d0 = bundle3;
                    if (ed1Var.Y != null) {
                        if (bundle3 == null) {
                            be1Var.d0 = new Bundle();
                        }
                        be1Var.d0.putString("android:target_state", ed1Var.Y);
                        int i2 = ed1Var.Z;
                        if (i2 != 0) {
                            be1Var.d0.putInt("android:target_req_state", i2);
                        }
                    }
                }
                arrayList2.add(ed1Var.V);
                if (F(2)) {
                    ed1Var.toString();
                    Objects.toString(ed1Var.S);
                }
            }
        }
        r74 r74Var2 = this.c;
        r74Var2.getClass();
        ArrayList arrayList3 = new ArrayList(((HashMap) r74Var2.U).values());
        if (arrayList3.isEmpty()) {
            F(2);
            return bundle;
        }
        r74 r74Var3 = this.c;
        synchronized (((ArrayList) r74Var3.S)) {
            try {
                if (((ArrayList) r74Var3.S).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) r74Var3.S).size());
                    ArrayList arrayList4 = (ArrayList) r74Var3.S;
                    int size2 = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj = arrayList4.get(i3);
                        i3++;
                        ed1 ed1Var2 = (ed1) obj;
                        arrayList.add(ed1Var2.V);
                        if (F(2)) {
                            ed1Var2.toString();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList5 = this.d;
        if (arrayList5 == null || (size = arrayList5.size()) <= 0) {
            mnVarArr = null;
        } else {
            mnVarArr = new mn[size];
            for (int i4 = 0; i4 < size; i4++) {
                mnVarArr[i4] = new mn((ln) this.d.get(i4));
                if (F(2)) {
                    Objects.toString(this.d.get(i4));
                }
            }
        }
        wd1 wd1Var = new wd1();
        wd1Var.V = null;
        ArrayList arrayList6 = new ArrayList();
        wd1Var.W = arrayList6;
        ArrayList arrayList7 = new ArrayList();
        wd1Var.X = arrayList7;
        wd1Var.R = arrayList2;
        wd1Var.S = arrayList;
        wd1Var.T = mnVarArr;
        wd1Var.U = this.i.get();
        ed1 ed1Var3 = this.x;
        if (ed1Var3 != null) {
            wd1Var.V = ed1Var3.V;
        }
        arrayList6.addAll(this.j.keySet());
        arrayList7.addAll(this.j.values());
        wd1Var.Y = new ArrayList(this.D);
        bundle.putParcelable("state", wd1Var);
        for (String str : this.k.keySet()) {
            bundle.putBundle(t00.z("result_", str), (Bundle) this.k.get(str));
        }
        int size3 = arrayList3.size();
        while (i < size3) {
            Object obj2 = arrayList3.get(i);
            i++;
            be1 be1Var2 = (be1) obj2;
            Bundle bundle4 = new Bundle();
            bundle4.putParcelable("state", be1Var2);
            bundle.putBundle("fragment_" + be1Var2.S, bundle4);
        }
        return bundle;
    }

    public final void T() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.u.T.removeCallbacks(this.N);
                    this.u.T.post(this.N);
                    a0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void U(ed1 ed1Var, boolean z) {
        ViewGroup viewGroupC = C(ed1Var);
        if (viewGroupC == null || !(viewGroupC instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupC).setDrawDisappearingViewsLast(!z);
    }

    public final void V(ed1 ed1Var, r22 r22Var) {
        if (ed1Var.equals(this.c.G(ed1Var.V)) && (ed1Var.j0 == null || ed1Var.i0 == this)) {
            ed1Var.C0 = r22Var;
            return;
        }
        throw new IllegalArgumentException("Fragment " + ed1Var + " is not an active fragment of FragmentManager " + this);
    }

    public final void W(ed1 ed1Var) {
        if (ed1Var != null) {
            if (!ed1Var.equals(this.c.G(ed1Var.V)) || (ed1Var.j0 != null && ed1Var.i0 != this)) {
                throw new IllegalArgumentException("Fragment " + ed1Var + " is not an active fragment of FragmentManager " + this);
            }
        }
        ed1 ed1Var2 = this.x;
        this.x = ed1Var;
        r(ed1Var2);
        r(this.x);
    }

    public final void X(ed1 ed1Var) {
        ViewGroup viewGroupC = C(ed1Var);
        if (viewGroupC != null) {
            dd1 dd1Var = ed1Var.y0;
            if ((dd1Var == null ? 0 : dd1Var.e) + (dd1Var == null ? 0 : dd1Var.d) + (dd1Var == null ? 0 : dd1Var.c) + (dd1Var == null ? 0 : dd1Var.b) > 0) {
                if (viewGroupC.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupC.setTag(R.id.visible_removing_fragment_view_tag, ed1Var);
                }
                ed1 ed1Var2 = (ed1) viewGroupC.getTag(R.id.visible_removing_fragment_view_tag);
                dd1 dd1Var2 = ed1Var.y0;
                boolean z = dd1Var2 != null ? dd1Var2.a : false;
                if (ed1Var2.y0 == null) {
                    return;
                }
                ed1Var2.f().a = z;
            }
        }
    }

    public final void Y() {
        ArrayList arrayListN = this.c.N();
        int size = arrayListN.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListN.get(i);
            i++;
            ce1 ce1Var = (ce1) obj;
            ed1 ed1Var = ce1Var.c;
            if (ed1Var.w0) {
                if (this.b) {
                    this.I = true;
                } else {
                    ed1Var.w0 = false;
                    ce1Var.k();
                }
            }
        }
    }

    public final void Z(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new y62());
        gd1 gd1Var = this.u;
        if (gd1Var == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            gd1Var.V.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final ce1 a(ed1 ed1Var) {
        String str = ed1Var.B0;
        if (str != null) {
            ee1.b(ed1Var, str);
        }
        if (F(2)) {
            ed1Var.toString();
        }
        ce1 ce1VarF = f(ed1Var);
        ed1Var.i0 = this;
        r74 r74Var = this.c;
        r74Var.e0(ce1VarF);
        if (!ed1Var.q0) {
            r74Var.t(ed1Var);
            ed1Var.c0 = false;
            if (ed1Var.v0 == null) {
                ed1Var.z0 = false;
            }
            if (G(ed1Var)) {
                this.E = true;
            }
        }
        return ce1VarF;
    }

    public final void a0() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    this.h.c(true);
                    return;
                }
                p pVar = this.h;
                ArrayList arrayList = this.d;
                pVar.c((arrayList != null ? arrayList.size() : 0) > 0 && J(this.w));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(gd1 gd1Var, ac6 ac6Var, ed1 ed1Var) {
        if (this.u != null) {
            throw new IllegalStateException("Already attached");
        }
        this.u = gd1Var;
        this.v = ac6Var;
        this.w = ed1Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.n;
        if (ed1Var != null) {
            copyOnWriteArrayList.add(new pd1(ed1Var));
        } else if (gd1Var != null) {
            copyOnWriteArrayList.add(gd1Var);
        }
        if (this.w != null) {
            a0();
        }
        if (gd1Var != null) {
            hu2 hu2VarI = gd1Var.V.i();
            this.g = hu2VarI;
            hu2VarI.a(ed1Var != null ? ed1Var : gd1Var, this.h);
        }
        if (ed1Var != null) {
            yd1 yd1Var = ed1Var.i0.M;
            HashMap map = yd1Var.c;
            yd1 yd1Var2 = (yd1) map.get(ed1Var.V);
            if (yd1Var2 == null) {
                yd1Var2 = new yd1(yd1Var.e);
                map.put(ed1Var.V, yd1Var2);
            }
            this.M = yd1Var2;
        } else if (gd1Var != null) {
            this.M = (yd1) new hn3(gd1Var.V.b(), yd1.h).t(yd1.class);
        } else {
            this.M = new yd1(false);
        }
        yd1 yd1Var3 = this.M;
        yd1Var3.g = this.F || this.G;
        this.c.V = yd1Var3;
        gd1 gd1Var2 = this.u;
        if (gd1Var2 != null && ed1Var == null) {
            t65 t65VarC = gd1Var2.c();
            t65VarC.p("android:support:fragments", new md1((vd1) this, 0));
            Bundle bundleG = t65VarC.g("android:support:fragments");
            if (bundleG != null) {
                R(bundleG);
            }
        }
        gd1 gd1Var3 = this.u;
        if (gd1Var3 != null) {
            ve0 ve0Var = gd1Var3.V.Z;
            String strZ = t00.z("FragmentManager:", ed1Var != null ? sc0.i(new StringBuilder(), ed1Var.V, ":") : "");
            vd1 vd1Var = (vd1) this;
            this.A = ve0Var.c(t00.p(strZ, "StartActivityForResult"), new j5(4), new m35(vd1Var, 29));
            this.B = ve0Var.c(t00.p(strZ, "StartIntentSenderForResult"), new j5(5), new qd1(vd1Var, 0));
            this.C = ve0Var.c(t00.p(strZ, "RequestPermissions"), new j5(2), new b11(vd1Var, 3));
        }
        gd1 gd1Var4 = this.u;
        if (gd1Var4 != null) {
            gd1Var4.V.g(this.o);
        }
        gd1 gd1Var5 = this.u;
        if (gd1Var5 != null) {
            zc zcVar = gd1Var5.V;
            zcVar.getClass();
            ld1 ld1Var = this.p;
            xv1.f(ld1Var, "listener");
            zcVar.b0.add(ld1Var);
        }
        gd1 gd1Var6 = this.u;
        if (gd1Var6 != null) {
            zc zcVar2 = gd1Var6.V;
            zcVar2.getClass();
            ld1 ld1Var2 = this.q;
            xv1.f(ld1Var2, "listener");
            zcVar2.d0.add(ld1Var2);
        }
        gd1 gd1Var7 = this.u;
        if (gd1Var7 != null) {
            zc zcVar3 = gd1Var7.V;
            zcVar3.getClass();
            ld1 ld1Var3 = this.r;
            xv1.f(ld1Var3, "listener");
            zcVar3.e0.add(ld1Var3);
        }
        gd1 gd1Var8 = this.u;
        if (gd1Var8 == null || ed1Var != null) {
            return;
        }
        zc zcVar4 = gd1Var8.V;
        zcVar4.getClass();
        nd1 nd1Var = this.s;
        xv1.f(nd1Var, "provider");
        ah2 ah2Var = zcVar4.T;
        ((CopyOnWriteArrayList) ah2Var.S).add(nd1Var);
        ((Runnable) ah2Var.R).run();
    }

    public final void c(ed1 ed1Var) {
        if (F(2)) {
            Objects.toString(ed1Var);
        }
        if (ed1Var.q0) {
            ed1Var.q0 = false;
            if (ed1Var.b0) {
                return;
            }
            this.c.t(ed1Var);
            if (F(2)) {
                ed1Var.toString();
            }
            if (G(ed1Var)) {
                this.E = true;
            }
        }
    }

    public final void d() {
        this.b = false;
        this.K.clear();
        this.J.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        ArrayList arrayListN = this.c.N();
        int size = arrayListN.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListN.get(i);
            i++;
            ViewGroup viewGroup = ((ce1) obj).c.u0;
            if (viewGroup != null) {
                hashSet.add(es0.f(viewGroup, E()));
            }
        }
        return hashSet;
    }

    public final ce1 f(ed1 ed1Var) {
        String str = ed1Var.V;
        r74 r74Var = this.c;
        ce1 ce1Var = (ce1) ((HashMap) r74Var.T).get(str);
        if (ce1Var != null) {
            return ce1Var;
        }
        ce1 ce1Var2 = new ce1(this.m, r74Var, ed1Var);
        ce1Var2.m(this.u.S.getClassLoader());
        ce1Var2.e = this.t;
        return ce1Var2;
    }

    public final void g(ed1 ed1Var) {
        if (F(2)) {
            Objects.toString(ed1Var);
        }
        if (ed1Var.q0) {
            return;
        }
        ed1Var.q0 = true;
        if (ed1Var.b0) {
            if (F(2)) {
                ed1Var.toString();
            }
            r74 r74Var = this.c;
            synchronized (((ArrayList) r74Var.S)) {
                ((ArrayList) r74Var.S).remove(ed1Var);
            }
            ed1Var.b0 = false;
            if (G(ed1Var)) {
                this.E = true;
            }
            X(ed1Var);
        }
    }

    public final void h(boolean z, Configuration configuration) {
        if (z && this.u != null) {
            Z(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (ed1 ed1Var : this.c.T()) {
            if (ed1Var != null) {
                ed1Var.onConfigurationChanged(configuration);
                if (z) {
                    ed1Var.k0.h(true, configuration);
                }
            }
        }
    }

    public final boolean i() {
        if (this.t >= 1) {
            for (ed1 ed1Var : this.c.T()) {
                if (ed1Var != null) {
                    if (!ed1Var.p0 ? ed1Var.k0.i() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void j() {
        this.F = false;
        this.G = false;
        this.M.g = false;
        u(1);
    }

    public final boolean k() {
        if (this.t < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (ed1 ed1Var : this.c.T()) {
            if (ed1Var != null && I(ed1Var)) {
                if (!ed1Var.p0 ? ed1Var.k0.k() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(ed1Var);
                    z = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                ed1 ed1Var2 = (ed1) this.e.get(i);
                if (arrayList == null || !arrayList.contains(ed1Var2)) {
                    ed1Var2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public final void l() {
        boolean zIsChangingConfigurations = true;
        this.H = true;
        y(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((es0) it.next()).e();
        }
        gd1 gd1Var = this.u;
        r74 r74Var = this.c;
        if (gd1Var != null) {
            zIsChangingConfigurations = ((yd1) r74Var.V).f;
        } else {
            zc zcVar = gd1Var.S;
            if (zcVar != null) {
                zIsChangingConfigurations = true ^ zcVar.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it2 = this.j.values().iterator();
            while (it2.hasNext()) {
                ArrayList arrayList = ((nn) it2.next()).R;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    yd1 yd1Var = (yd1) r74Var.V;
                    yd1Var.getClass();
                    F(3);
                    yd1Var.c((String) obj);
                }
            }
        }
        u(-1);
        gd1 gd1Var2 = this.u;
        if (gd1Var2 != null) {
            zc zcVar2 = gd1Var2.V;
            zcVar2.getClass();
            ld1 ld1Var = this.p;
            xv1.f(ld1Var, "listener");
            zcVar2.b0.remove(ld1Var);
        }
        gd1 gd1Var3 = this.u;
        if (gd1Var3 != null) {
            zc zcVar3 = gd1Var3.V;
            zcVar3.getClass();
            ld1 ld1Var2 = this.o;
            xv1.f(ld1Var2, "listener");
            zcVar3.a0.remove(ld1Var2);
        }
        gd1 gd1Var4 = this.u;
        if (gd1Var4 != null) {
            zc zcVar4 = gd1Var4.V;
            zcVar4.getClass();
            ld1 ld1Var3 = this.q;
            xv1.f(ld1Var3, "listener");
            zcVar4.d0.remove(ld1Var3);
        }
        gd1 gd1Var5 = this.u;
        if (gd1Var5 != null) {
            zc zcVar5 = gd1Var5.V;
            zcVar5.getClass();
            ld1 ld1Var4 = this.r;
            xv1.f(ld1Var4, "listener");
            zcVar5.e0.remove(ld1Var4);
        }
        gd1 gd1Var6 = this.u;
        if (gd1Var6 != null) {
            zc zcVar6 = gd1Var6.V;
            zcVar6.getClass();
            nd1 nd1Var = this.s;
            xv1.f(nd1Var, "provider");
            ah2 ah2Var = zcVar6.T;
            ((CopyOnWriteArrayList) ah2Var.S).remove(nd1Var);
            if (((HashMap) ah2Var.T).remove(nd1Var) != null) {
                throw new ClassCastException();
            }
            ((Runnable) ah2Var.R).run();
        }
        this.u = null;
        this.v = null;
        this.w = null;
        if (this.g != null) {
            this.h.b();
            this.g = null;
        }
        q5 q5Var = this.A;
        if (q5Var != null) {
            q5Var.b();
            this.B.b();
            this.C.b();
        }
    }

    public final void m(boolean z) {
        if (z && this.u != null) {
            Z(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (ed1 ed1Var : this.c.T()) {
            if (ed1Var != null) {
                ed1Var.t0 = true;
                if (z) {
                    ed1Var.k0.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.u != null) {
            Z(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (ed1 ed1Var : this.c.T()) {
            if (ed1Var != null && z) {
                ed1Var.k0.n(true);
            }
        }
    }

    public final void o() {
        ArrayList arrayListO = this.c.O();
        int size = arrayListO.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListO.get(i);
            i++;
            ed1 ed1Var = (ed1) obj;
            if (ed1Var != null) {
                ed1Var.n();
                ed1Var.k0.o();
            }
        }
    }

    public final boolean p() {
        if (this.t >= 1) {
            for (ed1 ed1Var : this.c.T()) {
                if (ed1Var != null) {
                    if (!ed1Var.p0 ? ed1Var.k0.p() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void q() {
        if (this.t < 1) {
            return;
        }
        for (ed1 ed1Var : this.c.T()) {
            if (ed1Var != null && !ed1Var.p0) {
                ed1Var.k0.q();
            }
        }
    }

    public final void r(ed1 ed1Var) {
        if (ed1Var != null) {
            if (ed1Var.equals(this.c.G(ed1Var.V))) {
                ed1Var.i0.getClass();
                boolean zJ = J(ed1Var);
                Boolean bool = ed1Var.a0;
                if (bool == null || bool.booleanValue() != zJ) {
                    ed1Var.a0 = Boolean.valueOf(zJ);
                    vd1 vd1Var = ed1Var.k0;
                    vd1Var.a0();
                    vd1Var.r(vd1Var.x);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.u != null) {
            Z(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (ed1 ed1Var : this.c.T()) {
            if (ed1Var != null && z) {
                ed1Var.k0.s(true);
            }
        }
    }

    public final boolean t() {
        if (this.t < 1) {
            return false;
        }
        boolean z = false;
        for (ed1 ed1Var : this.c.T()) {
            if (ed1Var != null && I(ed1Var)) {
                if (!ed1Var.p0 ? ed1Var.k0.t() : false) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        ed1 ed1Var = this.w;
        if (ed1Var != null) {
            sb.append(ed1Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.w)));
            sb.append("}");
        } else {
            gd1 gd1Var = this.u;
            if (gd1Var != null) {
                sb.append(gd1Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.u)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(int i) {
        try {
            this.b = true;
            for (ce1 ce1Var : ((HashMap) this.c.T).values()) {
                if (ce1Var != null) {
                    ce1Var.e = i;
                }
            }
            K(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((es0) it.next()).e();
            }
            this.b = false;
            y(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2;
        String strP = t00.p(str, "    ");
        r74 r74Var = this.c;
        ArrayList arrayList = (ArrayList) r74Var.S;
        String strP2 = t00.p(str, "    ");
        HashMap map = (HashMap) r74Var.T;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (ce1 ce1Var : map.values()) {
                printWriter.print(str);
                if (ce1Var != null) {
                    ed1 ed1Var = ce1Var.c;
                    printWriter.println(ed1Var);
                    ed1Var.getClass();
                    printWriter.print(strP2);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(ed1Var.m0));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(ed1Var.n0));
                    printWriter.print(" mTag=");
                    printWriter.println(ed1Var.o0);
                    printWriter.print(strP2);
                    printWriter.print("mState=");
                    printWriter.print(ed1Var.R);
                    printWriter.print(" mWho=");
                    printWriter.print(ed1Var.V);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(ed1Var.h0);
                    printWriter.print(strP2);
                    printWriter.print("mAdded=");
                    printWriter.print(ed1Var.b0);
                    printWriter.print(" mRemoving=");
                    printWriter.print(ed1Var.c0);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(ed1Var.d0);
                    printWriter.print(" mInLayout=");
                    printWriter.println(ed1Var.e0);
                    printWriter.print(strP2);
                    printWriter.print("mHidden=");
                    printWriter.print(ed1Var.p0);
                    printWriter.print(" mDetached=");
                    printWriter.print(ed1Var.q0);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(ed1Var.s0);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(strP2);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(ed1Var.r0);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(ed1Var.x0);
                    if (ed1Var.i0 != null) {
                        printWriter.print(strP2);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(ed1Var.i0);
                    }
                    if (ed1Var.j0 != null) {
                        printWriter.print(strP2);
                        printWriter.print("mHost=");
                        printWriter.println(ed1Var.j0);
                    }
                    if (ed1Var.l0 != null) {
                        printWriter.print(strP2);
                        printWriter.print("mParentFragment=");
                        printWriter.println(ed1Var.l0);
                    }
                    if (ed1Var.W != null) {
                        printWriter.print(strP2);
                        printWriter.print("mArguments=");
                        printWriter.println(ed1Var.W);
                    }
                    if (ed1Var.S != null) {
                        printWriter.print(strP2);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(ed1Var.S);
                    }
                    if (ed1Var.T != null) {
                        printWriter.print(strP2);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(ed1Var.T);
                    }
                    if (ed1Var.U != null) {
                        printWriter.print(strP2);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(ed1Var.U);
                    }
                    Object objG = ed1Var.X;
                    if (objG == null) {
                        ud1 ud1Var = ed1Var.i0;
                        objG = (ud1Var == null || (str2 = ed1Var.Y) == null) ? null : ud1Var.c.G(str2);
                    }
                    if (objG != null) {
                        printWriter.print(strP2);
                        printWriter.print("mTarget=");
                        printWriter.print(objG);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(ed1Var.Z);
                    }
                    printWriter.print(strP2);
                    printWriter.print("mPopDirection=");
                    dd1 dd1Var = ed1Var.y0;
                    printWriter.println(dd1Var == null ? false : dd1Var.a);
                    dd1 dd1Var2 = ed1Var.y0;
                    if ((dd1Var2 == null ? 0 : dd1Var2.b) != 0) {
                        printWriter.print(strP2);
                        printWriter.print("getEnterAnim=");
                        dd1 dd1Var3 = ed1Var.y0;
                        printWriter.println(dd1Var3 == null ? 0 : dd1Var3.b);
                    }
                    dd1 dd1Var4 = ed1Var.y0;
                    if ((dd1Var4 == null ? 0 : dd1Var4.c) != 0) {
                        printWriter.print(strP2);
                        printWriter.print("getExitAnim=");
                        dd1 dd1Var5 = ed1Var.y0;
                        printWriter.println(dd1Var5 == null ? 0 : dd1Var5.c);
                    }
                    dd1 dd1Var6 = ed1Var.y0;
                    if ((dd1Var6 == null ? 0 : dd1Var6.d) != 0) {
                        printWriter.print(strP2);
                        printWriter.print("getPopEnterAnim=");
                        dd1 dd1Var7 = ed1Var.y0;
                        printWriter.println(dd1Var7 == null ? 0 : dd1Var7.d);
                    }
                    dd1 dd1Var8 = ed1Var.y0;
                    if ((dd1Var8 == null ? 0 : dd1Var8.e) != 0) {
                        printWriter.print(strP2);
                        printWriter.print("getPopExitAnim=");
                        dd1 dd1Var9 = ed1Var.y0;
                        printWriter.println(dd1Var9 == null ? 0 : dd1Var9.e);
                    }
                    if (ed1Var.u0 != null) {
                        printWriter.print(strP2);
                        printWriter.print("mContainer=");
                        printWriter.println(ed1Var.u0);
                    }
                    if (ed1Var.v0 != null) {
                        printWriter.print(strP2);
                        printWriter.print("mView=");
                        printWriter.println(ed1Var.v0);
                    }
                    if (ed1Var.h() != null) {
                        xx3 xx3Var = ((c62) new hn3(ed1Var.b(), c62.c).t(c62.class)).b;
                        if (xx3Var.T > 0) {
                            printWriter.print(strP2);
                            printWriter.println("Loaders:");
                            if (xx3Var.T > 0) {
                                if (xx3Var.S[0] != null) {
                                    throw new ClassCastException();
                                }
                                printWriter.print(strP2);
                                printWriter.print("  #");
                                printWriter.print(xx3Var.R[0]);
                                printWriter.print(": ");
                                throw null;
                            }
                        }
                    }
                    printWriter.print(strP2);
                    printWriter.println("Child " + ed1Var.k0 + ":");
                    ed1Var.k0.v(t00.p(strP2, "  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                ed1 ed1Var2 = (ed1) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(ed1Var2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                ed1 ed1Var3 = (ed1) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(ed1Var3.toString());
            }
        }
        ArrayList arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                ln lnVar = (ln) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(lnVar.toString());
                lnVar.f(strP, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (sd1) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.u);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.v);
        if (this.w != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.w);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.t);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.F);
        printWriter.print(" mStopped=");
        printWriter.print(this.G);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.H);
        if (this.E) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.E);
        }
    }

    public final void w(sd1 sd1Var, boolean z) {
        if (!z) {
            if (this.u == null) {
                if (!this.H) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (this.F || this.G) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.a) {
            try {
                if (this.u == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(sd1Var);
                    T();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(boolean z) {
        if (this.b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.u == null) {
            if (!this.H) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.u.T.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z && (this.F || this.G)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.J == null) {
            this.J = new ArrayList();
            this.K = new ArrayList();
        }
    }

    public final boolean y(boolean z) {
        boolean zA;
        x(z);
        boolean z2 = false;
        while (true) {
            ArrayList arrayList = this.J;
            ArrayList arrayList2 = this.K;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.a.size();
                        zA = false;
                        for (int i = 0; i < size; i++) {
                            zA |= ((sd1) this.a.get(i)).a(arrayList, arrayList2);
                        }
                        this.a.clear();
                        this.u.T.removeCallbacks(this.N);
                    } catch (Throwable th) {
                        this.a.clear();
                        this.u.T.removeCallbacks(this.N);
                        throw th;
                    }
                }
            }
            if (!zA) {
                break;
            }
            z2 = true;
            this.b = true;
            try {
                Q(this.J, this.K);
                d();
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
        a0();
        if (this.I) {
            this.I = false;
            Y();
        }
        ((HashMap) this.c.T).values().removeAll(Collections.singleton(null));
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0234 A[PHI: r14
  0x0234: PHI (r14v24 int) = (r14v23 int), (r14v25 int) binds: [B:103:0x0224, B:108:0x0230] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x0182  */
    /* JADX WARN: Code duplicated, block: B:65:0x0188  */
    public final void z(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        ViewGroup viewGroup;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        int i5;
        boolean z3;
        int i6;
        r74 r74Var = this.c;
        boolean z4 = ((ln) arrayList.get(i)).q;
        ArrayList arrayList3 = this.L;
        if (arrayList3 == null) {
            this.L = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.L.addAll(r74Var.T());
        ed1 ed1Var = this.x;
        int i7 = i;
        boolean z5 = false;
        while (true) {
            int i8 = 1;
            if (i7 >= i2) {
                boolean z6 = z4;
                this.L.clear();
                if (!z6 && this.t >= 1) {
                    for (int i9 = i; i9 < i2; i9++) {
                        ArrayList arrayList4 = ((ln) arrayList.get(i9)).c;
                        int size = arrayList4.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj = arrayList4.get(i10);
                            i10++;
                            ed1 ed1Var2 = ((fe1) obj).b;
                            if (ed1Var2 != null && ed1Var2.i0 != null) {
                                r74Var.e0(f(ed1Var2));
                            }
                        }
                    }
                }
                for (int i11 = i; i11 < i2; i11++) {
                    ln lnVar = (ln) arrayList.get(i11);
                    if (((Boolean) arrayList2.get(i11)).booleanValue()) {
                        lnVar.c(-1);
                        ud1 ud1Var = lnVar.r;
                        ArrayList arrayList5 = lnVar.c;
                        boolean z7 = true;
                        for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                            fe1 fe1Var = (fe1) arrayList5.get(size2);
                            ed1 ed1Var3 = fe1Var.b;
                            if (ed1Var3 != null) {
                                if (ed1Var3.y0 != null) {
                                    ed1Var3.f().a = z7;
                                }
                                int i12 = lnVar.h;
                                int i13 = 8194;
                                int i14 = 4097;
                                if (i12 != 4097) {
                                    if (i12 != 8194) {
                                        i13 = 4100;
                                        i14 = 8197;
                                        if (i12 != 8197) {
                                            if (i12 == 4099) {
                                                i13 = 4099;
                                            } else if (i12 != 4100) {
                                                i13 = 0;
                                            } else {
                                                i13 = i14;
                                            }
                                        }
                                    } else {
                                        i13 = i14;
                                    }
                                }
                                if (ed1Var3.y0 != null || i13 != 0) {
                                    ed1Var3.f();
                                    ed1Var3.y0.f = i13;
                                }
                                ed1Var3.f();
                                ed1Var3.y0.getClass();
                            }
                            switch (fe1Var.a) {
                                case 1:
                                    ed1Var3.H(fe1Var.d, fe1Var.e, fe1Var.f, fe1Var.g);
                                    z7 = true;
                                    ud1Var.U(ed1Var3, true);
                                    ud1Var.P(ed1Var3);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + fe1Var.a);
                                case 3:
                                    ed1Var3.H(fe1Var.d, fe1Var.e, fe1Var.f, fe1Var.g);
                                    ud1Var.a(ed1Var3);
                                    z7 = true;
                                    break;
                                case 4:
                                    ed1Var3.H(fe1Var.d, fe1Var.e, fe1Var.f, fe1Var.g);
                                    ud1Var.getClass();
                                    if (F(2)) {
                                        Objects.toString(ed1Var3);
                                    }
                                    if (ed1Var3.p0) {
                                        ed1Var3.p0 = false;
                                        ed1Var3.z0 = !ed1Var3.z0;
                                    }
                                    z7 = true;
                                    break;
                                case 5:
                                    ed1Var3.H(fe1Var.d, fe1Var.e, fe1Var.f, fe1Var.g);
                                    ud1Var.U(ed1Var3, true);
                                    if (F(2)) {
                                        Objects.toString(ed1Var3);
                                    }
                                    if (!ed1Var3.p0) {
                                        ed1Var3.p0 = true;
                                        ed1Var3.z0 = !ed1Var3.z0;
                                        ud1Var.X(ed1Var3);
                                    }
                                    z7 = true;
                                    break;
                                case 6:
                                    ed1Var3.H(fe1Var.d, fe1Var.e, fe1Var.f, fe1Var.g);
                                    ud1Var.c(ed1Var3);
                                    z7 = true;
                                    break;
                                case 7:
                                    ed1Var3.H(fe1Var.d, fe1Var.e, fe1Var.f, fe1Var.g);
                                    ud1Var.U(ed1Var3, true);
                                    ud1Var.g(ed1Var3);
                                    z7 = true;
                                    break;
                                case 8:
                                    ud1Var.W(null);
                                    z7 = true;
                                    break;
                                case 9:
                                    ud1Var.W(ed1Var3);
                                    z7 = true;
                                    break;
                                case 10:
                                    ud1Var.V(ed1Var3, fe1Var.h);
                                    z7 = true;
                                    break;
                            }
                        }
                    } else {
                        lnVar.c(1);
                        ud1 ud1Var2 = lnVar.r;
                        ArrayList arrayList6 = lnVar.c;
                        int size3 = arrayList6.size();
                        for (int i15 = 0; i15 < size3; i15++) {
                            fe1 fe1Var2 = (fe1) arrayList6.get(i15);
                            ed1 ed1Var4 = fe1Var2.b;
                            if (ed1Var4 != null) {
                                if (ed1Var4.y0 != null) {
                                    ed1Var4.f().a = false;
                                }
                                int i16 = lnVar.h;
                                if (ed1Var4.y0 != null || i16 != 0) {
                                    ed1Var4.f();
                                    ed1Var4.y0.f = i16;
                                }
                                ed1Var4.f();
                                ed1Var4.y0.getClass();
                            }
                            switch (fe1Var2.a) {
                                case 1:
                                    ed1Var4.H(fe1Var2.d, fe1Var2.e, fe1Var2.f, fe1Var2.g);
                                    ud1Var2.U(ed1Var4, false);
                                    ud1Var2.a(ed1Var4);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + fe1Var2.a);
                                case 3:
                                    ed1Var4.H(fe1Var2.d, fe1Var2.e, fe1Var2.f, fe1Var2.g);
                                    ud1Var2.P(ed1Var4);
                                    break;
                                case 4:
                                    ed1Var4.H(fe1Var2.d, fe1Var2.e, fe1Var2.f, fe1Var2.g);
                                    ud1Var2.getClass();
                                    if (F(2)) {
                                        Objects.toString(ed1Var4);
                                    }
                                    if (!ed1Var4.p0) {
                                        ed1Var4.p0 = true;
                                        ed1Var4.z0 = !ed1Var4.z0;
                                        ud1Var2.X(ed1Var4);
                                    }
                                    break;
                                case 5:
                                    ed1Var4.H(fe1Var2.d, fe1Var2.e, fe1Var2.f, fe1Var2.g);
                                    ud1Var2.U(ed1Var4, false);
                                    if (F(2)) {
                                        Objects.toString(ed1Var4);
                                    }
                                    if (ed1Var4.p0) {
                                        ed1Var4.p0 = false;
                                        ed1Var4.z0 = !ed1Var4.z0;
                                    }
                                    break;
                                case 6:
                                    ed1Var4.H(fe1Var2.d, fe1Var2.e, fe1Var2.f, fe1Var2.g);
                                    ud1Var2.g(ed1Var4);
                                    break;
                                case 7:
                                    ed1Var4.H(fe1Var2.d, fe1Var2.e, fe1Var2.f, fe1Var2.g);
                                    ud1Var2.U(ed1Var4, false);
                                    ud1Var2.c(ed1Var4);
                                    break;
                                case 8:
                                    ud1Var2.W(ed1Var4);
                                    break;
                                case 9:
                                    ud1Var2.W(null);
                                    break;
                                case 10:
                                    ud1Var2.V(ed1Var4, fe1Var2.i);
                                    break;
                            }
                        }
                    }
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
                for (int i17 = i; i17 < i2; i17++) {
                    ln lnVar2 = (ln) arrayList.get(i17);
                    if (zBooleanValue) {
                        for (int size4 = lnVar2.c.size() - 1; size4 >= 0; size4--) {
                            ed1 ed1Var5 = ((fe1) lnVar2.c.get(size4)).b;
                            if (ed1Var5 != null) {
                                f(ed1Var5).k();
                            }
                        }
                    } else {
                        ArrayList arrayList7 = lnVar2.c;
                        int size5 = arrayList7.size();
                        int i18 = 0;
                        while (i18 < size5) {
                            Object obj2 = arrayList7.get(i18);
                            i18++;
                            ed1 ed1Var6 = ((fe1) obj2).b;
                            if (ed1Var6 != null) {
                                f(ed1Var6).k();
                            }
                        }
                    }
                }
                K(this.t, true);
                HashSet<es0> hashSet = new HashSet();
                for (int i19 = i; i19 < i2; i19++) {
                    ArrayList arrayList8 = ((ln) arrayList.get(i19)).c;
                    int size6 = arrayList8.size();
                    int i20 = 0;
                    while (i20 < size6) {
                        Object obj3 = arrayList8.get(i20);
                        i20++;
                        ed1 ed1Var7 = ((fe1) obj3).b;
                        if (ed1Var7 != null && (viewGroup = ed1Var7.u0) != null) {
                            hashSet.add(es0.f(viewGroup, E()));
                        }
                    }
                }
                for (es0 es0Var : hashSet) {
                    es0Var.d = zBooleanValue;
                    synchronized (es0Var.b) {
                        try {
                            es0Var.g();
                            es0Var.e = false;
                            for (int size7 = es0Var.b.size() - 1; size7 >= 0; size7--) {
                                yx3 yx3Var = (yx3) es0Var.b.get(size7);
                                int iC = cd2.c(yx3Var.c.v0);
                                if (yx3Var.a == 2 && iC != 2) {
                                    dd1 dd1Var = yx3Var.c.y0;
                                    es0Var.e = false;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    es0Var.c();
                }
                for (int i21 = i; i21 < i2; i21++) {
                    ln lnVar3 = (ln) arrayList.get(i21);
                    if (((Boolean) arrayList2.get(i21)).booleanValue() && lnVar3.t >= 0) {
                        lnVar3.t = -1;
                    }
                    lnVar3.getClass();
                }
                return;
            }
            ln lnVar4 = (ln) arrayList.get(i7);
            if (((Boolean) arrayList2.get(i7)).booleanValue()) {
                z = z4;
                i3 = i7;
                z2 = z5;
                int i22 = 1;
                ArrayList arrayList9 = this.L;
                ArrayList arrayList10 = lnVar4.c;
                int size8 = arrayList10.size() - 1;
                while (size8 >= 0) {
                    fe1 fe1Var3 = (fe1) arrayList10.get(size8);
                    int i23 = fe1Var3.a;
                    if (i23 == i22) {
                        arrayList9.remove(fe1Var3.b);
                    } else if (i23 != 3) {
                        switch (i23) {
                            case 6:
                                arrayList9.add(fe1Var3.b);
                                break;
                            case 7:
                                arrayList9.remove(fe1Var3.b);
                                break;
                            case 8:
                                ed1Var = null;
                                break;
                            case 9:
                                ed1Var = fe1Var3.b;
                                break;
                            case 10:
                                fe1Var3.i = fe1Var3.h;
                                break;
                        }
                    } else {
                        arrayList9.add(fe1Var3.b);
                    }
                    size8--;
                    i22 = 1;
                }
            } else {
                ArrayList arrayList11 = this.L;
                ArrayList arrayList12 = lnVar4.c;
                int i24 = 0;
                while (i24 < arrayList12.size()) {
                    fe1 fe1Var4 = (fe1) arrayList12.get(i24);
                    int i25 = fe1Var4.a;
                    if (i25 != i8) {
                        if (i25 != 2) {
                            if (i25 == 3 || i25 == 6) {
                                z4 = z4;
                                arrayList11.remove(fe1Var4.b);
                                ed1 ed1Var8 = fe1Var4.b;
                                if (ed1Var8 == ed1Var) {
                                    arrayList12.add(i24, new fe1(9, ed1Var8));
                                    i24++;
                                    i5 = i7;
                                    z3 = z5;
                                    i4 = 1;
                                    ed1Var = null;
                                }
                            } else if (i25 == 7) {
                                i4 = 1;
                            } else if (i25 != 8) {
                                z4 = z4;
                            } else {
                                z4 = z4;
                                arrayList12.add(i24, new fe1(9, ed1Var, 0));
                                fe1Var4.c = true;
                                i24++;
                                ed1Var = fe1Var4.b;
                            }
                            i5 = i7;
                            z3 = z5;
                            i4 = 1;
                        } else {
                            z4 = z4;
                            ed1 ed1Var9 = fe1Var4.b;
                            int i26 = ed1Var9.n0;
                            int size9 = arrayList11.size() - 1;
                            boolean z8 = false;
                            while (size9 >= 0) {
                                int i27 = i7;
                                ed1 ed1Var10 = (ed1) arrayList11.get(size9);
                                boolean z9 = z5;
                                if (ed1Var10.n0 != i26) {
                                    i26 = i26;
                                } else if (ed1Var10 == ed1Var9) {
                                    i26 = i26;
                                    z8 = true;
                                } else {
                                    if (ed1Var10 == ed1Var) {
                                        i6 = 0;
                                        arrayList12.add(i24, new fe1(9, ed1Var10, 0));
                                        i24++;
                                        ed1Var = null;
                                    } else {
                                        i6 = 0;
                                    }
                                    fe1 fe1Var5 = new fe1(3, ed1Var10, i6);
                                    fe1Var5.d = fe1Var4.d;
                                    fe1Var5.f = fe1Var4.f;
                                    fe1Var5.e = fe1Var4.e;
                                    fe1Var5.g = fe1Var4.g;
                                    arrayList12.add(i24, fe1Var5);
                                    arrayList11.remove(ed1Var10);
                                    i24++;
                                    ed1Var = ed1Var;
                                }
                                size9--;
                                i26 = i26;
                                z5 = z9;
                                i7 = i27;
                            }
                            i5 = i7;
                            z3 = z5;
                            i4 = 1;
                            if (z8) {
                                arrayList12.remove(i24);
                                i24--;
                            } else {
                                fe1Var4.a = 1;
                                fe1Var4.c = true;
                                arrayList11.add(ed1Var9);
                            }
                        }
                        i24 += i4;
                        i8 = i4;
                        z4 = z4;
                        z5 = z3;
                        i7 = i5;
                    } else {
                        i4 = i8;
                    }
                    i5 = i7;
                    z3 = z5;
                    arrayList11.add(fe1Var4.b);
                    i24 += i4;
                    i8 = i4;
                    z4 = z4;
                    z5 = z3;
                    i7 = i5;
                }
                z = z4;
                i3 = i7;
                z2 = z5;
            }
            z5 = z2 || lnVar4.i;
            i7 = i3 + 1;
            z4 = z;
        }
    }
}
