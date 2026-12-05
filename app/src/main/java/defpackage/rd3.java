package defpackage;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.providers.Provider;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rd3 extends v54 implements rf1 {
    public int R;
    public final /* synthetic */ Provider S;
    public final /* synthetic */ Video.Server T;
    public final /* synthetic */ Integer U;
    public final /* synthetic */ long V;
    public final /* synthetic */ List W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd3(Provider provider, Video.Server server, Integer num, long j, List list, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = provider;
        this.T = server;
        this.U = num;
        this.V = j;
        this.W = list;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new rd3(this.S, this.T, this.U, this.V, this.W, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((rd3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        rd3 rd3Var;
        tk0 tk0Var = tk0.R;
        int i = this.R;
        if (i == 0) {
            o56.d(obj);
            zd3 zd3Var = zd3.a;
            this.R = 1;
            rd3Var = this;
            obj = zd3.b(this.S, this.T, this.U, this.V, rd3Var);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            rd3Var = this;
        }
        hd3 hd3Var = (hd3) obj;
        if (hd3Var == null) {
            return null;
        }
        List list = rd3Var.W;
        xv1.c(list);
        list.add(hd3Var);
        return pu4.a;
    }
}
