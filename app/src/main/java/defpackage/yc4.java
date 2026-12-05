package defpackage;

import java.util.ArrayList;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yc4 extends sj0 {
    public ArrayList R;
    public ClipBoxApplication S;
    public int T;
    public int U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ me4 X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc4(me4 me4Var, sj0 sj0Var) {
        super(sj0Var);
        this.X = me4Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.E(null, this);
    }
}
