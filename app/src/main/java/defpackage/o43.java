package defpackage;

import android.widget.TextView;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class o43 extends sj0 {
    public Object R;
    public b34 S;
    public TextView T;
    public bf1 U;
    public f72 V;
    public long W;
    public long X;
    public long Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ PlayerActivity a0;
    public int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o43(PlayerActivity playerActivity, sj0 sj0Var) {
        super(sj0Var);
        this.a0 = playerActivity;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.Z = obj;
        this.b0 |= Integer.MIN_VALUE;
        return PlayerActivity.Y(this.a0, null, null, null, false, 0L, this);
    }
}
