package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.internal.NavigationMenuView;
import defpackage.ab;
import defpackage.af3;
import defpackage.b11;
import defpackage.cy0;
import defpackage.da2;
import defpackage.dk2;
import defpackage.fa2;
import defpackage.fp2;
import defpackage.fv3;
import defpackage.g92;
import defpackage.gj0;
import defpackage.gv3;
import defpackage.gy0;
import defpackage.h92;
import defpackage.hv3;
import defpackage.hy0;
import defpackage.ip2;
import defpackage.kk5;
import defpackage.kn;
import defpackage.l65;
import defpackage.lw;
import defpackage.n96;
import defpackage.np2;
import defpackage.nz4;
import defpackage.oe;
import defpackage.qk2;
import defpackage.qp2;
import defpackage.si5;
import defpackage.sp2;
import defpackage.tj5;
import defpackage.tp2;
import defpackage.tu3;
import defpackage.u44;
import defpackage.uj5;
import defpackage.uu3;
import defpackage.vj5;
import defpackage.x;
import defpackage.xp3;
import defpackage.y6;
import defpackage.yf3;
import defpackage.ze1;
import defpackage.zz4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class NavigationView extends xp3 implements g92 {
    public static final int[] r0 = {R.attr.state_checked};
    public static final int[] s0 = {-16842910};
    public final fp2 b0;
    public final qp2 c0;
    public sp2 d0;
    public final int e0;
    public final int[] f0;
    public u44 g0;
    public final oe h0;
    public boolean i0;
    public boolean j0;
    public int k0;
    public final boolean l0;
    public final int m0;
    public final fv3 n0;
    public final fa2 o0;
    public final l65 p0;
    public final lw q0;

    /* JADX WARN: Code duplicated, block: B:62:0x01ca A[PHI: r13
  0x01ca: PHI (r13v3 android.graphics.drawable.Drawable) = 
  (r13v2 android.graphics.drawable.Drawable)
  (r13v5 android.graphics.drawable.Drawable)
  (r13v2 android.graphics.drawable.Drawable)
 binds: [B:54:0x018e, B:60:0x01b0, B:58:0x019c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Illegal instructions before constructor call */
    public NavigationView(Context context, AttributeSet attributeSet) {
        int i;
        Context contextC = si5.c(context, attributeSet, org.clipbox.player.R.attr.navigationViewStyle, org.clipbox.player.R.style.Widget_Design_NavigationView);
        super(contextC, attributeSet, org.clipbox.player.R.attr.navigationViewStyle);
        this.T = new Rect();
        this.U = true;
        this.V = true;
        this.W = true;
        this.a0 = true;
        kk5.a(contextC, attributeSet, org.clipbox.player.R.attr.navigationViewStyle, org.clipbox.player.R.style.Widget_Design_ScrimInsetsFrameLayout);
        int[] iArr = af3.D;
        kk5.b(contextC, attributeSet, iArr, org.clipbox.player.R.attr.navigationViewStyle, org.clipbox.player.R.style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = contextC.obtainStyledAttributes(attributeSet, iArr, org.clipbox.player.R.attr.navigationViewStyle, org.clipbox.player.R.style.Widget_Design_ScrimInsetsFrameLayout);
        this.R = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(true);
        ze1 ze1Var = new ze1(this, 19);
        WeakHashMap weakHashMap = zz4.a;
        nz4.u(this, ze1Var);
        qp2 qp2Var = new qp2();
        this.c0 = qp2Var;
        this.f0 = new int[2];
        this.i0 = true;
        this.j0 = true;
        this.k0 = 0;
        this.n0 = Build.VERSION.SDK_INT >= 33 ? new hv3(this) : new gv3(this);
        this.o0 = new fa2(this);
        this.p0 = new l65(this, this);
        this.q0 = new lw(this);
        Context context2 = getContext();
        fp2 fp2Var = new fp2(context2);
        this.b0 = fp2Var;
        kk5.a(context2, attributeSet, org.clipbox.player.R.attr.navigationViewStyle, org.clipbox.player.R.style.Widget_Design_NavigationView);
        int[] iArr2 = af3.B;
        kk5.b(context2, attributeSet, iArr2, org.clipbox.player.R.attr.navigationViewStyle, org.clipbox.player.R.style.Widget_Design_NavigationView, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr2, org.clipbox.player.R.attr.navigationViewStyle, org.clipbox.player.R.style.Widget_Design_NavigationView);
        l65 l65Var = new l65(context2, typedArrayObtainStyledAttributes2);
        if (typedArrayObtainStyledAttributes2.hasValue(1)) {
            setBackground(l65Var.n(1));
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(7, 0);
        this.k0 = dimensionPixelSize;
        this.l0 = dimensionPixelSize == 0;
        this.m0 = getResources().getDimensionPixelSize(org.clipbox.player.R.dimen.m3_navigation_drawer_layout_corner_size);
        Drawable background = getBackground();
        ColorStateList colorStateListA = n96.a(background);
        if (background == null || colorStateListA != null) {
            da2 da2Var = new da2(uu3.b(context2, attributeSet, org.clipbox.player.R.attr.navigationViewStyle, org.clipbox.player.R.style.Widget_Design_NavigationView).a());
            if (colorStateListA != null) {
                da2Var.k(colorStateListA);
            }
            da2Var.i(context2);
            setBackground(da2Var);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(8)) {
            setElevation(typedArrayObtainStyledAttributes2.getDimensionPixelSize(8, 0));
        }
        setFitsSystemWindows(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        this.e0 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(3, 0);
        ColorStateList colorStateListL = typedArrayObtainStyledAttributes2.hasValue(31) ? l65Var.l(31) : null;
        int resourceId = typedArrayObtainStyledAttributes2.hasValue(34) ? typedArrayObtainStyledAttributes2.getResourceId(34, 0) : 0;
        if (resourceId == 0 && colorStateListL == null) {
            colorStateListL = e(R.attr.textColorSecondary);
        }
        ColorStateList colorStateListL2 = typedArrayObtainStyledAttributes2.hasValue(14) ? l65Var.l(14) : e(R.attr.textColorSecondary);
        int resourceId2 = typedArrayObtainStyledAttributes2.hasValue(24) ? typedArrayObtainStyledAttributes2.getResourceId(24, 0) : 0;
        boolean z = typedArrayObtainStyledAttributes2.getBoolean(25, true);
        if (typedArrayObtainStyledAttributes2.hasValue(13)) {
            setItemIconSize(typedArrayObtainStyledAttributes2.getDimensionPixelSize(13, 0));
        }
        ColorStateList colorStateListL3 = typedArrayObtainStyledAttributes2.hasValue(26) ? l65Var.l(26) : null;
        if (resourceId2 == 0 && colorStateListL3 == null) {
            colorStateListL3 = e(R.attr.textColorPrimary);
        }
        Drawable drawableN = l65Var.n(10);
        if (drawableN == null && (typedArrayObtainStyledAttributes2.hasValue(17) || typedArrayObtainStyledAttributes2.hasValue(18))) {
            drawableN = f(l65Var, tj5.a(getContext(), l65Var, 19));
            ColorStateList colorStateListA2 = tj5.a(context2, l65Var, 16);
            if (colorStateListA2 != null) {
                qp2Var.e0 = new RippleDrawable(vj5.c(colorStateListA2), null, f(l65Var, null));
                qp2Var.j();
            }
        }
        if (typedArrayObtainStyledAttributes2.hasValue(11)) {
            i = 0;
            setItemHorizontalPadding(typedArrayObtainStyledAttributes2.getDimensionPixelSize(11, 0));
        } else {
            i = 0;
        }
        if (typedArrayObtainStyledAttributes2.hasValue(27)) {
            setItemVerticalPadding(typedArrayObtainStyledAttributes2.getDimensionPixelSize(27, i));
        }
        setDividerInsetStart(typedArrayObtainStyledAttributes2.getDimensionPixelSize(6, i));
        setDividerInsetEnd(typedArrayObtainStyledAttributes2.getDimensionPixelSize(5, i));
        setSubheaderInsetStart(typedArrayObtainStyledAttributes2.getDimensionPixelSize(33, i));
        setSubheaderInsetEnd(typedArrayObtainStyledAttributes2.getDimensionPixelSize(32, i));
        setTopInsetScrimEnabled(typedArrayObtainStyledAttributes2.getBoolean(35, this.i0));
        setBottomInsetScrimEnabled(typedArrayObtainStyledAttributes2.getBoolean(4, this.j0));
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(12, i);
        setItemMaxLines(typedArrayObtainStyledAttributes2.getInt(15, 1));
        fp2Var.V = new b11(this, 18);
        qp2Var.U = 1;
        qp2Var.l(context2, fp2Var);
        if (resourceId != 0) {
            qp2Var.X = resourceId;
            qp2Var.j();
        }
        qp2Var.Y = colorStateListL;
        qp2Var.j();
        qp2Var.c0 = colorStateListL2;
        qp2Var.j();
        int overScrollMode = getOverScrollMode();
        qp2Var.s0 = overScrollMode;
        NavigationMenuView navigationMenuView = qp2Var.R;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(overScrollMode);
        }
        if (resourceId2 != 0) {
            qp2Var.Z = resourceId2;
            qp2Var.j();
        }
        qp2Var.a0 = z;
        qp2Var.j();
        qp2Var.b0 = colorStateListL3;
        qp2Var.j();
        qp2Var.d0 = drawableN;
        qp2Var.j();
        qp2Var.h0 = dimensionPixelSize2;
        qp2Var.j();
        fp2Var.b(qp2Var, fp2Var.R);
        if (qp2Var.R == null) {
            NavigationMenuView navigationMenuView2 = (NavigationMenuView) qp2Var.W.inflate(org.clipbox.player.R.layout.design_navigation_menu, (ViewGroup) this, false);
            qp2Var.R = navigationMenuView2;
            navigationMenuView2.setAccessibilityDelegateCompat(new np2(qp2Var, qp2Var.R));
            if (qp2Var.V == null) {
                ip2 ip2Var = new ip2(qp2Var);
                qp2Var.V = ip2Var;
                ip2Var.setHasStableIds(true);
            }
            int i2 = qp2Var.s0;
            if (i2 != -1) {
                qp2Var.R.setOverScrollMode(i2);
            }
            LinearLayout linearLayout = (LinearLayout) qp2Var.W.inflate(org.clipbox.player.R.layout.design_navigation_item_header, (ViewGroup) qp2Var.R, false);
            qp2Var.S = linearLayout;
            linearLayout.setImportantForAccessibility(2);
            qp2Var.R.setAdapter(qp2Var.V);
        }
        addView(qp2Var.R);
        if (typedArrayObtainStyledAttributes2.hasValue(28)) {
            int resourceId3 = typedArrayObtainStyledAttributes2.getResourceId(28, 0);
            ip2 ip2Var2 = qp2Var.V;
            if (ip2Var2 != null) {
                ip2Var2.c = true;
            }
            getMenuInflater().inflate(resourceId3, fp2Var);
            ip2 ip2Var3 = qp2Var.V;
            if (ip2Var3 != null) {
                ip2Var3.c = false;
            }
            qp2Var.j();
        }
        if (typedArrayObtainStyledAttributes2.hasValue(9)) {
            qp2Var.S.addView(qp2Var.W.inflate(typedArrayObtainStyledAttributes2.getResourceId(9, 0), (ViewGroup) qp2Var.S, false));
            NavigationMenuView navigationMenuView3 = qp2Var.R;
            navigationMenuView3.setPadding(0, 0, 0, navigationMenuView3.getPaddingBottom());
        }
        l65Var.G();
        this.h0 = new oe(this, 4);
        getViewTreeObserver().addOnGlobalLayoutListener(this.h0);
    }

    private MenuInflater getMenuInflater() {
        if (this.g0 == null) {
            this.g0 = new u44(getContext());
        }
        return this.g0;
    }

    @Override // defpackage.g92
    public final void a() {
        Pair pairH = h();
        DrawerLayout drawerLayout = (DrawerLayout) pairH.first;
        fa2 fa2Var = this.o0;
        kn knVar = fa2Var.f;
        fa2Var.f = null;
        if (knVar == null || Build.VERSION.SDK_INT < 34) {
            drawerLayout.c(this, true);
            return;
        }
        int i = ((cy0) pairH.second).a;
        int i2 = hy0.a;
        fa2Var.b(knVar, i, new gy0(drawerLayout, this, 0), new y6(drawerLayout, 2));
    }

    @Override // defpackage.g92
    public final void b(kn knVar) {
        float f = knVar.c;
        int i = ((cy0) h().second).a;
        fa2 fa2Var = this.o0;
        kn knVar2 = fa2Var.f;
        fa2Var.f = knVar;
        if (knVar2 != null) {
            fa2Var.c(f, knVar.d == 0, i);
        }
        if (this.l0) {
            this.k0 = ab.c(0, fa2Var.a.getInterpolation(f), this.m0);
            g(getWidth(), getHeight());
        }
    }

    @Override // defpackage.g92
    public final void c(kn knVar) {
        h();
        this.o0.f = knVar;
    }

    @Override // defpackage.g92
    public final void d() {
        h();
        this.o0.a();
        if (!this.l0 || this.k0 == 0) {
            return;
        }
        this.k0 = 0;
        g(getWidth(), getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fv3 fv3Var = this.n0;
        Path path = fv3Var.e;
        if (!fv3Var.b() || path.isEmpty()) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final ColorStateList e(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListB = yf3.b(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(org.clipbox.player.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = colorStateListB.getDefaultColor();
        int[] iArr = r0;
        int[] iArr2 = FrameLayout.EMPTY_STATE_SET;
        int[] iArr3 = s0;
        return new ColorStateList(new int[][]{iArr3, iArr, iArr2}, new int[]{colorStateListB.getColorForState(iArr3, defaultColor), i2, defaultColor});
    }

    public final InsetDrawable f(l65 l65Var, ColorStateList colorStateList) {
        TypedArray typedArray = (TypedArray) l65Var.T;
        da2 da2Var = new da2(uu3.a(getContext(), typedArray.getResourceId(17, 0), typedArray.getResourceId(18, 0), new x(0)).a());
        da2Var.k(colorStateList);
        return new InsetDrawable((Drawable) da2Var, typedArray.getDimensionPixelSize(22, 0), typedArray.getDimensionPixelSize(23, 0), typedArray.getDimensionPixelSize(21, 0), typedArray.getDimensionPixelSize(20, 0));
    }

    public final void g(int i, int i2) {
        if ((getParent() instanceof DrawerLayout) && (getLayoutParams() instanceof cy0)) {
            if ((this.k0 > 0 || this.l0) && (getBackground() instanceof da2)) {
                int i3 = ((cy0) getLayoutParams()).a;
                WeakHashMap weakHashMap = zz4.a;
                boolean z = Gravity.getAbsoluteGravity(i3, getLayoutDirection()) == 3;
                da2 da2Var = (da2) getBackground();
                tu3 tu3VarE = da2Var.R.a.e();
                tu3VarE.b(this.k0);
                if (z) {
                    tu3VarE.e = new x(0.0f);
                    tu3VarE.h = new x(0.0f);
                } else {
                    tu3VarE.f = new x(0.0f);
                    tu3VarE.g = new x(0.0f);
                }
                uu3 uu3VarA = tu3VarE.a();
                da2Var.setShapeAppearanceModel(uu3VarA);
                fv3 fv3Var = this.n0;
                fv3Var.c = uu3VarA;
                fv3Var.c();
                fv3Var.a(this);
                fv3Var.d = new RectF(0.0f, 0.0f, i, i2);
                fv3Var.c();
                fv3Var.a(this);
                fv3Var.b = true;
                fv3Var.a(this);
            }
        }
    }

    public fa2 getBackHelper() {
        return this.o0;
    }

    public MenuItem getCheckedItem() {
        return this.c0.V.b;
    }

    public int getDividerInsetEnd() {
        return this.c0.k0;
    }

    public int getDividerInsetStart() {
        return this.c0.j0;
    }

    public int getHeaderCount() {
        return this.c0.S.getChildCount();
    }

    public Drawable getItemBackground() {
        return this.c0.d0;
    }

    public int getItemHorizontalPadding() {
        return this.c0.f0;
    }

    public int getItemIconPadding() {
        return this.c0.h0;
    }

    public ColorStateList getItemIconTintList() {
        return this.c0.c0;
    }

    public int getItemMaxLines() {
        return this.c0.p0;
    }

    public ColorStateList getItemTextColor() {
        return this.c0.b0;
    }

    public int getItemVerticalPadding() {
        return this.c0.g0;
    }

    public Menu getMenu() {
        return this.b0;
    }

    public int getSubheaderInsetEnd() {
        return this.c0.m0;
    }

    public int getSubheaderInsetStart() {
        return this.c0.l0;
    }

    public final Pair h() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof DrawerLayout) && (layoutParams instanceof cy0)) {
            return new Pair((DrawerLayout) parent, (cy0) layoutParams);
        }
        throw new IllegalStateException("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
    }

    @Override // defpackage.xp3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        h92 h92Var;
        super.onAttachedToWindow();
        uj5.d(this);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            l65 l65Var = this.p0;
            if (((h92) l65Var.S) != null) {
                DrawerLayout drawerLayout = (DrawerLayout) parent;
                ArrayList arrayList = drawerLayout.p0;
                lw lwVar = this.q0;
                if (arrayList != null) {
                    arrayList.remove(lwVar);
                }
                drawerLayout.a(lwVar);
                if (!DrawerLayout.m(this) || (h92Var = (h92) l65Var.S) == null) {
                    return;
                }
                h92Var.b((g92) l65Var.T, (View) l65Var.U, true);
            }
        }
    }

    @Override // defpackage.xp3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.h0);
        ViewParent parent = getParent();
        if (!(parent instanceof DrawerLayout) || (arrayList = ((DrawerLayout) parent).p0) == null) {
            return;
        }
        arrayList.remove(this.q0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.e0;
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), i3), 1073741824);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof tp2)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        tp2 tp2Var = (tp2) parcelable;
        super.onRestoreInstanceState(tp2Var.R);
        Bundle bundle = tp2Var.T;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.b0.l0;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        for (WeakReference weakReference : copyOnWriteArrayList) {
            qk2 qk2Var = (qk2) weakReference.get();
            if (qk2Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id = qk2Var.getId();
                if (id > 0 && (parcelable2 = (Parcelable) sparseParcelableArray.get(id)) != null) {
                    qk2Var.g(parcelable2);
                }
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableM;
        tp2 tp2Var = new tp2(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        tp2Var.T = bundle;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.b0.l0;
        if (copyOnWriteArrayList.isEmpty()) {
            return tp2Var;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            qk2 qk2Var = (qk2) weakReference.get();
            if (qk2Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id = qk2Var.getId();
                if (id > 0 && (parcelableM = qk2Var.m()) != null) {
                    sparseArray.put(id, parcelableM);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        return tp2Var;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        g(i, i2);
    }

    public void setBottomInsetScrimEnabled(boolean z) {
        this.j0 = z;
    }

    public void setCheckedItem(int i) {
        MenuItem menuItemFindItem = this.b0.findItem(i);
        if (menuItemFindItem != null) {
            this.c0.V.b((dk2) menuItemFindItem);
        }
    }

    public void setDividerInsetEnd(int i) {
        qp2 qp2Var = this.c0;
        qp2Var.k0 = i;
        qp2Var.j();
    }

    public void setDividerInsetStart(int i) {
        qp2 qp2Var = this.c0;
        qp2Var.j0 = i;
        qp2Var.j();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        uj5.b(this, f);
    }

    public void setForceCompatClippingEnabled(boolean z) {
        fv3 fv3Var = this.n0;
        if (z != fv3Var.a) {
            fv3Var.a = z;
            fv3Var.a(this);
        }
    }

    public void setItemBackground(Drawable drawable) {
        qp2 qp2Var = this.c0;
        qp2Var.d0 = drawable;
        qp2Var.j();
    }

    public void setItemBackgroundResource(int i) {
        setItemBackground(gj0.b(getContext(), i));
    }

    public void setItemHorizontalPadding(int i) {
        qp2 qp2Var = this.c0;
        qp2Var.f0 = i;
        qp2Var.j();
    }

    public void setItemHorizontalPaddingResource(int i) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i);
        qp2 qp2Var = this.c0;
        qp2Var.f0 = dimensionPixelSize;
        qp2Var.j();
    }

    public void setItemIconPadding(int i) {
        qp2 qp2Var = this.c0;
        qp2Var.h0 = i;
        qp2Var.j();
    }

    public void setItemIconPaddingResource(int i) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i);
        qp2 qp2Var = this.c0;
        qp2Var.h0 = dimensionPixelSize;
        qp2Var.j();
    }

    public void setItemIconSize(int i) {
        qp2 qp2Var = this.c0;
        if (qp2Var.i0 != i) {
            qp2Var.i0 = i;
            qp2Var.n0 = true;
            qp2Var.j();
        }
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        qp2 qp2Var = this.c0;
        qp2Var.c0 = colorStateList;
        qp2Var.j();
    }

    public void setItemMaxLines(int i) {
        qp2 qp2Var = this.c0;
        qp2Var.p0 = i;
        qp2Var.j();
    }

    public void setItemTextAppearance(int i) {
        qp2 qp2Var = this.c0;
        qp2Var.Z = i;
        qp2Var.j();
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        qp2 qp2Var = this.c0;
        qp2Var.a0 = z;
        qp2Var.j();
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        qp2 qp2Var = this.c0;
        qp2Var.b0 = colorStateList;
        qp2Var.j();
    }

    public void setItemVerticalPadding(int i) {
        qp2 qp2Var = this.c0;
        qp2Var.g0 = i;
        qp2Var.j();
    }

    public void setItemVerticalPaddingResource(int i) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i);
        qp2 qp2Var = this.c0;
        qp2Var.g0 = dimensionPixelSize;
        qp2Var.j();
    }

    public void setNavigationItemSelectedListener(sp2 sp2Var) {
        this.d0 = sp2Var;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        qp2 qp2Var = this.c0;
        if (qp2Var != null) {
            qp2Var.s0 = i;
            NavigationMenuView navigationMenuView = qp2Var.R;
            if (navigationMenuView != null) {
                navigationMenuView.setOverScrollMode(i);
            }
        }
    }

    public void setSubheaderInsetEnd(int i) {
        qp2 qp2Var = this.c0;
        qp2Var.m0 = i;
        qp2Var.j();
    }

    public void setSubheaderInsetStart(int i) {
        qp2 qp2Var = this.c0;
        qp2Var.l0 = i;
        qp2Var.j();
    }

    public void setTopInsetScrimEnabled(boolean z) {
        this.i0 = z;
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem menuItemFindItem = this.b0.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.c0.V.b((dk2) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
