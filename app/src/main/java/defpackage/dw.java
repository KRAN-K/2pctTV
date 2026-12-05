package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dw extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ BrowseActivity S;
    public final /* synthetic */ fw T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dw(BrowseActivity browseActivity, fw fwVar, int i) {
        super(1);
        this.R = i;
        this.S = browseActivity;
        this.T = fwVar;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        RecyclerView recyclerView;
        int iComputeVerticalScrollOffset;
        RecyclerView recyclerView2;
        int iComputeVerticalScrollOffset2;
        switch (this.R) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                this.S.G0 = zBooleanValue;
                if (zBooleanValue && (recyclerView = this.T.h) != null && (iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset()) > 0) {
                    recyclerView.k0(0, -iComputeVerticalScrollOffset);
                }
                break;
            default:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                this.S.G0 = zBooleanValue2;
                if (zBooleanValue2 && (recyclerView2 = this.T.h) != null && (iComputeVerticalScrollOffset2 = recyclerView2.computeVerticalScrollOffset()) > 0) {
                    recyclerView2.k0(0, -iComputeVerticalScrollOffset2);
                }
                break;
        }
        return pu4.a;
    }
}
