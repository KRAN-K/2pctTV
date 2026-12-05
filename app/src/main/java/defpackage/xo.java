package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xo extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xo(int i, String str, qj0 qj0Var, int i2) {
        super(2, qj0Var);
        this.R = i2;
        this.S = i;
        this.T = str;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new xo(this.S, this.T, qj0Var, 0);
            case 1:
                return new xo(this.S, this.T, qj0Var, 1);
            case 2:
                return new xo(this.S, this.T, qj0Var, 2);
            case 3:
                return new xo(this.T, this.S, qj0Var, 3);
            case 4:
                return new xo(this.T, qj0Var, 4);
            case 5:
                return new xo(this.T, qj0Var, 5);
            case 6:
                return new xo(this.T, qj0Var, 6);
            case 7:
                return new xo(this.T, qj0Var, 7);
            default:
                return new xo(this.T, this.S, qj0Var, 8);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
        }
        return ((xo) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        qj0 qj0Var = null;
        String str = this.T;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                cr crVar = cr.a;
                return new em3(cr.h0(new vo(cd2.l(this.S, "/api/profiles/"), this.T, new tw1(), o.c0, 0)));
            case 1:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                cr crVar2 = cr.a;
                return new em3(cr.a(t00.o("/api/profiles/", this.S, "/photo"), str, o.f0));
            case 2:
                tk0 tk0Var3 = tk0.R;
                o56.d(obj);
                cr crVar3 = cr.a;
                return new em3(cr.h0(new vo(cd2.l(this.S, "/api/auth/devices/"), this.T, new tw1(), fq.d0, 0)));
            case 3:
                tk0 tk0Var4 = tk0.R;
                o56.d(obj);
                try {
                    ConcurrentHashMap concurrentHashMap = v04.a;
                    InputStream inputStreamE = v04.e(str);
                    if (inputStreamE == null) {
                        return null;
                    }
                    try {
                        byte[] bArrB = v46.b(inputStreamE);
                        inputStreamE.close();
                        int i2 = this.S;
                        if (i2 > 0) {
                            x83 x83Var = x83.a;
                            return x83.a(i2, bArrB);
                        }
                        int length = bArrB.length;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inPreferredConfig = Bitmap.Config.RGB_565;
                        return BitmapFactory.decodeByteArray(bArrB, 0, length, options);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            s66.a(inputStreamE, th);
                            throw th2;
                        }
                    }
                } catch (Throwable unused) {
                    return null;
                }
            case 4:
                tk0 tk0Var5 = tk0.R;
                int i3 = this.S;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                List list = j35.a;
                this.S = 1;
                yr0 yr0Var = jw0.a;
                Object objG = l46.g(r72.a, new le4(str, qj0Var, 13), this);
                return objG == tk0Var5 ? tk0Var5 : objG;
            case 5:
                tk0 tk0Var6 = tk0.R;
                int i4 = this.S;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                jc4 jc4Var = jc4.a;
                this.S = 1;
                Object objG2 = l46.g(jw0.b, new ip(str, qj0Var, 11), this);
                return objG2 == tk0Var6 ? tk0Var6 : objG2;
            case 6:
                tk0 tk0Var7 = tk0.R;
                int i5 = this.S;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                me4 me4Var = me4.a;
                this.S = 1;
                Object objB = e86.b(new s60(8, str, (qj0) null), this);
                return objB == tk0Var7 ? tk0Var7 : objB;
            case 7:
                tk0 tk0Var8 = tk0.R;
                int i6 = this.S;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                zo4 zo4Var = zo4.a;
                this.S = 1;
                Object objA = zo4.a.a(str, 0, (6 & 4) == 0, this);
                return objA == tk0Var8 ? tk0Var8 : objA;
            default:
                tk0 tk0Var9 = tk0.R;
                o56.d(obj);
                try {
                    ConcurrentHashMap concurrentHashMap2 = v04.a;
                    InputStream inputStreamE2 = v04.e(str);
                    if (inputStreamE2 == null) {
                        return null;
                    }
                    try {
                        byte[] bArrB2 = v46.b(inputStreamE2);
                        inputStreamE2.close();
                        int i7 = this.S;
                        if (i7 > 0) {
                            x83 x83Var2 = x83.a;
                            return x83.a(i7, bArrB2);
                        }
                        x83 x83Var3 = x83.a;
                        return x83.a(0, v46.b(new ByteArrayInputStream(bArrB2)));
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            s66.a(inputStreamE2, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable unused2) {
                    return null;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xo(String str, int i, qj0 qj0Var, int i2) {
        super(2, qj0Var);
        this.R = i2;
        this.T = str;
        this.S = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xo(String str, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = str;
    }
}
