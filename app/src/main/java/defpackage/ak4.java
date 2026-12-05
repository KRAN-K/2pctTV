package defpackage;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ak4 implements Cloneable {
    public static final Animator[] n0 = new Animator[0];
    public static final int[] o0 = {2, 1, 3, 4};
    public static final n34 p0 = new n34();
    public static final ThreadLocal q0 = new ThreadLocal();
    public ArrayList b0;
    public ArrayList c0;
    public zj4[] d0;
    public final String R = getClass().getName();
    public long S = -1;
    public long T = -1;
    public TimeInterpolator U = null;
    public final ArrayList V = new ArrayList();
    public final ArrayList W = new ArrayList();
    public r74 X = new r74(25);
    public r74 Y = new r74(25);
    public dl Z = null;
    public final int[] a0 = o0;
    public final ArrayList e0 = new ArrayList();
    public Animator[] f0 = n0;
    public int g0 = 0;
    public boolean h0 = false;
    public boolean i0 = false;
    public ak4 j0 = null;
    public ArrayList k0 = null;
    public ArrayList l0 = new ArrayList();
    public n34 m0 = p0;

    public static void b(r74 r74Var, View view, ik4 ik4Var) {
        tg tgVar = (tg) r74Var.S;
        tg tgVar2 = (tg) r74Var.V;
        SparseArray sparseArray = (SparseArray) r74Var.T;
        h72 h72Var = (h72) r74Var.U;
        tgVar.put(view, ik4Var);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = zz4.a;
        String strK = nz4.k(view);
        if (strK != null) {
            if (tgVar2.containsKey(strK)) {
                tgVar2.put(strK, null);
            } else {
                tgVar2.put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (h72Var.R) {
                    h72Var.b();
                }
                if (ex2.c(h72Var.S, h72Var.U, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    h72Var.e(view, itemIdAtPosition);
                    return;
                }
                View view2 = (View) h72Var.c(itemIdAtPosition, null);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    h72Var.e(null, itemIdAtPosition);
                }
            }
        }
    }

    public static tg r() {
        ThreadLocal threadLocal = q0;
        tg tgVar = (tg) threadLocal.get();
        if (tgVar != null) {
            return tgVar;
        }
        tg tgVar2 = new tg();
        threadLocal.set(tgVar2);
        return tgVar2;
    }

    public static boolean w(ik4 ik4Var, ik4 ik4Var2, String str) {
        Object obj = ik4Var.a.get(str);
        Object obj2 = ik4Var2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(View view) {
        if (this.h0) {
            if (!this.i0) {
                ArrayList arrayList = this.e0;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f0);
                this.f0 = n0;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.f0 = animatorArr;
                x(this, ca4.W);
            }
            this.h0 = false;
        }
    }

    public void B() {
        I();
        tg tgVarR = r();
        ArrayList arrayList = this.l0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Animator animator = (Animator) obj;
            if (tgVarR.containsKey(animator)) {
                I();
                if (animator != null) {
                    animator.addListener(new gy0(this, tgVarR));
                    long j = this.T;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.S;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.U;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new x3(this, 9));
                    animator.start();
                }
            }
        }
        this.l0.clear();
        o();
    }

    public void C(long j) {
        this.T = j;
    }

    public void E(TimeInterpolator timeInterpolator) {
        this.U = timeInterpolator;
    }

    public void F(n34 n34Var) {
        if (n34Var == null) {
            this.m0 = p0;
        } else {
            this.m0 = n34Var;
        }
    }

    public void H(long j) {
        this.S = j;
    }

    public final void I() {
        if (this.g0 == 0) {
            x(this, ca4.S);
            this.i0 = false;
        }
        this.g0++;
    }

    public String J(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.T != -1) {
            sb.append("dur(");
            sb.append(this.T);
            sb.append(") ");
        }
        if (this.S != -1) {
            sb.append("dly(");
            sb.append(this.S);
            sb.append(") ");
        }
        if (this.U != null) {
            sb.append("interp(");
            sb.append(this.U);
            sb.append(") ");
        }
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        ArrayList arrayList2 = this.W;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(zj4 zj4Var) {
        if (this.k0 == null) {
            this.k0 = new ArrayList();
        }
        this.k0.add(zj4Var);
    }

    public abstract void c(ik4 ik4Var);

    public void cancel() {
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f0);
        this.f0 = n0;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.f0 = animatorArr;
        x(this, ca4.U);
    }

    public final void e(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            ik4 ik4Var = new ik4(view);
            if (z) {
                h(ik4Var);
            } else {
                c(ik4Var);
            }
            ik4Var.c.add(this);
            g(ik4Var);
            if (z) {
                b(this.X, view, ik4Var);
            } else {
                b(this.Y, view, ik4Var);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i), z);
            }
        }
    }

    public abstract void h(ik4 ik4Var);

    public final void i(ViewGroup viewGroup, boolean z) {
        j(z);
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        ArrayList arrayList2 = this.W;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (viewFindViewById != null) {
                ik4 ik4Var = new ik4(viewFindViewById);
                if (z) {
                    h(ik4Var);
                } else {
                    c(ik4Var);
                }
                ik4Var.c.add(this);
                g(ik4Var);
                if (z) {
                    b(this.X, viewFindViewById, ik4Var);
                } else {
                    b(this.Y, viewFindViewById, ik4Var);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            ik4 ik4Var2 = new ik4(view);
            if (z) {
                h(ik4Var2);
            } else {
                c(ik4Var2);
            }
            ik4Var2.c.add(this);
            g(ik4Var2);
            if (z) {
                b(this.X, view, ik4Var2);
            } else {
                b(this.Y, view, ik4Var2);
            }
        }
    }

    public final void j(boolean z) {
        if (z) {
            ((tg) this.X.S).clear();
            ((SparseArray) this.X.T).clear();
            ((h72) this.X.U).a();
        } else {
            ((tg) this.Y.S).clear();
            ((SparseArray) this.Y.T).clear();
            ((h72) this.Y.U).a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public ak4 clone() {
        try {
            ak4 ak4Var = (ak4) super.clone();
            ak4Var.l0 = new ArrayList();
            ak4Var.X = new r74(25);
            ak4Var.Y = new r74(25);
            ak4Var.b0 = null;
            ak4Var.c0 = null;
            ak4Var.j0 = this;
            ak4Var.k0 = null;
            return ak4Var;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public Animator m(ViewGroup viewGroup, ik4 ik4Var, ik4 ik4Var2) {
        return null;
    }

    public void n(ViewGroup viewGroup, r74 r74Var, r74 r74Var2, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int i2;
        View view;
        ik4 ik4Var;
        Animator animator;
        ik4 ik4Var2;
        tg tgVarR = r();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        q().getClass();
        int i3 = 0;
        while (i3 < size) {
            ik4 ik4Var3 = (ik4) arrayList.get(i3);
            ik4 ik4Var4 = (ik4) arrayList2.get(i3);
            if (ik4Var3 != null && !ik4Var3.c.contains(this)) {
                ik4Var3 = null;
            }
            if (ik4Var4 != null && !ik4Var4.c.contains(this)) {
                ik4Var4 = null;
            }
            if ((ik4Var3 != null || ik4Var4 != null) && (ik4Var3 == null || ik4Var4 == null || u(ik4Var3, ik4Var4))) {
                Animator animatorM = m(viewGroup, ik4Var3, ik4Var4);
                if (animatorM != null) {
                    String str = this.R;
                    if (ik4Var4 != null) {
                        view = ik4Var4.b;
                        String[] strArrS = s();
                        if (strArrS != null && strArrS.length > 0) {
                            ik4Var2 = new ik4(view);
                            ik4 ik4Var5 = (ik4) ((tg) r74Var2.S).getOrDefault(view, null);
                            i = size;
                            if (ik4Var5 != null) {
                                int i4 = 0;
                                while (i4 < strArrS.length) {
                                    String str2 = strArrS[i4];
                                    ik4Var2.a.put(str2, ik4Var5.a.get(str2));
                                    i4++;
                                    i3 = i3;
                                    ik4Var5 = ik4Var5;
                                }
                            }
                            i2 = i3;
                            int i5 = tgVarR.T;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= i5) {
                                    animator = animatorM;
                                    break;
                                }
                                yj4 yj4Var = (yj4) tgVarR.getOrDefault((Animator) tgVarR.j(i6), null);
                                if (yj4Var.c != null && yj4Var.a == view && yj4Var.b.equals(str) && yj4Var.c.equals(ik4Var2)) {
                                    animator = null;
                                    break;
                                }
                                i6++;
                            }
                        } else {
                            i = size;
                            i2 = i3;
                            animator = animatorM;
                            ik4Var2 = null;
                        }
                        animatorM = animator;
                        ik4Var = ik4Var2;
                    } else {
                        i = size;
                        i2 = i3;
                        view = ik4Var3.b;
                        ik4Var = null;
                    }
                    if (animatorM != null) {
                        WindowId windowId = viewGroup.getWindowId();
                        yj4 yj4Var2 = new yj4();
                        yj4Var2.a = view;
                        yj4Var2.b = str;
                        yj4Var2.c = ik4Var;
                        yj4Var2.d = windowId;
                        yj4Var2.e = this;
                        yj4Var2.f = animatorM;
                        tgVarR.put(animatorM, yj4Var2);
                        this.l0.add(animatorM);
                    }
                }
                i3 = i2 + 1;
                size = i;
            }
            i = size;
            i2 = i3;
            i3 = i2 + 1;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i7 = 0; i7 < sparseIntArray.size(); i7++) {
                yj4 yj4Var3 = (yj4) tgVarR.getOrDefault((Animator) this.l0.get(sparseIntArray.keyAt(i7)), null);
                yj4Var3.f.setStartDelay(yj4Var3.f.getStartDelay() + (((long) sparseIntArray.valueAt(i7)) - Long.MAX_VALUE));
            }
        }
    }

    public final void o() {
        int i = this.g0 - 1;
        this.g0 = i;
        if (i == 0) {
            x(this, ca4.T);
            for (int i2 = 0; i2 < ((h72) this.X.U).g(); i2++) {
                View view = (View) ((h72) this.X.U).h(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < ((h72) this.Y.U).g(); i3++) {
                View view2 = (View) ((h72) this.Y.U).h(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.i0 = true;
        }
    }

    public final ik4 p(View view, boolean z) {
        dl dlVar = this.Z;
        if (dlVar != null) {
            return dlVar.p(view, z);
        }
        ArrayList arrayList = z ? this.b0 : this.c0;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            ik4 ik4Var = (ik4) arrayList.get(i);
            if (ik4Var == null) {
                return null;
            }
            if (ik4Var.b == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (ik4) (z ? this.c0 : this.b0).get(i);
        }
        return null;
    }

    public final ak4 q() {
        dl dlVar = this.Z;
        return dlVar != null ? dlVar.q() : this;
    }

    public String[] s() {
        return null;
    }

    public final ik4 t(View view, boolean z) {
        dl dlVar = this.Z;
        if (dlVar != null) {
            return dlVar.t(view, z);
        }
        return (ik4) ((tg) (z ? this.X : this.Y).S).getOrDefault(view, null);
    }

    public final String toString() {
        return J("");
    }

    public boolean u(ik4 ik4Var, ik4 ik4Var2) {
        if (ik4Var != null && ik4Var2 != null) {
            String[] strArrS = s();
            if (strArrS != null) {
                for (String str : strArrS) {
                    if (w(ik4Var, ik4Var2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = ik4Var.a.keySet().iterator();
                while (it.hasNext()) {
                    if (w(ik4Var, ik4Var2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean v(View view) {
        int id = view.getId();
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        ArrayList arrayList2 = this.W;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final void x(ak4 ak4Var, ca4 ca4Var) {
        ak4 ak4Var2 = this.j0;
        if (ak4Var2 != null) {
            ak4Var2.x(ak4Var, ca4Var);
        }
        ArrayList arrayList = this.k0;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.k0.size();
        zj4[] zj4VarArr = this.d0;
        if (zj4VarArr == null) {
            zj4VarArr = new zj4[size];
        }
        this.d0 = null;
        zj4[] zj4VarArr2 = (zj4[]) this.k0.toArray(zj4VarArr);
        for (int i = 0; i < size; i++) {
            zj4 zj4Var = zj4VarArr2[i];
            switch (ca4Var.R) {
                case 7:
                    zj4Var.d(ak4Var);
                    break;
                case 8:
                    zj4Var.c(ak4Var);
                    break;
                case 9:
                    zj4Var.f(ak4Var);
                    break;
                case 10:
                    zj4Var.b();
                    break;
                default:
                    zj4Var.e();
                    break;
            }
            zj4VarArr2[i] = null;
        }
        this.d0 = zj4VarArr2;
    }

    public void y(View view) {
        if (this.i0) {
            return;
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f0);
        this.f0 = n0;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.f0 = animatorArr;
        x(this, ca4.V);
        this.h0 = true;
    }

    public ak4 z(zj4 zj4Var) {
        ak4 ak4Var;
        ArrayList arrayList = this.k0;
        if (arrayList != null) {
            if (!arrayList.remove(zj4Var) && (ak4Var = this.j0) != null) {
                ak4Var.z(zj4Var);
            }
            if (this.k0.size() == 0) {
                this.k0 = null;
            }
        }
        return this;
    }

    public void G() {
    }

    public void D(n96 n96Var) {
    }

    public void g(ik4 ik4Var) {
    }
}
