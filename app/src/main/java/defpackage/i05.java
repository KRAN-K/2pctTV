package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class i05 extends cm3 implements rf1 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i05(View view, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = view;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        i05 i05Var = new i05(this.T, qj0Var);
        i05Var.S = obj;
        return i05Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((i05) create((xr3) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        tk0 tk0Var = tk0.R;
        int i = this.R;
        View view = this.T;
        if (i == 0) {
            o56.d(obj);
            xr3 xr3Var = (xr3) this.S;
            this.S = xr3Var;
            this.R = 1;
            xr3Var.b(view, this);
            return tk0Var;
        }
        pu4 pu4Var = pu4.a;
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return pu4Var;
        }
        xr3 xr3Var2 = (xr3) this.S;
        o56.d(obj);
        if (view instanceof ViewGroup) {
            this.S = null;
            this.R = 2;
            xr3Var2.getClass();
            wj4 wj4Var = new wj4(new c1((ViewGroup) view, 6));
            wr3 wr3Var = (wr3) xr3Var2;
            if (wj4Var.S.hasNext()) {
                wr3Var.T = wj4Var;
                wr3Var.R = 2;
                wr3Var.U = this;
                obj2 = tk0Var;
            } else {
                obj2 = pu4Var;
            }
            if (obj2 != tk0Var) {
                obj2 = pu4Var;
            }
            if (obj2 == tk0Var) {
                return tk0Var;
            }
        }
        return pu4Var;
    }
}
