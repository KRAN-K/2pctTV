package defpackage;

import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.ui.DetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nu0 extends v54 implements rf1 {
    public int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ DetailActivity U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu0(int i, int i2, DetailActivity detailActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = i;
        this.T = i2;
        this.U = detailActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new nu0(this.S, this.T, this.U, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((nu0) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        int i = this.R;
        int i2 = this.S;
        int i3 = this.T;
        if (i == 0) {
            o56.d(obj);
            me4 me4Var = me4.a;
            this.R = 1;
            obj = me4Var.G0(i2, i3, this);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        List list = (List) obj;
        DetailActivity detailActivity = this.U;
        boolean zIsFinishing = detailActivity.isFinishing();
        pu4 pu4Var = pu4.a;
        if (!zIsFinishing && !detailActivity.isDestroyed() && i3 == detailActivity.u0) {
            a5 a5Var = detailActivity.q0;
            if (a5Var == null) {
                xv1.q("binding");
                throw null;
            }
            a5Var.r.setVisibility(8);
            if (!list.isEmpty()) {
                detailActivity.A0.put(new Integer(i3), list);
                v01.v(detailActivity, list);
                detailActivity.y(list, i2, i3);
                detailActivity.C(list, i2, i3);
                return pu4Var;
            }
            a5 a5Var2 = detailActivity.q0;
            if (a5Var2 == null) {
                xv1.q("binding");
                throw null;
            }
            a5Var2.q.setText(R.string.episode_picker_empty);
            a5 a5Var3 = detailActivity.q0;
            if (a5Var3 == null) {
                xv1.q("binding");
                throw null;
            }
            a5Var3.q.setVisibility(0);
            if (i3 == detailActivity.s0) {
                detailActivity.I(false);
                return pu4Var;
            }
        }
        return pu4Var;
    }
}
