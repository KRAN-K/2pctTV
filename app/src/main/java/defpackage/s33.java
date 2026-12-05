package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.cast.CastKeepAliveService;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s33 extends v54 implements rf1 {
    public final /* synthetic */ int R = 0;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ PlayerActivity U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s33(String str, PlayerActivity playerActivity, qj0 qj0Var) {
        super(2, qj0Var);
        boolean z = CastKeepAliveService.T;
        this.V = str;
        this.U = playerActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                boolean z = CastKeepAliveService.T;
                s33 s33Var = new s33(this.V, this.U, qj0Var);
                s33Var.T = obj;
                return s33Var;
            default:
                s33 s33Var2 = new s33(this.U, this.V, qj0Var);
                s33Var2.T = obj;
                return s33Var2;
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
        return ((s33) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objA2;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                try {
                    if (i == 0) {
                        o56.d(obj);
                        String str = this.V;
                        try {
                            ConcurrentHashMap concurrentHashMap = v04.a;
                            InputStream inputStreamE = v04.e(str);
                            if (inputStreamE != null) {
                                try {
                                    objA = BitmapFactory.decodeStream(inputStreamE);
                                    inputStreamE.close();
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        s66.a(inputStreamE, th);
                                        throw th2;
                                    }
                                }
                            } else {
                                objA = null;
                            }
                        } catch (Throwable th3) {
                            objA = o56.a(th3);
                        }
                        if (objA instanceof dm3) {
                            objA = null;
                        }
                        Bitmap bitmap = (Bitmap) objA;
                        if (bitmap != null) {
                            boolean z = CastKeepAliveService.T;
                            CastKeepAliveService.W = bitmap;
                            yr0 yr0Var = jw0.a;
                            vj1 vj1Var = r72.a;
                            z13 z13Var = new z13(this.U, null);
                            this.S = 1;
                            if (l46.g(vj1Var, z13Var, this) == tk0Var) {
                                return tk0Var;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                } catch (Throwable th4) {
                    Log.e("PlayerActivity", "coroutine crashed", th4);
                }
                return pu4.a;
            default:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                try {
                    if (i2 == 0) {
                        o56.d(obj);
                        PlayerActivity playerActivity = this.U;
                        String str2 = this.V;
                        this.S = 1;
                        obj = PlayerActivity.d4(playerActivity, str2, null, this, 4);
                        if (obj == tk0Var2) {
                            return tk0Var2;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    objA2 = (n13) obj;
                    break;
                } catch (Throwable th5) {
                    objA2 = o56.a(th5);
                }
                return objA2 instanceof dm3 ? null : objA2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s33(PlayerActivity playerActivity, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = playerActivity;
        this.V = str;
    }
}
