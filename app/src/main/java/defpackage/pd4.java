package defpackage;

import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pd4 extends sj0 {
    public Object R;
    public String S;
    public ClipBoxApplication T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ me4 W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd4(me4 me4Var, sj0 sj0Var) {
        super(sj0Var);
        this.W = me4Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return this.W.i0(0, this, null);
    }
}
