package defpackage;

import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import org.clipbox.player.R;
import org.clipbox.player.ui.PluginsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d83 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ PluginsActivity S;

    public /* synthetic */ d83(PluginsActivity pluginsActivity, int i) {
        this.R = i;
        this.S = pluginsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.R;
        PluginsActivity pluginsActivity = this.S;
        switch (i) {
            case 0:
                int i2 = PluginsActivity.r0;
                pa.d(pluginsActivity);
                break;
            default:
                int i3 = PluginsActivity.r0;
                EditText editText = new EditText(pluginsActivity);
                editText.setInputType(17);
                editText.setHint(R.string.plugins_add_repo_hint);
                editText.setSingleLine();
                int i4 = (int) (20 * pluginsActivity.getResources().getDisplayMetrics().density);
                FrameLayout frameLayout = new FrameLayout(pluginsActivity);
                frameLayout.setPadding(i4, i4 / 2, i4, 0);
                frameLayout.addView(editText);
                j9 j9Var = new j9(pluginsActivity);
                j9Var.l(R.string.plugins_add_repo);
                j9Var.setView(frameLayout).setPositiveButton(R.string.plugins_add, new j60(editText, pluginsActivity, 4)).setNegativeButton(android.R.string.cancel, null).m();
                break;
        }
    }
}
