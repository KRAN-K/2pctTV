package defpackage;

import android.widget.TextView;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p43 extends u02 implements rf1 {
    public final /* synthetic */ PlayerActivity R;
    public final /* synthetic */ bf1 S;
    public final /* synthetic */ TextView T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p43(PlayerActivity playerActivity, bf1 bf1Var, TextView textView) {
        super(2);
        this.R = playerActivity;
        this.S = bf1Var;
        this.T = textView;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        PlayerActivity playerActivity = this.R;
        w22 w22VarA = pi5.a(playerActivity);
        yr0 yr0Var = jw0.a;
        l46.c(w22VarA, r72.a, new s60(this.S, this.T, playerActivity, iIntValue, iIntValue2, null), 2);
        return pu4.a;
    }
}
