package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import androidx.leanback.widget.GridLayoutManager;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class as extends RecyclerView {
    public GridLayoutManager D1;
    public boolean E1;
    public boolean F1;
    public d G1;
    public vr H1;
    public int I1;
    public int J1;

    public as(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.E1 = true;
        this.F1 = true;
        this.I1 = 4;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this);
        this.D1 = gridLayoutManager;
        setLayoutManager(gridLayoutManager);
        setPreserveFocusAfterLayout(false);
        setDescendantFocusability(262144);
        setHasFixedSize(true);
        setChildrenDrawingOrderEnabled(true);
        setWillNotDraw(true);
        setOverScrollMode(2);
        ((gr0) getItemAnimator()).g = false;
        this.j0.add(new ur(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchGenericFocusedEvent(MotionEvent motionEvent) {
        return super.dispatchGenericFocusedEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        vr vrVar = this.H1;
        if (vrVar != null) {
            p00 p00Var = (p00) vrVar;
            VerticalGridView verticalGridView = (VerticalGridView) p00Var.S;
            EditText editText = (EditText) p00Var.T;
            xv1.f(keyEvent, "ev");
            if ((keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 19 && verticalGridView.getSelectedPosition() == 0) ? editText.requestFocus() : false) {
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public final View focusSearch(int i) {
        if (isFocused()) {
            GridLayoutManager gridLayoutManager = this.D1;
            View viewS = gridLayoutManager.s(gridLayoutManager.E);
            if (viewS != null) {
                return focusSearch(viewS, i);
            }
        }
        return super.focusSearch(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        int iIndexOfChild;
        GridLayoutManager gridLayoutManager = this.D1;
        View viewS = gridLayoutManager.s(gridLayoutManager.E);
        if (viewS != null && i2 >= (iIndexOfChild = indexOfChild(viewS))) {
            return i2 < i + (-1) ? ((iIndexOfChild + i) - 1) - i2 : iIndexOfChild;
        }
        return i2;
    }

    public int getExtraLayoutSpace() {
        return this.D1.a0;
    }

    public int getFocusScrollStrategy() {
        return this.D1.W;
    }

    @Deprecated
    public int getHorizontalMargin() {
        return this.D1.O;
    }

    public int getHorizontalSpacing() {
        return this.D1.O;
    }

    public int getInitialPrefetchItemCount() {
        return this.I1;
    }

    public int getItemAlignmentOffset() {
        return ((kw1) this.D1.Y.U).b;
    }

    public float getItemAlignmentOffsetPercent() {
        return ((kw1) this.D1.Y.U).c;
    }

    public int getItemAlignmentViewId() {
        return ((kw1) this.D1.Y.U).a;
    }

    public yr getOnUnhandledKeyListener() {
        return null;
    }

    public final int getSaveChildrenLimitNumber() {
        return this.D1.c0.T;
    }

    public final int getSaveChildrenPolicy() {
        return this.D1.c0.S;
    }

    public int getSelectedPosition() {
        return this.D1.E;
    }

    public int getSelectedSubPosition() {
        this.D1.getClass();
        return 0;
    }

    public zr getSmoothScrollByBehavior() {
        return null;
    }

    public final int getSmoothScrollMaxPendingMoves() {
        return this.D1.q;
    }

    public final float getSmoothScrollSpeedFactor() {
        return this.D1.p;
    }

    @Deprecated
    public int getVerticalMargin() {
        return this.D1.P;
    }

    public int getVerticalSpacing() {
        return this.D1.P;
    }

    public int getWindowAlignment() {
        return ((q45) this.D1.X.U).f;
    }

    public int getWindowAlignmentOffset() {
        return ((q45) this.D1.X.U).g;
    }

    public float getWindowAlignmentOffsetPercent() {
        return ((q45) this.D1.X.U).h;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.F1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void i0(int i) {
        GridLayoutManager gridLayoutManager = this.D1;
        if ((gridLayoutManager.C & 64) != 0) {
            gridLayoutManager.x1(i, false);
        } else {
            super.i0(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void k0(int i, int i2) {
        m0(i, i2, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void l0(int i, int i2) {
        m0(i, i2, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        GridLayoutManager gridLayoutManager = this.D1;
        if ((gridLayoutManager.C & 64) != 0) {
            gridLayoutManager.x1(i, false);
        } else {
            super.n0(i);
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        GridLayoutManager gridLayoutManager = this.D1;
        if (!z) {
            gridLayoutManager.getClass();
            return;
        }
        int i2 = gridLayoutManager.E;
        while (true) {
            View viewS = gridLayoutManager.s(i2);
            if (viewS == null) {
                return;
            }
            if (viewS.getVisibility() == 0 && viewS.hasFocusable()) {
                viewS.requestFocus();
                return;
            }
            i2++;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        if ((this.J1 & 1) != 1) {
            GridLayoutManager gridLayoutManager = this.D1;
            int i5 = gridLayoutManager.W;
            if (i5 == 1 || i5 == 2) {
                int iX = gridLayoutManager.x();
                if ((i & 2) != 0) {
                    i4 = 1;
                    i3 = iX;
                    i2 = 0;
                } else {
                    i2 = iX - 1;
                    i3 = -1;
                    i4 = -1;
                }
                q45 q45Var = (q45) gridLayoutManager.X.U;
                int i6 = q45Var.j;
                int i7 = ((q45Var.i - i6) - q45Var.k) + i6;
                while (i2 != i3) {
                    View viewW = gridLayoutManager.w(i2);
                    if (viewW.getVisibility() == 0 && gridLayoutManager.t.e(viewW) >= i6 && gridLayoutManager.t.b(viewW) <= i7 && viewW.requestFocus(i, rect)) {
                        return true;
                    }
                    i2 += i4;
                }
            } else {
                View viewS = gridLayoutManager.s(gridLayoutManager.E);
                if (viewS != null) {
                    return viewS.requestFocus(i, rect);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000f  */
    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        int i2;
        GridLayoutManager gridLayoutManager = this.D1;
        if (gridLayoutManager != null) {
            if (gridLayoutManager.s == 0) {
                if (i == 1) {
                    i2 = 262144;
                } else {
                    i2 = 0;
                }
            } else if (i == 1) {
                i2 = 524288;
            } else {
                i2 = 0;
            }
            int i3 = gridLayoutManager.C;
            if ((786432 & i3) == i2) {
                return;
            }
            gridLayoutManager.C = i2 | (i3 & (-786433)) | 256;
            ((q45) gridLayoutManager.X.T).l = i == 1;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        boolean z = view.hasFocus() && isFocusable();
        if (z) {
            this.J1 = 1 | this.J1;
            requestFocus();
        }
        super.removeView(view);
        if (z) {
            this.J1 ^= -2;
        }
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        boolean zHasFocus = getChildAt(i).hasFocus();
        if (zHasFocus) {
            this.J1 |= 1;
            requestFocus();
        }
        super.removeViewAt(i);
        if (zHasFocus) {
            this.J1 ^= -2;
        }
    }

    public final void s0(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jf3.a);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(4, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(3, false);
        GridLayoutManager gridLayoutManager = this.D1;
        gridLayoutManager.C = (z ? 2048 : 0) | (gridLayoutManager.C & (-6145)) | (z2 ? 4096 : 0);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(5, true);
        GridLayoutManager gridLayoutManager2 = this.D1;
        gridLayoutManager2.C = (z3 ? 8192 : 0) | (gridLayoutManager2.C & (-24577)) | (z4 ? 16384 : 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0));
        if (gridLayoutManager2.s == 1) {
            gridLayoutManager2.P = dimensionPixelSize;
            gridLayoutManager2.Q = dimensionPixelSize;
        } else {
            gridLayoutManager2.P = dimensionPixelSize;
            gridLayoutManager2.R = dimensionPixelSize;
        }
        GridLayoutManager gridLayoutManager3 = this.D1;
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0));
        if (gridLayoutManager3.s == 0) {
            gridLayoutManager3.O = dimensionPixelSize2;
            gridLayoutManager3.Q = dimensionPixelSize2;
        } else {
            gridLayoutManager3.O = dimensionPixelSize2;
            gridLayoutManager3.R = dimensionPixelSize2;
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            setGravity(typedArrayObtainStyledAttributes.getInt(0, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setAnimateChildLayout(boolean z) {
        if (this.E1 != z) {
            this.E1 = z;
            if (z) {
                super.setItemAnimator(this.G1);
            } else {
                this.G1 = getItemAnimator();
                super.setItemAnimator(null);
            }
        }
    }

    public void setChildrenVisibility(int i) {
        GridLayoutManager gridLayoutManager = this.D1;
        gridLayoutManager.I = i;
        if (i != -1) {
            int iX = gridLayoutManager.x();
            for (int i2 = 0; i2 < iX; i2++) {
                gridLayoutManager.w(i2).setVisibility(gridLayoutManager.I);
            }
        }
    }

    public void setExtraLayoutSpace(int i) {
        GridLayoutManager gridLayoutManager = this.D1;
        int i2 = gridLayoutManager.a0;
        if (i2 == i) {
            return;
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("ExtraLayoutSpace must >= 0");
        }
        gridLayoutManager.a0 = i;
        gridLayoutManager.C0();
    }

    public void setFocusDrawingOrderEnabled(boolean z) {
        super.setChildrenDrawingOrderEnabled(z);
    }

    public void setFocusScrollStrategy(int i) {
        if (i != 0 && i != 1 && i != 2) {
            throw new IllegalArgumentException("Invalid scrollStrategy");
        }
        this.D1.W = i;
        requestLayout();
    }

    public final void setFocusSearchDisabled(boolean z) {
        setDescendantFocusability(z ? 393216 : 262144);
        GridLayoutManager gridLayoutManager = this.D1;
        gridLayoutManager.C = (z ? 32768 : 0) | (gridLayoutManager.C & (-32769));
    }

    public void setGravity(int i) {
        this.D1.S = i;
        requestLayout();
    }

    public void setHasOverlappingRendering(boolean z) {
        this.F1 = z;
    }

    @Deprecated
    public void setHorizontalMargin(int i) {
        setHorizontalSpacing(i);
    }

    public void setHorizontalSpacing(int i) {
        GridLayoutManager gridLayoutManager = this.D1;
        if (gridLayoutManager.s == 0) {
            gridLayoutManager.O = i;
            gridLayoutManager.Q = i;
        } else {
            gridLayoutManager.O = i;
            gridLayoutManager.R = i;
        }
        requestLayout();
    }

    public void setInitialPrefetchItemCount(int i) {
        this.I1 = i;
    }

    public void setItemAlignmentOffset(int i) {
        GridLayoutManager gridLayoutManager = this.D1;
        ((kw1) gridLayoutManager.Y.U).b = i;
        gridLayoutManager.y1();
        requestLayout();
    }

    public void setItemAlignmentOffsetPercent(float f) {
        GridLayoutManager gridLayoutManager = this.D1;
        kw1 kw1Var = (kw1) gridLayoutManager.Y.U;
        kw1Var.getClass();
        if ((f < 0.0f || f > 100.0f) && f != -1.0f) {
            throw new IllegalArgumentException();
        }
        kw1Var.c = f;
        gridLayoutManager.y1();
        requestLayout();
    }

    public void setItemAlignmentOffsetWithPadding(boolean z) {
        GridLayoutManager gridLayoutManager = this.D1;
        ((kw1) gridLayoutManager.Y.U).d = z;
        gridLayoutManager.y1();
        requestLayout();
    }

    public void setItemAlignmentViewId(int i) {
        GridLayoutManager gridLayoutManager = this.D1;
        ((kw1) gridLayoutManager.Y.U).a = i;
        gridLayoutManager.y1();
    }

    @Deprecated
    public void setItemMargin(int i) {
        setItemSpacing(i);
    }

    public void setItemSpacing(int i) {
        GridLayoutManager gridLayoutManager = this.D1;
        gridLayoutManager.O = i;
        gridLayoutManager.P = i;
        gridLayoutManager.R = i;
        gridLayoutManager.Q = i;
        requestLayout();
    }

    public void setLayoutEnabled(boolean z) {
        GridLayoutManager gridLayoutManager = this.D1;
        int i = gridLayoutManager.C;
        if (((i & 512) != 0) != z) {
            gridLayoutManager.C = (i & (-513)) | (z ? 512 : 0);
            gridLayoutManager.C0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(e eVar) {
        if (eVar != null) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) eVar;
            this.D1 = gridLayoutManager;
            gridLayoutManager.r = this;
            gridLayoutManager.V = null;
            super.setLayoutManager(eVar);
            return;
        }
        super.setLayoutManager(null);
        GridLayoutManager gridLayoutManager2 = this.D1;
        if (gridLayoutManager2 != null) {
            gridLayoutManager2.r = null;
            gridLayoutManager2.V = null;
        }
        this.D1 = null;
    }

    public void setOnChildLaidOutListener(ju2 ju2Var) {
        this.D1.getClass();
    }

    @SuppressLint({"ReferencesDeprecated"})
    public void setOnChildSelectedListener(ku2 ku2Var) {
        this.D1.getClass();
    }

    public void setOnChildViewHolderSelectedListener(lu2 lu2Var) {
        GridLayoutManager gridLayoutManager = this.D1;
        if (lu2Var == null) {
            gridLayoutManager.D = null;
            return;
        }
        ArrayList arrayList = gridLayoutManager.D;
        if (arrayList == null) {
            gridLayoutManager.D = new ArrayList();
        } else {
            arrayList.clear();
        }
        gridLayoutManager.D.add(lu2Var);
    }

    public void setOnKeyInterceptListener(vr vrVar) {
        this.H1 = vrVar;
    }

    public void setPruneChild(boolean z) {
        GridLayoutManager gridLayoutManager = this.D1;
        int i = gridLayoutManager.C;
        if (((i & 65536) != 0) != z) {
            gridLayoutManager.C = (i & (-65537)) | (z ? 65536 : 0);
            if (z) {
                gridLayoutManager.C0();
            }
        }
    }

    public final void setSaveChildrenLimitNumber(int i) {
        lt2 lt2Var = this.D1.c0;
        lt2Var.T = i;
        lt2Var.d();
    }

    public final void setSaveChildrenPolicy(int i) {
        lt2 lt2Var = this.D1.c0;
        lt2Var.S = i;
        lt2Var.d();
    }

    public void setScrollEnabled(boolean z) {
        int i;
        GridLayoutManager gridLayoutManager = this.D1;
        int i2 = gridLayoutManager.C;
        if (((i2 & 131072) != 0) != z) {
            int i3 = (i2 & (-131073)) | (z ? 131072 : 0);
            gridLayoutManager.C = i3;
            if ((i3 & 131072) == 0 || gridLayoutManager.W != 0 || (i = gridLayoutManager.E) == -1) {
                return;
            }
            gridLayoutManager.s1(i, true);
        }
    }

    public void setSelectedPosition(int i) {
        this.D1.x1(i, false);
    }

    public void setSelectedPositionSmooth(int i) {
        this.D1.x1(i, true);
    }

    public final void setSmoothScrollMaxPendingMoves(int i) {
        this.D1.q = i;
    }

    public final void setSmoothScrollSpeedFactor(float f) {
        this.D1.p = f;
    }

    @Deprecated
    public void setVerticalMargin(int i) {
        setVerticalSpacing(i);
    }

    public void setVerticalSpacing(int i) {
        GridLayoutManager gridLayoutManager = this.D1;
        if (gridLayoutManager.s == 1) {
            gridLayoutManager.P = i;
            gridLayoutManager.Q = i;
        } else {
            gridLayoutManager.P = i;
            gridLayoutManager.R = i;
        }
        requestLayout();
    }

    public void setWindowAlignment(int i) {
        ((q45) this.D1.X.U).f = i;
        requestLayout();
    }

    public void setWindowAlignmentOffset(int i) {
        ((q45) this.D1.X.U).g = i;
        requestLayout();
    }

    public void setWindowAlignmentOffsetPercent(float f) {
        q45 q45Var = (q45) this.D1.X.U;
        q45Var.getClass();
        if ((f < 0.0f || f > 100.0f) && f != -1.0f) {
            throw new IllegalArgumentException();
        }
        q45Var.h = f;
        requestLayout();
    }

    public void setWindowAlignmentPreferKeyLineOverHighEdge(boolean z) {
        q45 q45Var = (q45) this.D1.X.U;
        q45Var.e = z ? q45Var.e | 2 : q45Var.e & (-3);
        requestLayout();
    }

    public void setWindowAlignmentPreferKeyLineOverLowEdge(boolean z) {
        q45 q45Var = (q45) this.D1.X.U;
        q45Var.e = z ? q45Var.e | 1 : q45Var.e & (-2);
        requestLayout();
    }

    public void setOnMotionInterceptListener(wr wrVar) {
    }

    public void setOnTouchInterceptListener(xr xrVar) {
    }

    public void setOnUnhandledKeyListener(yr yrVar) {
    }

    public final void setSmoothScrollByBehavior(zr zrVar) {
    }
}
