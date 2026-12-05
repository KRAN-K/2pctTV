package defpackage;

import android.content.SharedPreferences;
import android.widget.EditText;
import android.widget.FrameLayout;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvPluginsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nq4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvPluginsActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nq4(TvPluginsActivity tvPluginsActivity, int i) {
        super(0);
        this.R = i;
        this.S = tvPluginsActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        SharedPreferences sharedPreferences;
        int i = this.R;
        TvPluginsActivity tvPluginsActivity = this.S;
        switch (i) {
            case 0:
                boolean z = true;
                if (tvPluginsActivity != null && (sharedPreferences = tvPluginsActivity.getSharedPreferences("clipbox_eng", 0)) != null) {
                    z = sharedPreferences.getBoolean("enabled", true);
                }
                return Boolean.valueOf(z);
            default:
                int i2 = TvPluginsActivity.v0;
                EditText editText = new EditText(tvPluginsActivity);
                editText.setInputType(17);
                editText.setHint(R.string.plugins_add_repo_hint);
                editText.setSingleLine();
                int i3 = (int) (24 * tvPluginsActivity.getResources().getDisplayMetrics().density);
                FrameLayout frameLayout = new FrameLayout(tvPluginsActivity);
                frameLayout.setPadding(i3, i3 / 2, i3, 0);
                frameLayout.addView(editText);
                j9 j9Var = new j9(tvPluginsActivity);
                j9Var.l(R.string.plugins_add_repo);
                j9Var.setView(frameLayout).setPositiveButton(R.string.plugins_add, new j60(editText, tvPluginsActivity, 15)).setNegativeButton(android.R.string.cancel, null).m();
                return pu4.a;
        }
    }
}
