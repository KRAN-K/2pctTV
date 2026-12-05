package defpackage;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x54 implements AccessibilityViewCommand {
    public final /* synthetic */ SwipeDismissBehavior R;

    public x54(SwipeDismissBehavior swipeDismissBehavior) {
        this.R = swipeDismissBehavior;
    }

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public final boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
        SwipeDismissBehavior swipeDismissBehavior = this.R;
        if (!swipeDismissBehavior.w(view)) {
            return false;
        }
        WeakHashMap weakHashMap = zz4.a;
        boolean z = view.getLayoutDirection() == 1;
        int i = swipeDismissBehavior.V;
        view.offsetLeftAndRight((!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(0.0f);
        hn3 hn3Var = swipeDismissBehavior.S;
        if (hn3Var != null) {
            hn3Var.v(view);
        }
        return true;
    }
}
