package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jl3 {
    public static jl3 g;
    public WeakHashMap a;
    public final WeakHashMap b = new WeakHashMap(0);
    public TypedValue c;
    public boolean d;
    public jl2 e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;
    public static final il3 h = new il3(6);

    public static synchronized jl3 b() {
        try {
            if (g == null) {
                g = new jl3();
            }
        } catch (Throwable th) {
            throw th;
        }
        return g;
    }

    public static synchronized PorterDuffColorFilter e(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        il3 il3Var = h;
        il3Var.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) il3Var.d(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(Context context, int i) {
        Drawable drawableNewDrawable;
        WeakReference weakReference;
        if (this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue = this.c;
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            h72 h72Var = (h72) this.b.get(context);
            drawableNewDrawable = null;
            if (h72Var != null && (weakReference = (WeakReference) h72Var.c(j, null)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    int iC = ex2.c(h72Var.S, h72Var.U, j);
                    if (iC >= 0) {
                        Object[] objArr = h72Var.T;
                        Object obj = objArr[iC];
                        Object obj2 = h72.V;
                        if (obj != obj2) {
                            objArr[iC] = obj2;
                            h72Var.R = true;
                        }
                    }
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawableK = null;
        if (this.e != null) {
            if (i == R.drawable.abc_cab_background_top_material) {
                layerDrawableK = new LayerDrawable(new Drawable[]{c(context, R.drawable.abc_cab_background_internal_bg), c(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i == R.drawable.abc_ratingbar_material) {
                layerDrawableK = jl2.k(this, context, R.dimen.abc_star_big);
            } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableK = jl2.k(this, context, R.dimen.abc_star_medium);
            } else if (i == R.drawable.abc_ratingbar_small_material) {
                layerDrawableK = jl2.k(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableK == null) {
            return layerDrawableK;
        }
        layerDrawableK.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableK.getConstantState();
                if (constantState2 != null) {
                    h72 h72Var2 = (h72) this.b.get(context);
                    if (h72Var2 == null) {
                        h72Var2 = new h72();
                        this.b.put(context, h72Var2);
                    }
                    h72Var2.e(new WeakReference(constantState2), j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return layerDrawableK;
    }

    public final synchronized Drawable c(Context context, int i) {
        return d(context, i, false);
    }

    public final synchronized Drawable d(Context context, int i, boolean z) {
        Drawable drawableA;
        try {
            if (!this.d) {
                this.d = true;
                Drawable drawableC = c(context, R.drawable.abc_vector_test);
                if (drawableC == null || (!(drawableC instanceof gx4) && !"android.graphics.drawable.VectorDrawable".equals(drawableC.getClass().getName()))) {
                    this.d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableA = a(context, i);
            if (drawableA == null) {
                drawableA = gj0.b(context, i);
            }
            if (drawableA != null) {
                drawableA = g(context, i, z, drawableA);
            }
            if (drawableA != null) {
                vx0.a(drawableA);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableA;
    }

    public final synchronized ColorStateList f(Context context, int i) {
        ColorStateList colorStateList;
        xx3 xx3Var;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateListM = null;
        colorStateList = (weakHashMap == null || (xx3Var = (xx3) weakHashMap.get(context)) == null) ? null : (ColorStateList) xx3Var.b(i, null);
        if (colorStateList == null) {
            jl2 jl2Var = this.e;
            if (jl2Var != null) {
                colorStateListM = jl2Var.m(context, i);
            }
            if (colorStateListM != null) {
                if (this.a == null) {
                    this.a = new WeakHashMap();
                }
                xx3 xx3Var2 = (xx3) this.a.get(context);
                if (xx3Var2 == null) {
                    xx3Var2 = new xx3();
                    this.a.put(context, xx3Var2);
                }
                xx3Var2.a(i, colorStateListM);
            }
            colorStateList = colorStateListM;
        }
        return colorStateList;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fc  */
    public final Drawable g(Context context, int i, boolean z, Drawable drawable) {
        int i2;
        boolean z2;
        int iRound;
        Drawable drawableMutate;
        ColorStateList colorStateListF = f(context, i);
        PorterDuff.Mode mode = null;
        if (colorStateListF != null) {
            Drawable drawableMutate2 = drawable.mutate();
            mx0.h(drawableMutate2, colorStateListF);
            if (this.e != null && i == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                mx0.i(drawableMutate2, mode);
            }
            return drawableMutate2;
        }
        if (this.e != null) {
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = ua4.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = ae.b;
                jl2.p(drawableFindDrawableByLayerId, iC, mode2);
                jl2.p(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), ua4.c(context, R.attr.colorControlNormal), mode2);
                jl2.p(layerDrawable.findDrawableByLayerId(android.R.id.progress), ua4.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = ua4.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = ae.b;
                jl2.p(drawableFindDrawableByLayerId2, iB, mode3);
                jl2.p(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), ua4.c(context, R.attr.colorControlActivated), mode3);
                jl2.p(layerDrawable2.findDrawableByLayerId(android.R.id.progress), ua4.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        jl2 jl2Var = this.e;
        boolean z3 = false;
        if (jl2Var != null) {
            PorterDuff.Mode mode4 = ae.b;
            if (jl2.c((int[]) jl2Var.a, i)) {
                i2 = R.attr.colorControlNormal;
            } else if (jl2.c((int[]) jl2Var.c, i)) {
                i2 = R.attr.colorControlActivated;
            } else {
                if (jl2.c((int[]) jl2Var.d, i)) {
                    mode4 = PorterDuff.Mode.MULTIPLY;
                } else {
                    if (i == R.drawable.abc_list_divider_mtrl_alpha) {
                        iRound = Math.round(40.8f);
                        i2 = 16842800;
                        z2 = true;
                    } else {
                        if (i != R.drawable.abc_dialog_material_background) {
                            i2 = 0;
                            z2 = false;
                        }
                        iRound = -1;
                    }
                    if (z2) {
                        drawableMutate = drawable.mutate();
                        drawableMutate.setColorFilter(ae.c(ua4.c(context, i2), mode4));
                        if (iRound != -1) {
                            drawableMutate.setAlpha(iRound);
                        }
                        z3 = true;
                    }
                }
                i2 = 16842801;
            }
            z2 = true;
            iRound = -1;
            if (z2) {
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(ae.c(ua4.c(context, i2), mode4));
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                z3 = true;
            }
        }
        if (z3 || !z) {
            return drawable;
        }
        return null;
    }
}
