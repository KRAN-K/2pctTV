package defpackage;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.providers.Provider;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class td3 extends v54 implements rf1 {
    public int R;
    public final /* synthetic */ Provider S;
    public final /* synthetic */ qw2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td3(Provider provider, qw2 qw2Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = provider;
        this.T = qw2Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new td3(this.S, this.T, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((td3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        int i = this.R;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return obj;
        }
        o56.d(obj);
        qw2 qw2Var = this.T;
        String str = (String) qw2Var.R;
        Video.Type type = (Video.Type) qw2Var.S;
        this.R = 1;
        Object servers = this.S.getServers(str, type, this);
        return servers == tk0Var ? tk0Var : servers;
    }
}
