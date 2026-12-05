package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w45 extends o4 implements xj2 {
    public final Context T;
    public final zj2 U;
    public v06 V;
    public WeakReference W;
    public final /* synthetic */ x45 X;

    public w45(x45 x45Var, Context context, v06 v06Var) {
        this.X = x45Var;
        this.T = context;
        this.V = v06Var;
        zj2 zj2Var = new zj2(context);
        zj2Var.c0 = 1;
        this.U = zj2Var;
        zj2Var.V = this;
    }

    @Override // defpackage.xj2
    public final void K(zj2 zj2Var) {
        if (this.V == null) {
            return;
        }
        g();
        k4 k4Var = this.X.f.U;
        if (k4Var != null) {
            k4Var.n();
        }
    }

    @Override // defpackage.o4
    public final void a() {
        x45 x45Var = this.X;
        if (x45Var.i != this) {
            return;
        }
        if (x45Var.p) {
            x45Var.j = this;
            x45Var.k = this.V;
        } else {
            this.V.t(this);
        }
        this.V = null;
        x45Var.s(false);
        ActionBarContextView actionBarContextView = x45Var.f;
        if (actionBarContextView.e0 == null) {
            actionBarContextView.e();
        }
        x45Var.c.setHideOnContentScrollEnabled(x45Var.u);
        x45Var.i = null;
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
        return this.U;
    }

    @Override // defpackage.o4
    public final MenuInflater d() {
        return new u44(this.T);
    }

    @Override // defpackage.o4
    public final CharSequence e() {
        return this.X.f.getSubtitle();
    }

    @Override // defpackage.o4
    public final CharSequence f() {
        return this.X.f.getTitle();
    }

    @Override // defpackage.o4
    public final void g() {
        if (this.X.i != this) {
            return;
        }
        zj2 zj2Var = this.U;
        zj2Var.w();
        try {
            this.V.u(this, zj2Var);
        } finally {
            zj2Var.v();
        }
    }

    @Override // defpackage.o4
    public final boolean h() {
        return this.X.f.m0;
    }

    @Override // defpackage.o4
    public final void i(View view) {
        this.X.f.setCustomView(view);
        this.W = new WeakReference(view);
    }

    @Override // defpackage.xj2
    public final boolean j(zj2 zj2Var, MenuItem menuItem) {
        v06 v06Var = this.V;
        if (v06Var != null) {
            return ((r74) v06Var.S).i0(this, menuItem);
        }
        return false;
    }

    @Override // defpackage.o4
    public final void k(int i) {
        l(this.X.a.getResources().getString(i));
    }

    @Override // defpackage.o4
    public final void l(CharSequence charSequence) {
        this.X.f.setSubtitle(charSequence);
    }

    @Override // defpackage.o4
    public final void m(int i) {
        n(this.X.a.getResources().getString(i));
    }

    @Override // defpackage.o4
    public final void n(CharSequence charSequence) {
        this.X.f.setTitle(charSequence);
    }

    @Override // defpackage.o4
    public final void o(boolean z) {
        this.S = z;
        this.X.f.setTitleOptional(z);
    }
}
