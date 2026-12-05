package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import defpackage.ah2;
import defpackage.ci4;
import defpackage.di4;
import defpackage.dk2;
import defpackage.ee;
import defpackage.ei4;
import defpackage.f34;
import defpackage.fe;
import defpackage.fi4;
import defpackage.gi4;
import defpackage.hi4;
import defpackage.i96;
import defpackage.jf;
import defpackage.k4;
import defpackage.ka;
import defpackage.l15;
import defpackage.l26;
import defpackage.l65;
import defpackage.lf3;
import defpackage.li4;
import defpackage.mo0;
import defpackage.nd1;
import defpackage.s4;
import defpackage.u44;
import defpackage.un3;
import defpackage.w3;
import defpackage.ze1;
import defpackage.zj2;
import defpackage.zz4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public final ah2 A0;
    public ArrayList B0;
    public gi4 C0;
    public final f34 D0;
    public li4 E0;
    public k4 F0;
    public ei4 G0;
    public ka H0;
    public f34 I0;
    public boolean J0;
    public OnBackInvokedCallback K0;
    public OnBackInvokedDispatcher L0;
    public boolean M0;
    public final s4 N0;
    public ActionMenuView R;
    public jf S;
    public jf T;
    public ee U;
    public fe V;
    public final Drawable W;
    public final CharSequence a0;
    public ee b0;
    public View c0;
    public Context d0;
    public int e0;
    public int f0;
    public int g0;
    public final int h0;
    public final int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public un3 n0;
    public int o0;
    public int p0;
    public final int q0;
    public CharSequence r0;
    public CharSequence s0;
    public ColorStateList t0;
    public ColorStateList u0;
    public boolean v0;
    public boolean w0;
    public final ArrayList x0;
    public final ArrayList y0;
    public final int[] z0;

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new u44(getContext());
    }

    public static fi4 h() {
        fi4 fi4Var = new fi4(-2, -2);
        fi4Var.b = 0;
        fi4Var.a = 8388627;
        return fi4Var;
    }

    public static fi4 i(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof fi4;
        if (z) {
            fi4 fi4Var = (fi4) layoutParams;
            fi4 fi4Var2 = new fi4(fi4Var);
            fi4Var2.b = 0;
            fi4Var2.b = fi4Var.b;
            return fi4Var2;
        }
        if (z) {
            fi4 fi4Var3 = new fi4((fi4) layoutParams);
            fi4Var3.b = 0;
            return fi4Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            fi4 fi4Var4 = new fi4(layoutParams);
            fi4Var4.b = 0;
            return fi4Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        fi4 fi4Var5 = new fi4(marginLayoutParams);
        fi4Var5.b = 0;
        ((ViewGroup.MarginLayoutParams) fi4Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) fi4Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) fi4Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) fi4Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return fi4Var5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i, ArrayList arrayList) {
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                fi4 fi4Var = (fi4) childAt.getLayoutParams();
                if (fi4Var.b == 0 && u(childAt)) {
                    int i3 = fi4Var.a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            fi4 fi4Var2 = (fi4) childAt2.getLayoutParams();
            if (fi4Var2.b == 0 && u(childAt2)) {
                int i5 = fi4Var2.a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z) {
        fi4 fi4VarI;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            fi4VarI = h();
        } else {
            fi4VarI = !checkLayoutParams(layoutParams) ? i(layoutParams) : (fi4) layoutParams;
        }
        fi4VarI.b = 1;
        if (!z || this.c0 == null) {
            addView(view, fi4VarI);
        } else {
            view.setLayoutParams(fi4VarI);
            this.y0.add(view);
        }
    }

    public final void c() {
        if (this.b0 == null) {
            ee eeVar = new ee(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.b0 = eeVar;
            eeVar.setImageDrawable(this.W);
            this.b0.setContentDescription(this.a0);
            fi4 fi4VarH = h();
            fi4VarH.a = (this.h0 & 112) | 8388611;
            fi4VarH.b = 2;
            this.b0.setLayoutParams(fi4VarH);
            this.b0.setOnClickListener(new w3(this, 9));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof fi4);
    }

    public final void d() {
        if (this.n0 == null) {
            un3 un3Var = new un3();
            un3Var.a = 0;
            un3Var.b = 0;
            un3Var.c = Integer.MIN_VALUE;
            un3Var.d = Integer.MIN_VALUE;
            un3Var.e = 0;
            un3Var.f = 0;
            un3Var.g = false;
            un3Var.h = false;
            this.n0 = un3Var;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.R;
        if (actionMenuView.j0 == null) {
            zj2 zj2Var = (zj2) actionMenuView.getMenu();
            if (this.G0 == null) {
                this.G0 = new ei4(this);
            }
            this.R.setExpandedActionViewsExclusive(true);
            zj2Var.b(this.G0, this.d0);
            w();
        }
    }

    public final void f() {
        if (this.R == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.R = actionMenuView;
            actionMenuView.setPopupTheme(this.e0);
            this.R.setOnMenuItemClickListener(this.D0);
            ActionMenuView actionMenuView2 = this.R;
            ka kaVar = this.H0;
            ze1 ze1Var = new ze1(this, 25);
            actionMenuView2.o0 = kaVar;
            actionMenuView2.p0 = ze1Var;
            fi4 fi4VarH = h();
            fi4VarH.a = (this.h0 & 112) | 8388613;
            this.R.setLayoutParams(fi4VarH);
            b(this.R, false);
        }
    }

    public final void g() {
        if (this.U == null) {
            this.U = new ee(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            fi4 fi4VarH = h();
            fi4VarH.a = (this.h0 & 112) | 8388611;
            this.U.setLayoutParams(fi4VarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        ee eeVar = this.b0;
        if (eeVar != null) {
            return eeVar.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ee eeVar = this.b0;
        if (eeVar != null) {
            return eeVar.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        un3 un3Var = this.n0;
        if (un3Var != null) {
            return un3Var.g ? un3Var.a : un3Var.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.p0;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        un3 un3Var = this.n0;
        if (un3Var != null) {
            return un3Var.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        un3 un3Var = this.n0;
        if (un3Var != null) {
            return un3Var.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        un3 un3Var = this.n0;
        if (un3Var != null) {
            return un3Var.g ? un3Var.b : un3Var.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.o0;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        zj2 zj2Var;
        ActionMenuView actionMenuView = this.R;
        return (actionMenuView == null || (zj2Var = actionMenuView.j0) == null || !zj2Var.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.p0, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.o0, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        fe feVar = this.V;
        if (feVar != null) {
            return feVar.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        fe feVar = this.V;
        if (feVar != null) {
            return feVar.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.R.getMenu();
    }

    public View getNavButtonView() {
        return this.U;
    }

    public CharSequence getNavigationContentDescription() {
        ee eeVar = this.U;
        if (eeVar != null) {
            return eeVar.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ee eeVar = this.U;
        if (eeVar != null) {
            return eeVar.getDrawable();
        }
        return null;
    }

    public k4 getOuterActionMenuPresenter() {
        return this.F0;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.R.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.d0;
    }

    public int getPopupTheme() {
        return this.e0;
    }

    public CharSequence getSubtitle() {
        return this.s0;
    }

    public final TextView getSubtitleTextView() {
        return this.T;
    }

    public CharSequence getTitle() {
        return this.r0;
    }

    public int getTitleMarginBottom() {
        return this.m0;
    }

    public int getTitleMarginEnd() {
        return this.k0;
    }

    public int getTitleMarginStart() {
        return this.j0;
    }

    public int getTitleMarginTop() {
        return this.l0;
    }

    public final TextView getTitleTextView() {
        return this.S;
    }

    public mo0 getWrapper() {
        if (this.E0 == null) {
            this.E0 = new li4(this, true);
        }
        return this.E0;
    }

    public final int j(int i, View view) {
        fi4 fi4Var = (fi4) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = fi4Var.a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.q0 & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) fi4Var).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) fi4Var).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) fi4Var).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public void m(int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    public final void n() {
        ArrayList arrayList = this.B0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.A0.S).iterator();
        while (it.hasNext()) {
            ((nd1) it.next()).a.k();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.B0 = currentMenuItems2;
    }

    public final boolean o(View view) {
        return view.getParent() == this || this.y0.contains(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        w();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.N0);
        w();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.w0 = false;
        }
        if (!this.w0) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.w0 = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.w0 = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027d  */
    /* JADX WARN: Code duplicated, block: B:103:0x028f A[LOOP:0: B:102:0x028d->B:103:0x028f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x02a7 A[LOOP:1: B:105:0x02a5->B:106:0x02a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x02c7 A[LOOP:2: B:108:0x02c5->B:109:0x02c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x030d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x030f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0313  */
    /* JADX WARN: Code duplicated, block: B:118:0x031a A[LOOP:3: B:117:0x0318->B:118:0x031a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:43:0x011f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x012a  */
    /* JADX WARN: Code duplicated, block: B:50:0x012e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x0143  */
    /* JADX WARN: Code duplicated, block: B:56:0x014b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x0168  */
    /* JADX WARN: Code duplicated, block: B:67:0x0179  */
    /* JADX WARN: Code duplicated, block: B:68:0x017b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0187  */
    /* JADX WARN: Code duplicated, block: B:72:0x0193  */
    /* JADX WARN: Code duplicated, block: B:73:0x019d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x020d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0210  */
    /* JADX WARN: Code duplicated, block: B:88:0x0218 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x021a  */
    /* JADX WARN: Code duplicated, block: B:91:0x021e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0232  */
    /* JADX WARN: Code duplicated, block: B:95:0x0255  */
    /* JADX WARN: Code duplicated, block: B:97:0x0258  */
    /* JADX WARN: Code duplicated, block: B:98:0x027a  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iQ;
        int iR;
        int iMax;
        int iMin;
        boolean zU;
        boolean zU2;
        int measuredHeight;
        jf jfVar;
        jf jfVar2;
        fi4 fi4Var;
        fi4 fi4Var2;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int paddingTop;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iMax2;
        int i14;
        int i15;
        int i16;
        int i17;
        ArrayList arrayList;
        int size;
        int iQ2;
        int i18;
        int size2;
        int i19;
        int i20;
        int size3;
        int i21;
        int i22;
        int measuredWidth;
        int i23;
        int i24;
        int i25;
        int size4;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i26 = width - paddingRight;
        int[] iArr = this.z0;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap weakHashMap = zz4.a;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (u(this.U)) {
            if (z3) {
                iR = r(this.U, i26, iMin2, iArr);
                iQ = paddingLeft;
            } else {
                iQ = q(this.U, paddingLeft, iMin2, iArr);
            }
            if (u(this.b0)) {
                if (z3) {
                    iR = r(this.b0, iR, iMin2, iArr);
                } else {
                    iQ = q(this.b0, iQ, iMin2, iArr);
                }
            }
            if (u(this.R)) {
                if (z3) {
                    iQ = q(this.R, iQ, iMin2, iArr);
                } else {
                    iR = r(this.R, iR, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iQ);
            iArr[1] = Math.max(0, currentContentInsetRight - (i26 - iR));
            iMax = Math.max(iQ, currentContentInsetLeft);
            iMin = Math.min(iR, i26 - currentContentInsetRight);
            if (u(this.c0)) {
                if (z3) {
                    iMin = r(this.c0, iMin, iMin2, iArr);
                } else {
                    iMax = q(this.c0, iMax, iMin2, iArr);
                }
            }
            if (u(this.V)) {
                if (z3) {
                    iMin = r(this.V, iMin, iMin2, iArr);
                } else {
                    iMax = q(this.V, iMax, iMin2, iArr);
                }
            }
            zU = u(this.S);
            zU2 = u(this.T);
            if (zU) {
                fi4 fi4Var3 = (fi4) this.S.getLayoutParams();
                measuredHeight = this.S.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fi4Var3).topMargin + ((ViewGroup.MarginLayoutParams) fi4Var3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zU2) {
                fi4 fi4Var4 = (fi4) this.T.getLayoutParams();
                measuredHeight = this.T.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fi4Var4).topMargin + ((ViewGroup.MarginLayoutParams) fi4Var4).bottomMargin + measuredHeight;
            }
            if (zU || zU2) {
                if (zU) {
                    jfVar = this.S;
                } else {
                    jfVar = this.T;
                }
                if (zU2) {
                    jfVar2 = this.T;
                } else {
                    jfVar2 = this.S;
                }
                fi4Var = (fi4) jfVar.getLayoutParams();
                fi4Var2 = (fi4) jfVar2.getLayoutParams();
                i5 = measuredHeight;
                z2 = (!zU && this.S.getMeasuredWidth() > 0) || (zU2 && this.T.getMeasuredWidth() > 0);
                i6 = this.q0 & 112;
                i7 = iMax;
                if (i6 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) fi4Var).topMargin + this.l0;
                } else if (i6 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                    i14 = ((ViewGroup.MarginLayoutParams) fi4Var).topMargin + this.l0;
                    if (iMax2 < i14) {
                        iMax2 = i14;
                    } else {
                        i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                        i16 = ((ViewGroup.MarginLayoutParams) fi4Var).bottomMargin;
                        i17 = this.m0;
                        if (i15 < i16 + i17) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) fi4Var2).bottomMargin + i17) - i15));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) fi4Var2).bottomMargin) - this.m0) - i5;
                }
                if (z3) {
                    if (z2) {
                        i11 = this.j0;
                    } else {
                        i11 = 0;
                    }
                    int i27 = i11 - iArr[1];
                    iMin -= Math.max(0, i27);
                    iArr[1] = Math.max(0, -i27);
                    if (zU) {
                        fi4 fi4Var5 = (fi4) this.S.getLayoutParams();
                        int measuredWidth2 = iMin - this.S.getMeasuredWidth();
                        int measuredHeight2 = this.S.getMeasuredHeight() + paddingTop;
                        this.S.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i12 = measuredWidth2 - this.k0;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) fi4Var5).bottomMargin;
                    } else {
                        i12 = iMin;
                    }
                    if (zU2) {
                        int i28 = paddingTop + ((ViewGroup.MarginLayoutParams) ((fi4) this.T.getLayoutParams())).topMargin;
                        this.T.layout(iMin - this.T.getMeasuredWidth(), i28, iMin, this.T.getMeasuredHeight() + i28);
                        i13 = iMin - this.k0;
                    } else {
                        i13 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i12, i13);
                    }
                    iMax = i7;
                } else {
                    if (z2) {
                        i8 = this.j0;
                    } else {
                        i8 = 0;
                    }
                    int i29 = i8 - iArr[0];
                    iMax = Math.max(0, i29) + i7;
                    iArr[0] = Math.max(0, -i29);
                    if (zU) {
                        fi4 fi4Var6 = (fi4) this.S.getLayoutParams();
                        int measuredWidth3 = this.S.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.S.getMeasuredHeight() + paddingTop;
                        this.S.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i9 = measuredWidth3 + this.k0;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) fi4Var6).bottomMargin;
                    } else {
                        i9 = iMax;
                    }
                    if (zU2) {
                        int i30 = paddingTop + ((ViewGroup.MarginLayoutParams) ((fi4) this.T.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.T.getMeasuredWidth() + iMax;
                        this.T.layout(iMax, i30, measuredWidth4, this.T.getMeasuredHeight() + i30);
                        i10 = measuredWidth4 + this.k0;
                    } else {
                        i10 = iMax;
                    }
                    if (z2) {
                        iMax = Math.max(i9, i10);
                    }
                }
            }
            arrayList = this.x0;
            a(3, arrayList);
            size = arrayList.size();
            iQ2 = iMax;
            for (i18 = 0; i18 < size; i18++) {
                iQ2 = q((View) arrayList.get(i18), iQ2, iMin2, iArr);
            }
            a(5, arrayList);
            size2 = arrayList.size();
            for (i19 = 0; i19 < size2; i19++) {
                iMin = r((View) arrayList.get(i19), iMin, iMin2, iArr);
            }
            a(1, arrayList);
            int i31 = iArr[0];
            i20 = iArr[1];
            size3 = arrayList.size();
            i21 = i31;
            i22 = 0;
            measuredWidth = 0;
            while (i22 < size3) {
                View view = (View) arrayList.get(i22);
                fi4 fi4Var7 = (fi4) view.getLayoutParams();
                int i32 = i20;
                int i33 = ((ViewGroup.MarginLayoutParams) fi4Var7).leftMargin - i21;
                int i34 = ((ViewGroup.MarginLayoutParams) fi4Var7).rightMargin - i32;
                int iMax3 = Math.max(0, i33);
                int iMax4 = Math.max(0, i34);
                int iMax5 = Math.max(0, -i33);
                int iMax6 = Math.max(0, -i34);
                measuredWidth += view.getMeasuredWidth() + iMax3 + iMax4;
                i22++;
                i21 = iMax5;
                i20 = iMax6;
            }
            i24 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i25 = measuredWidth + i24;
            if (i24 >= iQ2) {
                if (i25 > iMin) {
                    iQ2 = i24 - (i25 - iMin);
                } else {
                    iQ2 = i24;
                }
            }
            size4 = arrayList.size();
            for (i23 = 0; i23 < size4; i23++) {
                iQ2 = q((View) arrayList.get(i23), iQ2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iQ = paddingLeft;
        iR = i26;
        if (u(this.b0)) {
            if (z3) {
                iR = r(this.b0, iR, iMin2, iArr);
            } else {
                iQ = q(this.b0, iQ, iMin2, iArr);
            }
        }
        if (u(this.R)) {
            if (z3) {
                iQ = q(this.R, iQ, iMin2, iArr);
            } else {
                iR = r(this.R, iR, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iQ);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i26 - iR));
        iMax = Math.max(iQ, currentContentInsetLeft2);
        iMin = Math.min(iR, i26 - currentContentInsetRight2);
        if (u(this.c0)) {
            if (z3) {
                iMin = r(this.c0, iMin, iMin2, iArr);
            } else {
                iMax = q(this.c0, iMax, iMin2, iArr);
            }
        }
        if (u(this.V)) {
            if (z3) {
                iMin = r(this.V, iMin, iMin2, iArr);
            } else {
                iMax = q(this.V, iMax, iMin2, iArr);
            }
        }
        zU = u(this.S);
        zU2 = u(this.T);
        if (zU) {
            fi4 fi4Var8 = (fi4) this.S.getLayoutParams();
            measuredHeight = this.S.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fi4Var8).topMargin + ((ViewGroup.MarginLayoutParams) fi4Var8).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zU2) {
            fi4 fi4Var9 = (fi4) this.T.getLayoutParams();
            measuredHeight = this.T.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fi4Var9).topMargin + ((ViewGroup.MarginLayoutParams) fi4Var9).bottomMargin + measuredHeight;
        }
        if (zU) {
            if (zU) {
                jfVar = this.S;
            } else {
                jfVar = this.T;
            }
            if (zU2) {
                jfVar2 = this.T;
            } else {
                jfVar2 = this.S;
            }
            fi4Var = (fi4) jfVar.getLayoutParams();
            fi4Var2 = (fi4) jfVar2.getLayoutParams();
            i5 = measuredHeight;
            if (zU) {
            }
            i6 = this.q0 & 112;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) fi4Var).topMargin + this.l0;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) fi4Var).topMargin + this.l0;
                if (iMax2 < i14) {
                    iMax2 = i14;
                } else {
                    i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) fi4Var).bottomMargin;
                    i17 = this.m0;
                    if (i15 < i16 + i17) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) fi4Var2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) fi4Var2).bottomMargin) - this.m0) - i5;
            }
            if (z3) {
                if (z2) {
                    i11 = this.j0;
                } else {
                    i11 = 0;
                }
                int i210 = i11 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zU) {
                    fi4 fi4Var10 = (fi4) this.S.getLayoutParams();
                    int measuredWidth5 = iMin - this.S.getMeasuredWidth();
                    int measuredHeight4 = this.S.getMeasuredHeight() + paddingTop;
                    this.S.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i12 = measuredWidth5 - this.k0;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) fi4Var10).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zU2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((fi4) this.T.getLayoutParams())).topMargin;
                    this.T.layout(iMin - this.T.getMeasuredWidth(), i211, iMin, this.T.getMeasuredHeight() + i211);
                    i13 = iMin - this.k0;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = i7;
            } else {
                if (z2) {
                    i8 = this.j0;
                } else {
                    i8 = 0;
                }
                int i212 = i8 - iArr[0];
                iMax = Math.max(0, i212) + i7;
                iArr[0] = Math.max(0, -i212);
                if (zU) {
                    fi4 fi4Var11 = (fi4) this.S.getLayoutParams();
                    int measuredWidth6 = this.S.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.S.getMeasuredHeight() + paddingTop;
                    this.S.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i9 = measuredWidth6 + this.k0;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) fi4Var11).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zU2) {
                    int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((fi4) this.T.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.T.getMeasuredWidth() + iMax;
                    this.T.layout(iMax, i35, measuredWidth7, this.T.getMeasuredHeight() + i35);
                    i10 = measuredWidth7 + this.k0;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        } else {
            if (zU) {
                jfVar = this.S;
            } else {
                jfVar = this.T;
            }
            if (zU2) {
                jfVar2 = this.T;
            } else {
                jfVar2 = this.S;
            }
            fi4Var = (fi4) jfVar.getLayoutParams();
            fi4Var2 = (fi4) jfVar2.getLayoutParams();
            i5 = measuredHeight;
            if (zU) {
            }
            i6 = this.q0 & 112;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) fi4Var).topMargin + this.l0;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) fi4Var).topMargin + this.l0;
                if (iMax2 < i14) {
                    iMax2 = i14;
                } else {
                    i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) fi4Var).bottomMargin;
                    i17 = this.m0;
                    if (i15 < i16 + i17) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) fi4Var2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) fi4Var2).bottomMargin) - this.m0) - i5;
            }
            if (z3) {
                if (z2) {
                    i11 = this.j0;
                } else {
                    i11 = 0;
                }
                int i213 = i11 - iArr[1];
                iMin -= Math.max(0, i213);
                iArr[1] = Math.max(0, -i213);
                if (zU) {
                    fi4 fi4Var12 = (fi4) this.S.getLayoutParams();
                    int measuredWidth8 = iMin - this.S.getMeasuredWidth();
                    int measuredHeight6 = this.S.getMeasuredHeight() + paddingTop;
                    this.S.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i12 = measuredWidth8 - this.k0;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) fi4Var12).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zU2) {
                    int i214 = paddingTop + ((ViewGroup.MarginLayoutParams) ((fi4) this.T.getLayoutParams())).topMargin;
                    this.T.layout(iMin - this.T.getMeasuredWidth(), i214, iMin, this.T.getMeasuredHeight() + i214);
                    i13 = iMin - this.k0;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = i7;
            } else {
                if (z2) {
                    i8 = this.j0;
                } else {
                    i8 = 0;
                }
                int i215 = i8 - iArr[0];
                iMax = Math.max(0, i215) + i7;
                iArr[0] = Math.max(0, -i215);
                if (zU) {
                    fi4 fi4Var13 = (fi4) this.S.getLayoutParams();
                    int measuredWidth9 = this.S.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.S.getMeasuredHeight() + paddingTop;
                    this.S.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i9 = measuredWidth9 + this.k0;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) fi4Var13).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zU2) {
                    int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((fi4) this.T.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.T.getMeasuredWidth() + iMax;
                    this.T.layout(iMax, i36, measuredWidth10, this.T.getMeasuredHeight() + i36);
                    i10 = measuredWidth10 + this.k0;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        }
        arrayList = this.x0;
        a(3, arrayList);
        size = arrayList.size();
        iQ2 = iMax;
        while (i18 < size) {
            iQ2 = q((View) arrayList.get(i18), iQ2, iMin2, iArr);
        }
        a(5, arrayList);
        size2 = arrayList.size();
        while (i19 < size2) {
            iMin = r((View) arrayList.get(i19), iMin, iMin2, iArr);
        }
        a(1, arrayList);
        int i37 = iArr[0];
        i20 = iArr[1];
        size3 = arrayList.size();
        i21 = i37;
        i22 = 0;
        measuredWidth = 0;
        while (i22 < size3) {
            View view2 = (View) arrayList.get(i22);
            fi4 fi4Var14 = (fi4) view2.getLayoutParams();
            int i38 = i20;
            int i39 = ((ViewGroup.MarginLayoutParams) fi4Var14).leftMargin - i21;
            int i310 = ((ViewGroup.MarginLayoutParams) fi4Var14).rightMargin - i38;
            int iMax7 = Math.max(0, i39);
            int iMax8 = Math.max(0, i310);
            int iMax9 = Math.max(0, -i39);
            int iMax10 = Math.max(0, -i310);
            measuredWidth += view2.getMeasuredWidth() + iMax7 + iMax8;
            i22++;
            i21 = iMax9;
            i20 = iMax10;
        }
        i24 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i25 = measuredWidth + i24;
        if (i24 >= iQ2) {
            if (i25 > iMin) {
                iQ2 = i24 - (i25 - iMin);
            } else {
                iQ2 = i24;
            }
        }
        size4 = arrayList.size();
        while (i23 < size4) {
            iQ2 = q((View) arrayList.get(i23), iQ2, iMin2, iArr);
        }
        arrayList.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        char c;
        Object[] objArr;
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean z = l15.a;
        int i3 = 0;
        if (getLayoutDirection() == 1) {
            objArr = true;
            c = 0;
        } else {
            c = 1;
            objArr = false;
        }
        if (u(this.U)) {
            t(this.U, i, 0, i2, this.i0);
            iK = k(this.U) + this.U.getMeasuredWidth();
            iMax = Math.max(0, l(this.U) + this.U.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.U.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (u(this.b0)) {
            t(this.b0, i, 0, i2, this.i0);
            iK = k(this.b0) + this.b0.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.b0) + this.b0.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.b0.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        Object[] objArr2 = objArr;
        int[] iArr = this.z0;
        iArr[objArr2 == true ? 1 : 0] = iMax4;
        if (u(this.R)) {
            t(this.R, i, iMax3, i2, this.i0);
            iK2 = k(this.R) + this.R.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.R) + this.R.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.R.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[c] = Math.max(0, currentContentInsetEnd - iK2);
        if (u(this.c0)) {
            iMax5 += s(this.c0, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.c0) + this.c0.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.c0.getMeasuredState());
        }
        if (u(this.V)) {
            iMax5 += s(this.V, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.V) + this.V.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.V.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((fi4) childAt.getLayoutParams()).b == 0 && u(childAt)) {
                iMax5 += s(childAt, i, iMax5, i2, 0, iArr);
                int iMax6 = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i5 = iMax5;
        int i6 = this.l0 + this.m0;
        int i7 = this.j0 + this.k0;
        if (u(this.S)) {
            s(this.S, i, i5 + i7, i2, i6, iArr);
            int iK3 = k(this.S) + this.S.getMeasuredWidth();
            iL = l(this.S) + this.S.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.S.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (u(this.T)) {
            iMax2 = Math.max(iMax2, s(this.T, i, i5 + i7, i2, i6 + iL, iArr));
            iL += l(this.T) + this.T.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.T.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i5 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.J0) {
            i3 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt(i8);
            if (u(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i3 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i3);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof hi4)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        hi4 hi4Var = (hi4) parcelable;
        super.onRestoreInstanceState(hi4Var.R);
        ActionMenuView actionMenuView = this.R;
        zj2 zj2Var = actionMenuView != null ? actionMenuView.j0 : null;
        int i = hi4Var.T;
        if (i != 0 && this.G0 != null && zj2Var != null && (menuItemFindItem = zj2Var.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (hi4Var.U) {
            s4 s4Var = this.N0;
            removeCallbacks(s4Var);
            post(s4Var);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        un3 un3Var = this.n0;
        boolean z = i == 1;
        if (z == un3Var.g) {
            return;
        }
        un3Var.g = z;
        if (!un3Var.h) {
            un3Var.a = un3Var.e;
            un3Var.b = un3Var.f;
            return;
        }
        if (z) {
            int i2 = un3Var.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = un3Var.e;
            }
            un3Var.a = i2;
            int i3 = un3Var.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = un3Var.f;
            }
            un3Var.b = i3;
            return;
        }
        int i4 = un3Var.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = un3Var.e;
        }
        un3Var.a = i4;
        int i5 = un3Var.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = un3Var.f;
        }
        un3Var.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        dk2 dk2Var;
        hi4 hi4Var = new hi4(super.onSaveInstanceState());
        ei4 ei4Var = this.G0;
        if (ei4Var != null && (dk2Var = ei4Var.S) != null) {
            hi4Var.T = dk2Var.R;
        }
        hi4Var.U = p();
        return hi4Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.v0 = false;
        }
        if (!this.v0) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.v0 = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.v0 = false;
        return true;
    }

    public final boolean p() {
        k4 k4Var;
        ActionMenuView actionMenuView = this.R;
        return (actionMenuView == null || (k4Var = actionMenuView.n0) == null || !k4Var.k()) ? false : true;
    }

    public final int q(View view, int i, int i2, int[] iArr) {
        fi4 fi4Var = (fi4) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) fi4Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iJ = j(i2, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) fi4Var).rightMargin + iMax;
    }

    public final int r(View view, int i, int i2, int[] iArr) {
        fi4 fi4Var = (fi4) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) fi4Var).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iJ = j(i2, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) fi4Var).leftMargin);
    }

    public final int s(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.M0 != z) {
            this.M0 = z;
            w();
        }
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(l26.h(getContext(), i));
    }

    public void setCollapsible(boolean z) {
        this.J0 = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.p0) {
            this.p0 = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.o0) {
            this.o0 = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(l26.h(getContext(), i));
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(l26.h(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.U.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(gi4 gi4Var) {
        this.C0 = gi4Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.R.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.e0 != i) {
            this.e0 = i;
            if (i == 0) {
                this.d0 = getContext();
            } else {
                this.d0 = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMarginBottom(int i) {
        this.m0 = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.k0 = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.j0 = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.l0 = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public final void t(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean u(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final boolean v() {
        k4 k4Var;
        ActionMenuView actionMenuView = this.R;
        return (actionMenuView == null || (k4Var = actionMenuView.n0) == null || !k4Var.n()) ? false : true;
    }

    public final void w() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = di4.a(this);
            ei4 ei4Var = this.G0;
            boolean z = (ei4Var == null || ei4Var.S == null || onBackInvokedDispatcherA == null || !isAttachedToWindow() || !this.M0) ? false : true;
            if (z && this.L0 == null) {
                if (this.K0 == null) {
                    this.K0 = di4.b(new ci4(this, 0));
                }
                di4.c(onBackInvokedDispatcherA, this.K0);
                this.L0 = onBackInvokedDispatcherA;
                return;
            }
            if (z || (onBackInvokedDispatcher = this.L0) == null) {
                return;
            }
            di4.d(onBackInvokedDispatcher, this.K0);
            this.L0 = null;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.q0 = 8388627;
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new int[2];
        this.A0 = new ah2(new ci4(this, 1));
        this.B0 = new ArrayList();
        this.D0 = new f34(this, 3);
        this.N0 = new s4(this, 29);
        Context context2 = getContext();
        int[] iArr = lf3.x;
        l65 l65VarE = l65.E(context2, attributeSet, iArr, R.attr.toolbarStyle);
        zz4.l(this, context, iArr, attributeSet, (TypedArray) l65VarE.T, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) l65VarE.T;
        this.f0 = typedArray.getResourceId(28, 0);
        this.g0 = typedArray.getResourceId(19, 0);
        this.q0 = typedArray.getInteger(0, 8388627);
        this.h0 = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.m0 = dimensionPixelOffset;
        this.l0 = dimensionPixelOffset;
        this.k0 = dimensionPixelOffset;
        this.j0 = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.j0 = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.k0 = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.l0 = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.m0 = dimensionPixelOffset5;
        }
        this.i0 = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        un3 un3Var = this.n0;
        un3Var.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            un3Var.e = dimensionPixelSize;
            un3Var.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            un3Var.f = dimensionPixelSize2;
            un3Var.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            un3Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.o0 = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.p0 = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.W = l65VarE.n(4);
        this.a0 = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.d0 = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableN = l65VarE.n(16);
        if (drawableN != null) {
            setNavigationIcon(drawableN);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableN2 = l65VarE.n(11);
        if (drawableN2 != null) {
            setLogo(drawableN2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(l65VarE.l(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(l65VarE.l(20));
        }
        if (typedArray.hasValue(14)) {
            m(typedArray.getResourceId(14, 0));
        }
        l65VarE.G();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        fi4 fi4Var = new fi4(context, attributeSet);
        fi4Var.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lf3.b);
        fi4Var.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        fi4Var.b = 0;
        return fi4Var;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        ee eeVar = this.b0;
        if (eeVar != null) {
            eeVar.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.b0.setImageDrawable(drawable);
        } else {
            ee eeVar = this.b0;
            if (eeVar != null) {
                eeVar.setImageDrawable(this.W);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.V == null) {
                this.V = new fe(getContext(), null, 0);
            }
            if (!o(this.V)) {
                b(this.V, true);
            }
        } else {
            fe feVar = this.V;
            if (feVar != null && o(feVar)) {
                removeView(this.V);
                this.y0.remove(this.V);
            }
        }
        fe feVar2 = this.V;
        if (feVar2 != null) {
            feVar2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.V == null) {
            this.V = new fe(getContext(), null, 0);
        }
        fe feVar = this.V;
        if (feVar != null) {
            feVar.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ee eeVar = this.U;
        if (eeVar != null) {
            eeVar.setContentDescription(charSequence);
            i96.b(this.U, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!o(this.U)) {
                b(this.U, true);
            }
        } else {
            ee eeVar = this.U;
            if (eeVar != null && o(eeVar)) {
                removeView(this.U);
                this.y0.remove(this.U);
            }
        }
        ee eeVar2 = this.U;
        if (eeVar2 != null) {
            eeVar2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            jf jfVar = this.T;
            if (jfVar != null && o(jfVar)) {
                removeView(this.T);
                this.y0.remove(this.T);
            }
        } else {
            if (this.T == null) {
                Context context = getContext();
                jf jfVar2 = new jf(context, null);
                this.T = jfVar2;
                jfVar2.setSingleLine();
                this.T.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.g0;
                if (i != 0) {
                    this.T.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.u0;
                if (colorStateList != null) {
                    this.T.setTextColor(colorStateList);
                }
            }
            if (!o(this.T)) {
                b(this.T, true);
            }
        }
        jf jfVar3 = this.T;
        if (jfVar3 != null) {
            jfVar3.setText(charSequence);
        }
        this.s0 = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.u0 = colorStateList;
        jf jfVar = this.T;
        if (jfVar != null) {
            jfVar.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            jf jfVar = this.S;
            if (jfVar != null && o(jfVar)) {
                removeView(this.S);
                this.y0.remove(this.S);
            }
        } else {
            if (this.S == null) {
                Context context = getContext();
                jf jfVar2 = new jf(context, null);
                this.S = jfVar2;
                jfVar2.setSingleLine();
                this.S.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f0;
                if (i != 0) {
                    this.S.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.t0;
                if (colorStateList != null) {
                    this.S.setTextColor(colorStateList);
                }
            }
            if (!o(this.S)) {
                b(this.S, true);
            }
        }
        jf jfVar3 = this.S;
        if (jfVar3 != null) {
            jfVar3.setText(charSequence);
        }
        this.r0 = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.t0 = colorStateList;
        jf jfVar = this.S;
        if (jfVar != null) {
            jfVar.setTextColor(colorStateList);
        }
    }
}
