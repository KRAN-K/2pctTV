package defpackage;

import android.view.View;
import androidx.recyclerview.widget.e;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class g66 {
    public static int a(mh3 mh3Var, j11 j11Var, View view, View view2, e eVar, boolean z) {
        if (eVar.x() == 0 || mh3Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(e.N(view) - e.N(view2)) + 1;
        }
        return Math.min(j11Var.l(), j11Var.b(view2) - j11Var.e(view));
    }

    public static int b(mh3 mh3Var, j11 j11Var, View view, View view2, e eVar, boolean z, boolean z2) {
        if (eVar.x() == 0 || mh3Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (mh3Var.b() - Math.max(e.N(view), e.N(view2))) - 1) : Math.max(0, Math.min(e.N(view), e.N(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(j11Var.b(view2) - j11Var.e(view)) / (Math.abs(e.N(view) - e.N(view2)) + 1))) + (j11Var.k() - j11Var.e(view)));
        }
        return iMax;
    }

    public static int c(mh3 mh3Var, j11 j11Var, View view, View view2, e eVar, boolean z) {
        if (eVar.x() == 0 || mh3Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return mh3Var.b();
        }
        return (int) (((j11Var.b(view2) - j11Var.e(view)) / (Math.abs(e.N(view) - e.N(view2)) + 1)) * mh3Var.b());
    }

    public static void d(m10 m10Var, ArrayList arrayList) {
        if (m10Var instanceof n10) {
            throw null;
        }
        if (m10Var instanceof l40) {
            arrayList.add(((l40) m10Var).a);
        } else {
            arrayList.add(new a10(m10Var));
        }
    }
}
