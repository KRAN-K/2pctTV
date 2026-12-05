package defpackage;

import android.graphics.Bitmap;
import android.view.SurfaceView;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class k23 extends sj0 {
    public SurfaceView R;
    public Bitmap S;
    public int T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ PlayerActivity W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k23(PlayerActivity playerActivity, sj0 sj0Var) {
        super(sj0Var);
        this.W = playerActivity;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return PlayerActivity.C(this.W, null, this);
    }
}
