package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class v66 {
    public static a42 a(List list) {
        xv1.f(list, "builder");
        a42 a42Var = (a42) list;
        a42Var.i();
        a42Var.T = true;
        return a42Var.S > 0 ? a42Var : a42.U;
    }

    public static a42 d() {
        return new a42(10);
    }

    public static List p(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        xv1.e(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public abstract int b(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract float c(int i);

    public abstract int e(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j(View view);

    public abstract int k(CoordinatorLayout coordinatorLayout);

    public abstract int l();

    public abstract boolean m(float f);

    public abstract boolean n(View view);

    public abstract boolean o(float f, float f2);

    public abstract boolean q(View view, float f);

    public abstract void r(ViewGroup.MarginLayoutParams marginLayoutParams, int i);

    public abstract void s(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2);
}
