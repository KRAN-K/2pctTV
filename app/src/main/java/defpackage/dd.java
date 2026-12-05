package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dd extends CheckedTextView {
    public final ed R;
    public final i8 S;
    public final ef T;
    public de U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        zb4.a(context);
        ua4.a(getContext(), this);
        ef efVar = new ef(this);
        this.T = efVar;
        efVar.f(attributeSet, R.attr.checkedTextViewStyle);
        efVar.b();
        i8 i8Var = new i8(this);
        this.S = i8Var;
        i8Var.l(attributeSet, R.attr.checkedTextViewStyle);
        this.R = new ed(this);
        Context context2 = getContext();
        int[] iArr = lf3.l;
        l65 l65VarE = l65.E(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) l65VarE.T;
        zz4.l(this, getContext(), iArr, attributeSet, (TypedArray) l65VarE.T, R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(l26.h(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(l26.h(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(l26.h(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(l65VarE.l(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(vx0.c(typedArray.getInt(3, -1), null));
            }
            l65VarE.G();
            getEmojiTextViewHelper().b(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            l65VarE.G();
            throw th;
        }
    }

    private de getEmojiTextViewHelper() {
        if (this.U == null) {
            this.U = new de(this);
        }
        return this.U;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ef efVar = this.T;
        if (efVar != null) {
            efVar.b();
        }
        i8 i8Var = this.S;
        if (i8Var != null) {
            i8Var.a();
        }
        ed edVar = this.R;
        if (edVar != null) {
            edVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return y86.f(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCheckMarkTintList() {
        ed edVar = this.R;
        if (edVar != null) {
            return edVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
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

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        k26.l(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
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

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        ed edVar = this.R;
        if (edVar != null) {
            if (edVar.e) {
                edVar.e = false;
            } else {
                edVar.e = true;
                edVar.b();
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(y86.g(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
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

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        ed edVar = this.R;
        if (edVar != null) {
            edVar.a = colorStateList;
            edVar.c = true;
            edVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        ed edVar = this.R;
        if (edVar != null) {
            edVar.b = mode;
            edVar.d = true;
            edVar.b();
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ef efVar = this.T;
        if (efVar != null) {
            efVar.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(l26.h(getContext(), i));
    }
}
