package defpackage;

import android.content.Context;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dn1 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ TmdbMovie T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dn1(Context context, TmdbMovie tmdbMovie, int i) {
        super(0);
        this.R = i;
        this.S = context;
        this.T = tmdbMovie;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                df6.s(this.S, this.T, false, 12);
                break;
            default:
                Context context = this.S;
                xv1.e(context, "$ctx");
                df6.s(context, this.T, false, 12);
                break;
        }
        return pu4.a;
    }
}
