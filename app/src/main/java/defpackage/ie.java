package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ie extends RadioButton implements bc4 {
    public final ed R;
    public final i8 S;
    public final ef T;
    public de U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        zb4.a(context);
        ua4.a(getContext(), this);
        ed edVar = new ed(this);
        this.R = edVar;
        edVar.c(attributeSet, R.attr.radioButtonStyle);
        i8 i8Var = new i8(this);
        this.S = i8Var;
        i8Var.l(attributeSet, R.attr.radioButtonStyle);
        ef efVar = new ef(this);
        this.T = efVar;
        efVar.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().b(attributeSet, R.attr.radioButtonStyle);
    }

    private de getEmojiTextViewHelper() {
        if (this.U == null) {
            this.U = new de(this);
        }
        return this.U;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        i8 i8Var = this.S;
        if (i8Var != null) {
            i8Var.a();
        }
        ef efVar = this.T;
        if (efVar != null) {
            efVar.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        i8 i8Var = this.S;
        if (i8Var != null) {
            return i8Var.h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        i8 i8Var = this.S;
        if (i8Var != null) {
            return i8Var.i();
        }
        return null;
    }

    @Override // defpackage.bc4
    public ColorStateList getSupportButtonTintList() {
        ed edVar = this.R;
        if (edVar != null) {
            return edVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        ed edVar = this.R;
        if (edVar != null) {
            return edVar.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.T.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.T.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        i8 i8Var = this.S;
        if (i8Var != null) {
            i8Var.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        i8 i8Var = this.S;
        if (i8Var != null) {
            i8Var.o(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        ed edVar = this.R;
        if (edVar != null) {
            if (edVar.e) {
                edVar.e = false;
            } else {
                edVar.e = true;
                edVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ef efVar = this.T;
        if (efVar != null) {
            efVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ef efVar = this.T;
        if (efVar != null) {
            efVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        i8 i8Var = this.S;
        if (i8Var != null) {
            i8Var.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        i8 i8Var = this.S;
        if (i8Var != null) {
            i8Var.u(mode);
        }
    }

    @Override // defpackage.bc4
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        ed edVar = this.R;
        if (edVar != null) {
            edVar.a = colorStateList;
            edVar.c = true;
            edVar.a();
        }
    }

    @Override // defpackage.bc4
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        ed edVar = this.R;
        if (edVar != null) {
            edVar.b = mode;
            edVar.d = true;
            edVar.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ef efVar = this.T;
        efVar.l(colorStateList);
        efVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ef efVar = this.T;
        efVar.m(mode);
        efVar.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(l26.h(getContext(), i));
    }
}
