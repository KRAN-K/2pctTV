package defpackage;

import android.view.View;
import org.clipbox.player.tv.TvProfilesActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class br4 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvProfilesActivity S;

    public /* synthetic */ br4(TvProfilesActivity tvProfilesActivity, int i) {
        this.R = i;
        this.S = tvProfilesActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.R;
        Object obj = null;
        TvProfilesActivity tvProfilesActivity = this.S;
        switch (i) {
            case 0:
                int i2 = TvProfilesActivity.y0;
                oi1.p(tvProfilesActivity, null, new ko4(tvProfilesActivity, obj, 5), 2);
                break;
            default:
                int i3 = TvProfilesActivity.y0;
                int i4 = 0;
                if (tvProfilesActivity.s0 && tvProfilesActivity.getIntent().getBooleanExtra("profiles_welcome", false)) {
                    tvProfilesActivity.finish();
                } else if (!tvProfilesActivity.s0) {
                    oi1.p(tvProfilesActivity, null, new cr4(tvProfilesActivity, i4), 2);
                } else {
                    tvProfilesActivity.s0 = false;
                    tvProfilesActivity.y(tvProfilesActivity.w());
                }
                break;
        }
    }
}
