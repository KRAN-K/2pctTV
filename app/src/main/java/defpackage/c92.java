package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c92 extends j9 {
    public final da2 c;
    public final Rect d;

    /* JADX WARN: Illegal instructions before constructor call */
    public c92(Context context, int i) {
        int i2;
        TypedValue typedValueB = qj5.b(context, R.attr.materialAlertDialogTheme);
        int i3 = typedValueB == null ? 0 : typedValueB.data;
        Context contextC = si5.c(context, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        contextC = i3 != 0 ? new oj0(contextC, i3) : contextC;
        if (i == 0) {
            TypedValue typedValueB2 = qj5.b(context, R.attr.materialAlertDialogTheme);
            i2 = typedValueB2 == null ? 0 : typedValueB2.data;
        } else {
            i2 = i;
        }
        super(contextC, i2);
        Context context2 = getContext();
        Resources.Theme theme = context2.getTheme();
        kk5.a(context2, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int[] iArr = af3.p;
        kk5.b(context2, null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_start));
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_top));
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_end));
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_bottom));
        typedArrayObtainStyledAttributes.recycle();
        if (context2.getResources().getConfiguration().getLayoutDirection() == 1) {
            dimensionPixelSize3 = dimensionPixelSize;
            dimensionPixelSize = dimensionPixelSize3;
        }
        this.d = new Rect(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
        int iD = sj5.d(context2, R.attr.colorSurface, c92.class.getCanonicalName());
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int color = typedArrayObtainStyledAttributes2.getColor(4, iD);
        typedArrayObtainStyledAttributes2.recycle();
        da2 da2Var = new da2(context2, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        da2Var.i(context2);
        da2Var.k(ColorStateList.valueOf(color));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(android.R.attr.dialogCornerRadius, typedValue, true);
            float dimension = typedValue.getDimension(getContext().getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                tu3 tu3VarE = da2Var.R.a.e();
                tu3VarE.b(dimension);
                da2Var.setShapeAppearanceModel(tu3VarE.a());
            }
        }
        this.c = da2Var;
    }

    @Override // defpackage.j9
    public final j9 a(boolean z) {
        this.a.m = z;
        return this;
    }

    @Override // defpackage.j9
    public final j9 b(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        super.b(charSequenceArr, onClickListener);
        return this;
    }

    @Override // defpackage.j9
    public final j9 c(int i) {
        super.c(R.string.update_checking);
        return this;
    }

    @Override // defpackage.j9
    public final k9 create() {
        k9 k9VarCreate = super.create();
        Window window = k9VarCreate.getWindow();
        View decorView = window.getDecorView();
        da2 da2Var = this.c;
        if (da2Var != null) {
            WeakHashMap weakHashMap = zz4.a;
            da2Var.j(nz4.i(decorView));
        }
        Rect rect = this.d;
        window.setBackgroundDrawable(new InsetDrawable((Drawable) da2Var, rect.left, rect.top, rect.right, rect.bottom));
        decorView.setOnTouchListener(new zu1(k9VarCreate, rect));
        return k9VarCreate;
    }

    @Override // defpackage.j9
    public final j9 d(CharSequence charSequence) {
        this.a.f = charSequence;
        return this;
    }

    @Override // defpackage.j9
    public final j9 e(CharSequence[] charSequenceArr, boolean[] zArr, hy2 hy2Var) {
        super.e(charSequenceArr, zArr, hy2Var);
        return this;
    }

    @Override // defpackage.j9
    public final j9 f(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.f(charSequence, onClickListener);
        return this;
    }

    @Override // defpackage.j9
    public final j9 g(int i, DialogInterface.OnClickListener onClickListener) {
        super.g(i, onClickListener);
        return this;
    }

    @Override // defpackage.j9
    public final j9 h(DialogInterface.OnCancelListener onCancelListener) {
        this.a.n = onCancelListener;
        return this;
    }

    @Override // defpackage.j9
    public final j9 i(DialogInterface.OnDismissListener onDismissListener) {
        this.a.o = onDismissListener;
        return this;
    }

    @Override // defpackage.j9
    public final j9 j(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.j(charSequence, onClickListener);
        return this;
    }

    @Override // defpackage.j9
    public final j9 k(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
        throw null;
    }

    @Override // defpackage.j9
    public final j9 l(int i) {
        throw null;
    }

    public final void n() {
        super.c(R.string.profile_delete_confirm_body);
    }

    public final c92 o(int i, j60 j60Var) {
        return (c92) super.setNegativeButton(i, j60Var);
    }

    public final c92 p(int i, j60 j60Var) {
        return (c92) super.setPositiveButton(i, j60Var);
    }

    public final void q(CharSequence[] charSequenceArr, int i, j60 j60Var) {
        super.k(charSequenceArr, i, j60Var);
    }

    public final c92 r(String str) {
        return (c92) super.setTitle(str);
    }

    public final void s(int i) {
        super.l(i);
    }

    @Override // defpackage.j9
    public final j9 setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        return (c92) super.setNegativeButton(i, onClickListener);
    }

    @Override // defpackage.j9
    public final j9 setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        return (c92) super.setPositiveButton(i, onClickListener);
    }

    @Override // defpackage.j9
    public final j9 setTitle(CharSequence charSequence) {
        return (c92) super.setTitle(charSequence);
    }

    @Override // defpackage.j9
    public final j9 setView(View view) {
        return (c92) super.setView(view);
    }

    public final c92 t(View view) {
        return (c92) super.setView(view);
    }
}
