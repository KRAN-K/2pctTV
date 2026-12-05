package defpackage;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.accessibility.AccessibilityManagerCompat;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r31 extends LinearLayout {
    public final TextInputLayout R;
    public final FrameLayout S;
    public final CheckableImageButton T;
    public ColorStateList U;
    public PorterDuff.Mode V;
    public View.OnLongClickListener W;
    public final CheckableImageButton a0;
    public final di b0;
    public int c0;
    public final LinkedHashSet d0;
    public ColorStateList e0;
    public PorterDuff.Mode f0;
    public int g0;
    public ImageView.ScaleType h0;
    public View.OnLongClickListener i0;
    public CharSequence j0;
    public final jf k0;
    public boolean l0;
    public EditText m0;
    public final AccessibilityManager n0;
    public AccessibilityManagerCompat.TouchExplorationStateChangeListener o0;
    public final p31 p0;

    public r31(TextInputLayout textInputLayout, l65 l65Var) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.c0 = 0;
        this.d0 = new LinkedHashSet();
        this.p0 = new p31(this);
        q31 q31Var = new q31(this);
        this.n0 = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.R = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.S = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonA = a(this, layoutInflaterFrom, R.id.text_input_error_icon);
        this.T = checkableImageButtonA;
        CheckableImageButton checkableImageButtonA2 = a(frameLayout, layoutInflaterFrom, R.id.text_input_end_icon);
        this.a0 = checkableImageButtonA2;
        di diVar = new di();
        diVar.c = new SparseArray();
        diVar.d = this;
        TypedArray typedArray = (TypedArray) l65Var.T;
        diVar.a = typedArray.getResourceId(28, 0);
        diVar.b = typedArray.getResourceId(52, 0);
        this.b0 = diVar;
        jf jfVar = new jf(getContext(), null);
        this.k0 = jfVar;
        TypedArray typedArray2 = (TypedArray) l65Var.T;
        if (typedArray2.hasValue(38)) {
            this.U = tj5.a(getContext(), l65Var, 38);
        }
        if (typedArray2.hasValue(39)) {
            this.V = sc6.e(typedArray2.getInt(39, -1), null);
        }
        if (typedArray2.hasValue(37)) {
            i(l65Var.n(37));
        }
        checkableImageButtonA.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = zz4.a;
        checkableImageButtonA.setImportantForAccessibility(2);
        checkableImageButtonA.setClickable(false);
        checkableImageButtonA.setPressable(false);
        checkableImageButtonA.setFocusable(false);
        if (!typedArray2.hasValue(53)) {
            if (typedArray2.hasValue(32)) {
                this.e0 = tj5.a(getContext(), l65Var, 32);
            }
            if (typedArray2.hasValue(33)) {
                this.f0 = sc6.e(typedArray2.getInt(33, -1), null);
            }
        }
        if (typedArray2.hasValue(30)) {
            g(typedArray2.getInt(30, 0));
            if (typedArray2.hasValue(27) && checkableImageButtonA2.getContentDescription() != (text = typedArray2.getText(27))) {
                checkableImageButtonA2.setContentDescription(text);
            }
            checkableImageButtonA2.setCheckable(typedArray2.getBoolean(26, true));
        } else if (typedArray2.hasValue(53)) {
            if (typedArray2.hasValue(54)) {
                this.e0 = tj5.a(getContext(), l65Var, 54);
            }
            if (typedArray2.hasValue(55)) {
                this.f0 = sc6.e(typedArray2.getInt(55, -1), null);
            }
            g(typedArray2.getBoolean(53, false) ? 1 : 0);
            CharSequence text2 = typedArray2.getText(51);
            if (checkableImageButtonA2.getContentDescription() != text2) {
                checkableImageButtonA2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray2.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.g0) {
            this.g0 = dimensionPixelSize;
            checkableImageButtonA2.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA2.setMinimumHeight(dimensionPixelSize);
            checkableImageButtonA.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray2.hasValue(31)) {
            ImageView.ScaleType scaleTypeB = gv1.b(typedArray2.getInt(31, -1));
            this.h0 = scaleTypeB;
            checkableImageButtonA2.setScaleType(scaleTypeB);
            checkableImageButtonA.setScaleType(scaleTypeB);
        }
        jfVar.setVisibility(8);
        jfVar.setId(R.id.textinput_suffix_text);
        jfVar.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        jfVar.setAccessibilityLiveRegion(1);
        jfVar.setTextAppearance(typedArray2.getResourceId(72, 0));
        if (typedArray2.hasValue(73)) {
            jfVar.setTextColor(l65Var.l(73));
        }
        CharSequence text3 = typedArray2.getText(71);
        this.j0 = TextUtils.isEmpty(text3) ? null : text3;
        jfVar.setText(text3);
        n();
        frameLayout.addView(checkableImageButtonA2);
        addView(jfVar);
        addView(frameLayout);
        addView(checkableImageButtonA);
        textInputLayout.V0.add(q31Var);
        if (textInputLayout.U != null) {
            q31Var.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new i6(this, 3));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i);
        if (tj5.e(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    public final s31 b() {
        s31 ml0Var;
        int i = this.c0;
        di diVar = this.b0;
        SparseArray sparseArray = (SparseArray) diVar.c;
        s31 s31Var = (s31) sparseArray.get(i);
        if (s31Var != null) {
            return s31Var;
        }
        r31 r31Var = (r31) diVar.d;
        if (i == -1) {
            ml0Var = new ml0(r31Var, 0);
        } else if (i == 0) {
            ml0Var = new ml0(r31Var, 1);
        } else if (i == 1) {
            ml0Var = new sx2(r31Var, diVar.b);
        } else if (i == 2) {
            ml0Var = new gb0(r31Var);
        } else {
            if (i != 3) {
                throw new IllegalArgumentException(cd2.l(i, "Invalid end icon mode: "));
            }
            ml0Var = new jz0(r31Var);
        }
        sparseArray.append(i, ml0Var);
        return ml0Var;
    }

    public final int c() {
        int marginStart;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.a0;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        WeakHashMap weakHashMap = zz4.a;
        return this.k0.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean d() {
        return this.S.getVisibility() == 0 && this.a0.getVisibility() == 0;
    }

    public final boolean e() {
        return this.T.getVisibility() == 0;
    }

    public final void f(boolean z) {
        boolean z2;
        boolean zIsActivated;
        boolean z3;
        s31 s31VarB = b();
        boolean zJ = s31VarB.j();
        CheckableImageButton checkableImageButton = this.a0;
        boolean z4 = true;
        if (!zJ || (z3 = checkableImageButton.U) == s31VarB.k()) {
            z2 = false;
        } else {
            checkableImageButton.setChecked(!z3);
            z2 = true;
        }
        if (!(s31VarB instanceof jz0) || (zIsActivated = checkableImageButton.isActivated()) == ((jz0) s31VarB).l) {
            z4 = z2;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z || z4) {
            gv1.f(this.R, checkableImageButton, this.e0);
        }
    }

    public final void g(int i) {
        if (this.c0 == i) {
            return;
        }
        s31 s31VarB = b();
        AccessibilityManagerCompat.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.o0;
        AccessibilityManager accessibilityManager = this.n0;
        if (touchExplorationStateChangeListener != null && accessibilityManager != null) {
            AccessibilityManagerCompat.removeTouchExplorationStateChangeListener(accessibilityManager, touchExplorationStateChangeListener);
        }
        this.o0 = null;
        s31VarB.r();
        this.c0 = i;
        Iterator it = this.d0.iterator();
        if (it.hasNext()) {
            throw cd2.k(it);
        }
        h(i != 0);
        s31 s31VarB2 = b();
        int iD = this.b0.a;
        if (iD == 0) {
            iD = s31VarB2.d();
        }
        Drawable drawableH = iD != 0 ? l26.h(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.a0;
        checkableImageButton.setImageDrawable(drawableH);
        TextInputLayout textInputLayout = this.R;
        if (drawableH != null) {
            gv1.a(textInputLayout, checkableImageButton, this.e0, this.f0);
            gv1.f(textInputLayout, checkableImageButton, this.e0);
        }
        int iC = s31VarB2.c();
        CharSequence text = iC != 0 ? getResources().getText(iC) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(s31VarB2.j());
        if (!s31VarB2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        s31VarB2.q();
        AccessibilityManagerCompat.TouchExplorationStateChangeListener touchExplorationStateChangeListenerH = s31VarB2.h();
        this.o0 = touchExplorationStateChangeListenerH;
        if (touchExplorationStateChangeListenerH != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = zz4.a;
            if (isAttachedToWindow()) {
                AccessibilityManagerCompat.addTouchExplorationStateChangeListener(accessibilityManager, this.o0);
            }
        }
        View.OnClickListener onClickListenerF = s31VarB2.f();
        View.OnLongClickListener onLongClickListener = this.i0;
        checkableImageButton.setOnClickListener(onClickListenerF);
        gv1.g(checkableImageButton, onLongClickListener);
        EditText editText = this.m0;
        if (editText != null) {
            s31VarB2.l(editText);
            j(s31VarB2);
        }
        gv1.a(textInputLayout, checkableImageButton, this.e0, this.f0);
        f(true);
    }

    public final void h(boolean z) {
        if (d() != z) {
            this.a0.setVisibility(z ? 0 : 8);
            k();
            m();
            this.R.q();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.T;
        checkableImageButton.setImageDrawable(drawable);
        l();
        gv1.a(this.R, checkableImageButton, this.U, this.V);
    }

    public final void j(s31 s31Var) {
        if (this.m0 == null) {
            return;
        }
        if (s31Var.e() != null) {
            this.m0.setOnFocusChangeListener(s31Var.e());
        }
        if (s31Var.g() != null) {
            this.a0.setOnFocusChangeListener(s31Var.g());
        }
    }

    public final void k() {
        this.S.setVisibility((this.a0.getVisibility() != 0 || e()) ? 8 : 0);
        setVisibility((d() || e() || ((this.j0 == null || this.l0) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.T;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.R;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.d0.q && textInputLayout.m()) ? 0 : 8);
        k();
        m();
        if (this.c0 != 0) {
            return;
        }
        textInputLayout.q();
    }

    public final void m() {
        int paddingEnd;
        TextInputLayout textInputLayout = this.R;
        if (textInputLayout.U == null) {
            return;
        }
        if (d() || e()) {
            paddingEnd = 0;
        } else {
            EditText editText = textInputLayout.U;
            WeakHashMap weakHashMap = zz4.a;
            paddingEnd = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.U.getPaddingTop();
        int paddingBottom = textInputLayout.U.getPaddingBottom();
        WeakHashMap weakHashMap2 = zz4.a;
        this.k0.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void n() {
        jf jfVar = this.k0;
        int visibility = jfVar.getVisibility();
        int i = (this.j0 == null || this.l0) ? 8 : 0;
        if (visibility != i) {
            b().o(i == 0);
        }
        k();
        jfVar.setVisibility(i);
        this.R.q();
    }
}
