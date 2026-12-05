package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wz3 extends ik2 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context S;
    public final zj2 T;
    public final wj2 U;
    public final boolean V;
    public final int W;
    public final int X;
    public final ok2 Y;
    public PopupWindow.OnDismissListener b0;
    public View c0;
    public View d0;
    public pk2 e0;
    public ViewTreeObserver f0;
    public boolean g0;
    public boolean h0;
    public int i0;
    public boolean k0;
    public final oe Z = new oe(this, 5);
    public final i6 a0 = new i6(this, 7);
    public int j0 = 0;

    public wz3(Context context, zj2 zj2Var, View view, int i, boolean z) {
        this.S = context;
        this.T = zj2Var;
        this.V = z;
        this.U = new wj2(zj2Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.X = i;
        Resources resources = context.getResources();
        this.W = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.c0 = view;
        this.Y = new ok2(context, null, i, 0);
        zj2Var.b(this, context);
    }

    @Override // defpackage.nv3
    public final boolean a() {
        return !this.g0 && this.Y.q0.isShowing();
    }

    @Override // defpackage.qk2
    public final boolean b(t24 t24Var) {
        boolean z;
        if (t24Var.hasVisibleItems()) {
            kk2 kk2Var = new kk2(this.S, t24Var, this.d0, this.V, this.X, 0);
            pk2 pk2Var = this.e0;
            kk2Var.h = pk2Var;
            ik2 ik2Var = kk2Var.i;
            if (ik2Var != null) {
                ik2Var.h(pk2Var);
            }
            int size = t24Var.W.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = t24Var.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            kk2Var.g = z;
            ik2 ik2Var2 = kk2Var.i;
            if (ik2Var2 != null) {
                ik2Var2.q(z);
            }
            kk2Var.j = this.b0;
            this.b0 = null;
            this.T.c(false);
            ok2 ok2Var = this.Y;
            int width = ok2Var.W;
            int iO = ok2Var.o();
            if ((Gravity.getAbsoluteGravity(this.j0, this.c0.getLayoutDirection()) & 7) == 5) {
                width += this.c0.getWidth();
            }
            if (!kk2Var.b()) {
                if (kk2Var.e != null) {
                    kk2Var.d(width, iO, true, true);
                }
            }
            pk2 pk2Var2 = this.e0;
            if (pk2Var2 != null) {
                pk2Var2.F(t24Var);
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.qk2
    public final boolean c() {
        return false;
    }

    @Override // defpackage.qk2
    public final void d(zj2 zj2Var, boolean z) {
        if (zj2Var != this.T) {
            return;
        }
        dismiss();
        pk2 pk2Var = this.e0;
        if (pk2Var != null) {
            pk2Var.d(zj2Var, z);
        }
    }

    @Override // defpackage.nv3
    public final void dismiss() {
        if (a()) {
            this.Y.dismiss();
        }
    }

    @Override // defpackage.nv3
    public final void f() {
        View view;
        if (a()) {
            return;
        }
        if (this.g0 || (view = this.c0) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.d0 = view;
        ok2 ok2Var = this.Y;
        he heVar = ok2Var.q0;
        he heVar2 = ok2Var.q0;
        heVar.setOnDismissListener(this);
        ok2Var.g0 = this;
        ok2Var.p0 = true;
        heVar2.setFocusable(true);
        View view2 = this.d0;
        boolean z = this.f0 == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f0 = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.Z);
        }
        view2.addOnAttachStateChangeListener(this.a0);
        ok2Var.f0 = view2;
        ok2Var.c0 = this.j0;
        boolean z2 = this.h0;
        Context context = this.S;
        wj2 wj2Var = this.U;
        if (!z2) {
            this.i0 = ik2.o(wj2Var, context, this.W);
            this.h0 = true;
        }
        ok2Var.r(this.i0);
        heVar2.setInputMethodMode(2);
        Rect rect = this.R;
        ok2Var.o0 = rect != null ? new Rect(rect) : null;
        ok2Var.f();
        dz0 dz0Var = ok2Var.T;
        dz0Var.setOnKeyListener(this);
        if (this.k0) {
            zj2 zj2Var = this.T;
            if (zj2Var.d0 != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) dz0Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(zj2Var.d0);
                }
                frameLayout.setEnabled(false);
                dz0Var.addHeaderView(frameLayout, null, false);
            }
        }
        ok2Var.p(wj2Var);
        ok2Var.f();
    }

    @Override // defpackage.qk2
    public final void h(pk2 pk2Var) {
        this.e0 = pk2Var;
    }

    @Override // defpackage.qk2
    public final void j() {
        this.h0 = false;
        wj2 wj2Var = this.U;
        if (wj2Var != null) {
            wj2Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.nv3
    public final dz0 k() {
        return this.Y.T;
    }

    @Override // defpackage.qk2
    public final Parcelable m() {
        return null;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.g0 = true;
        this.T.c(true);
        ViewTreeObserver viewTreeObserver = this.f0;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f0 = this.d0.getViewTreeObserver();
            }
            this.f0.removeGlobalOnLayoutListener(this.Z);
            this.f0 = null;
        }
        this.d0.removeOnAttachStateChangeListener(this.a0);
        PopupWindow.OnDismissListener onDismissListener = this.b0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.ik2
    public final void p(View view) {
        this.c0 = view;
    }

    @Override // defpackage.ik2
    public final void q(boolean z) {
        this.U.T = z;
    }

    @Override // defpackage.ik2
    public final void r(int i) {
        this.j0 = i;
    }

    @Override // defpackage.ik2
    public final void s(int i) {
        this.Y.W = i;
    }

    @Override // defpackage.ik2
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.b0 = onDismissListener;
    }

    @Override // defpackage.ik2
    public final void u(boolean z) {
        this.k0 = z;
    }

    @Override // defpackage.ik2
    public final void v(int i) {
        this.Y.l(i);
    }

    @Override // defpackage.qk2
    public final void g(Parcelable parcelable) {
    }

    @Override // defpackage.ik2
    public final void n(zj2 zj2Var) {
    }
}
