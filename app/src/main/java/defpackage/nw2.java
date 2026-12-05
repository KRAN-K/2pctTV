package defpackage;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class nw2 extends eh3 {
    public RecyclerView a;
    public final ex3 b = new ex3(this);
    public pv2 c;
    public pv2 d;

    public static int c(View view, j11 j11Var) {
        return ((j11Var.c(view) / 2) + j11Var.e(view)) - ((j11Var.l() / 2) + j11Var.k());
    }

    public static View d(e eVar, j11 j11Var) {
        int iX = eVar.x();
        View view = null;
        if (iX == 0) {
            return null;
        }
        int iL = (j11Var.l() / 2) + j11Var.k();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iX; i2++) {
            View viewW = eVar.w(i2);
            int iAbs = Math.abs(((j11Var.c(viewW) / 2) + j11Var.e(viewW)) - iL);
            if (iAbs < i) {
                view = viewW;
                i = iAbs;
            }
        }
        return view;
    }

    public final void a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        ex3 ex3Var = this.b;
        if (recyclerView2 != null) {
            ArrayList arrayList = recyclerView2.b1;
            if (arrayList != null) {
                arrayList.remove(ex3Var);
            }
            this.a.setOnFlingListener(null);
        }
        this.a = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() != null) {
                throw new IllegalStateException("An instance of OnFlingListener already set.");
            }
            this.a.j(ex3Var);
            this.a.setOnFlingListener(this);
            new Scroller(this.a.getContext(), new DecelerateInterpolator());
            h();
        }
    }

    public final int[] b(e eVar, View view) {
        int[] iArr = new int[2];
        if (eVar.e()) {
            iArr[0] = c(view, f(eVar));
        } else {
            iArr[0] = 0;
        }
        if (eVar.f()) {
            iArr[1] = c(view, g(eVar));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    public View e(e eVar) {
        if (eVar.f()) {
            return d(eVar, g(eVar));
        }
        if (eVar.e()) {
            return d(eVar, f(eVar));
        }
        return null;
    }

    public final j11 f(e eVar) {
        pv2 pv2Var = this.d;
        if (pv2Var == null || ((e) pv2Var.b) != eVar) {
            this.d = new pv2(eVar, 0);
        }
        return this.d;
    }

    public final j11 g(e eVar) {
        pv2 pv2Var = this.c;
        if (pv2Var == null || ((e) pv2Var.b) != eVar) {
            this.c = new pv2(eVar, 1);
        }
        return this.c;
    }

    public final void h() {
        e layoutManager;
        View viewE;
        RecyclerView recyclerView = this.a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewE = e(layoutManager)) == null) {
            return;
        }
        int[] iArrB = b(layoutManager, viewE);
        int i = iArrB[0];
        if (i == 0 && iArrB[1] == 0) {
            return;
        }
        this.a.k0(i, iArrB[1]);
    }
}
