package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class n42 implements nv3 {
    public static final Method r0;
    public static final Method s0;
    public final Context R;
    public ListAdapter S;
    public dz0 T;
    public int W;
    public int X;
    public boolean Z;
    public boolean a0;
    public boolean b0;
    public k42 e0;
    public View f0;
    public AdapterView.OnItemClickListener g0;
    public AdapterView.OnItemSelectedListener h0;
    public final Handler m0;
    public Rect o0;
    public boolean p0;
    public final he q0;
    public final int U = -2;
    public int V = -2;
    public final int Y = 1002;
    public int c0 = 0;
    public final int d0 = Integer.MAX_VALUE;
    public final j42 i0 = new j42(this, 1);
    public final m42 j0 = new m42(this, 0);
    public final l42 k0 = new l42(this);
    public final j42 l0 = new j42(this, 0);
    public final Rect n0 = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                r0 = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            try {
                s0 = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
    }

    public n42(Context context, AttributeSet attributeSet, int i, int i2) {
        int resourceId;
        this.R = context;
        this.m0 = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lf3.o, i, 0);
        this.W = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.X = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.Z = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        he heVar = new he(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, lf3.s, i, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            u83.c(heVar, typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        heVar.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : l26.h(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.q0 = heVar;
        heVar.setInputMethodMode(1);
    }

    @Override // defpackage.nv3
    public final boolean a() {
        return this.q0.isShowing();
    }

    public final int b() {
        return this.W;
    }

    public final void d(int i) {
        this.W = i;
    }

    @Override // defpackage.nv3
    public final void dismiss() {
        he heVar = this.q0;
        heVar.dismiss();
        heVar.setContentView(null);
        this.T = null;
        this.m0.removeCallbacks(this.i0);
    }

    @Override // defpackage.nv3
    public final void f() {
        int i;
        int iMakeMeasureSpec;
        int paddingBottom;
        dz0 dz0Var;
        dz0 dz0Var2 = this.T;
        Context context = this.R;
        he heVar = this.q0;
        if (dz0Var2 == null) {
            dz0 dz0VarQ = q(context, !this.p0);
            this.T = dz0VarQ;
            dz0VarQ.setAdapter(this.S);
            this.T.setOnItemClickListener(this.g0);
            this.T.setFocusable(true);
            this.T.setFocusableInTouchMode(true);
            this.T.setOnItemSelectedListener(new g42(this));
            this.T.setOnScrollListener(this.k0);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.h0;
            if (onItemSelectedListener != null) {
                this.T.setOnItemSelectedListener(onItemSelectedListener);
            }
            heVar.setContentView(this.T);
        }
        Drawable background = heVar.getBackground();
        Rect rect = this.n0;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.Z) {
                this.X = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int iA = h42.a(heVar, this.f0, this.X, heVar.getInputMethodMode() == 2);
        int i3 = this.U;
        if (i3 == -1) {
            paddingBottom = iA + i;
        } else {
            int i4 = this.V;
            if (i4 != -2) {
                iMakeMeasureSpec = i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA2 = this.T.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.T.getPaddingBottom() + this.T.getPaddingTop() + i : 0);
        }
        boolean z = heVar.getInputMethodMode() == 2;
        u83.d(heVar, this.Y);
        if (heVar.isShowing()) {
            if (this.f0.isAttachedToWindow()) {
                int width = this.V;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f0.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    if (z) {
                        heVar.setWidth(this.V == -1 ? -1 : 0);
                        heVar.setHeight(0);
                    } else {
                        heVar.setWidth(this.V == -1 ? -1 : 0);
                        heVar.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                heVar.setOutsideTouchable(true);
                int i5 = width;
                View view = this.f0;
                int i6 = this.W;
                int i7 = this.X;
                int i8 = i5 < 0 ? -1 : i5;
                if (i3 < 0) {
                    i3 = -1;
                }
                heVar.update(view, i6, i7, i8, i3);
                return;
            }
            return;
        }
        int width2 = this.V;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f0.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        heVar.setWidth(width2);
        heVar.setHeight(i3);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = r0;
            if (method != null) {
                try {
                    method.invoke(heVar, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        } else {
            i42.b(heVar, true);
        }
        heVar.setOutsideTouchable(true);
        heVar.setTouchInterceptor(this.j0);
        if (this.b0) {
            u83.c(heVar, this.a0);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = s0;
            if (method2 != null) {
                try {
                    method2.invoke(heVar, this.o0);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            i42.a(heVar, this.o0);
        }
        heVar.showAsDropDown(this.f0, this.W, this.X, this.c0);
        this.T.setSelection(-1);
        if ((!this.p0 || this.T.isInTouchMode()) && (dz0Var = this.T) != null) {
            dz0Var.setListSelectionHidden(true);
            dz0Var.requestLayout();
        }
        if (this.p0) {
            return;
        }
        this.m0.post(this.l0);
    }

    public final Drawable g() {
        return this.q0.getBackground();
    }

    public final void i(Drawable drawable) {
        this.q0.setBackgroundDrawable(drawable);
    }

    @Override // defpackage.nv3
    public final dz0 k() {
        return this.T;
    }

    public final void l(int i) {
        this.X = i;
        this.Z = true;
    }

    public final int o() {
        if (this.Z) {
            return this.X;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        k42 k42Var = this.e0;
        if (k42Var == null) {
            this.e0 = new k42(this);
        } else {
            ListAdapter listAdapter2 = this.S;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(k42Var);
            }
        }
        this.S = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.e0);
        }
        dz0 dz0Var = this.T;
        if (dz0Var != null) {
            dz0Var.setAdapter(this.S);
        }
    }

    public dz0 q(Context context, boolean z) {
        return new dz0(context, z);
    }

    public final void r(int i) {
        Drawable background = this.q0.getBackground();
        if (background == null) {
            this.V = i;
            return;
        }
        Rect rect = this.n0;
        background.getPadding(rect);
        this.V = rect.left + rect.right + i;
    }
}
