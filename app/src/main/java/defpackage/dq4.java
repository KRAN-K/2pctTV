package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dq4 extends yt2 {
    public final /* synthetic */ int d = 1;
    public final /* synthetic */ ViewGroup e;
    public final /* synthetic */ View f;
    public final /* synthetic */ View g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq4(ye0 ye0Var, ViewGroup viewGroup, View view, View view2, bf1 bf1Var) {
        super(true);
        this.e = viewGroup;
        this.f = view;
        this.g = view2;
        this.h = bf1Var;
    }

    @Override // defpackage.yt2
    public final void a() {
        int i = this.d;
        View view = this.g;
        View view2 = this.f;
        ViewGroup viewGroup = this.e;
        Object obj = this.h;
        switch (i) {
            case 0:
                HashMap map = eq4.a;
                c(false);
                b();
                ha6.d((vp4) eq4.a.remove(view2));
                viewGroup.removeView(view2);
                if (view != null) {
                    view.requestFocus();
                }
                bf1 bf1Var = (bf1) obj;
                if (bf1Var != null) {
                    bf1Var.invoke();
                }
                break;
            default:
                qw2 qw2Var = pr4.a;
                pr4.b((ye0) obj, viewGroup, view2, this, view);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq4(ye0 ye0Var, ViewGroup viewGroup, View view, View view2) {
        super(true);
        this.h = ye0Var;
        this.e = viewGroup;
        this.f = view;
        this.g = view2;
    }
}
