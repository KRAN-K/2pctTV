package defpackage;

import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class m53 extends v54 implements rf1 {
    public int R;
    public final /* synthetic */ vw0 S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m53(long j, qj0 qj0Var, vw0 vw0Var) {
        super(2, qj0Var);
        this.S = vw0Var;
        this.T = j;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new m53(this.T, qj0Var, this.S);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((m53) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        int i = this.R;
        try {
            if (i == 0) {
                o56.d(obj);
                ConcurrentHashMap concurrentHashMap = u50.a;
                vw0 vw0Var = this.S;
                long j = this.T;
                this.R = 1;
                if (l46.g(jw0.b, new s50(j, null, vw0Var), this) == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
            }
        } catch (Throwable th) {
            Log.e("PlayerActivity", "coroutine crashed", th);
        }
        return pu4.a;
    }
}
