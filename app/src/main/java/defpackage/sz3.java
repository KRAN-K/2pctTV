package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sz3 extends o4 implements xj2 {
    public Context T;
    public ActionBarContextView U;
    public v06 V;
    public WeakReference W;
    public boolean X;
    public zj2 Y;

    @Override // defpackage.xj2
    public final void K(zj2 zj2Var) {
        g();
        k4 k4Var = this.U.U;
        if (k4Var != null) {
            k4Var.n();
        }
    }

    @Override // defpackage.o4
    public final void a() {
        if (this.X) {
            return;
        }
        this.X = true;
        this.V.t(this);
    }

    @Override // defpackage.o4
    public final View b() {
        WeakReference weakReference = this.W;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.o4
    public final zj2 c() {
        return this.Y;
    }

    @Override // defpackage.o4
    public final MenuInflater d() {
        return new u44(this.U.getContext());
    }

    @Override // defpackage.o4
    public final CharSequence e() {
        return this.U.getSubtitle();
    }

    @Override // defpackage.o4
    public final CharSequence f() {
        return this.U.getTitle();
    }

    @Override // defpackage.o4
    public final void g() {
        this.V.u(this, this.Y);
    }

    @Override // defpackage.o4
    public final boolean h() {
        return this.U.m0;
    }

    @Override // defpackage.o4
    public final void i(View view) {
        this.U.setCustomView(view);
        this.W = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.xj2
    public final boolean j(zj2 zj2Var, MenuItem menuItem) {
        return ((r74) this.V.S).i0(this, menuItem);
    }

    @Override // defpackage.o4
    public final void k(int i) {
        l(this.T.getString(i));
    }

    @Override // defpackage.o4
    public final void l(CharSequence charSequence) {
        this.U.setSubtitle(charSequence);
    }

    @Override // defpackage.o4
    public final void m(int i) {
        n(this.T.getString(i));
    }

    @Override // defpackage.o4
    public final void n(CharSequence charSequence) {
        this.U.setTitle(charSequence);
    }

    @Override // defpackage.o4
    public final void o(boolean z) {
        this.S = z;
        this.U.setTitleOptional(z);
    }
}
