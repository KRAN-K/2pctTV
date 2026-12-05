package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.CategoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vw extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public int T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vw(Object obj, int i, qj0 qj0Var, int i2) {
        super(2, qj0Var);
        this.R = i2;
        this.U = obj;
        this.T = i;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new vw((BrowseActivity) this.U, this.T, qj0Var, 0);
            case 1:
                return new vw((CategoryActivity) this.U, this.T, qj0Var, 1);
            case 2:
                return new vw((StreamSource) this.U, qj0Var);
            default:
                return new vw((vw0) this.U, this.T, qj0Var, 3);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((vw) create(Integer.valueOf(((Number) obj).intValue()), (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((vw) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 2:
                return ((vw) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            default:
                return ((vw) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int iMin;
        Integer numK;
        int i = this.R;
        qj0 qj0Var = null;
        Object obj2 = this.U;
        int i2 = 1;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i3 = this.S;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                me4 me4Var = me4.a;
                CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
                ArrayList arrayListF = cw4.f((BrowseActivity) obj2, this.T);
                this.S = 1;
                Object objE = me4Var.E(arrayListF, this);
                return objE == tk0Var ? tk0Var : objE;
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i4 = this.S;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                CategoryActivity categoryActivity = (CategoryActivity) obj2;
                int i5 = categoryActivity.r0 + this.T;
                this.S = 1;
                Object objB = e86.b(new wb(categoryActivity, i5, qj0Var, i2), this);
                return objB == tk0Var2 ? tk0Var2 : objB;
            case 2:
                StreamSource streamSource = (StreamSource) obj2;
                tk0 tk0Var3 = tk0.R;
                int i6 = this.T;
                if (i6 == 0) {
                    o56.d(obj);
                    z81 z81Var = z81.a;
                    String quality = streamSource.getQuality();
                    int i7 = 0;
                    int iF = z81.F((quality == null || (numK = j24.k(quality)) == null) ? 0 : numK.intValue());
                    this.S = iF;
                    this.T = 1;
                    Object objG = l46.g(jw0.b, new j81(i7, qj0Var, streamSource), this);
                    if (objG == tk0Var3) {
                        return tk0Var3;
                    }
                    iMin = iF;
                    obj = objG;
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iMin = this.S;
                    o56.d(obj);
                }
                Integer num = (Integer) obj;
                StreamSource streamSource2 = (StreamSource) obj2;
                if (num != null && iMin > 0) {
                    iMin = Math.min(iMin, num.intValue());
                }
                return new h81(streamSource2, iMin, 0L, -1);
            default:
                tk0 tk0Var4 = tk0.R;
                int i8 = this.S;
                try {
                    if (i8 == 0) {
                        o56.d(obj);
                        ConcurrentHashMap concurrentHashMap = u50.a;
                        int i9 = this.T;
                        this.S = 1;
                        if (l46.g(jw0.b, new t50(i9, null, (vw0) obj2), this) == tk0Var4) {
                            return tk0Var4;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    break;
                } catch (Throwable th) {
                    Log.e("PlayerActivity", "coroutine crashed", th);
                }
                return pu4.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw(StreamSource streamSource, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 2;
        this.U = streamSource;
    }
}
