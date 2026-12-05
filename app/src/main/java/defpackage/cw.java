package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cw extends yg3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cw(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.yg3
    public final void a() {
        switch (this.a) {
            case 0:
                fw fwVar = (fw) this.b;
                fwVar.f = fwVar.a.a.size() / 2;
                fwVar.g = fwVar.d();
                fwVar.notifyDataSetChanged();
                break;
            case 1:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.k(null);
                recyclerView.Z0.f = true;
                recyclerView.a0(true);
                if (!recyclerView.V.k()) {
                    recyclerView.requestLayout();
                }
                break;
            default:
                ((dy) this.b).c();
                break;
        }
    }

    @Override // defpackage.yg3
    public void b(int i, int i2) {
        switch (this.a) {
            case 0:
                fw fwVar = (fw) this.b;
                boolean zD = fwVar.d();
                if (zD != fwVar.g) {
                    fwVar.g = zD;
                    fwVar.notifyDataSetChanged();
                } else if (!fwVar.d() || i + i2 <= fwVar.c()) {
                    fwVar.notifyItemRangeChanged(i + 1, i2);
                } else if (i < fwVar.c()) {
                    fwVar.notifyDataSetChanged();
                } else {
                    fwVar.notifyItemRangeChanged(i + 2, i2);
                }
                break;
            case 2:
                ((dy) this.b).c();
                break;
        }
    }

    @Override // defpackage.yg3
    public void c(int i, int i2, Object obj) {
        switch (this.a) {
            case 1:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.k(null);
                i8 i8Var = recyclerView.V;
                ArrayList arrayList = (ArrayList) i8Var.c;
                if (i2 >= 1) {
                    arrayList.add(i8Var.m(obj, 4, i, i2));
                    i8Var.a |= 4;
                    if (arrayList.size() == 1) {
                        h();
                    }
                    break;
                }
                break;
            case 2:
                ((dy) this.b).c();
                break;
            default:
                super.c(i, i2, obj);
                break;
        }
    }

    @Override // defpackage.yg3
    public final void d(int i, int i2) {
        switch (this.a) {
            case 0:
                fw fwVar = (fw) this.b;
                boolean zD = fwVar.d();
                if (zD != fwVar.g) {
                    fwVar.g = zD;
                    fwVar.notifyDataSetChanged();
                } else if (fwVar.d() && i + i2 > fwVar.c()) {
                    fwVar.notifyDataSetChanged();
                } else {
                    fwVar.notifyItemRangeInserted(i + 1, i2);
                }
                break;
            case 1:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.k(null);
                i8 i8Var = recyclerView.V;
                ArrayList arrayList = (ArrayList) i8Var.c;
                if (i2 >= 1) {
                    arrayList.add(i8Var.m(null, 1, i, i2));
                    i8Var.a |= 1;
                    if (arrayList.size() == 1) {
                        h();
                    }
                    break;
                }
                break;
            default:
                ((dy) this.b).c();
                break;
        }
    }

    @Override // defpackage.yg3
    public void e(int i, int i2) {
        switch (this.a) {
            case 1:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.k(null);
                i8 i8Var = recyclerView.V;
                ArrayList arrayList = (ArrayList) i8Var.c;
                if (i != i2) {
                    arrayList.add(i8Var.m(null, 8, i, i2));
                    i8Var.a |= 8;
                    if (arrayList.size() == 1) {
                        h();
                    }
                    break;
                }
                break;
            case 2:
                ((dy) this.b).c();
                break;
        }
    }

    @Override // defpackage.yg3
    public final void f(int i, int i2) {
        switch (this.a) {
            case 0:
                fw fwVar = (fw) this.b;
                boolean zD = fwVar.d();
                if (zD != fwVar.g) {
                    fwVar.g = zD;
                    fwVar.notifyDataSetChanged();
                } else if (fwVar.d() && i + i2 > fwVar.c() + i2) {
                    fwVar.notifyDataSetChanged();
                } else {
                    fwVar.notifyItemRangeRemoved(i + 1, i2);
                }
                break;
            case 1:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.k(null);
                i8 i8Var = recyclerView.V;
                ArrayList arrayList = (ArrayList) i8Var.c;
                if (i2 >= 1) {
                    arrayList.add(i8Var.m(null, 2, i, i2));
                    i8Var.a |= 2;
                    if (arrayList.size() == 1) {
                        h();
                    }
                    break;
                }
                break;
            default:
                ((dy) this.b).c();
                break;
        }
    }

    @Override // defpackage.yg3
    public void g() {
        c cVar;
        switch (this.a) {
            case 1:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.U != null && (cVar = recyclerView.g0) != null && cVar.canRestoreState()) {
                    recyclerView.requestLayout();
                }
                break;
        }
    }

    public void h() {
        RecyclerView recyclerView = (RecyclerView) this.b;
        if (!RecyclerView.y1 || !recyclerView.o0 || !recyclerView.n0) {
            recyclerView.v0 = true;
            recyclerView.requestLayout();
        } else {
            ug3 ug3Var = recyclerView.c0;
            WeakHashMap weakHashMap = zz4.a;
            recyclerView.postOnAnimation(ug3Var);
        }
    }
}
