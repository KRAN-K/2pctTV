package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class mf3 extends ConstraintLayout {
    public final j73 k0;
    public int l0;
    public final da2 m0;

    public mf3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        da2 da2Var = new da2();
        this.m0 = da2Var;
        kj3 kj3Var = new kj3(0.5f);
        tu3 tu3VarE = da2Var.R.a.e();
        tu3VarE.e = kj3Var;
        tu3VarE.f = kj3Var;
        tu3VarE.g = kj3Var;
        tu3VarE.h = kj3Var;
        da2Var.setShapeAppearanceModel(tu3VarE.a());
        this.m0.k(ColorStateList.valueOf(-1));
        da2 da2Var2 = this.m0;
        WeakHashMap weakHashMap = zz4.a;
        setBackground(da2Var2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, af3.C, R.attr.materialClockStyle, 0);
        this.l0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.k0 = new j73(this, 3);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = zz4.a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            j73 j73Var = this.k0;
            handler.removeCallbacks(j73Var);
            handler.post(j73Var);
        }
    }

    public abstract void m();

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        m();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            j73 j73Var = this.k0;
            handler.removeCallbacks(j73Var);
            handler.post(j73Var);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        this.m0.k(ColorStateList.valueOf(i));
    }
}
