package defpackage;

import android.content.Context;
import android.view.View;
import androidx.leanback.widget.HorizontalGridView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ga6 {
    public static boolean a(View view) {
        xv1.f(view, "focused");
        while (true) {
            Object parent = view.getParent();
            View view2 = parent instanceof View ? (View) parent : null;
            if (view2 == null) {
                return false;
            }
            if (view2 instanceof HorizontalGridView) {
                return RecyclerView.L(view) == 0;
            }
            view = view2;
        }
    }

    public static Set b() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static int c(Context context) {
        int dimensionPixelSize;
        j93 j93Var = j93.a;
        if (j93.q0(context) && (dimensionPixelSize = ((int) (context.getResources().getDisplayMetrics().density * 100.0f)) - context.getResources().getDimensionPixelSize(R.dimen.tv_safe_horizontal)) >= 0) {
            return dimensionPixelSize;
        }
        return 0;
    }
}
