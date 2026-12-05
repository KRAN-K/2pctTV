package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b55 extends WindowInsetsAnimation$Callback {
    public final zi0 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public b55(zi0 zi0Var) {
        super(0);
        this.d = new HashMap();
        this.a = zi0Var;
    }

    public final e55 a(WindowInsetsAnimation windowInsetsAnimation) {
        e55 e55Var = (e55) this.d.get(windowInsetsAnimation);
        if (e55Var == null) {
            e55Var = new e55(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                e55Var.a = new c55(windowInsetsAnimation);
            }
            this.d.put(windowInsetsAnimation, e55Var);
        }
        return e55Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        ((View) this.a.V).setTranslationY(0.0f);
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        zi0 zi0Var = this.a;
        View view = (View) zi0Var.V;
        int[] iArr = (int[]) zi0Var.W;
        view.getLocationOnScreen(iArr);
        zi0Var.T = iArr[1];
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationJ = py4.j(list.get(size));
            e55 e55VarA = a(windowInsetsAnimationJ);
            e55VarA.a.d(windowInsetsAnimationJ.getFraction());
            this.c.add(e55VarA);
        }
        r55 r55VarH = r55.h(null, windowInsets);
        this.a.a(r55VarH, this.b);
        return r55VarH.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        a(windowInsetsAnimation);
        bv1 bv1VarC = bv1.c(bounds.getLowerBound());
        bv1 bv1VarC2 = bv1.c(bounds.getUpperBound());
        zi0 zi0Var = this.a;
        View view = (View) zi0Var.V;
        int[] iArr = (int[]) zi0Var.W;
        view.getLocationOnScreen(iArr);
        int i = zi0Var.T - iArr[1];
        zi0Var.U = i;
        view.setTranslationY(i);
        py4.l();
        return py4.h(bv1VarC.d(), bv1VarC2.d());
    }
}
