package defpackage;

import org.clipbox.player.tv.TvPluginsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class oq4 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvPluginsActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oq4(TvPluginsActivity tvPluginsActivity, int i) {
        super(1);
        this.R = i;
        this.S = tvPluginsActivity;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                TvPluginsActivity tvPluginsActivity = this.S;
                xv1.f(tvPluginsActivity, "c");
                tvPluginsActivity.getSharedPreferences("clipbox_eng", 0).edit().putBoolean("enabled", zBooleanValue).apply();
                if (zBooleanValue) {
                    new Thread(new z8(6)).start();
                } else {
                    c41.b = null;
                }
                break;
            default:
                String str = (String) obj;
                TvPluginsActivity tvPluginsActivity2 = this.S;
                xv1.f(str, "selected");
                if (str.equals("settings")) {
                    tvPluginsActivity2.finish();
                } else {
                    ea6.d(tvPluginsActivity2, str);
                }
                break;
        }
        return pu4.a;
    }
}
