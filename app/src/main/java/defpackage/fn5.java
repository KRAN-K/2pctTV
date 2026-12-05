package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.google.android.tv.ads.controls.SideDrawerFragment;
import java.util.ArrayList;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fn5 implements a94 {
    public final pl0 R;
    public final View S;
    public final /* synthetic */ SideDrawerFragment T;

    public fn5(SideDrawerFragment sideDrawerFragment, ImageView imageView) {
        this.T = sideDrawerFragment;
        j26.c(imageView, "Argument must not be null");
        this.S = imageView;
        this.R = new pl0(imageView);
    }

    @Override // defpackage.a94
    public final void a(aw3 aw3Var) {
        this.R.b.remove(aw3Var);
    }

    @Override // defpackage.a94
    public final void b(aw3 aw3Var) throws Throwable {
        pl0 pl0Var = this.R;
        ArrayList arrayList = pl0Var.b;
        View view = pl0Var.a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iA = pl0Var.a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int iA2 = pl0Var.a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
            aw3Var.j(iA, iA2);
            return;
        }
        if (!arrayList.contains(aw3Var)) {
            arrayList.add(aw3Var);
        }
        if (pl0Var.c == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            xw xwVar = new xw(pl0Var);
            pl0Var.c = xwVar;
            viewTreeObserver.addOnPreDrawListener(xwVar);
        }
    }

    @Override // defpackage.a94
    public final /* bridge */ /* synthetic */ void c(Object obj) {
        SideDrawerFragment sideDrawerFragment = this.T;
        sp5 sp5VarQ = sp5.q(sideDrawerFragment.F());
        h26 h26VarL = n36.l();
        h26VarL.e();
        h26VarL.h(2);
        sp5VarQ.r((n36) h26VarL.a());
        sideDrawerFragment.O0.setImageDrawable((Drawable) obj);
    }

    @Override // defpackage.a94
    public final void f(aw3 aw3Var) {
        this.S.setTag(R.id.glide_custom_view_target_tag, aw3Var);
    }

    @Override // defpackage.a94
    public final void g() {
        SideDrawerFragment sideDrawerFragment = this.T;
        sp5 sp5VarQ = sp5.q(sideDrawerFragment.F());
        h26 h26VarL = n36.l();
        h26VarL.e();
        h26VarL.h(2);
        h26VarL.g(4);
        sp5VarQ.r((n36) h26VarL.a());
        sideDrawerFragment.N0.setVisibility(8);
        sideDrawerFragment.Q0.setVisibility(0);
        sideDrawerFragment.R0.requestFocus();
    }

    @Override // defpackage.a94
    public final ek3 h() {
        Object tag = this.S.getTag(R.id.glide_custom_view_target_tag);
        if (tag == null) {
            return null;
        }
        if (tag instanceof ek3) {
            return (ek3) tag;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // defpackage.a94
    public final void i(Drawable drawable) {
        pl0 pl0Var = this.R;
        ViewTreeObserver viewTreeObserver = pl0Var.a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(pl0Var.c);
        }
        pl0Var.c = null;
        pl0Var.b.clear();
        this.T.O0.setImageDrawable(drawable);
    }

    public final String toString() {
        return "Target for: " + this.S;
    }

    @Override // defpackage.b32
    public final void d() {
    }

    @Override // defpackage.b32
    public final void e() {
    }

    @Override // defpackage.b32
    public final void j() {
    }
}
