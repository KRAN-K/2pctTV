package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ue extends n42 implements we {
    public CharSequence t0;
    public re u0;
    public final Rect v0;
    public int w0;
    public final /* synthetic */ xe x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue(xe xeVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.x0 = xeVar;
        this.v0 = new Rect();
        this.f0 = xeVar;
        this.p0 = true;
        this.q0.setFocusable(true);
        this.g0 = new se(this, 0);
    }

    @Override // defpackage.we
    public final CharSequence e() {
        return this.t0;
    }

    @Override // defpackage.we
    public final void h(CharSequence charSequence) {
        this.t0 = charSequence;
    }

    @Override // defpackage.we
    public final void m(int i) {
        this.w0 = i;
    }

    @Override // defpackage.we
    public final void n(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        he heVar = this.q0;
        boolean zIsShowing = heVar.isShowing();
        s();
        heVar.setInputMethodMode(2);
        f();
        dz0 dz0Var = this.T;
        dz0Var.setChoiceMode(1);
        dz0Var.setTextDirection(i);
        dz0Var.setTextAlignment(i2);
        xe xeVar = this.x0;
        int selectedItemPosition = xeVar.getSelectedItemPosition();
        dz0 dz0Var2 = this.T;
        if (heVar.isShowing() && dz0Var2 != null) {
            dz0Var2.setListSelectionHidden(false);
            dz0Var2.setSelection(selectedItemPosition);
            if (dz0Var2.getChoiceMode() != 0) {
                dz0Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = xeVar.getViewTreeObserver()) == null) {
            return;
        }
        oe oeVar = new oe(this, 1);
        viewTreeObserver.addOnGlobalLayoutListener(oeVar);
        heVar.setOnDismissListener(new te(this, oeVar));
    }

    @Override // defpackage.n42, defpackage.we
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.u0 = (re) listAdapter;
    }

    public final void s() {
        int i;
        xe xeVar = this.x0;
        Rect rect = xeVar.b0;
        he heVar = this.q0;
        Drawable background = heVar.getBackground();
        if (background != null) {
            background.getPadding(rect);
            boolean z = l15.a;
            i = xeVar.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = xeVar.getPaddingLeft();
        int paddingRight = xeVar.getPaddingRight();
        int width = xeVar.getWidth();
        int i2 = xeVar.a0;
        if (i2 == -2) {
            int iA = xeVar.a(this.u0, heVar.getBackground());
            int i3 = (xeVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i3) {
                iA = i3;
            }
            r(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        boolean z2 = l15.a;
        this.W = xeVar.getLayoutDirection() == 1 ? (((width - paddingRight) - this.V) - this.w0) + i : paddingLeft + this.w0 + i;
    }
}
