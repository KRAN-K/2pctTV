package androidx.recyclerview.widget;

import android.view.View;
import defpackage.dh3;
import defpackage.h8;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final /* synthetic */ RecyclerView a;

    public b(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    public final void a(h8 h8Var) {
        int i = h8Var.a;
        RecyclerView recyclerView = this.a;
        if (i == 1) {
            recyclerView.h0.h0(h8Var.b, h8Var.d);
            return;
        }
        if (i == 2) {
            recyclerView.h0.k0(h8Var.b, h8Var.d);
        } else if (i == 4) {
            recyclerView.h0.m0(h8Var.b, recyclerView, h8Var.d);
        } else {
            if (i != 8) {
                return;
            }
            recyclerView.h0.j0(h8Var.b, h8Var.d);
        }
    }

    public final g b(int i) {
        RecyclerView recyclerView = this.a;
        int iB = recyclerView.W.B();
        g gVar = null;
        for (int i2 = 0; i2 < iB; i2++) {
            g gVarN = RecyclerView.N(recyclerView.W.A(i2));
            if (gVarN != null && !gVarN.isRemoved() && gVarN.mPosition == i) {
                if (!((ArrayList) recyclerView.W.V).contains(gVarN.itemView)) {
                    gVar = gVarN;
                    break;
                }
                gVar = gVarN;
            }
        }
        if (gVar == null) {
            return null;
        }
        if (!((ArrayList) recyclerView.W.V).contains(gVar.itemView)) {
            return gVar;
        }
        boolean z = RecyclerView.t1;
        return null;
    }

    public final void c(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = this.a;
        int iB = recyclerView.W.B();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < iB; i6++) {
            View viewA = recyclerView.W.A(i6);
            g gVarN = RecyclerView.N(viewA);
            if (gVarN != null && !gVarN.shouldIgnore() && (i4 = gVarN.mPosition) >= i && i4 < i5) {
                gVarN.addFlags(2);
                gVarN.addChangePayload(obj);
                ((dh3) viewA.getLayoutParams()).c = true;
            }
        }
        f fVar = recyclerView.T;
        ArrayList arrayList = fVar.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g gVar = (g) arrayList.get(size);
            if (gVar != null && (i3 = gVar.mPosition) >= i && i3 < i5) {
                gVar.addFlags(2);
                fVar.h(size);
            }
        }
        recyclerView.d1 = true;
    }

    public final void d(int i, int i2) {
        RecyclerView recyclerView = this.a;
        int iB = recyclerView.W.B();
        for (int i3 = 0; i3 < iB; i3++) {
            g gVarN = RecyclerView.N(recyclerView.W.A(i3));
            if (gVarN != null && !gVarN.shouldIgnore() && gVarN.mPosition >= i) {
                if (RecyclerView.u1) {
                    gVarN.toString();
                }
                gVarN.offsetPosition(i2, false);
                recyclerView.Z0.f = true;
            }
        }
        ArrayList arrayList = recyclerView.T.c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            g gVar = (g) arrayList.get(i4);
            if (gVar != null && gVar.mPosition >= i) {
                if (RecyclerView.u1) {
                    gVar.toString();
                }
                gVar.offsetPosition(i2, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.c1 = true;
    }

    public final void e(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = this.a;
        int iB = recyclerView.W.B();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < iB; i11++) {
            g gVarN = RecyclerView.N(recyclerView.W.A(i11));
            if (gVarN != null && (i9 = gVarN.mPosition) >= i4 && i9 <= i3) {
                if (RecyclerView.u1) {
                    gVarN.toString();
                }
                if (gVarN.mPosition == i) {
                    gVarN.offsetPosition(i2 - i, false);
                } else {
                    gVarN.offsetPosition(i5, false);
                }
                recyclerView.Z0.f = true;
            }
        }
        ArrayList arrayList = recyclerView.T.c;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            g gVar = (g) arrayList.get(i12);
            if (gVar != null && (i8 = gVar.mPosition) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    gVar.offsetPosition(i2 - i, false);
                } else {
                    gVar.offsetPosition(i10, false);
                }
                if (RecyclerView.u1) {
                    gVar.toString();
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.c1 = true;
    }
}
