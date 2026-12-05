package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.List;
import org.clipbox.player.api.TmdbExtras;
import org.clipbox.player.ui.DetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hu0 extends v54 implements rf1 {
    public final /* synthetic */ int R = 0;
    public int S;
    public final /* synthetic */ DetailActivity T;
    public final /* synthetic */ int U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu0(int i, String str, DetailActivity detailActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = i;
        this.V = str;
        this.T = detailActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new hu0(this.U, this.V, this.T, qj0Var);
            default:
                return new hu0(this.T, this.U, this.V, qj0Var);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((hu0) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                if (i == 0) {
                    o56.d(obj);
                    TmdbExtras tmdbExtras = TmdbExtras.INSTANCE;
                    this.S = 1;
                    obj = tmdbExtras.similar(this.U, this.V, this);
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
                if (!list.isEmpty()) {
                    DetailActivity detailActivity = this.T;
                    a5 a5Var = detailActivity.q0;
                    if (a5Var == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    a5Var.x.setLayoutManager(new LinearLayoutManager(0));
                    a5 a5Var2 = detailActivity.q0;
                    if (a5Var2 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    a5Var2.x.setAdapter(new en1(list, new gu0(detailActivity, 0)));
                    a5 a5Var3 = detailActivity.q0;
                    if (a5Var3 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    a5Var3.y.setVisibility(0);
                }
                return pu4.a;
            default:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                s60 s60Var = new s60(this.T, this.U, this.V, (qj0) null, 3);
                this.S = 1;
                Object objF = d96.f(2500L, s60Var, this);
                return objF == tk0Var2 ? tk0Var2 : objF;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu0(DetailActivity detailActivity, int i, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = detailActivity;
        this.U = i;
        this.V = str;
    }
}
