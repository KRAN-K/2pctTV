package defpackage;

import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class x13 extends cs {
    public final /* synthetic */ PlayerActivity T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x13(sz2 sz2Var, PlayerActivity playerActivity) {
        super(sz2Var, 3);
        this.T = playerActivity;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void Z(boolean z) {
        if (z && e1()) {
            return;
        }
        super.Z(z);
    }

    public final boolean e1() {
        k9 k9Var;
        PlayerActivity playerActivity = this.T;
        return playerActivity.m2 || playerActivity.D2 || playerActivity.C2 || ((k9Var = playerActivity.b7) != null && k9Var.isShowing());
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void f() {
        if (e1()) {
            return;
        }
        super.f();
    }
}
