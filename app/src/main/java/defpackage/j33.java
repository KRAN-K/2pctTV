package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class j33 extends v54 implements rf1 {
    public long R;
    public int S;
    public int T;
    public int U;
    public final /* synthetic */ PlayerActivity V;
    public final /* synthetic */ long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j33(PlayerActivity playerActivity, long j, qj0 qj0Var) {
        super(2, qj0Var);
        this.V = playerActivity;
        this.W = j;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new j33(this.V, this.W, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((j33) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0088  */
    /* JADX WARN: Code duplicated, block: B:43:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x0091  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0041 -> B:16:0x0044). Please report as a decompilation issue!!! */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i;
        long j;
        int i2;
        long jE0;
        boolean z;
        g71 g71Var;
        jj4 jj4VarG0;
        ut1 ut1Var;
        PlayerActivity playerActivity = this.V;
        AtomicInteger atomicInteger = playerActivity.Q5;
        tk0 tk0Var = tk0.R;
        int i3 = this.U;
        long j2 = this.W;
        if (i3 == 0) {
            o56.d(obj);
            g71 g71Var2 = playerActivity.t0;
            long jE1 = g71Var2 != null ? g71Var2.e0() : 0L;
            i = 0;
            j = jE1;
            i2 = 0;
            this.R = j;
            this.S = i2;
            this.T = i;
            this.U = 1;
            if (x86.a(j2, this) == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.T;
            i2 = this.S;
            j = this.R;
            o56.d(obj);
        }
        g71 g71Var3 = playerActivity.t0;
        pu4 pu4Var = pu4.a;
        if (g71Var3 != null && g71Var3.e() == 2) {
            g71 g71Var4 = playerActivity.t0;
            if (g71Var4 != null) {
                jE0 = g71Var4.e0();
            } else {
                jE0 = 0;
            }
            long j3 = jE0 - j;
            if (playerActivity.p2 && PlayerActivity.F(playerActivity)) {
                z = true;
            } else {
                z = false;
            }
            if (playerActivity.p2 && !z && j3 <= 2000 && atomicInteger.get() > 0 && i < 3) {
                i++;
                atomicInteger.get();
            } else if (j3 > 2000 || i2 >= 2) {
                g71Var = playerActivity.t0;
                if (g71Var != null || (jj4VarG0 = g71Var.G0()) == null || (ut1Var = jj4VarG0.A) == null || !(!ut1Var.isEmpty()) || playerActivity.P5 || z) {
                    long j4 = j2 / ((long) 1000);
                    playerActivity.D5("player-black-screen");
                } else {
                    playerActivity.P5 = true;
                    g71 g71Var5 = playerActivity.t0;
                    if (g71Var5 != null) {
                        qs0 qs0Var = (qs0) g71Var5.G0();
                        qs0Var.getClass();
                        ps0 ps0Var = new ps0(qs0Var);
                        ps0Var.d(2);
                        g71Var5.O(new qs0(ps0Var));
                    }
                }
            } else {
                i2++;
            }
            j = jE0;
            this.R = j;
            this.S = i2;
            this.T = i;
            this.U = 1;
            if (x86.a(j2, this) == tk0Var) {
                return tk0Var;
            }
            g71 g71Var6 = playerActivity.t0;
            pu4 pu4Var2 = pu4.a;
            if (g71Var6 != null) {
                g71 g71Var7 = playerActivity.t0;
                if (g71Var7 != null) {
                    jE0 = g71Var7.e0();
                } else {
                    jE0 = 0;
                }
                long j5 = jE0 - j;
                if (playerActivity.p2) {
                    z = false;
                } else {
                    z = false;
                }
                if (playerActivity.p2) {
                    if (j5 > 2000) {
                        g71Var = playerActivity.t0;
                        if (g71Var != null) {
                        }
                        long j6 = j2 / ((long) 1000);
                        playerActivity.D5("player-black-screen");
                    } else {
                        g71Var = playerActivity.t0;
                        if (g71Var != null) {
                        }
                        long j7 = j2 / ((long) 1000);
                        playerActivity.D5("player-black-screen");
                    }
                } else if (j5 > 2000) {
                    g71Var = playerActivity.t0;
                    if (g71Var != null) {
                    }
                    long j8 = j2 / ((long) 1000);
                    playerActivity.D5("player-black-screen");
                } else {
                    g71Var = playerActivity.t0;
                    if (g71Var != null) {
                    }
                    long j9 = j2 / ((long) 1000);
                    playerActivity.D5("player-black-screen");
                }
            }
        }
        return pu4Var2;
    }
}
