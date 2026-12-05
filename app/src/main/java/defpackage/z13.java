package defpackage;

import org.clipbox.player.R;
import org.clipbox.player.cast.CastKeepAliveService;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z13 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z13(int i, qj0 qj0Var, PlayerActivity playerActivity) {
        super(2, qj0Var);
        this.R = i;
        this.S = playerActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new z13(0, qj0Var, this.S);
            case 1:
                return new z13(1, qj0Var, this.S);
            case 2:
                return new z13(2, qj0Var, this.S);
            case 3:
                return new z13(3, qj0Var, this.S);
            case 4:
                return new z13(4, qj0Var, this.S);
            case 5:
                return new z13(5, qj0Var, this.S);
            default:
                PlayerActivity playerActivity = this.S;
                boolean z = CastKeepAliveService.T;
                return new z13(playerActivity, qj0Var);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                return ((z13) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 1:
                return ((z13) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 2:
                return ((z13) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 3:
                z13 z13Var = (z13) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                z13Var.invokeSuspend(pu4Var);
                return pu4Var;
            case 4:
                z13 z13Var2 = (z13) create(sk0Var, qj0Var);
                pu4 pu4Var2 = pu4.a;
                z13Var2.invokeSuspend(pu4Var2);
                return pu4Var2;
            case 5:
                z13 z13Var3 = (z13) create(sk0Var, qj0Var);
                pu4 pu4Var3 = pu4.a;
                z13Var3.invokeSuspend(pu4Var3);
                return pu4Var3;
            default:
                z13 z13Var4 = (z13) create(sk0Var, qj0Var);
                pu4 pu4Var4 = pu4.a;
                z13Var4.invokeSuspend(pu4Var4);
                return pu4Var4;
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        long jLongValue = 0;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                g71 g71Var = this.S.t0;
                if (g71Var != null) {
                    Long l = new Long(g71Var.getDuration());
                    if (l.longValue() <= 0) {
                        l = null;
                    }
                    if (l != null) {
                        jLongValue = l.longValue();
                    }
                }
                return new Long(jLongValue);
            case 1:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                PlayerActivity playerActivity = this.S;
                g71 g71Var2 = playerActivity.t0;
                long duration = g71Var2 != null ? g71Var2.getDuration() : 0L;
                g71 g71Var3 = playerActivity.t0;
                long jP0 = g71Var3 != null ? g71Var3.P0() : 0L;
                if (duration > 0 && duration > jP0) {
                    jLongValue = duration - jP0;
                }
                return new Long(jLongValue);
            case 2:
                tk0 tk0Var3 = tk0.R;
                o56.d(obj);
                PlayerActivity playerActivity2 = this.S;
                g71 g71Var4 = playerActivity2.t0;
                long duration2 = g71Var4 != null ? g71Var4.getDuration() : 0L;
                g71 g71Var5 = playerActivity2.t0;
                long jP1 = g71Var5 != null ? g71Var5.P0() : 0L;
                if (duration2 > 0 && duration2 > jP1) {
                    jLongValue = duration2 - jP1;
                }
                return new Long(jLongValue);
            case 3:
                tk0 tk0Var4 = tk0.R;
                o56.d(obj);
                df6.o(this.S, R.string.subtitle_import_invalid, false);
                return pu4.a;
            case 4:
                tk0 tk0Var5 = tk0.R;
                o56.d(obj);
                df6.o(this.S, R.string.subtitle_import_failed, false);
                return pu4.a;
            case 5:
                tk0 tk0Var6 = tk0.R;
                o56.d(obj);
                df6.o(this.S, R.string.subtitle_import_invalid, false);
                return pu4.a;
            default:
                tk0 tk0Var7 = tk0.R;
                o56.d(obj);
                PlayerActivity playerActivity3 = this.S;
                if (playerActivity3.g2 != null) {
                    boolean z = CastKeepAliveService.T;
                    mv5.h(playerActivity3);
                }
                return pu4.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z13(PlayerActivity playerActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 6;
        boolean z = CastKeepAliveService.T;
        this.S = playerActivity;
    }
}
