package defpackage;

import android.content.Intent;
import org.clipbox.player.tv.TvMyListActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ip4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvMyListActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ip4(TvMyListActivity tvMyListActivity, int i) {
        super(0);
        this.R = i;
        this.S = tvMyListActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        String stringExtra;
        switch (this.R) {
            case 0:
                this.S.w0();
                return pu4.a;
            case 1:
                TvMyListActivity tvMyListActivity = this.S;
                if (!tvMyListActivity.isFinishing() && !tvMyListActivity.isDestroyed()) {
                    tvMyListActivity.w0();
                }
                return pu4.a;
            default:
                TvMyListActivity tvMyListActivity2 = this.S;
                Intent intent = tvMyListActivity2.getIntent();
                if (intent != null) {
                    int intExtra = intent.getIntExtra("tv_mylist_user_list", -1);
                    Integer numValueOf = Integer.valueOf(intExtra);
                    if (intExtra < 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        return numValueOf;
                    }
                }
                Intent intent2 = tvMyListActivity2.getIntent();
                if (intent2 == null || (stringExtra = intent2.getStringExtra("tv_mylist_tab")) == null) {
                    return null;
                }
                return TvMyListActivity.P0(stringExtra);
        }
    }
}
