package defpackage;

import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class m33 extends sj0 {
    public Object R;
    public n13 S;
    public String T;
    public df1 U;
    public n13 V;
    public long W;
    public long X;
    public double Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ PlayerActivity b0;
    public int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m33(PlayerActivity playerActivity, sj0 sj0Var) {
        super(sj0Var);
        this.b0 = playerActivity;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.a0 = obj;
        this.c0 |= Integer.MIN_VALUE;
        mi3 mi3Var = PlayerActivity.b9;
        return this.b0.t3(null, null, null, this);
    }
}
