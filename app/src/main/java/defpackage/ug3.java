package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.g;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ug3 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ RecyclerView S;

    public /* synthetic */ ug3(RecyclerView recyclerView, int i) {
        this.R = i;
        this.S = recyclerView;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x011c  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i = this.R;
        RecyclerView recyclerView = this.S;
        switch (i) {
            case 0:
                if (recyclerView.p0 && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.n0) {
                        recyclerView.requestLayout();
                    } else if (!recyclerView.s0) {
                        recyclerView.p();
                    } else {
                        recyclerView.r0 = true;
                    }
                    break;
                }
                break;
            default:
                d dVar = recyclerView.H0;
                if (dVar != null) {
                    gr0 gr0Var = (gr0) dVar;
                    long j = gr0Var.d;
                    ArrayList arrayList = gr0Var.h;
                    boolean zIsEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = gr0Var.j;
                    boolean zIsEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = gr0Var.k;
                    boolean zIsEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = gr0Var.i;
                    boolean zIsEmpty4 = arrayList4.isEmpty();
                    if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
                        z = false;
                    } else {
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            int i3 = i2 + 1;
                            g gVar = (g) obj;
                            View view = gVar.itemView;
                            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                            gr0Var.q.add(gVar);
                            viewPropertyAnimatorAnimate.setDuration(j).alpha(0.0f).setListener(new br0(gr0Var, gVar, viewPropertyAnimatorAnimate, view)).start();
                            i2 = i3;
                            arrayList = arrayList;
                            zIsEmpty = zIsEmpty;
                        }
                        boolean z2 = zIsEmpty;
                        arrayList.clear();
                        if (!zIsEmpty2) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.addAll(arrayList2);
                            gr0Var.m.add(arrayList5);
                            arrayList2.clear();
                            ar0 ar0Var = new ar0(gr0Var, arrayList5, 0);
                            if (z2) {
                                ar0Var.run();
                            } else {
                                View view2 = ((fr0) arrayList5.get(0)).a.itemView;
                                WeakHashMap weakHashMap = zz4.a;
                                view2.postOnAnimationDelayed(ar0Var, j);
                            }
                        }
                        if (!zIsEmpty3) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.addAll(arrayList3);
                            gr0Var.n.add(arrayList6);
                            arrayList3.clear();
                            lg1 lg1Var = new lg1(5, gr0Var, arrayList6, false);
                            if (z2) {
                                lg1Var.run();
                            } else {
                                View view3 = ((er0) arrayList6.get(0)).a.itemView;
                                WeakHashMap weakHashMap2 = zz4.a;
                                view3.postOnAnimationDelayed(lg1Var, j);
                            }
                        }
                        if (zIsEmpty4) {
                            z = false;
                        } else {
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.addAll(arrayList4);
                            gr0Var.l.add(arrayList7);
                            arrayList4.clear();
                            ar0 ar0Var2 = new ar0(gr0Var, arrayList7, 1);
                            if (z2 && zIsEmpty2 && zIsEmpty3) {
                                ar0Var2.run();
                                z = false;
                            } else {
                                if (z2) {
                                    j = 0;
                                }
                                long jMax = Math.max(!zIsEmpty2 ? gr0Var.e : 0L, zIsEmpty3 ? 0L : gr0Var.f) + j;
                                z = false;
                                View view4 = ((g) arrayList7.get(0)).itemView;
                                WeakHashMap weakHashMap3 = zz4.a;
                                view4.postOnAnimationDelayed(ar0Var2, jMax);
                            }
                        }
                    }
                } else {
                    z = false;
                }
                recyclerView.f1 = z;
                break;
        }
    }
}
