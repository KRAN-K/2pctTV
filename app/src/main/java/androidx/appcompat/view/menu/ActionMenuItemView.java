package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import defpackage.d4;
import defpackage.dk2;
import defpackage.e4;
import defpackage.i96;
import defpackage.jf;
import defpackage.l4;
import defpackage.lf3;
import defpackage.rk2;
import defpackage.yj2;
import defpackage.zj2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends jf implements rk2, View.OnClickListener, l4 {
    public dk2 b0;
    public CharSequence c0;
    public Drawable d0;
    public yj2 e0;
    public d4 f0;
    public e4 g0;
    public boolean h0;
    public boolean i0;
    public final int j0;
    public int k0;
    public final int l0;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.h0 = g();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lf3.c, 0, 0);
        this.j0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.l0 = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.k0 = -1;
        setSaveEnabled(false);
    }

    @Override // defpackage.l4
    public final boolean a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // defpackage.l4
    public final boolean b() {
        return !TextUtils.isEmpty(getText()) && this.b0.getIcon() == null;
    }

    @Override // defpackage.rk2
    public final void c(dk2 dk2Var) {
        this.b0 = dk2Var;
        setIcon(dk2Var.getIcon());
        setTitle(dk2Var.getTitleCondensed());
        setId(dk2Var.R);
        setVisibility(dk2Var.isVisible() ? 0 : 8);
        setEnabled(dk2Var.isEnabled());
        if (dk2Var.hasSubMenu() && this.f0 == null) {
            this.f0 = new d4(this);
        }
    }

    public final boolean g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i < 480) {
            return (i >= 640 && i2 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // defpackage.rk2
    public dk2 getItemData() {
        return this.b0;
    }

    public final void h() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.c0);
        if (this.d0 != null && ((this.b0.p0 & 4) != 4 || (!this.h0 && !this.i0))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.c0 : null);
        CharSequence charSequence = this.b0.h0;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.b0.V);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.b0.i0;
        if (TextUtils.isEmpty(charSequence2)) {
            i96.b(this, z3 ? null : this.b0.V);
        } else {
            i96.b(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        yj2 yj2Var = this.e0;
        if (yj2Var != null) {
            yj2Var.a(this.b0);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.h0 = g();
        h();
    }

    @Override // defpackage.jf, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i3 = this.k0) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.j0;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (!zIsEmpty || this.d0 == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.d0.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        d4 d4Var;
        if (this.b0.hasSubMenu() && (d4Var = this.f0) != null && d4Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z) {
        if (this.i0 != z) {
            this.i0 = z;
            dk2 dk2Var = this.b0;
            if (dk2Var != null) {
                zj2 zj2Var = dk2Var.e0;
                zj2Var.b0 = true;
                zj2Var.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.d0 = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.l0;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        h();
    }

    public void setItemInvoker(yj2 yj2Var) {
        this.e0 = yj2Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.k0 = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(e4 e4Var) {
        this.g0 = e4Var;
    }

    public void setTitle(CharSequence charSequence) {
        this.c0 = charSequence;
        h();
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }
}
