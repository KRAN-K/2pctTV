package defpackage;

import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s13 extends v54 implements rf1 {
    public int R;
    public int S;
    public int T;
    public final /* synthetic */ long U;
    public final /* synthetic */ PlayerActivity V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s13(long j, PlayerActivity playerActivity, int i, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = j;
        this.V = playerActivity;
        this.W = i;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new s13(this.U, this.V, this.W, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((s13) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:40:0x0087  */
    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x007b -> B:37:0x007e). Please report as a decompilation issue!!! */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        g71 g71Var;
        boolean z;
        PlayerActivity playerActivity;
        g71 g71Var2;
        PlayerActivity playerActivity2;
        g71 g71Var3;
        g71 g71Var4;
        pu4 pu4Var = pu4.a;
        tk0 tk0Var = tk0.R;
        int i3 = this.T;
        boolean z2 = false;
        if (i3 == 0) {
            o56.d(obj);
            int i4 = (int) (this.U / ((long) 1000));
            PlayerActivity playerActivity3 = this.V;
            i = ic0.W(playerActivity3.D1 + 1, playerActivity3.C0) != null ? 1 : 0;
            i2 = i4;
            if (i2 <= 0) {
                PlayerActivity playerActivity4 = this.V;
                mi3 mi3Var = PlayerActivity.b9;
                playerActivity4.m2();
                g71Var = this.V.t0;
                if (g71Var == null && g71Var.e() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                playerActivity = this.V;
                if (playerActivity.p2 || ((g71Var2 = playerActivity.t0) != null && g71Var2.e() == 3)) {
                    z2 = true;
                }
                if (this.W == this.V.p4 && !z2 && !z && !this.V.q2() && !this.V.isFinishing() && !this.V.isDestroyed()) {
                    long j = this.U / ((long) 1000);
                    this.V.D5("container-retry-exhausted");
                }
            } else if (this.W == this.V.p4) {
                playerActivity2 = this.V;
                if (!playerActivity2.p2 || (((g71Var3 = playerActivity2.t0) != null && g71Var3.e() == 2) || ((g71Var4 = this.V.t0) != null && g71Var4.e() == 3))) {
                    this.V.m2();
                    return pu4Var;
                }
                PlayerActivity playerActivity5 = this.V;
                if (i != 0) {
                    PlayerActivity.e0(i2, playerActivity5);
                } else {
                    playerActivity5.m2();
                }
                this.R = i2;
                this.S = i;
                this.T = 1;
                if (x86.a(1000L, this) == tk0Var) {
                    return tk0Var;
                }
            }
            return pu4Var;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i = this.S;
        i2 = this.R;
        o56.d(obj);
        i2--;
        if (i2 <= 0) {
            PlayerActivity playerActivity6 = this.V;
            mi3 mi3Var2 = PlayerActivity.b9;
            playerActivity6.m2();
            g71Var = this.V.t0;
            if (g71Var == null) {
                z = false;
            } else {
                z = false;
            }
            playerActivity = this.V;
            if (playerActivity.p2) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (this.W == this.V.p4) {
                long j2 = this.U / ((long) 1000);
                this.V.D5("container-retry-exhausted");
            }
        } else if (this.W == this.V.p4) {
            playerActivity2 = this.V;
            if (playerActivity2.p2) {
            }
            this.V.m2();
            return pu4Var;
        }
        return pu4Var;
    }
}
