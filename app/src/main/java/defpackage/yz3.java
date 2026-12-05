package defpackage;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yz3 extends LinearLayout {
    public final TextInputLayout R;
    public final jf S;
    public CharSequence T;
    public final CheckableImageButton U;
    public ColorStateList V;
    public PorterDuff.Mode W;
    public int a0;
    public ImageView.ScaleType b0;
    public View.OnLongClickListener c0;
    public boolean d0;

    public yz3(TextInputLayout textInputLayout, l65 l65Var) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.R = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.U = checkableImageButton;
        jf jfVar = new jf(getContext(), null);
        this.S = jfVar;
        if (tj5.e(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.c0;
        checkableImageButton.setOnClickListener(null);
        gv1.g(checkableImageButton, onLongClickListener);
        this.c0 = null;
        checkableImageButton.setOnLongClickListener(null);
        gv1.g(checkableImageButton, null);
        TypedArray typedArray = (TypedArray) l65Var.T;
        if (typedArray.hasValue(69)) {
            this.V = tj5.a(getContext(), l65Var, 69);
        }
        if (typedArray.hasValue(70)) {
            this.W = sc6.e(typedArray.getInt(70, -1), null);
        }
        if (typedArray.hasValue(66)) {
            b(l65Var.n(66));
            if (typedArray.hasValue(65) && checkableImageButton.getContentDescription() != (text = typedArray.getText(65))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(64, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.a0) {
            this.a0 = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(68)) {
            ImageView.ScaleType scaleTypeB = gv1.b(typedArray.getInt(68, -1));
            this.b0 = scaleTypeB;
            checkableImageButton.setScaleType(scaleTypeB);
        }
        jfVar.setVisibility(8);
        jfVar.setId(R.id.textinput_prefix_text);
        jfVar.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap weakHashMap = zz4.a;
        jfVar.setAccessibilityLiveRegion(1);
        jfVar.setTextAppearance(typedArray.getResourceId(60, 0));
        if (typedArray.hasValue(61)) {
            jfVar.setTextColor(l65Var.l(61));
        }
        CharSequence text2 = typedArray.getText(59);
        this.T = TextUtils.isEmpty(text2) ? null : text2;
        jfVar.setText(text2);
        e();
        addView(checkableImageButton);
        addView(jfVar);
    }

    public final int a() {
        int marginEnd;
        CheckableImageButton checkableImageButton = this.U;
        if (checkableImageButton.getVisibility() == 0) {
            marginEnd = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            marginEnd = 0;
        }
        WeakHashMap weakHashMap = zz4.a;
        return this.S.getPaddingStart() + getPaddingStart() + marginEnd;
    }

    public final void b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.U;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.V;
            PorterDuff.Mode mode = this.W;
            TextInputLayout textInputLayout = this.R;
            gv1.a(textInputLayout, checkableImageButton, colorStateList, mode);
            c(true);
            gv1.f(textInputLayout, checkableImageButton, this.V);
            return;
        }
        c(false);
        View.OnLongClickListener onLongClickListener = this.c0;
        checkableImageButton.setOnClickListener(null);
        gv1.g(checkableImageButton, onLongClickListener);
        this.c0 = null;
        checkableImageButton.setOnLongClickListener(null);
        gv1.g(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void c(boolean z) {
        CheckableImageButton checkableImageButton = this.U;
        if ((checkableImageButton.getVisibility() == 0) != z) {
            checkableImageButton.setVisibility(z ? 0 : 8);
            d();
            e();
        }
    }

    public final void d() {
        int paddingStart;
        EditText editText = this.R.U;
        if (editText == null) {
            return;
        }
        if (this.U.getVisibility() == 0) {
            paddingStart = 0;
        } else {
            WeakHashMap weakHashMap = zz4.a;
            paddingStart = editText.getPaddingStart();
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = zz4.a;
        this.S.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void e() {
        int i = (this.T == null || this.d0) ? 8 : 0;
        setVisibility((this.U.getVisibility() == 0 || i == 0) ? 0 : 8);
        this.S.setVisibility(i);
        this.R.q();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
