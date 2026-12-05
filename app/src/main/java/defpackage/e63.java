package defpackage;

import android.content.Context;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class e63 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e63(Context context, long j, int i) {
        super(0);
        this.R = i;
        this.S = context;
        this.T = j;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        long j = this.T;
        Context context = this.S;
        switch (i) {
            case 0:
                PlayerActivity playerActivity = (PlayerActivity) context;
                playerActivity.I7 -= j;
                playerActivity.m4();
                break;
            case 1:
                PlayerActivity playerActivity2 = (PlayerActivity) context;
                playerActivity2.I7 += j;
                playerActivity2.m4();
                break;
            default:
                j93 j93Var = j93.a;
                j93.v(context).edit().putLong("last_lib_version", j).apply();
                break;
        }
        return pu4Var;
    }
}
