package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class io4 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ lo4 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ io4(lo4 lo4Var, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = lo4Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new io4(this.T, qj0Var, 0);
            default:
                return new io4(this.T, qj0Var, 1);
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
        return ((io4) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i2 = this.S;
                lo4 lo4Var = this.T;
                if (i2 == 0) {
                    o56.d(obj);
                    this.S = 1;
                    obj = lo4Var.f0(this);
                    if (obj == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                List list = (List) obj;
                if (list.size() < 2 || lo4Var.isFinishing() || lo4Var.isDestroyed()) {
                    return pu4Var;
                }
                Iterator it = list.iterator();
                int i3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                    } else if (!xv1.a(((qw2) it.next()).S, lo4Var.K0)) {
                        i3++;
                    }
                }
                int i4 = i3 < 0 ? 0 : i3;
                String string = lo4Var.getString(R.string.browse_genre);
                xv1.e(string, "getString(...)");
                ArrayList arrayList = new ArrayList(kc0.B(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add((String) ((qw2) it2.next()).R);
                }
                v01.A(lo4Var, string, arrayList, i4, null, null, null, new ky2(i4, lo4Var, list, 2), 240);
                return pu4Var;
            default:
                tk0 tk0Var2 = tk0.R;
                int i5 = this.S;
                if (i5 == 0) {
                    o56.d(obj);
                    this.S = 1;
                    if (x86.a(400L, this) == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                int i6 = lo4.j1;
                this.T.w0();
                return pu4Var;
        }
    }
}
