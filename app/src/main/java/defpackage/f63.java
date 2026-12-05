package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class f63 extends sj0 {
    public PlayerActivity R;
    public Object S;
    public String T;
    public List U;
    public Serializable V;
    public ArrayList W;
    public List X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ PlayerActivity Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f63(PlayerActivity playerActivity, sj0 sj0Var) {
        super(sj0Var);
        this.Z = playerActivity;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return PlayerActivity.h0(this.Z, null, null, this);
    }
}
