package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rp4 extends yt2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ViewGroup e;
    public final /* synthetic */ View f;
    public final /* synthetic */ View g;
    public final /* synthetic */ bf1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp4(boolean z, ViewGroup viewGroup, View view, View view2, bf1 bf1Var) {
        super(true);
        this.d = z;
        this.e = viewGroup;
        this.f = view;
        this.g = view2;
        this.h = bf1Var;
    }

    @Override // defpackage.yt2
    public final void a() {
        if (this.d) {
            c(false);
            b();
            View view = this.f;
            ha6.e(view);
            View view2 = this.g;
            if (view2 == null || !view2.isAttachedToWindow()) {
                view2 = null;
            }
            if (view2 != null && !view2.requestFocus()) {
                view2.post(new w5(15, view2));
            }
            ViewGroup viewGroup = this.e;
            viewGroup.post(new my3(viewGroup, view, 7));
            oa6.a(view, new tm4(1, view, viewGroup));
            bf1 bf1Var = this.h;
            if (bf1Var != null) {
                bf1Var.invoke();
            }
        }
    }
}
