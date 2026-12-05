package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvPremiumActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.PremiumActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class b33 extends u02 implements bf1 {
    public final /* synthetic */ int R = 1;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ KeyEvent.Callback T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b33(LinearLayout linearLayout, boolean z) {
        super(0);
        this.T = linearLayout;
        this.S = z;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                PlayerActivity playerActivity = (PlayerActivity) this.T;
                playerActivity.startActivity(new Intent(playerActivity, (Class<?>) ((this.S && wa6.b(playerActivity)) ? TvPremiumActivity.class : PremiumActivity.class)));
                break;
            default:
                View view = (LinearLayout) this.T;
                while (true) {
                    if (view != null && view.findViewById(R.id.tvNoticePositive) == null) {
                        Object parent = view.getParent();
                        view = parent instanceof View ? (View) parent : null;
                    }
                }
                View viewFindViewById = view != null ? view.findViewById(R.id.tvNoticePositive) : null;
                if (this.S) {
                    if (viewFindViewById != null) {
                        viewFindViewById.performClick();
                    }
                } else if (viewFindViewById != null) {
                    viewFindViewById.requestFocus();
                }
                break;
        }
        return pu4.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b33(boolean z, PlayerActivity playerActivity) {
        super(0);
        this.S = z;
        this.T = playerActivity;
    }
}
