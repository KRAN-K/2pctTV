package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d92 extends ArrayAdapter {
    public ColorStateList R;
    public ColorStateList S;
    public final /* synthetic */ e92 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d92(e92 e92Var, Context context, int i, String[] strArr) {
        super(context, i, strArr);
        this.T = e92Var;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        e92 e92Var = this.T;
        ColorStateList colorStateList2 = e92Var.f0;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.S = colorStateList;
        if (e92Var.e0 != 0 && e92Var.f0 != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{ed0.f(e92Var.f0.getColorForState(iArr3, 0), e92Var.e0), ed0.f(e92Var.f0.getColorForState(iArr2, 0), e92Var.e0), e92Var.e0});
        }
        this.R = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            e92 e92Var = this.T;
            Drawable rippleDrawable = null;
            if (e92Var.getText().toString().contentEquals(textView.getText()) && e92Var.e0 != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(e92Var.e0);
                if (this.S != null) {
                    mx0.h(colorDrawable, this.R);
                    rippleDrawable = new RippleDrawable(this.S, colorDrawable, null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            WeakHashMap weakHashMap = zz4.a;
            textView.setBackground(rippleDrawable);
        }
        return view2;
    }
}
