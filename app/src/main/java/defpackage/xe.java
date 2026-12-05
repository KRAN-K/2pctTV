package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xe extends Spinner {
    public static final int[] c0 = {R.attr.spinnerMode};
    public final i8 R;
    public final Context S;
    public final ne T;
    public SpinnerAdapter U;
    public final boolean V;
    public final we W;
    public int a0;
    public final Rect b0;

    /* JADX WARN: Code duplicated, block: B:25:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x0098  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
    public xe(Context context, AttributeSet attributeSet) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, org.clipbox.player.R.attr.spinnerStyle);
        this.b0 = new Rect();
        ua4.a(getContext(), this);
        int[] iArr = lf3.u;
        l65 l65VarE = l65.E(context, attributeSet, iArr, org.clipbox.player.R.attr.spinnerStyle);
        TypedArray typedArray = (TypedArray) l65VarE.T;
        this.R = new i8(this);
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            this.S = new oj0(context, resourceId);
        } else {
            this.S = context;
        }
        int i = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c0, org.clipbox.player.R.attr.spinnerStyle, 0);
            try {
                if (typedArrayObtainStyledAttributes.hasValue(0)) {
                    i = typedArrayObtainStyledAttributes.getInt(0, 0);
                }
            } catch (Exception unused) {
                if (typedArrayObtainStyledAttributes != null) {
                }
                if (i != 0) {
                    qe qeVar = new qe(this);
                    this.W = qeVar;
                    qeVar.T = typedArray.getString(2);
                } else if (i == 1) {
                    ue ueVar = new ue(this, this.S, attributeSet);
                    l65 l65VarE2 = l65.E(this.S, attributeSet, iArr, org.clipbox.player.R.attr.spinnerStyle);
                    this.a0 = ((TypedArray) l65VarE2.T).getLayoutDimension(3, -2);
                    ueVar.i(l65VarE2.n(1));
                    ueVar.t0 = typedArray.getString(2);
                    l65VarE2.G();
                    this.W = ueVar;
                    this.T = new ne(this, this, ueVar);
                }
                textArray = typedArray.getTextArray(0);
                if (textArray != null) {
                    ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                    arrayAdapter.setDropDownViewResource(org.clipbox.player.R.layout.support_simple_spinner_dropdown_item);
                    setAdapter((SpinnerAdapter) arrayAdapter);
                }
                l65VarE.G();
                this.V = true;
                spinnerAdapter = this.U;
                if (spinnerAdapter != null) {
                    setAdapter(spinnerAdapter);
                    this.U = null;
                }
                this.R.l(attributeSet, org.clipbox.player.R.attr.spinnerStyle);
            } catch (Throwable th) {
                th = th;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception unused2) {
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i != 0) {
            qe qeVar2 = new qe(this);
            this.W = qeVar2;
            qeVar2.T = typedArray.getString(2);
        } else if (i == 1) {
            ue ueVar2 = new ue(this, this.S, attributeSet);
            l65 l65VarE3 = l65.E(this.S, attributeSet, iArr, org.clipbox.player.R.attr.spinnerStyle);
            this.a0 = ((TypedArray) l65VarE3.T).getLayoutDimension(3, -2);
            ueVar2.i(l65VarE3.n(1));
            ueVar2.t0 = typedArray.getString(2);
            l65VarE3.G();
            this.W = ueVar2;
            this.T = new ne(this, this, ueVar2);
        }
        textArray = typedArray.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(org.clipbox.player.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        l65VarE.G();
        this.V = true;
        spinnerAdapter = this.U;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.U = null;
        }
        this.R.l(attributeSet, org.clipbox.player.R.attr.spinnerStyle);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.b0;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        i8 i8Var = this.R;
        if (i8Var != null) {
            i8Var.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        we weVar = this.W;
        return weVar != null ? weVar.b() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        we weVar = this.W;
        return weVar != null ? weVar.o() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.W != null ? this.a0 : super.getDropDownWidth();
    }

    public final we getInternalPopup() {
        return this.W;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        we weVar = this.W;
        return weVar != null ? weVar.g() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.S;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        we weVar = this.W;
        return weVar != null ? weVar.e() : super.getPrompt();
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

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        we weVar = this.W;
        if (weVar == null || !weVar.a()) {
            return;
        }
        weVar.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.W == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        ve veVar = (ve) parcelable;
        super.onRestoreInstanceState(veVar.getSuperState());
        if (!veVar.R || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new oe(this, 0));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        ve veVar = new ve(super.onSaveInstanceState());
        we weVar = this.W;
        veVar.R = weVar != null && weVar.a();
        return veVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ne neVar = this.T;
        if (neVar == null || !neVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        we weVar = this.W;
        if (weVar == null) {
            return super.performClick();
        }
        if (weVar.a()) {
            return true;
        }
        weVar.n(getTextDirection(), getTextAlignment());
        return true;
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

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        we weVar = this.W;
        if (weVar == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            weVar.m(i);
            weVar.d(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        we weVar = this.W;
        if (weVar != null) {
            weVar.l(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.W != null) {
            this.a0 = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        we weVar = this.W;
        if (weVar != null) {
            weVar.i(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(l26.h(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        we weVar = this.W;
        if (weVar != null) {
            weVar.h(charSequence);
        } else {
            super.setPrompt(charSequence);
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

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.V) {
            this.U = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        we weVar = this.W;
        if (weVar != null) {
            Context context = this.S;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            re reVar = new re();
            reVar.R = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                reVar.S = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                pe.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            weVar.p(reVar);
        }
    }
}
