package defpackage;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ns3 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ SharedPreferences S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ns3(SharedPreferences sharedPreferences, String str, int i) {
        super(0);
        this.R = i;
        this.S = sharedPreferences;
        this.T = str;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                this.S.edit().putString("last_alert_shown", this.T).apply();
                break;
            default:
                this.S.edit().putString("welcome_dismissed_fp", this.T).apply();
                break;
        }
        return pu4.a;
    }
}
