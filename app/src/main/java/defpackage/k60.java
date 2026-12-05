package defpackage;

import android.view.MenuItem;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.media3.ui.TrackSelectionDialogBuilder;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.util.ArrayList;
import java.util.Map;
import org.clipbox.player.ui.CategoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k60 implements s83, b52, AccessibilityViewCommand, TrackSelectionDialogBuilder.DialogCallback {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ k60(int i, df1 df1Var) {
        this.R = 0;
        this.S = i;
        this.T = (u02) df1Var;
    }

    @Override // defpackage.b52
    public void invoke(Object obj) {
        switch (this.R) {
            case 1:
                ((v9) obj).f((u9) this.T, this.S);
                break;
            case 2:
                ((qz2) obj).onTimelineChanged(((fz2) this.T).a, this.S);
                break;
            default:
                ((qz2) obj).onMediaItemTransition((tc2) this.T, this.S);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [df1, u02] */
    @Override // defpackage.s83
    public void onMenuItemClick(MenuItem menuItem) {
        ?? r0 = (u02) this.T;
        ArrayList arrayList = CategoryActivity.Z0;
        if (menuItem.getItemId() != this.S) {
            r0.invoke(Integer.valueOf(menuItem.getItemId()));
        }
    }

    @Override // androidx.media3.ui.TrackSelectionDialogBuilder.DialogCallback
    public void onTracksSelected(boolean z, Map map) {
        TrackSelectionDialogBuilder.lambda$new$0((sz2) this.T, this.S, z, map);
    }

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
        ((SideSheetBehavior) this.T).w(this.S);
        return true;
    }

    public /* synthetic */ k60(u9 u9Var, int i, long j) {
        this.R = 1;
        this.T = u9Var;
        this.S = i;
    }

    public /* synthetic */ k60(Object obj, int i, int i2) {
        this.R = i2;
        this.T = obj;
        this.S = i;
    }
}
