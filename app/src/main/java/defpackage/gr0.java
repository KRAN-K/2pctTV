package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.g;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gr0 extends d {
    public static TimeInterpolator s;
    public boolean g;
    public ArrayList h;
    public ArrayList i;
    public ArrayList j;
    public ArrayList k;
    public ArrayList l;
    public ArrayList m;
    public ArrayList n;
    public ArrayList o;
    public ArrayList p;
    public ArrayList q;
    public ArrayList r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((g) arrayList.get(size)).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.d
    public final boolean a(g gVar, g gVar2, ru0 ru0Var, ru0 ru0Var2) {
        int i;
        int i2;
        int i3 = ru0Var.a;
        int i4 = ru0Var.b;
        if (gVar2.shouldIgnore()) {
            int i5 = ru0Var.a;
            i2 = ru0Var.b;
            i = i5;
        } else {
            i = ru0Var2.a;
            i2 = ru0Var2.b;
        }
        if (gVar == gVar2) {
            return g(gVar, i3, i4, i, i2);
        }
        float translationX = gVar.itemView.getTranslationX();
        float translationY = gVar.itemView.getTranslationY();
        float alpha = gVar.itemView.getAlpha();
        l(gVar);
        gVar.itemView.setTranslationX(translationX);
        gVar.itemView.setTranslationY(translationY);
        gVar.itemView.setAlpha(alpha);
        l(gVar2);
        gVar2.itemView.setTranslationX(-((int) ((i - i3) - translationX)));
        gVar2.itemView.setTranslationY(-((int) ((i2 - i4) - translationY)));
        gVar2.itemView.setAlpha(0.0f);
        ArrayList arrayList = this.k;
        er0 er0Var = new er0();
        er0Var.a = gVar;
        er0Var.b = gVar2;
        er0Var.c = i3;
        er0Var.d = i4;
        er0Var.e = i;
        er0Var.f = i2;
        arrayList.add(er0Var);
        return true;
    }

    @Override // androidx.recyclerview.widget.d
    public final void d(g gVar) {
        ArrayList arrayList = this.l;
        ArrayList arrayList2 = this.m;
        ArrayList arrayList3 = this.n;
        View view = gVar.itemView;
        view.animate().cancel();
        ArrayList arrayList4 = this.j;
        int size = arrayList4.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((fr0) arrayList4.get(size)).a == gVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(gVar);
                arrayList4.remove(size);
            }
        }
        j(this.k, gVar);
        if (this.h.remove(gVar)) {
            view.setAlpha(1.0f);
            c(gVar);
        }
        if (this.i.remove(gVar)) {
            view.setAlpha(1.0f);
            c(gVar);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            j(arrayList5, gVar);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            for (int size4 = arrayList6.size() - 1; size4 >= 0; size4--) {
                if (((fr0) arrayList6.get(size4)).a == gVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(gVar);
                    arrayList6.remove(size4);
                    if (!arrayList6.isEmpty()) {
                        break;
                    }
                    arrayList2.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(gVar)) {
                view.setAlpha(1.0f);
                c(gVar);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.q.remove(gVar);
        this.o.remove(gVar);
        this.r.remove(gVar);
        this.p.remove(gVar);
        i();
    }

    @Override // androidx.recyclerview.widget.d
    public final void e() {
        ArrayList arrayList = this.n;
        ArrayList arrayList2 = this.l;
        ArrayList arrayList3 = this.m;
        ArrayList arrayList4 = this.k;
        ArrayList arrayList5 = this.i;
        ArrayList arrayList6 = this.h;
        ArrayList arrayList7 = this.j;
        int size = arrayList7.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            fr0 fr0Var = (fr0) arrayList7.get(size);
            View view = fr0Var.a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(fr0Var.a);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            c((g) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        int size3 = arrayList5.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            g gVar = (g) arrayList5.get(size3);
            gVar.itemView.setAlpha(1.0f);
            c(gVar);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            er0 er0Var = (er0) arrayList4.get(size4);
            g gVar2 = er0Var.a;
            if (gVar2 != null) {
                k(er0Var, gVar2);
            }
            g gVar3 = er0Var.b;
            if (gVar3 != null) {
                k(er0Var, gVar3);
            }
        }
        arrayList4.clear();
        if (f()) {
            for (int size5 = arrayList3.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList3.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    fr0 fr0Var2 = (fr0) arrayList8.get(size6);
                    View view2 = fr0Var2.a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(fr0Var2.a);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList3.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList2.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList2.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    g gVar4 = (g) arrayList9.get(size8);
                    gVar4.itemView.setAlpha(1.0f);
                    c(gVar4);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList2.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    er0 er0Var2 = (er0) arrayList10.get(size10);
                    g gVar5 = er0Var2.a;
                    if (gVar5 != null) {
                        k(er0Var2, gVar5);
                    }
                    g gVar6 = er0Var2.b;
                    if (gVar6 != null) {
                        k(er0Var2, gVar6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList.remove(arrayList10);
                    }
                }
            }
            h(this.q);
            h(this.p);
            h(this.o);
            h(this.r);
            ArrayList arrayList11 = this.b;
            if (arrayList11.size() > 0) {
                arrayList11.get(0).getClass();
                throw new ClassCastException();
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.d
    public final boolean f() {
        return (this.i.isEmpty() && this.k.isEmpty() && this.j.isEmpty() && this.h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    public final boolean g(g gVar, int i, int i2, int i3, int i4) {
        View view = gVar.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) gVar.itemView.getTranslationY());
        l(gVar);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            c(gVar);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        ArrayList arrayList = this.j;
        fr0 fr0Var = new fr0();
        fr0Var.a = gVar;
        fr0Var.b = translationX;
        fr0Var.c = translationY;
        fr0Var.d = i3;
        fr0Var.e = i4;
        arrayList.add(fr0Var);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public final void j(ArrayList arrayList, g gVar) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            er0 er0Var = (er0) arrayList.get(size);
            if (k(er0Var, gVar) && er0Var.a == null && er0Var.b == null) {
                arrayList.remove(er0Var);
            }
        }
    }

    public final boolean k(er0 er0Var, g gVar) {
        if (er0Var.b == gVar) {
            er0Var.b = null;
        } else {
            if (er0Var.a != gVar) {
                return false;
            }
            er0Var.a = null;
        }
        gVar.itemView.setAlpha(1.0f);
        gVar.itemView.setTranslationX(0.0f);
        gVar.itemView.setTranslationY(0.0f);
        c(gVar);
        return true;
    }

    public final void l(g gVar) {
        if (s == null) {
            s = new ValueAnimator().getInterpolator();
        }
        gVar.itemView.animate().setInterpolator(s);
        d(gVar);
    }
}
