package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x92 extends cd {
    public static final int[] s0 = {R.attr.state_indeterminate};
    public static final int[] t0 = {R.attr.state_error};
    public static final int[][] u0 = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public static final int v0 = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    public final LinkedHashSet V;
    public final LinkedHashSet W;
    public ColorStateList a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public CharSequence e0;
    public Drawable f0;
    public Drawable g0;
    public boolean h0;
    public ColorStateList i0;
    public ColorStateList j0;
    public PorterDuff.Mode k0;
    public int l0;
    public int[] m0;
    public boolean n0;
    public CharSequence o0;
    public CompoundButton.OnCheckedChangeListener p0;
    public final xa q0;
    public final ks r0;

    public x92(Context context, AttributeSet attributeSet) {
        super(si5.c(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, R.attr.checkboxStyle);
        this.V = new LinkedHashSet();
        this.W = new LinkedHashSet();
        Context context2 = getContext();
        xa xaVar = new xa(context2, 0);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = ql3.a;
        Drawable drawableA = ll3.a(resources, R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        xaVar.R = drawableA;
        drawableA.setCallback(xaVar.W);
        new wa(xaVar.R.getConstantState(), 0);
        this.q0 = xaVar;
        this.r0 = new ks(2, this);
        Context context3 = getContext();
        this.f0 = xf0.a(this);
        this.i0 = getSuperButtonTintList();
        setSupportButtonTintList(null);
        kk5.a(context3, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        int[] iArr = af3.v;
        kk5.b(context3, attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        l65 l65Var = new l65(context3, typedArrayObtainStyledAttributes);
        this.g0 = l65Var.n(2);
        if (this.f0 != null && qj5.c(context3, R.attr.isMaterial3Theme, false)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            if (resourceId == v0 && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f0 = l26.h(context3, R.drawable.mtrl_checkbox_button);
                this.h0 = true;
                if (this.g0 == null) {
                    this.g0 = l26.h(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.j0 = tj5.a(context3, l65Var, 3);
        this.k0 = sc6.e(typedArrayObtainStyledAttributes.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.b0 = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.c0 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.d0 = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.e0 = typedArrayObtainStyledAttributes.getText(8);
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            setCheckedState(typedArrayObtainStyledAttributes.getInt(7, 0));
        }
        l65Var.G();
        a();
    }

    private String getButtonStateDescription() {
        int i = this.l0;
        if (i == 1) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_checked);
        }
        return i == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.a0 == null) {
            int iB = sj5.b(R.attr.colorControlActivated, this);
            int iB2 = sj5.b(R.attr.colorError, this);
            int iB3 = sj5.b(R.attr.colorSurface, this);
            int iB4 = sj5.b(R.attr.colorOnSurface, this);
            this.a0 = new ColorStateList(u0, new int[]{sj5.f(iB3, 1.0f, iB2), sj5.f(iB3, 1.0f, iB), sj5.f(iB3, 0.54f, iB4), sj5.f(iB3, 0.38f, iB4), sj5.f(iB3, 0.38f, iB4)});
        }
        return this.a0;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.i0;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        x3 x3Var;
        Drawable drawableMutate = this.f0;
        ColorStateList colorStateList3 = this.i0;
        PorterDuff.Mode modeB = wf0.b(this);
        if (drawableMutate == null) {
            drawableMutate = null;
        } else if (colorStateList3 != null) {
            drawableMutate = drawableMutate.mutate();
            if (modeB != null) {
                mx0.i(drawableMutate, modeB);
            }
        }
        this.f0 = drawableMutate;
        Drawable drawableMutate2 = this.g0;
        ColorStateList colorStateList4 = this.j0;
        PorterDuff.Mode mode = this.k0;
        if (drawableMutate2 == null) {
            drawableMutate2 = null;
        } else if (colorStateList4 != null) {
            drawableMutate2 = drawableMutate2.mutate();
            if (mode != null) {
                mx0.i(drawableMutate2, mode);
            }
        }
        this.g0 = drawableMutate2;
        if (this.h0) {
            xa xaVar = this.q0;
            if (xaVar != null) {
                va vaVar = xaVar.S;
                Drawable drawable = xaVar.R;
                ks ksVar = this.r0;
                if (drawable != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (ksVar.a == null) {
                        ksVar.a = new sa(ksVar);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(ksVar.a);
                }
                ArrayList arrayList = xaVar.V;
                if (arrayList != null && ksVar != null) {
                    arrayList.remove(ksVar);
                    if (xaVar.V.size() == 0 && (x3Var = xaVar.U) != null) {
                        vaVar.b.removeListener(x3Var);
                        xaVar.U = null;
                    }
                }
                Drawable drawable2 = xaVar.R;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                    if (ksVar.a == null) {
                        ksVar.a = new sa(ksVar);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(ksVar.a);
                } else if (ksVar != null) {
                    if (xaVar.V == null) {
                        xaVar.V = new ArrayList();
                    }
                    if (!xaVar.V.contains(ksVar)) {
                        xaVar.V.add(ksVar);
                        if (xaVar.U == null) {
                            xaVar.U = new x3(xaVar, 1);
                        }
                        vaVar.b.addListener(xaVar.U);
                    }
                }
            }
            Drawable drawable3 = this.f0;
            if ((drawable3 instanceof AnimatedStateListDrawable) && xaVar != null) {
                ((AnimatedStateListDrawable) drawable3).addTransition(R.id.checked, R.id.unchecked, xaVar, false);
                ((AnimatedStateListDrawable) this.f0).addTransition(R.id.indeterminate, R.id.unchecked, xaVar, false);
            }
        }
        Drawable drawable4 = this.f0;
        if (drawable4 != null && (colorStateList2 = this.i0) != null) {
            mx0.h(drawable4, colorStateList2);
        }
        Drawable drawable5 = this.g0;
        if (drawable5 != null && (colorStateList = this.j0) != null) {
            mx0.h(drawable5, colorStateList);
        }
        Drawable drawable6 = this.f0;
        Drawable drawable7 = this.g0;
        if (drawable6 == null) {
            drawable6 = drawable7;
        } else if (drawable7 != null) {
            int intrinsicWidth = drawable7.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable6.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable7.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable6.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable6.getIntrinsicWidth() || intrinsicHeight > drawable6.getIntrinsicHeight()) {
                float f = intrinsicWidth / intrinsicHeight;
                if (f >= drawable6.getIntrinsicWidth() / drawable6.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable6.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable6.getIntrinsicHeight();
                    intrinsicWidth = (int) (f * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable6, drawable7});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable6 = layerDrawable;
        }
        super.setButtonDrawable(drawable6);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f0;
    }

    public Drawable getButtonIconDrawable() {
        return this.g0;
    }

    public ColorStateList getButtonIconTintList() {
        return this.j0;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.k0;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.i0;
    }

    public int getCheckedState() {
        return this.l0;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.e0;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.l0 == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b0 && this.i0 == null && this.j0 == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrCopyOf;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, s0);
        }
        if (this.d0) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, t0);
        }
        for (int i2 = 0; i2 < iArrOnCreateDrawableState.length; i2++) {
            int i3 = iArrOnCreateDrawableState[i2];
            if (i3 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
            } else if (i3 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i2] = 16842912;
            }
            this.m0 = iArrCopyOf;
            return iArrOnCreateDrawableState;
        }
        iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
        iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
        this.m0 = iArrCopyOf;
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.c0 || !TextUtils.isEmpty(getText()) || (drawableA = xf0.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (sc6.d(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            mx0.f(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.d0) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.e0));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof w92)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        w92 w92Var = (w92) parcelable;
        super.onRestoreInstanceState(w92Var.getSuperState());
        setCheckedState(w92Var.R);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        w92 w92Var = new w92(super.onSaveInstanceState());
        w92Var.R = getCheckedState();
        return w92Var;
    }

    @Override // defpackage.cd, android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(l26.h(getContext(), i));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.g0 = drawable;
        a();
    }

    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(l26.h(getContext(), i));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.j0 == colorStateList) {
            return;
        }
        this.j0 = colorStateList;
        a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.k0 == mode) {
            return;
        }
        this.k0 = mode;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.i0 == colorStateList) {
            return;
        }
        this.i0 = colorStateList;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        a();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.c0 = z;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    public void setCheckedState(int i) {
        AutofillManager autofillManager;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.l0 != i) {
            this.l0 = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30 && this.o0 == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.n0) {
                return;
            }
            this.n0 = true;
            LinkedHashSet linkedHashSet = this.W;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw cd2.k(it);
                }
            }
            if (this.l0 != 2 && (onCheckedChangeListener = this.p0) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (i2 >= 26 && (autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class)) != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.n0 = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.e0 = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z) {
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        refreshDrawableState();
        Iterator it = this.V.iterator();
        if (it.hasNext()) {
            throw cd2.k(it);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.p0 = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.o0 = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.b0 = z;
        if (z) {
            wf0.c(this, getMaterialThemeColorsTintList());
        } else {
            wf0.c(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // defpackage.cd, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f0 = drawable;
        this.h0 = false;
        a();
    }
}
