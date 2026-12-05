package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.clipbox.player.scraper.MovieInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w33 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ List U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w33(int i, qj0 qj0Var, List list) {
        super(2, qj0Var);
        this.R = i;
        this.U = list;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                w33 w33Var = new w33(0, qj0Var, this.U);
                w33Var.T = obj;
                return w33Var;
            default:
                w33 w33Var2 = new w33(1, qj0Var, this.U);
                w33Var2.T = obj;
                return w33Var2;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((w33) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            default:
                return ((w33) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        List list = this.U;
        qj0 qj0Var = null;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i2 = this.S;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo = (MovieInfo) this.T;
                Set set = q21.a;
                String str = (String) list.get(0);
                this.S = 1;
                p21 p21VarA = q21.a();
                Object objG = p21VarA != null ? p21VarA.g(movieInfo, str, this) : null;
                return objG == tk0Var ? tk0Var : objG;
            default:
                tk0 tk0Var2 = tk0.R;
                int i3 = this.S;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                sk0 sk0Var = (sk0) this.T;
                ArrayList arrayList = new ArrayList(kc0.B(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(l46.a(sk0Var, null, new rq((qg3) it.next(), qj0Var, 24), 3));
                }
                this.S = 1;
                Object objC = x26.c(arrayList, this);
                return objC == tk0Var2 ? tk0Var2 : objC;
        }
    }
}
