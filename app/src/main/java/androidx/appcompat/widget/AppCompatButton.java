package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import defpackage.cl;
import defpackage.de;
import defpackage.ef;
import defpackage.i8;
import defpackage.l15;
import defpackage.of;
import defpackage.ua4;
import defpackage.y86;
import defpackage.zb4;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatButton extends Button implements cl {
    public final i8 R;
    public final ef S;
    public de T;

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    private de getEmojiTextViewHelper() {
        if (this.T == null) {
            this.T = new de(this);
        }
        return this.T;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        i8 i8Var = this.R;
        if (i8Var != null) {
            i8Var.a();
        }
        ef efVar = this.S;
        if (efVar != null) {
            efVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (l15.c) {
            return super.getAutoSizeMaxTextSize();
        }
        ef efVar = this.S;
        if (efVar != null) {
            return Math.round(efVar.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (l15.c) {
            return super.getAutoSizeMinTextSize();
        }
        ef efVar = this.S;
        if (efVar != null) {
            return Math.round(efVar.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (l15.c) {
            return super.getAutoSizeStepGranularity();
        }
        ef efVar = this.S;
        if (efVar != null) {
            return Math.round(efVar.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (l15.c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        ef efVar = this.S;
        return efVar != null ? efVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (l15.c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        ef efVar = this.S;
        if (efVar != null) {
            return efVar.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return y86.f(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        i8 i8Var = this.R;
        if (i8Var != null) {
            return i8Var.h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        i8 i8Var = this.R;
        if (i8Var != null) {
            return i8Var.i();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.S.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.S.e();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ef efVar = this.S;
        if (efVar == null || l15.c) {
            return;
        }
        efVar.i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        ef efVar = this.S;
        if (efVar != null) {
            of ofVar = efVar.i;
            if (l15.c || !ofVar.e()) {
                return;
            }
            ofVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView, defpackage.cl
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (l15.c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        ef efVar = this.S;
        if (efVar != null) {
            efVar.i(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (l15.c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        ef efVar = this.S;
        if (efVar != null) {
            efVar.j(iArr, i);
        }
    }

    @Override // android.widget.TextView, defpackage.cl
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (l15.c) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        ef efVar = this.S;
        if (efVar != null) {
            efVar.k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        i8 i8Var = this.R;
        if (i8Var != null) {
            i8Var.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        i8 i8Var = this.R;
        if (i8Var != null) {
            i8Var.o(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(y86.g(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        ef efVar = this.S;
        if (efVar != null) {
            efVar.a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        i8 i8Var = this.R;
        if (i8Var != null) {
            i8Var.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        i8 i8Var = this.R;
        if (i8Var != null) {
            i8Var.u(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ef efVar = this.S;
        efVar.l(colorStateList);
        efVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ef efVar = this.S;
        efVar.m(mode);
        efVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ef efVar = this.S;
        if (efVar != null) {
            efVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = l15.c;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        ef efVar = this.S;
        if (efVar != null) {
            of ofVar = efVar.i;
            if (z || ofVar.e()) {
                return;
            }
            ofVar.f(f, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        zb4.a(context);
        ua4.a(getContext(), this);
        i8 i8Var = new i8(this);
        this.R = i8Var;
        i8Var.l(attributeSet, i);
        ef efVar = new ef(this);
        this.S = efVar;
        efVar.f(attributeSet, i);
        efVar.b();
        getEmojiTextViewHelper().b(attributeSet, i);
    }
}
