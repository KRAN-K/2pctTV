package defpackage;

import com.streamflixreborn.streamflix.providers.Provider;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class od3 extends v54 implements rf1 {
    public int R;
    public final /* synthetic */ Provider S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Integer W;
    public final /* synthetic */ Integer X;
    public final /* synthetic */ Map Y;
    public final /* synthetic */ Integer Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od3(Provider provider, String str, String str2, boolean z, Integer num, Integer num2, Map map, Integer num3, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = provider;
        this.T = str;
        this.U = str2;
        this.V = z;
        this.W = num;
        this.X = num2;
        this.Y = map;
        this.Z = num3;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new od3(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((od3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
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
        zd3 zd3Var = zd3.a;
        String name = this.S.getName();
        this.R = 1;
        Object objM = zd3.m(name, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this);
        return objM == tk0Var ? tk0Var : objM;
    }
}
