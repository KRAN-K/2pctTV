package defpackage;

import android.view.KeyEvent;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class h33 extends sj0 {
    public Object R;
    public KeyEvent.Callback S;
    public Object T;
    public PlayerActivity U;
    public k45 V;
    public /* synthetic */ Object W;
    public final /* synthetic */ PlayerActivity X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h33(PlayerActivity playerActivity, sj0 sj0Var) {
        super(sj0Var);
        this.X = playerActivity;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        mi3 mi3Var = PlayerActivity.b9;
        return this.X.e3(null, null, this);
    }
}
