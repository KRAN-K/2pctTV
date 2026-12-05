package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class n92 {
    public final MaterialButton a;
    public uu3 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public PorterDuff.Mode i;
    public ColorStateList j;
    public ColorStateList k;
    public ColorStateList l;
    public da2 m;
    public boolean q;
    public RippleDrawable s;
    public int t;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean r = true;

    public n92(MaterialButton materialButton, uu3 uu3Var) {
        this.a = materialButton;
        this.b = uu3Var;
    }

    public final ev3 a() {
        RippleDrawable rippleDrawable = this.s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.s.getNumberOfLayers() > 2 ? (ev3) this.s.getDrawable(2) : (ev3) this.s.getDrawable(1);
    }

    public final da2 b(boolean z) {
        RippleDrawable rippleDrawable = this.s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (da2) ((LayerDrawable) ((InsetDrawable) this.s.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    public final void c(uu3 uu3Var) {
        this.b = uu3Var;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(uu3Var);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(uu3Var);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(uu3Var);
        }
    }

    public final void d(int i, int i2) {
        WeakHashMap weakHashMap = zz4.a;
        MaterialButton materialButton = this.a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i3 = this.e;
        int i4 = this.f;
        this.f = i2;
        this.e = i;
        if (!this.o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    public final void e() {
        da2 da2Var = new da2(this.b);
        MaterialButton materialButton = this.a;
        da2Var.i(materialButton.getContext());
        mx0.h(da2Var, this.j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            mx0.i(da2Var, mode);
        }
        float f = this.h;
        ColorStateList colorStateList = this.k;
        da2Var.R.j = f;
        da2Var.invalidateSelf();
        da2Var.m(colorStateList);
        da2 da2Var2 = new da2(this.b);
        da2Var2.setTint(0);
        float f2 = this.h;
        int iB = this.n ? sj5.b(R.attr.colorSurface, materialButton) : 0;
        da2Var2.R.j = f2;
        da2Var2.invalidateSelf();
        da2Var2.m(ColorStateList.valueOf(iB));
        da2 da2Var3 = new da2(this.b);
        this.m = da2Var3;
        mx0.g(da2Var3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(vj5.c(this.l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{da2Var2, da2Var}), this.c, this.e, this.d, this.f), this.m);
        this.s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        da2 da2VarB = b(false);
        if (da2VarB != null) {
            da2VarB.j(this.t);
            da2VarB.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        da2 da2VarB = b(false);
        da2 da2VarB2 = b(true);
        if (da2VarB != null) {
            float f = this.h;
            ColorStateList colorStateList = this.k;
            da2VarB.R.j = f;
            da2VarB.invalidateSelf();
            da2VarB.m(colorStateList);
            if (da2VarB2 != null) {
                float f2 = this.h;
                int iB = this.n ? sj5.b(R.attr.colorSurface, this.a) : 0;
                da2VarB2.R.j = f2;
                da2VarB2.invalidateSelf();
                da2VarB2.m(ColorStateList.valueOf(iB));
            }
        }
    }
}
