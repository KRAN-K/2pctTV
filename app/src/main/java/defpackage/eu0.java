package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.scraper.MovieInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class eu0 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu0(String str, int i, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 0;
        this.U = str;
        this.S = i;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                eu0 eu0Var = new eu0(this.U, this.S, qj0Var);
                eu0Var.T = obj;
                return eu0Var;
            case 1:
                eu0 eu0Var2 = new eu0(this.U, qj0Var, 1);
                eu0Var2.T = obj;
                return eu0Var2;
            case 2:
                eu0 eu0Var3 = new eu0(this.U, qj0Var, 2);
                eu0Var3.T = obj;
                return eu0Var3;
            case 3:
                eu0 eu0Var4 = new eu0(this.U, qj0Var, 3);
                eu0Var4.T = obj;
                return eu0Var4;
            case 4:
                eu0 eu0Var5 = new eu0(this.U, qj0Var, 4);
                eu0Var5.T = obj;
                return eu0Var5;
            default:
                eu0 eu0Var6 = new eu0(this.U, qj0Var, 5);
                eu0Var6.T = obj;
                return eu0Var6;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((eu0) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((eu0) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 2:
                return ((eu0) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 3:
                return ((eu0) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 4:
                return ((eu0) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            default:
                return ((eu0) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) throws UnsupportedEncodingException {
        Object objA;
        Object objA2;
        Object objA3;
        me4 me4Var;
        Object objA4;
        int i = this.R;
        Object obj2 = j21.R;
        boolean z = false;
        String str = this.U;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                int i2 = this.S;
                try {
                    ConcurrentHashMap concurrentHashMap = v04.a;
                    InputStream inputStreamE = v04.e(str);
                    if (inputStreamE != null) {
                        try {
                            byte[] bArrB = v46.b(inputStreamE);
                            inputStreamE.close();
                            x83 x83Var = x83.a;
                            objA = x83.a(i2, bArrB);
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
                    return null;
                }
                return objA;
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i3 = this.S;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo = (MovieInfo) this.T;
                Set set = q21.a;
                this.S = 1;
                p21 p21VarA = q21.a();
                Object objG = p21VarA != null ? p21VarA.g(movieInfo, str, this) : null;
                return objG == tk0Var2 ? tk0Var2 : objG;
            case 2:
                tk0 tk0Var3 = tk0.R;
                int i4 = this.S;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo2 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD = c41.d();
                Object objA5 = b41VarD != null ? b41VarD.r().a(movieInfo2, str, this) : null;
                return objA5 == tk0Var3 ? tk0Var3 : objA5;
            case 3:
                tk0 tk0Var4 = tk0.R;
                int i5 = this.S;
                try {
                    if (i5 == 0) {
                        o56.d(obj);
                        i44 i44Var = i44.a;
                        this.S = 1;
                        obj = i44.a(TranslateLanguage.ENGLISH, str, this);
                        if (obj == tk0Var4) {
                            return tk0Var4;
                        }
                    } else {
                        if (i5 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    Boolean bool = (Boolean) obj;
                    bool.getClass();
                    objA2 = bool;
                    break;
                } catch (Throwable th4) {
                    objA2 = o56.a(th4);
                }
                Boolean bool2 = Boolean.FALSE;
                boolean z2 = objA2 instanceof dm3;
                Object obj3 = objA2;
                if (z2) {
                    obj3 = bool2;
                }
                if (!((Boolean) obj3).booleanValue()) {
                    i44.f.remove(str);
                }
                return pu4.a;
            case 4:
                tk0 tk0Var5 = tk0.R;
                int i6 = this.S;
                try {
                    if (i6 == 0) {
                        o56.d(obj);
                        String strEncode = URLEncoder.encode(str, "UTF-8");
                        me4 me4Var2 = me4.a;
                        this.T = me4Var2;
                        this.S = 1;
                        obj = me4Var2.J(3, this, "/search/multi", "&query=" + strEncode + "&page=1");
                        if (obj == tk0Var5) {
                            return tk0Var5;
                        }
                        me4Var = me4Var2;
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        me4Var = (me4) this.T;
                        o56.d(obj);
                    }
                    List listM0 = me4.m0(me4Var, (tw1) obj);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : listM0) {
                        if (jc0.v("movie", "tv").contains(((TmdbMovie) obj4).getMediaType())) {
                            arrayList.add(obj4);
                        }
                    }
                    objA3 = ic0.p0(arrayList, 8);
                    break;
                } catch (Throwable th5) {
                    objA3 = o56.a(th5);
                }
                if (!(objA3 instanceof dm3)) {
                    obj2 = objA3;
                }
                return obj2;
            default:
                tk0 tk0Var6 = tk0.R;
                int i7 = this.S;
                try {
                    if (i7 == 0) {
                        o56.d(obj);
                        xo xoVar = new xo(str, z ? 1 : 0, 6);
                        this.S = 1;
                        obj = d96.f(2000L, xoVar, this);
                        if (obj == tk0Var6) {
                            return tk0Var6;
                        }
                    } else {
                        if (i7 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    objA4 = (List) obj;
                    break;
                } catch (Throwable th6) {
                    objA4 = o56.a(th6);
                }
                List list = (List) (objA4 instanceof dm3 ? null : objA4);
                if (list != null) {
                    obj2 = list;
                }
                return obj2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eu0(String str, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.U = str;
    }
}
