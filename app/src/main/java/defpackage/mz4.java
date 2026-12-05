package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mz4 implements View.OnApplyWindowInsetsListener {
    public r55 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ xt2 c;

    public mz4(View view, xt2 xt2Var) {
        this.b = view;
        this.c = xt2Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        r55 r55VarH = r55.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        xt2 xt2Var = this.c;
        if (i < 30) {
            nz4.a(windowInsets, this.b);
            if (r55VarH.equals(this.a)) {
                return xt2Var.E(view, r55VarH).g();
            }
        }
        this.a = r55VarH;
        r55 r55VarE = xt2Var.E(view, r55VarH);
        if (i >= 30) {
            return r55VarE.g();
        }
        WeakHashMap weakHashMap = zz4.a;
        lz4.c(view);
        return r55VarE.g();
    }
}
