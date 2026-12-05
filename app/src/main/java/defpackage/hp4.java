package defpackage;

import android.widget.TextView;
import java.util.concurrent.CopyOnWriteArrayList;
import org.clipbox.player.tv.TvMyListActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hp4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvMyListActivity S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hp4(TvMyListActivity tvMyListActivity, int i, int i2) {
        super(0);
        this.R = i2;
        this.S = tvMyListActivity;
        this.T = i;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        int i2 = this.T;
        TvMyListActivity tvMyListActivity = this.S;
        switch (i) {
            case 0:
                int i3 = TvMyListActivity.n1;
                oi1.r(tvMyListActivity, i2, new hp4(tvMyListActivity, i2, 1));
                return pu4Var;
            default:
                CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
                if (cw4.e(tvMyListActivity, i2) == null) {
                    tvMyListActivity.finish();
                } else {
                    TextView textView = tvMyListActivity.t0;
                    if (textView == null) {
                        xv1.q("titleView");
                        throw null;
                    }
                    textView.setText(tvMyListActivity.q0());
                }
                return pu4Var;
        }
    }
}
