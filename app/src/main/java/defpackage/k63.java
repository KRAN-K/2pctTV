package defpackage;

import android.widget.LinearLayout;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class k63 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ PlayerActivity U;
    public final /* synthetic */ k9 V;
    public final /* synthetic */ HashSet W;
    public final /* synthetic */ StreamSource X;
    public final /* synthetic */ th3 Y;
    public final /* synthetic */ LinearLayout Z;
    public final /* synthetic */ float a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ th3 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k63(PlayerActivity playerActivity, k9 k9Var, HashSet hashSet, StreamSource streamSource, th3 th3Var, LinearLayout linearLayout, float f, int i, th3 th3Var2, qj0 qj0Var, int i2) {
        super(2, qj0Var);
        this.R = i2;
        this.U = playerActivity;
        this.V = k9Var;
        this.W = hashSet;
        this.X = streamSource;
        this.Y = th3Var;
        this.Z = linearLayout;
        this.a0 = f;
        this.b0 = i;
        this.c0 = th3Var2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                k63 k63Var = new k63(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, qj0Var, 0);
                k63Var.T = obj;
                return k63Var;
            default:
                k63 k63Var2 = new k63(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, qj0Var, 1);
                k63Var2.T = obj;
                return k63Var2;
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
        return ((k63) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        l50 l50VarA;
        Object objG;
        Object objA2;
        Object objG2;
        int i = this.R;
        Object obj2 = j21.R;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i2 = this.S;
                try {
                    if (i2 == 0) {
                        o56.d(obj);
                        PlayerActivity playerActivity = this.U;
                        j63 j63Var = new j63(playerActivity, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, 0);
                        this.S = 1;
                        try {
                            l50VarA = l50.a(playerActivity.getApplicationContext());
                        } catch (Throwable th) {
                            th.getMessage();
                            l50VarA = null;
                        }
                        if (l50VarA == null) {
                            objG = obj2;
                        } else {
                            yr0 yr0Var = jw0.a;
                            objG = l46.g(r72.a, new m50(playerActivity, j63Var, null), this);
                        }
                        if (objG == tk0Var) {
                            return tk0Var;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                        objG = obj;
                    }
                    objA = (List) objG;
                    break;
                } catch (Throwable th2) {
                    objA = o56.a(th2);
                }
                if (!(objA instanceof dm3)) {
                    obj2 = objA;
                }
                return obj2;
            default:
                tk0 tk0Var2 = tk0.R;
                int i3 = this.S;
                try {
                    if (i3 == 0) {
                        o56.d(obj);
                        PlayerActivity playerActivity2 = this.U;
                        k9 k9Var = this.V;
                        HashSet hashSet = this.W;
                        StreamSource streamSource = this.X;
                        th3 th3Var = this.Y;
                        LinearLayout linearLayout = this.Z;
                        float f = this.a0;
                        int i4 = this.b0;
                        th3 th3Var2 = this.c0;
                        ConcurrentHashMap concurrentHashMap = u50.a;
                        j63 j63Var2 = new j63(playerActivity2, k9Var, hashSet, streamSource, th3Var, linearLayout, f, i4, th3Var2, 1);
                        this.S = 1;
                        objG2 = l46.g(jw0.b, new m50(playerActivity2, j63Var2, 30000L, null), this);
                        if (objG2 == tk0Var2) {
                            return tk0Var2;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                        objG2 = obj;
                    }
                    objA2 = (List) objG2;
                    break;
                } catch (Throwable th3) {
                    objA2 = o56.a(th3);
                }
                if (!(objA2 instanceof dm3)) {
                    obj2 = objA2;
                }
                return obj2;
        }
    }
}
