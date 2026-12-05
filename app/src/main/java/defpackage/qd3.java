package defpackage;

import com.streamflixreborn.streamflix.providers.ProviderConfigUrl;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qd3 extends v54 implements rf1 {
    public int R;
    public final /* synthetic */ ProviderConfigUrl S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd3(ProviderConfigUrl providerConfigUrl, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = providerConfigUrl;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new qd3(this.S, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((qd3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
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
        this.R = 1;
        Object objOnChangeUrl$default = ProviderConfigUrl.DefaultImpls.onChangeUrl$default(this.S, false, this, 1, null);
        return objOnChangeUrl$default == tk0Var ? tk0Var : objOnChangeUrl$default;
    }
}
