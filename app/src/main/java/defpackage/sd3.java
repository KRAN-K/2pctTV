package defpackage;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.providers.Provider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class sd3 extends v54 implements rf1 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ List T;
    public final /* synthetic */ Provider U;
    public final /* synthetic */ Integer V;
    public final /* synthetic */ long W;
    public final /* synthetic */ List X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd3(List list, Provider provider, Integer num, long j, List list2, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = list;
        this.U = provider;
        this.V = num;
        this.W = j;
        this.X = list2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        sd3 sd3Var = new sd3(this.T, this.U, this.V, this.W, this.X, qj0Var);
        sd3Var.S = obj;
        return sd3Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((sd3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        tk0 tk0Var = tk0.R;
        int i = this.R;
        if (i == 0) {
            o56.d(obj);
            sk0 sk0Var = (sk0) this.S;
            List listP0 = ic0.p0(this.T, 6);
            ArrayList arrayList = new ArrayList(kc0.B(listP0, 10));
            Iterator it2 = listP0.iterator();
            while (it2.hasNext()) {
                arrayList.add(l46.a(sk0Var, null, new rd3(this.U, (Video.Server) it2.next(), this.V, this.W, this.X, null), 3));
            }
            it = arrayList.iterator();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.S;
            o56.d(obj);
        }
        while (it.hasNext()) {
            at0 at0Var = (at0) it.next();
            this.S = it;
            this.R = 1;
            if (at0Var.L(this) == tk0Var) {
                return tk0Var;
            }
        }
        return pu4.a;
    }
}
