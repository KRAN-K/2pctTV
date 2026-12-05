package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.e;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pv2 extends j11 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pv2(e eVar, int i) {
        super(eVar);
        this.d = i;
    }

    @Override // defpackage.j11
    public final int b(View view) {
        int iF;
        int i;
        switch (this.d) {
            case 0:
                dh3 dh3Var = (dh3) view.getLayoutParams();
                iF = ((e) this.b).F(view);
                i = ((ViewGroup.MarginLayoutParams) dh3Var).rightMargin;
                break;
            default:
                dh3 dh3Var2 = (dh3) view.getLayoutParams();
                iF = ((e) this.b).A(view);
                i = ((ViewGroup.MarginLayoutParams) dh3Var2).bottomMargin;
                break;
        }
        return iF + i;
    }

    @Override // defpackage.j11
    public final int c(View view) {
        int iE;
        int i;
        switch (this.d) {
            case 0:
                dh3 dh3Var = (dh3) view.getLayoutParams();
                ((e) this.b).getClass();
                iE = e.E(view) + ((ViewGroup.MarginLayoutParams) dh3Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) dh3Var).rightMargin;
                break;
            default:
                dh3 dh3Var2 = (dh3) view.getLayoutParams();
                ((e) this.b).getClass();
                iE = e.D(view) + ((ViewGroup.MarginLayoutParams) dh3Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) dh3Var2).bottomMargin;
                break;
        }
        return iE + i;
    }

    @Override // defpackage.j11
    public final int d(View view) {
        int iD;
        int i;
        switch (this.d) {
            case 0:
                dh3 dh3Var = (dh3) view.getLayoutParams();
                ((e) this.b).getClass();
                iD = e.D(view) + ((ViewGroup.MarginLayoutParams) dh3Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) dh3Var).bottomMargin;
                break;
            default:
                dh3 dh3Var2 = (dh3) view.getLayoutParams();
                ((e) this.b).getClass();
                iD = e.E(view) + ((ViewGroup.MarginLayoutParams) dh3Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) dh3Var2).rightMargin;
                break;
        }
        return iD + i;
    }

    @Override // defpackage.j11
    public final int e(View view) {
        int iC;
        int i;
        switch (this.d) {
            case 0:
                dh3 dh3Var = (dh3) view.getLayoutParams();
                iC = ((e) this.b).C(view);
                i = ((ViewGroup.MarginLayoutParams) dh3Var).leftMargin;
                break;
            default:
                dh3 dh3Var2 = (dh3) view.getLayoutParams();
                iC = ((e) this.b).G(view);
                i = ((ViewGroup.MarginLayoutParams) dh3Var2).topMargin;
                break;
        }
        return iC - i;
    }

    @Override // defpackage.j11
    public final int f() {
        switch (this.d) {
            case 0:
                return ((e) this.b).n;
            default:
                return ((e) this.b).o;
        }
    }

    @Override // defpackage.j11
    public final int g() {
        int i;
        int iL;
        switch (this.d) {
            case 0:
                e eVar = (e) this.b;
                i = eVar.n;
                iL = eVar.L();
                break;
            default:
                e eVar2 = (e) this.b;
                i = eVar2.o;
                iL = eVar2.J();
                break;
        }
        return i - iL;
    }

    @Override // defpackage.j11
    public final int h() {
        switch (this.d) {
            case 0:
                return ((e) this.b).L();
            default:
                return ((e) this.b).J();
        }
    }

    @Override // defpackage.j11
    public final int i() {
        switch (this.d) {
            case 0:
                return ((e) this.b).l;
            default:
                return ((e) this.b).m;
        }
    }

    @Override // defpackage.j11
    public final int j() {
        switch (this.d) {
            case 0:
                return ((e) this.b).m;
            default:
                return ((e) this.b).l;
        }
    }

    @Override // defpackage.j11
    public final int k() {
        switch (this.d) {
            case 0:
                return ((e) this.b).K();
            default:
                return ((e) this.b).M();
        }
    }

    @Override // defpackage.j11
    public final int l() {
        int iK;
        int iL;
        switch (this.d) {
            case 0:
                e eVar = (e) this.b;
                iK = eVar.n - eVar.K();
                iL = eVar.L();
                break;
            default:
                e eVar2 = (e) this.b;
                iK = eVar2.o - eVar2.M();
                iL = eVar2.J();
                break;
        }
        return iK - iL;
    }

    @Override // defpackage.j11
    public final int m(View view) {
        switch (this.d) {
            case 0:
                e eVar = (e) this.b;
                Rect rect = (Rect) this.c;
                eVar.Q(view, rect);
                return rect.right;
            default:
                e eVar2 = (e) this.b;
                Rect rect2 = (Rect) this.c;
                eVar2.Q(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // defpackage.j11
    public final int n(View view) {
        switch (this.d) {
            case 0:
                e eVar = (e) this.b;
                Rect rect = (Rect) this.c;
                eVar.Q(view, rect);
                return rect.left;
            default:
                e eVar2 = (e) this.b;
                Rect rect2 = (Rect) this.c;
                eVar2.Q(view, rect2);
                return rect2.top;
        }
    }

    @Override // defpackage.j11
    public final void o(int i) {
        switch (this.d) {
            case 0:
                ((e) this.b).V(i);
                break;
            default:
                ((e) this.b).W(i);
                break;
        }
    }
}
