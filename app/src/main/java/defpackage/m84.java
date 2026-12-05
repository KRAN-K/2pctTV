package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.tabs.TabLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class m84 extends LinearLayout {
    public static final /* synthetic */ int f0 = 0;
    public k84 R;
    public TextView S;
    public ImageView T;
    public View U;
    public er V;
    public View W;
    public TextView a0;
    public ImageView b0;
    public Drawable c0;
    public int d0;
    public final /* synthetic */ TabLayout e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m84(TabLayout tabLayout, Context context) {
        super(context);
        this.e0 = tabLayout;
        this.d0 = 2;
        e(context);
        int i = tabLayout.V;
        int i2 = tabLayout.W;
        int i3 = tabLayout.a0;
        int i4 = tabLayout.b0;
        WeakHashMap weakHashMap = zz4.a;
        setPaddingRelative(i, i2, i3, i4);
        setGravity(17);
        setOrientation(!tabLayout.x0 ? 1 : 0);
        setClickable(true);
        pz4.d(this, g83.b(getContext(), 1002));
    }

    private er getBadge() {
        return this.V;
    }

    private er getOrCreateBadge() {
        if (this.V == null) {
            this.V = new er(getContext());
        }
        c();
        er erVar = this.V;
        if (erVar != null) {
            return erVar;
        }
        throw new IllegalStateException("Unable to create badge");
    }

    public final void a(View view) {
        if (this.V == null || view == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
        }
        er erVar = this.V;
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        erVar.setBounds(rect);
        erVar.h(view, null);
        if (erVar.c() != null) {
            erVar.c().setForeground(erVar);
        } else {
            view.getOverlay().add(erVar);
        }
        this.U = view;
    }

    public final void b() {
        if (this.V != null) {
            setClipChildren(true);
            setClipToPadding(true);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(true);
                viewGroup.setClipToPadding(true);
            }
            View view = this.U;
            if (view != null) {
                er erVar = this.V;
                if (erVar != null) {
                    if (erVar.c() != null) {
                        erVar.c().setForeground(null);
                    } else {
                        view.getOverlay().remove(erVar);
                    }
                }
                this.U = null;
            }
        }
    }

    public final void c() {
        k84 k84Var;
        if (this.V != null) {
            if (this.W != null) {
                b();
                return;
            }
            ImageView imageView = this.T;
            if (imageView != null && (k84Var = this.R) != null && k84Var.b != null) {
                if (this.U == imageView) {
                    d(imageView);
                    return;
                } else {
                    b();
                    a(this.T);
                    return;
                }
            }
            TextView textView = this.S;
            if (textView == null || this.R == null) {
                b();
            } else if (this.U == textView) {
                d(textView);
            } else {
                b();
                a(this.S);
            }
        }
    }

    public final void d(View view) {
        er erVar = this.V;
        if (erVar == null || view != this.U) {
            return;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        erVar.setBounds(rect);
        erVar.h(view, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.c0;
        if ((drawable == null || !drawable.isStateful()) ? false : this.c0.setState(drawableState)) {
            invalidate();
            this.e0.invalidate();
        }
    }

    public final void e(Context context) {
        TabLayout tabLayout = this.e0;
        int i = tabLayout.n0;
        if (i != 0) {
            Drawable drawableH = l26.h(context, i);
            this.c0 = drawableH;
            if (drawableH != null && drawableH.isStateful()) {
                this.c0.setState(getDrawableState());
            }
        } else {
            this.c0 = null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        Drawable rippleDrawable = gradientDrawable;
        if (tabLayout.h0 != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(1.0E-5f);
            gradientDrawable2.setColor(-1);
            ColorStateList colorStateList = tabLayout.h0;
            int iB = vj5.b(colorStateList, vj5.c);
            int[] iArr = vj5.b;
            ColorStateList colorStateList2 = new ColorStateList(new int[][]{vj5.d, iArr, StateSet.NOTHING}, new int[]{iB, vj5.b(colorStateList, iArr), vj5.b(colorStateList, vj5.a)});
            boolean z = tabLayout.B0;
            GradientDrawable gradientDrawable3 = gradientDrawable;
            if (z) {
                gradientDrawable3 = null;
            }
            rippleDrawable = new RippleDrawable(colorStateList2, gradientDrawable3, z ? null : gradientDrawable2);
        }
        WeakHashMap weakHashMap = zz4.a;
        setBackground(rippleDrawable);
        tabLayout.invalidate();
    }

    public final void f() {
        int i;
        ViewParent parent;
        k84 k84Var = this.R;
        View view = k84Var != null ? k84Var.f : null;
        if (view != null) {
            ViewParent parent2 = view.getParent();
            if (parent2 != this) {
                if (parent2 != null) {
                    ((ViewGroup) parent2).removeView(view);
                }
                View view2 = this.W;
                if (view2 != null && (parent = view2.getParent()) != null) {
                    ((ViewGroup) parent).removeView(this.W);
                }
                addView(view);
            }
            this.W = view;
            TextView textView = this.S;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.T;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.T.setImageDrawable(null);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.text1);
            this.a0 = textView2;
            if (textView2 != null) {
                this.d0 = textView2.getMaxLines();
            }
            this.b0 = (ImageView) view.findViewById(R.id.icon);
        } else {
            View view3 = this.W;
            if (view3 != null) {
                removeView(view3);
                this.W = null;
            }
            this.a0 = null;
            this.b0 = null;
        }
        if (this.W == null) {
            if (this.T == null) {
                ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(org.clipbox.player.R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                this.T = imageView2;
                addView(imageView2, 0);
            }
            if (this.S == null) {
                TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(org.clipbox.player.R.layout.design_layout_tab_text, (ViewGroup) this, false);
                this.S = textView3;
                addView(textView3);
                this.d0 = this.S.getMaxLines();
            }
            TextView textView4 = this.S;
            TabLayout tabLayout = this.e0;
            textView4.setTextAppearance(tabLayout.c0);
            if (!isSelected() || (i = tabLayout.e0) == -1) {
                this.S.setTextAppearance(tabLayout.d0);
            } else {
                this.S.setTextAppearance(i);
            }
            ColorStateList colorStateList = tabLayout.f0;
            if (colorStateList != null) {
                this.S.setTextColor(colorStateList);
            }
            g(this.S, this.T, true);
            c();
            ImageView imageView3 = this.T;
            if (imageView3 != null) {
                imageView3.addOnLayoutChangeListener(new l84(this, imageView3));
            }
            TextView textView5 = this.S;
            if (textView5 != null) {
                textView5.addOnLayoutChangeListener(new l84(this, textView5));
            }
        } else {
            TextView textView6 = this.a0;
            if (textView6 != null || this.b0 != null) {
                g(textView6, this.b0, false);
            }
        }
        if (k84Var == null || TextUtils.isEmpty(k84Var.d)) {
            return;
        }
        setContentDescription(k84Var.d);
    }

    public final void g(TextView textView, ImageView imageView, boolean z) {
        boolean z2;
        Drawable drawable;
        k84 k84Var = this.R;
        Drawable drawableMutate = (k84Var == null || (drawable = k84Var.b) == null) ? null : drawable.mutate();
        TabLayout tabLayout = this.e0;
        if (drawableMutate != null) {
            mx0.h(drawableMutate, tabLayout.g0);
            PorterDuff.Mode mode = tabLayout.k0;
            if (mode != null) {
                mx0.i(drawableMutate, mode);
            }
        }
        k84 k84Var2 = this.R;
        CharSequence charSequence = k84Var2 != null ? k84Var2.c : null;
        if (imageView != null) {
            if (drawableMutate != null) {
                imageView.setImageDrawable(drawableMutate);
                imageView.setVisibility(0);
                setVisibility(0);
            } else {
                imageView.setVisibility(8);
                imageView.setImageDrawable(null);
            }
        }
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        if (textView != null) {
            if (zIsEmpty) {
                z2 = false;
            } else {
                this.R.getClass();
                z2 = true;
            }
            textView.setText(!zIsEmpty ? charSequence : null);
            textView.setVisibility(z2 ? 0 : 8);
            if (!zIsEmpty) {
                setVisibility(0);
            }
        } else {
            z2 = false;
        }
        if (z && imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            int iB = (z2 && imageView.getVisibility() == 0) ? (int) sc6.b(getContext(), 8) : 0;
            if (tabLayout.x0) {
                if (iB != marginLayoutParams.getMarginEnd()) {
                    marginLayoutParams.setMarginEnd(iB);
                    marginLayoutParams.bottomMargin = 0;
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            } else if (iB != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = iB;
                marginLayoutParams.setMarginEnd(0);
                imageView.setLayoutParams(marginLayoutParams);
                imageView.requestLayout();
            }
        }
        k84 k84Var3 = this.R;
        CharSequence charSequence2 = k84Var3 != null ? k84Var3.d : null;
        if (zIsEmpty) {
            charSequence = charSequence2;
        }
        i96.b(this, charSequence);
    }

    public int getContentHeight() {
        View[] viewArr = {this.S, this.T, this.W};
        int iMax = 0;
        int iMin = 0;
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            View view = viewArr[i];
            if (view != null && view.getVisibility() == 0) {
                iMin = z ? Math.min(iMin, view.getTop()) : view.getTop();
                iMax = z ? Math.max(iMax, view.getBottom()) : view.getBottom();
                z = true;
            }
        }
        return iMax - iMin;
    }

    public int getContentWidth() {
        View[] viewArr = {this.S, this.T, this.W};
        int iMax = 0;
        int iMin = 0;
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            View view = viewArr[i];
            if (view != null && view.getVisibility() == 0) {
                iMin = z ? Math.min(iMin, view.getLeft()) : view.getLeft();
                iMax = z ? Math.max(iMax, view.getRight()) : view.getRight();
                z = true;
            }
        }
        return iMax - iMin;
    }

    public k84 getTab() {
        return this.R;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        Context context;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
        er erVar = this.V;
        if (erVar != null && erVar.isVisible()) {
            er erVar2 = this.V;
            gr grVar = erVar2.V;
            CharSequence quantityString = null;
            if (erVar2.isVisible()) {
                fr frVar = grVar.b;
                if (frVar.a0 != null) {
                    quantityString = frVar.f0;
                    if (quantityString == null) {
                        quantityString = erVar2.V.b.a0;
                    }
                } else if (!erVar2.f()) {
                    quantityString = frVar.g0;
                } else if (frVar.h0 != 0 && (context = (Context) erVar2.R.get()) != null) {
                    if (erVar2.Y != -2) {
                        int iD = erVar2.d();
                        int i = erVar2.Y;
                        if (iD <= i) {
                            quantityString = context.getResources().getQuantityString(frVar.h0, erVar2.d(), Integer.valueOf(erVar2.d()));
                        } else {
                            quantityString = context.getString(frVar.i0, Integer.valueOf(i));
                        }
                    } else {
                        quantityString = context.getResources().getQuantityString(frVar.h0, erVar2.d(), Integer.valueOf(erVar2.d()));
                    }
                }
            }
            accessibilityNodeInfoCompatWrap.setContentDescription(quantityString);
        }
        accessibilityNodeInfoCompatWrap.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, this.R.e, 1, false, isSelected()));
        if (isSelected()) {
            accessibilityNodeInfoCompatWrap.setClickable(false);
            accessibilityNodeInfoCompatWrap.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
        }
        accessibilityNodeInfoCompatWrap.setRoleDescription(getResources().getString(org.clipbox.player.R.string.item_view_role_description));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        TabLayout tabLayout = this.e0;
        int tabMaxWidth = tabLayout.getTabMaxWidth();
        if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
            i = View.MeasureSpec.makeMeasureSpec(tabLayout.o0, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.S != null) {
            float f = tabLayout.l0;
            int i3 = this.d0;
            ImageView imageView = this.T;
            if (imageView == null || imageView.getVisibility() != 0) {
                TextView textView = this.S;
                if (textView != null && textView.getLineCount() > 1) {
                    f = tabLayout.m0;
                }
            } else {
                i3 = 1;
            }
            float textSize = this.S.getTextSize();
            int lineCount = this.S.getLineCount();
            int maxLines = this.S.getMaxLines();
            if (f != textSize || (maxLines >= 0 && i3 != maxLines)) {
                if (tabLayout.w0 == 1 && f > textSize && lineCount == 1) {
                    Layout layout = this.S.getLayout();
                    if (layout == null) {
                        return;
                    }
                    if ((f / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                        return;
                    }
                }
                this.S.setTextSize(0, f);
                this.S.setMaxLines(i3);
                super.onMeasure(i, i2);
            }
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (this.R == null) {
            return zPerformClick;
        }
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        k84 k84Var = this.R;
        TabLayout tabLayout = k84Var.g;
        if (tabLayout == null) {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
        tabLayout.k(k84Var, true);
        return true;
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        isSelected();
        super.setSelected(z);
        TextView textView = this.S;
        if (textView != null) {
            textView.setSelected(z);
        }
        ImageView imageView = this.T;
        if (imageView != null) {
            imageView.setSelected(z);
        }
        View view = this.W;
        if (view != null) {
            view.setSelected(z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    public void setTab(k84 k84Var) {
        boolean z;
        if (k84Var != this.R) {
            this.R = k84Var;
            f();
            k84 k84Var2 = this.R;
            if (k84Var2 == null) {
                z = false;
            } else {
                TabLayout tabLayout = k84Var2.g;
                if (tabLayout == null) {
                    throw new IllegalArgumentException("Tab not attached to a TabLayout");
                }
                int selectedTabPosition = tabLayout.getSelectedTabPosition();
                if (selectedTabPosition == -1 || selectedTabPosition != k84Var2.e) {
                    z = false;
                } else {
                    z = true;
                }
            }
            setSelected(z);
        }
    }
}
