package defpackage;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zu implements AccessibilityViewCommand {
    public final /* synthetic */ int R;
    public final /* synthetic */ BottomSheetBehavior S;

    public zu(BottomSheetBehavior bottomSheetBehavior, int i) {
        this.S = bottomSheetBehavior;
        this.R = i;
    }

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public final boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
        this.S.K(this.R);
        return true;
    }
}
