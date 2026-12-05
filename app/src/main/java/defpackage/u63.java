package defpackage;

import java.io.Serializable;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class u63 extends sj0 {
    public PlayerActivity R;
    public n13 S;
    public String T;
    public Object U;
    public Object V;
    public Serializable W;
    public wh3 X;
    public th3 Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ PlayerActivity a0;
    public int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u63(PlayerActivity playerActivity, sj0 sj0Var) {
        super(sj0Var);
        this.a0 = playerActivity;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.Z = obj;
        this.b0 |= Integer.MIN_VALUE;
        return PlayerActivity.m0(this.a0, null, null, null, false, this);
    }
}
