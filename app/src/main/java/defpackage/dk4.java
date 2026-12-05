package defpackage;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dk4 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public ak4 R;
    public ViewGroup S;

    /* JADX WARN: Code duplicated, block: B:102:0x0223  */
    /* JADX WARN: Code duplicated, block: B:104:0x0231  */
    /* JADX WARN: Code duplicated, block: B:108:0x024d  */
    /* JADX WARN: Code duplicated, block: B:132:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:137:0x01fa A[EDGE_INSN: B:137:0x01fa->B:92:0x01fa BREAK  A[LOOP:1: B:18:0x0085->B:91:0x01ef], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x004d  */
    /* JADX WARN: Code duplicated, block: B:169:0x021b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0054 A[LOOP:0: B:15:0x0052->B:16:0x0054, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:172:0x023c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x008a  */
    /* JADX WARN: Code duplicated, block: B:22:0x008e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0091  */
    /* JADX WARN: Code duplicated, block: B:26:0x0094  */
    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:49:0x010b  */
    /* JADX WARN: Code duplicated, block: B:51:0x011d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0161  */
    /* JADX WARN: Code duplicated, block: B:66:0x0171  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:81:0x01be  */
    /* JADX WARN: Code duplicated, block: B:95:0x0202  */
    /* JADX WARN: Code duplicated, block: B:97:0x0210  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ArrayList arrayList;
        int i;
        r74 r74Var;
        r74 r74Var2;
        tg tgVar;
        tg tgVar2;
        int i2;
        int[] iArr;
        boolean z;
        tg tgVar3;
        int i3;
        int i4;
        tg tgVarR;
        int i5;
        Animator animator;
        yj4 yj4Var;
        ik4 ik4Var;
        ik4 ik4Var2;
        int i6;
        boolean z2;
        tg tgVar4;
        int i7;
        View view;
        ik4 ik4Var3;
        tg tgVar5;
        int i8;
        int i9;
        View view2;
        View view3;
        SparseArray sparseArray;
        int size;
        int i10;
        View view4;
        View view5;
        h72 h72Var;
        int iG;
        int i11;
        View view6;
        boolean z3;
        tg tgVar6;
        int size2;
        int i12;
        ak4 ak4Var = this.R;
        ViewGroup viewGroup = this.S;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        boolean z4 = true;
        if (!ek4.c.remove(viewGroup)) {
            return true;
        }
        tg tgVarB = ek4.b();
        Long l = null;
        ArrayList arrayList2 = (ArrayList) tgVarB.getOrDefault(viewGroup, null);
        if (arrayList2 != null) {
            arrayList = arrayList2.size() > 0 ? new ArrayList(arrayList2) : null;
            arrayList2.add(ak4Var);
            ak4Var.a(new ck4(this, tgVarB));
            i = 0;
            ak4Var.i(viewGroup, false);
            if (arrayList != null) {
                size2 = arrayList.size();
                i12 = 0;
                while (i12 < size2) {
                    Object obj = arrayList.get(i12);
                    i12++;
                    ((ak4) obj).A(viewGroup);
                }
            }
            ak4Var.b0 = new ArrayList();
            ak4Var.c0 = new ArrayList();
            r74Var = ak4Var.X;
            r74Var2 = ak4Var.Y;
            tgVar = new tg((tg) r74Var.S);
            tgVar2 = new tg((tg) r74Var2.S);
            i2 = 0;
            while (true) {
                iArr = ak4Var.a0;
                if (i2 < iArr.length) {
                    break;
                }
                i6 = iArr[i2];
                if (i6 != z4) {
                    z2 = z4;
                    tgVar4 = tgVar;
                    for (i7 = tgVar4.T - 1; i7 >= 0; i7--) {
                        view = (View) tgVar4.j(i7);
                        if (view == null && ak4Var.v(view) && (ik4Var3 = (ik4) tgVar2.remove(view)) != null && ak4Var.v(ik4Var3.b)) {
                            ak4Var.b0.add((ik4) tgVar4.l(i7));
                            ak4Var.c0.add(ik4Var3);
                        }
                    }
                } else if (i6 != 2) {
                    z2 = z4;
                    tgVar4 = tgVar;
                    tgVar5 = (tg) r74Var.V;
                    tg tgVar7 = (tg) r74Var2.V;
                    i8 = tgVar5.T;
                    for (i9 = 0; i9 < i8; i9++) {
                        view2 = (View) tgVar5.n(i9);
                        if (view2 == null && ak4Var.v(view2) && (view3 = (View) tgVar7.getOrDefault(tgVar5.j(i9), null)) != null && ak4Var.v(view3)) {
                            ik4 ik4Var4 = (ik4) tgVar4.getOrDefault(view2, null);
                            ik4 ik4Var5 = (ik4) tgVar2.getOrDefault(view3, null);
                            if (ik4Var4 != null && ik4Var5 != null) {
                                ak4Var.b0.add(ik4Var4);
                                ak4Var.c0.add(ik4Var5);
                                tgVar4.remove(view2);
                                tgVar2.remove(view3);
                            }
                        }
                    }
                } else if (i6 != 3) {
                    if (i6 == 4) {
                        h72Var = (h72) r74Var.U;
                        h72 h72Var2 = (h72) r74Var2.U;
                        iG = h72Var.g();
                        i11 = i;
                        while (i11 < iG) {
                            view6 = (View) h72Var.h(i11);
                            if (view6 == null && ak4Var.v(view6)) {
                                if (h72Var.R) {
                                    h72Var.b();
                                }
                                z3 = z4;
                                tg tgVar8 = tgVar;
                                View view7 = (View) h72Var2.c(h72Var.S[i11], l);
                                if (view7 == null || !ak4Var.v(view7)) {
                                    tgVar6 = tgVar8;
                                } else {
                                    tgVar6 = tgVar8;
                                    ik4 ik4Var6 = (ik4) tgVar6.getOrDefault(view6, l);
                                    ik4 ik4Var7 = (ik4) tgVar2.getOrDefault(view7, l);
                                    if (ik4Var6 != null && ik4Var7 != null) {
                                        ak4Var.b0.add(ik4Var6);
                                        ak4Var.c0.add(ik4Var7);
                                        tgVar6.remove(view6);
                                        tgVar2.remove(view7);
                                    }
                                }
                            } else {
                                z3 = z4;
                                tgVar6 = tgVar;
                            }
                            i11++;
                            tgVar = tgVar6;
                            z4 = z3;
                            l = null;
                        }
                    }
                    z2 = z4;
                    tgVar4 = tgVar;
                } else {
                    z2 = z4;
                    tgVar4 = tgVar;
                    sparseArray = (SparseArray) r74Var.T;
                    SparseArray sparseArray2 = (SparseArray) r74Var2.T;
                    size = sparseArray.size();
                    for (i10 = 0; i10 < size; i10++) {
                        view4 = (View) sparseArray.valueAt(i10);
                        if (view4 == null && ak4Var.v(view4) && (view5 = (View) sparseArray2.get(sparseArray.keyAt(i10))) != null && ak4Var.v(view5)) {
                            ik4 ik4Var8 = (ik4) tgVar4.getOrDefault(view4, null);
                            ik4 ik4Var9 = (ik4) tgVar2.getOrDefault(view5, null);
                            if (ik4Var8 != null && ik4Var9 != null) {
                                ak4Var.b0.add(ik4Var8);
                                ak4Var.c0.add(ik4Var9);
                                tgVar4.remove(view4);
                                tgVar2.remove(view5);
                            }
                        }
                    }
                }
                i2++;
                tgVar = tgVar4;
                z4 = z2;
                i = 0;
                l = null;
            }
            z = z4;
            tgVar3 = tgVar;
            for (i3 = 0; i3 < tgVar3.T; i3++) {
                ik4Var2 = (ik4) tgVar3.n(i3);
                if (ak4Var.v(ik4Var2.b)) {
                    ak4Var.b0.add(ik4Var2);
                    ak4Var.c0.add(null);
                }
            }
            for (i4 = 0; i4 < tgVar2.T; i4++) {
                ik4Var = (ik4) tgVar2.n(i4);
                if (ak4Var.v(ik4Var.b)) {
                    ak4Var.c0.add(ik4Var);
                    ak4Var.b0.add(null);
                }
            }
            tgVarR = ak4.r();
            int i13 = tgVarR.T;
            WindowId windowId = viewGroup.getWindowId();
            i5 = i13 - 1;
            while (i5 >= 0) {
                animator = (Animator) tgVarR.j(i5);
                if (animator == null && (yj4Var = (yj4) tgVarR.getOrDefault(animator, null)) != null) {
                    ak4 ak4Var2 = yj4Var.e;
                    View view8 = yj4Var.a;
                    if (view8 != null && windowId.equals(yj4Var.d)) {
                        ik4 ik4Var10 = yj4Var.c;
                        boolean z5 = z;
                        ik4 ik4VarT = ak4Var.t(view8, z5);
                        ik4 ik4VarP = ak4Var.p(view8, z5);
                        if (ik4VarT == null && ik4VarP == null) {
                            ik4VarP = (ik4) ((tg) ak4Var.Y.S).getOrDefault(view8, null);
                        }
                        if ((ik4VarT != null || ik4VarP != null) && ak4Var2.u(ik4Var10, ik4VarP)) {
                            ak4Var2.q().getClass();
                            if (animator.isRunning() || animator.isStarted()) {
                                animator.cancel();
                            } else {
                                tgVarR.remove(animator);
                            }
                        }
                    }
                }
                i5--;
                z = true;
            }
            ak4Var.n(viewGroup, ak4Var.X, ak4Var.Y, ak4Var.b0, ak4Var.c0);
            ak4Var.B();
            return true;
        }
        arrayList2 = new ArrayList();
        tgVarB.put(viewGroup, arrayList2);
        arrayList2.add(ak4Var);
        ak4Var.a(new ck4(this, tgVarB));
        i = 0;
        ak4Var.i(viewGroup, false);
        if (arrayList != null) {
            size2 = arrayList.size();
            i12 = 0;
            while (i12 < size2) {
                Object obj2 = arrayList.get(i12);
                i12++;
                ((ak4) obj2).A(viewGroup);
            }
        }
        ak4Var.b0 = new ArrayList();
        ak4Var.c0 = new ArrayList();
        r74Var = ak4Var.X;
        r74Var2 = ak4Var.Y;
        tgVar = new tg((tg) r74Var.S);
        tgVar2 = new tg((tg) r74Var2.S);
        i2 = 0;
        while (true) {
            iArr = ak4Var.a0;
            if (i2 < iArr.length) {
                break;
                break;
            }
            i6 = iArr[i2];
            if (i6 != z4) {
                z2 = z4;
                tgVar4 = tgVar;
                while (i7 >= 0) {
                    view = (View) tgVar4.j(i7);
                    if (view == null) {
                    }
                }
            } else if (i6 != 2) {
                z2 = z4;
                tgVar4 = tgVar;
                tgVar5 = (tg) r74Var.V;
                tg tgVar9 = (tg) r74Var2.V;
                i8 = tgVar5.T;
                while (i9 < i8) {
                    view2 = (View) tgVar5.n(i9);
                    if (view2 == null) {
                    }
                }
            } else if (i6 != 3) {
                if (i6 == 4) {
                    h72Var = (h72) r74Var.U;
                    h72 h72Var3 = (h72) r74Var2.U;
                    iG = h72Var.g();
                    i11 = i;
                    while (i11 < iG) {
                        view6 = (View) h72Var.h(i11);
                        if (view6 == null) {
                            z3 = z4;
                            tgVar6 = tgVar;
                        } else {
                            z3 = z4;
                            tgVar6 = tgVar;
                        }
                        i11++;
                        tgVar = tgVar6;
                        z4 = z3;
                        l = null;
                    }
                }
                z2 = z4;
                tgVar4 = tgVar;
            } else {
                z2 = z4;
                tgVar4 = tgVar;
                sparseArray = (SparseArray) r74Var.T;
                SparseArray sparseArray3 = (SparseArray) r74Var2.T;
                size = sparseArray.size();
                while (i10 < size) {
                    view4 = (View) sparseArray.valueAt(i10);
                    if (view4 == null) {
                    }
                }
            }
            i2++;
            tgVar = tgVar4;
            z4 = z2;
            i = 0;
            l = null;
        }
        z = z4;
        tgVar3 = tgVar;
        while (i3 < tgVar3.T) {
            ik4Var2 = (ik4) tgVar3.n(i3);
            if (ak4Var.v(ik4Var2.b)) {
                ak4Var.b0.add(ik4Var2);
                ak4Var.c0.add(null);
            }
        }
        while (i4 < tgVar2.T) {
            ik4Var = (ik4) tgVar2.n(i4);
            if (ak4Var.v(ik4Var.b)) {
                ak4Var.c0.add(ik4Var);
                ak4Var.b0.add(null);
            }
        }
        tgVarR = ak4.r();
        int i14 = tgVarR.T;
        WindowId windowId2 = viewGroup.getWindowId();
        i5 = i14 - 1;
        while (i5 >= 0) {
            animator = (Animator) tgVarR.j(i5);
            if (animator == null) {
            }
            i5--;
            z = true;
        }
        ak4Var.n(viewGroup, ak4Var.X, ak4Var.Y, ak4Var.b0, ak4Var.c0);
        ak4Var.B();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.S;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ek4.c.remove(viewGroup);
        ArrayList arrayList = (ArrayList) ek4.b().getOrDefault(viewGroup, null);
        if (arrayList != null && arrayList.size() > 0) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ak4) obj).A(viewGroup);
            }
        }
        this.R.j(true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
