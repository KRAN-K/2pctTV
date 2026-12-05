package org.clipbox.player.tv.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.crypto.tink.subtle.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.a42;
import defpackage.aa6;
import defpackage.bf1;
import defpackage.c24;
import defpackage.cl;
import defpackage.cu3;
import defpackage.da4;
import defpackage.df1;
import defpackage.ga6;
import defpackage.gj0;
import defpackage.hj0;
import defpackage.hl1;
import defpackage.ic0;
import defpackage.j93;
import defpackage.jc0;
import defpackage.kc0;
import defpackage.kp4;
import defpackage.lp4;
import defpackage.lv1;
import defpackage.ma4;
import defpackage.mp4;
import defpackage.mv1;
import defpackage.n21;
import defpackage.np4;
import defpackage.q46;
import defpackage.rv;
import defpackage.tb3;
import defpackage.u02;
import defpackage.v5;
import defpackage.v66;
import defpackage.w5;
import defpackage.xb3;
import defpackage.xn4;
import defpackage.xv1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.clipbox.player.R;
import org.clipbox.player.tv.widget.TvNavBar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvNavBar extends TvPanel {
    public static final /* synthetic */ int C0 = 0;
    public df1 A0;
    public boolean B0;
    public final boolean s0;
    public final LinearLayout t0;
    public boolean u0;
    public WeakReference v0;
    public final rv w0;
    public final LinkedHashMap x0;
    public String y0;
    public u02 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TvNavBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        xv1.f(context, "context");
        j93 j93Var = j93.a;
        boolean zQ0 = j93.q0(context);
        this.s0 = zQ0;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(zQ0 ? 1 : 0);
        linearLayout.setGravity(zQ0 ? 8388611 : 16);
        int iE = e(6.0f);
        if (zQ0) {
            linearLayout.setPadding(iE, iE, iE, iE);
        } else {
            linearLayout.setPadding(iE, 0, iE, 0);
        }
        linearLayout.setDescendantFocusability(262144);
        linearLayout.setFocusable(false);
        this.t0 = linearLayout;
        this.w0 = new rv(this, 2);
        this.x0 = new LinkedHashMap();
        addView(linearLayout, new FrameLayout.LayoutParams(-2, zQ0 ? -2 : -1));
        setDescendantFocusability(262144);
        setFocusable(false);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    public static void a(TvNavBar tvNavBar, View view, View view2) {
        boolean z;
        if (view2 != null) {
            boolean z2 = xn4.a;
            if (xn4.o(view2, tvNavBar)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        tvNavBar.setExpanded(z);
        if (!z && view != null) {
            boolean z3 = xn4.a;
            if (xn4.o(view, tvNavBar)) {
                tvNavBar.v0 = null;
            }
        }
        if (z && tvNavBar.s0 && view != null) {
            boolean z4 = xn4.a;
            if (xn4.o(view, tvNavBar)) {
                return;
            }
            WeakReference weakReference = tvNavBar.v0;
            if ((weakReference != null ? (View) weakReference.get() : null) == null) {
                tvNavBar.v0 = new WeakReference(view);
                String str = tvNavBar.y0;
                View view3 = str != null ? (View) tvNavBar.x0.get(str) : null;
                if (view3 == null || view3 == view2) {
                    return;
                }
                xv1.c(view2);
                if (xn4.o(view2, view3)) {
                    return;
                }
                tvNavBar.post(new w5(14, view3));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void k(int i, TextView textView, TvNavBar tvNavBar) {
        float fFloatValue;
        int left = (tvNavBar.getLeft() - textView.getLeft()) - i;
        if (left <= 0) {
            textView.setVisibility(4);
            return;
        }
        textView.setVisibility(0);
        if (Build.VERSION.SDK_INT >= 27) {
            ma4.h(textView, 0);
        } else if (textView instanceof cl) {
            ((cl) textView).setAutoSizeTextTypeWithDefaults(0);
        }
        Object tag = textView.getTag(R.id.tv_nav_title_size);
        Float f = tag instanceof Float ? (Float) tag : null;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            float textSize = textView.getTextSize();
            textView.setTag(R.id.tv_nav_title_size, Float.valueOf(textSize));
            fFloatValue = textSize;
        }
        textView.setTextSize(0, fFloatValue);
        textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = textView.getMeasuredWidth();
        if (measuredWidth <= left) {
            if (textView.getLayoutParams().width != -2) {
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                layoutParams.width = -2;
                textView.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        TextPaint paint = textView.getPaint();
        float textSize2 = paint.getTextSize();
        paint.setTextSize(19 * tvNavBar.getResources().getDisplayMetrics().scaledDensity);
        CharSequence text = textView.getText();
        String string = text != null ? text.toString() : null;
        if (string == null) {
            string = "";
        }
        float fMeasureText = paint.measureText(string);
        paint.setTextSize(textSize2);
        float f2 = left;
        if (f2 < fMeasureText) {
            textView.setVisibility(4);
            return;
        }
        if (textView.getLayoutParams().width != -2) {
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            layoutParams2.width = -2;
            textView.setLayoutParams(layoutParams2);
        }
        textView.setTextSize(0, (f2 / measuredWidth) * fFloatValue * 0.98f);
    }

    private final void setExpanded(boolean z) {
        if (!this.s0 || this.u0 == z) {
            return;
        }
        this.u0 = z;
        Collection collectionValues = this.x0.values();
        xv1.e(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            View viewFindViewById = ((View) it.next()).findViewById(R.id.tvNavLabel);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(z ? 0 : 8);
            }
        }
    }

    public final void b() {
        for (Map.Entry entry : this.x0.entrySet()) {
            String str = (String) entry.getKey();
            View view = (View) entry.getValue();
            boolean zA = xv1.a(str, this.y0);
            TextView textView = (TextView) view.findViewById(R.id.tvNavLabel);
            ImageView imageView = (ImageView) view.findViewById(R.id.tvNavIcon);
            boolean z = this.s0;
            int i = R.drawable.tv_nav_pill_active;
            int i2 = R.color.tv_text_secondary;
            if (z) {
                if (!zA) {
                    i = 0;
                }
                view.setBackgroundResource(i);
                if (textView != null) {
                    textView.setTextColor(c(zA ? R.color.tv_text_on_light : R.color.tv_text_secondary));
                }
                if (textView != null) {
                    textView.setTypeface(null, zA ? 1 : 0);
                }
                if (!this.B0 || !xv1.a(str, "account")) {
                    if (!xv1.a(str, "vip") && imageView != null) {
                        if (zA) {
                            i2 = R.color.tv_text_on_light;
                        }
                        imageView.setColorFilter(c(i2));
                    }
                }
            } else if (textView != null) {
                if (!zA) {
                    i = 0;
                }
                view.setBackgroundResource(i);
                if (zA) {
                    i2 = R.color.tv_text_on_light;
                }
                textView.setTextColor(c(i2));
                textView.setTypeface(null, zA ? 1 : 0);
                if (imageView != null) {
                    imageView.setVisibility(zA ? 0 : 8);
                }
                if (imageView != null) {
                    imageView.setColorFilter(c(R.color.tv_text_on_light));
                }
            } else if (!this.B0 || !xv1.a(str, "account")) {
                if (!xv1.a(str, "vip") && imageView != null) {
                    if (zA) {
                        i2 = R.color.tv_text_primary;
                    }
                    imageView.setColorFilter(c(i2));
                }
            }
        }
    }

    public final int c(int i) {
        return hj0.a(getContext(), i);
    }

    public final View d() {
        if (!this.s0) {
            View view = new View(getContext());
            view.setBackgroundResource(R.drawable.tv_hairline);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(e(1.0f), e(22.0f));
            layoutParams.setMarginStart(e(10.0f));
            layoutParams.setMarginEnd(e(10.0f));
            view.setLayoutParams(layoutParams);
            return view;
        }
        np4 np4Var = new np4(this, getContext());
        np4Var.setBackgroundResource(R.drawable.tv_hairline);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, e(1.0f));
        layoutParams2.topMargin = e(8.0f);
        layoutParams2.bottomMargin = e(8.0f);
        layoutParams2.setMarginStart(e(8.0f));
        layoutParams2.setMarginEnd(e(8.0f));
        np4Var.setLayoutParams(layoutParams2);
        return np4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        xv1.f(keyEvent, "event");
        if (keyEvent.getAction() == 0) {
            Collection collectionValues = this.x0.values();
            xv1.e(collectionValues, "<get-values>(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (((View) obj).getVisibility() == 0) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i = -1;
                    break;
                }
                Object obj2 = arrayList.get(i2);
                i2++;
                if (((View) obj2).hasFocus()) {
                    break;
                }
                i++;
            }
            if (i >= 0 && this.s0) {
                switch (keyEvent.getKeyCode()) {
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        if (i == 0) {
                            return true;
                        }
                        break;
                    case 20:
                        if (i == jc0.u(arrayList)) {
                            return true;
                        }
                        break;
                    case 21:
                    case 22:
                        return true;
                }
            } else if (i >= 0) {
                if (keyEvent.getKeyCode() == 21 && i == 0) {
                    return true;
                }
                if (keyEvent.getKeyCode() == 22 && i == jc0.u(arrayList)) {
                    return true;
                }
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final int e(float f) {
        return (int) (f * getResources().getDisplayMetrics().density);
    }

    public final boolean f() {
        String str = this.y0;
        LinkedHashMap linkedHashMap = this.x0;
        View view = (View) linkedHashMap.get(str);
        if (view == null || !view.requestFocus()) {
            Collection collectionValues = linkedHashMap.values();
            xv1.e(collectionValues, "<get-values>(...)");
            Collection collection = collectionValues;
            Object next = null;
            if (collection instanceof List) {
                List list = (List) collection;
                if (!list.isEmpty()) {
                    next = list.get(0);
                }
            } else {
                Iterator it = collection.iterator();
                if (it.hasNext()) {
                    next = it.next();
                }
            }
            View view2 = (View) next;
            if (view2 == null || !view2.requestFocus()) {
                return false;
            }
        }
        return true;
    }

    public final void g(View... viewArr) {
        if (this.s0) {
            bringToFront();
            Context context = getContext();
            xv1.e(context, "getContext(...)");
            int iC = ga6.c(context);
            int length = viewArr.length;
            for (int i = 0; i < length; i++) {
                View view = viewArr[i];
                ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    Object tag = view.getTag(R.id.tv_nav_room_made);
                    Boolean bool = Boolean.TRUE;
                    if (!xv1.a(tag, bool)) {
                        view.setTag(R.id.tv_nav_room_made, bool);
                        marginLayoutParams.setMarginStart(marginLayoutParams.getMarginStart() + iC);
                        view.setLayoutParams(marginLayoutParams);
                    }
                }
            }
        }
    }

    public final mp4 h(KeyEvent keyEvent, View view, df1 df1Var, bf1 bf1Var) {
        mp4 mp4Var = mp4.S;
        if (!this.s0 || keyEvent.getAction() != 0) {
            return mp4.R;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 21 && keyCode != 22 && keyCode != 19 && keyCode != 20) {
            return mp4.R;
        }
        Object parent = getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 == null) {
            return mp4.R;
        }
        if (view != null) {
            boolean z = xn4.a;
            if (xn4.o(view, view2)) {
                int i = 0;
                boolean z2 = getLayoutDirection() == 1;
                int i2 = z2 ? 22 : 21;
                int i3 = z2 ? 21 : 22;
                if (!xn4.o(view, this)) {
                    if (keyCode == i2 && ((Boolean) df1Var.invoke(view)).booleanValue()) {
                        if (keyEvent.getRepeatCount() <= 0) {
                            this.v0 = new WeakReference(view);
                            if (!f()) {
                                this.v0 = null;
                            }
                        }
                    }
                    return mp4.R;
                }
                if (keyCode == i3) {
                    WeakReference weakReference = this.v0;
                    View view3 = weakReference != null ? (View) weakReference.get() : null;
                    this.v0 = null;
                    if (view3 == null || !view3.isAttachedToWindow() || !view3.isShown() || !xn4.o(view3, view2) || !view3.requestFocus()) {
                        bf1Var.invoke();
                        return mp4Var;
                    }
                } else if (keyCode != i2) {
                    boolean z3 = keyCode == 20;
                    LinearLayout linearLayout = this.t0;
                    mv1 mv1VarH = q46.h(0, linearLayout.getChildCount());
                    ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
                    Iterator it = mv1VarH.iterator();
                    while (true) {
                        lv1 lv1Var = (lv1) it;
                        if (!lv1Var.T) {
                            break;
                        }
                        arrayList.add(linearLayout.getChildAt(lv1Var.nextInt()));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        View view4 = (View) obj;
                        if (view4.isShown() && view4.isFocusable()) {
                            arrayList2.add(obj);
                        }
                    }
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size2) {
                            i = -1;
                            break;
                        }
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        View view5 = (View) obj2;
                        if (view5 == view) {
                            break;
                        }
                        boolean z4 = xn4.a;
                        if (xn4.o(view, view5)) {
                            break;
                        }
                        i++;
                    }
                    if (i >= 0) {
                        View view6 = (View) ic0.W(z3 ? i + 1 : i - 1, arrayList2);
                        if (view6 != null) {
                            view6.requestFocus();
                        }
                    }
                    mp4 mp4Var2 = mp4.R;
                    return mp4Var;
                }
                return mp4Var;
            }
        }
        return mp4.R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public final void i() {
        boolean z;
        TextView textView;
        j93 j93Var = j93.a;
        Context context = getContext();
        xv1.e(context, "getContext(...)");
        if (j93Var.z(context)) {
            Context context2 = getContext();
            xv1.e(context2, "getContext(...)");
            if (j93Var.c(context2).equals("founders")) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        LinkedHashMap linkedHashMap = this.x0;
        View view = (View) linkedHashMap.get("vip");
        if (view != null) {
            view.setVisibility((!z || xv1.a(this.y0, "vip")) ? 0 : 8);
        }
        View view2 = (View) linkedHashMap.get("account");
        if (view2 != null && (textView = (TextView) view2.findViewById(R.id.tvNavLabel)) != null) {
            List list = tb3.a;
            Context context3 = getContext();
            xv1.e(context3, "getContext(...)");
            xb3 xb3VarL = tb3.l(context3);
            textView.setText(xb3VarL != null ? xb3VarL.b : getContext().getString(R.string.settings_account));
        }
        View view3 = (View) linkedHashMap.get("account");
        ImageView imageView = view3 != null ? (ImageView) view3.findViewById(R.id.tvNavIcon) : null;
        if (imageView == null) {
            return;
        }
        Context context4 = getContext();
        xv1.e(context4, "getContext(...)");
        Drawable drawableA = aa6.a(context4, e(this.s0 ? 40.0f : 44.0f));
        this.B0 = drawableA != null;
        if (drawableA != null) {
            imageView.setPadding(e(4.0f), e(4.0f), e(4.0f), e(4.0f));
            Context context5 = getContext();
            xv1.e(context5, "getContext(...)");
            if (j93Var.z(context5)) {
                Context context6 = getContext();
                xv1.e(context6, "getContext(...)");
                String strC = j93Var.c(context6);
                if (c24.J(strC)) {
                    Context context7 = getContext();
                    xv1.e(context7, "getContext(...)");
                    strC = j93Var.A(context7) ? "vip" : "";
                }
                if (strC.equals("vip") || strC.equals("founders")) {
                    Drawable drawableB = gj0.b(getContext(), strC.equals("founders") ? R.drawable.ic_badge_founders : R.drawable.ic_crown);
                    if (drawableB != null) {
                        int intrinsicWidth = drawableA.getIntrinsicWidth();
                        Integer numValueOf = Integer.valueOf(intrinsicWidth);
                        if (intrinsicWidth <= 0) {
                            numValueOf = null;
                        }
                        int iIntValue = numValueOf != null ? numValueOf.intValue() : e(40.0f);
                        int intrinsicHeight = drawableA.getIntrinsicHeight();
                        Integer numValueOf2 = intrinsicHeight > 0 ? Integer.valueOf(intrinsicHeight) : null;
                        int iMin = (int) (Math.min(iIntValue, numValueOf2 != null ? numValueOf2.intValue() : iIntValue) * 0.44f);
                        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawableA, drawableB});
                        layerDrawable.setLayerSize(1, iMin, iMin);
                        layerDrawable.setLayerGravity(1, 8388661);
                        drawableA = layerDrawable;
                    }
                }
            }
            imageView.setImageDrawable(drawableA);
            imageView.clearColorFilter();
        }
    }

    public final void j(final TextView textView) {
        xv1.f(textView, "title");
        if (this.s0) {
            return;
        }
        final int iE = e(12.0f);
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: jp4
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = TvNavBar.C0;
                TextView textView2 = textView;
                xv1.f(textView2, "$title");
                TvNavBar.k(iE, textView2, this);
            }
        });
        textView.addTextChangedListener(new da4(iE, textView, this));
        textView.post(new kp4(this, textView, iE, 0));
    }

    /* JADX WARN: Code duplicated, block: B:58:0x031a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0327  */
    /* JADX WARN: Code duplicated, block: B:63:0x032c  */
    /* JADX WARN: Code duplicated, block: B:66:0x033a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0341 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void l(List list, String str, df1 df1Var, df1 df1Var2) {
        Object next;
        List<lp4> listA;
        float f;
        LinearLayout linearLayout;
        df1 df1Var3;
        float f2;
        this.z0 = (u02) df1Var2;
        this.A0 = df1Var;
        this.y0 = str;
        LinearLayout linearLayout2 = this.t0;
        linearLayout2.removeAllViews();
        LinkedHashMap linkedHashMap = this.x0;
        linkedHashMap.clear();
        boolean z = this.s0;
        if (z) {
            a42 a42VarD = v66.d();
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!xv1.a(((lp4) next).a, "search"));
            lp4 lp4Var = (lp4) next;
            if (lp4Var != null) {
                a42VarD.add(lp4Var);
            }
            Set setI = cu3.i("account", "vip", "settings");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                lp4 lp4Var2 = (lp4) obj;
                if (!xv1.a(lp4Var2.a, "search") && !setI.contains(lp4Var2.a)) {
                    arrayList.add(obj);
                }
            }
            a42VarD.addAll(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (setI.contains(((lp4) obj2).a)) {
                    arrayList2.add(obj2);
                }
            }
            a42VarD.addAll(arrayList2);
            listA = v66.a(a42VarD);
        } else {
            listA = list;
        }
        Set setI2 = !z ? n21.R : cu3.i("search", "history");
        int i = 0;
        boolean z2 = false;
        for (lp4 lp4Var3 : listA) {
            if (!z && lp4Var3.b == 0 && !z2) {
                linearLayout2.addView(d());
                z2 = true;
            }
            if (z) {
                linearLayout = new LinearLayout(getContext());
                linearLayout.setOrientation(i);
                linearLayout.setGravity(8388627);
                linearLayout.setClickable(true);
                linearLayout.setFocusable(true);
                linearLayout.setContentDescription(linearLayout.getContext().getString(lp4Var3.d));
                int iE = e(40.0f);
                ImageView imageView = new ImageView(getContext());
                imageView.setId(R.id.tvNavIcon);
                imageView.setImageResource(lp4Var3.c);
                int iE2 = e(9.0f);
                imageView.setPadding(iE2, iE2, iE2, iE2);
                if (!xv1.a(lp4Var3.a, "vip")) {
                    imageView.setColorFilter(c(R.color.tv_text_secondary));
                }
                linearLayout.addView(imageView, new LinearLayout.LayoutParams(iE, iE));
                TextView textView = new TextView(getContext());
                textView.setId(R.id.tvNavLabel);
                textView.setText(lp4Var3.d);
                textView.setTextSize(16.0f);
                textView.setMaxLines(1);
                textView.setTextColor(c(R.color.tv_text_secondary));
                textView.setIncludeFontPadding(false);
                textView.setVisibility(8);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMarginStart(e(4.0f));
                layoutParams.setMarginEnd(e(18.0f));
                linearLayout.addView(textView, layoutParams);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, iE);
                layoutParams2.topMargin = e(2.0f);
                layoutParams2.bottomMargin = e(2.0f);
                linearLayout.setLayoutParams(layoutParams2);
            } else {
                int i2 = lp4Var3.b;
                int i3 = lp4Var3.c;
                if (i2 == 0) {
                    ImageView imageView2 = new ImageView(getContext());
                    imageView2.setId(R.id.tvNavIcon);
                    imageView2.setImageResource(i3);
                    imageView2.setClickable(true);
                    imageView2.setFocusable(true);
                    imageView2.setPadding(e(11.0f), e(11.0f), e(11.0f), e(11.0f));
                    Context context = imageView2.getContext();
                    int i4 = lp4Var3.d;
                    imageView2.setContentDescription(context.getString(i4));
                    if (!xv1.a(lp4Var3.a, "vip")) {
                        imageView2.setColorFilter(c(R.color.tv_text_secondary));
                    }
                    LinearLayout linearLayout3 = new LinearLayout(getContext());
                    linearLayout3.setOrientation(0);
                    linearLayout3.setGravity(17);
                    linearLayout3.setClickable(true);
                    linearLayout3.setFocusable(true);
                    linearLayout3.setContentDescription(linearLayout3.getContext().getString(i4));
                    linearLayout3.addView(imageView2, new LinearLayout.LayoutParams(e(44.0f), e(44.0f)));
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(e(44.0f), e(44.0f));
                    layoutParams3.setMarginStart(e(2.0f));
                    layoutParams3.setMarginEnd(e(2.0f));
                    linearLayout3.setLayoutParams(layoutParams3);
                    imageView2.setFocusable(false);
                    imageView2.setClickable(false);
                    linearLayout = linearLayout3;
                } else {
                    LinearLayout linearLayout4 = new LinearLayout(getContext());
                    linearLayout4.setOrientation(0);
                    linearLayout4.setGravity(17);
                    linearLayout4.setClickable(true);
                    linearLayout4.setFocusable(true);
                    linearLayout4.setPadding(e(18.0f), 0, e(20.0f), 0);
                    linearLayout4.setContentDescription(linearLayout4.getContext().getString(i2));
                    ImageView imageView3 = new ImageView(getContext());
                    imageView3.setId(R.id.tvNavIcon);
                    imageView3.setImageResource(i3);
                    imageView3.setVisibility(8);
                    f = 20.0f;
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(e(20.0f), e(20.0f));
                    layoutParams4.setMarginEnd(e(9.0f));
                    linearLayout4.addView(imageView3, layoutParams4);
                    TextView textView2 = new TextView(getContext());
                    textView2.setId(R.id.tvNavLabel);
                    textView2.setText(i2);
                    textView2.setTextSize(17.0f);
                    textView2.setTextColor(c(R.color.tv_text_secondary));
                    textView2.setIncludeFontPadding(false);
                    linearLayout4.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, e(44.0f));
                    layoutParams5.setMarginStart(e(2.0f));
                    layoutParams5.setMarginEnd(e(2.0f));
                    linearLayout4.setLayoutParams(layoutParams5);
                    linearLayout = linearLayout4;
                }
                linkedHashMap.put(lp4Var3.a, linearLayout);
                linearLayout2.addView(linearLayout);
                linearLayout.setOnClickListener(new v5(this, lp4Var3, 26));
                df1Var3 = this.A0;
                if (df1Var3 != null) {
                    linearLayout.setOnLongClickListener(new hl1(linearLayout, df1Var3, lp4Var3, 2));
                }
                boolean z3 = xn4.a;
                if (z) {
                    f2 = f;
                } else {
                    f2 = 22.0f;
                }
                xn4.b(linearLayout, f2, false, 8);
                if (setI2.contains(lp4Var3.a)) {
                    linearLayout2.addView(d());
                }
                i = 0;
            }
            f = 20.0f;
            linkedHashMap.put(lp4Var3.a, linearLayout);
            linearLayout2.addView(linearLayout);
            linearLayout.setOnClickListener(new v5(this, lp4Var3, 26));
            df1Var3 = this.A0;
            if (df1Var3 != null) {
                linearLayout.setOnLongClickListener(new hl1(linearLayout, df1Var3, lp4Var3, 2));
            }
            boolean z4 = xn4.a;
            if (z) {
                f2 = f;
            } else {
                f2 = 22.0f;
            }
            xn4.b(linearLayout, f2, false, 8);
            if (setI2.contains(lp4Var3.a)) {
                linearLayout2.addView(d());
            }
            i = 0;
        }
        if (z && this.u0) {
            this.u0 = false;
            setExpanded(true);
        }
        i();
        b();
    }

    @Override // org.clipbox.player.tv.widget.TvPanel, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.s0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.width = -2;
                layoutParams2.height = -2;
                layoutParams2.gravity = 8388627;
                layoutParams2.topMargin = 0;
                layoutParams2.bottomMargin = 0;
                layoutParams2.setMarginEnd(0);
                layoutParams2.setMarginStart((int) (getResources().getDisplayMetrics().density * 24.0f));
                setLayoutParams(layoutParams2);
            }
            getViewTreeObserver().addOnGlobalFocusChangeListener(this.w0);
        }
    }

    @Override // org.clipbox.player.tv.widget.TvPanel, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (this.s0) {
            getViewTreeObserver().removeOnGlobalFocusChangeListener(this.w0);
        }
        super.onDetachedFromWindow();
    }

    public final void setActive(String str) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        if (xv1.a(this.y0, str)) {
            return;
        }
        this.y0 = str;
        b();
    }
}
