package defpackage;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class jf extends TextView implements cl {
    public final i8 R;
    public final ef S;
    public final h93 T;
    public de U;
    public boolean V;
    public hn3 W;
    public Future a0;

    public jf(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private de getEmojiTextViewHelper() {
        if (this.U == null) {
            this.U = new de(this);
        }
        return this.U;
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

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ff getSuperCaller() {
        if (this.W == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                this.W = new hf(this);
            } else if (i >= 28) {
                this.W = new gf(this);
            } else if (i >= 26) {
                this.W = new hn3(this, 7);
            }
        }
        return this.W;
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

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.a0;
        if (future != null) {
            try {
                this.a0 = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                y86.b(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        h93 h93Var;
        if (Build.VERSION.SDK_INT >= 28 || (h93Var = this.T) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) h93Var.T;
        return textClassifier == null ? ye.a((TextView) h93Var.S) : textClassifier;
    }

    public b93 getTextMetricsParamsCompat() {
        return y86.b(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.S.getClass();
        ef.h(editorInfo, inputConnectionOnCreateInputConnection, this);
        k26.l(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ef efVar = this.S;
        if (efVar == null || l15.c) {
            return;
        }
        efVar.i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        Future future = this.a0;
        if (future != null) {
            try {
                this.a0 = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                y86.b(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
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
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ef efVar = this.S;
        if (efVar != null) {
            efVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ef efVar = this.S;
        if (efVar != null) {
            efVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        ef efVar = this.S;
        if (efVar != null) {
            efVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        ef efVar = this.S;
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

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().g(i);
        } else {
            y86.c(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().f(i);
        } else {
            y86.d(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        y86.e(this, i);
    }

    public void setPrecomputedText(c93 c93Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        y86.b(this);
        throw null;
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
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ef efVar = this.S;
        if (efVar != null) {
            efVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        h93 h93Var;
        if (Build.VERSION.SDK_INT >= 28 || (h93Var = this.T) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            h93Var.T = textClassifier;
        }
    }

    public void setTextFuture(Future<c93> future) {
        this.a0 = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(b93 b93Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = b93Var.b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(b93Var.a);
        ka4.e(this, b93Var.c);
        ka4.h(this, b93Var.d);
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

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i) {
        Typeface typefaceCreate;
        if (this.V) {
            return;
        }
        if (typeface == null || i <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            za6 za6Var = ht4.a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i);
        }
        this.V = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.V = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        zb4.a(context);
        this.V = false;
        this.W = null;
        ua4.a(getContext(), this);
        i8 i8Var = new i8(this);
        this.R = i8Var;
        i8Var.l(attributeSet, i);
        ef efVar = new ef(this);
        this.S = efVar;
        efVar.f(attributeSet, i);
        efVar.b();
        h93 h93Var = new h93(2);
        h93Var.S = this;
        this.T = h93Var;
        getEmojiTextViewHelper().b(attributeSet, i);
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i, float f) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            getSuperCaller().h(i, f);
        } else if (i2 >= 34) {
            oa4.a(this, i, f);
        } else {
            y86.e(this, Math.round(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics())));
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? l26.h(context, i) : null, i2 != 0 ? l26.h(context, i2) : null, i3 != 0 ? l26.h(context, i3) : null, i4 != 0 ? l26.h(context, i4) : null);
        ef efVar = this.S;
        if (efVar != null) {
            efVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? l26.h(context, i) : null, i2 != 0 ? l26.h(context, i2) : null, i3 != 0 ? l26.h(context, i3) : null, i4 != 0 ? l26.h(context, i4) : null);
        ef efVar = this.S;
        if (efVar != null) {
            efVar.b();
        }
    }
}
