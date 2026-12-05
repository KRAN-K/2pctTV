package defpackage;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vd4 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public me4 S;
    public int T;
    public final /* synthetic */ String U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vd4(String str, int i, qj0 qj0Var, int i2) {
        super(2, qj0Var);
        this.R = i2;
        this.U = str;
        this.V = i;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new vd4(this.U, this.V, qj0Var, 0);
            case 1:
                return new vd4(this.U, this.V, qj0Var, 1);
            default:
                return new vd4(this.U, this.V, qj0Var, 2);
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
        }
        return ((vd4) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6, types: [tk0] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) throws UnsupportedEncodingException {
        me4 me4Var;
        me4 me4Var2;
        me4 me4Var3;
        int i = this.R;
        int i2 = this.V;
        String str = this.U;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i3 = this.T;
                if (i3 == 0) {
                    o56.d(obj);
                    String strEncode = URLEncoder.encode(str, "UTF-8");
                    me4 me4Var4 = me4.a;
                    this.S = me4Var4;
                    this.T = 1;
                    obj = me4Var4.J(3, this, "/search/movie", "&query=" + strEncode + "&page=" + i2);
                    if (obj == tk0Var) {
                        return tk0Var;
                    }
                    me4Var = me4Var4;
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    me4Var = this.S;
                    o56.d(obj);
                }
                me4 me4Var5 = me4.a;
                me4Var.getClass();
                return me4.l0((tw1) obj, "movie");
            case 1:
                Object arrayList = tk0.R;
                int i4 = this.T;
                if (i4 == 0) {
                    o56.d(obj);
                    String strEncode2 = URLEncoder.encode(str, "UTF-8");
                    me4 me4Var6 = me4.a;
                    this.S = me4Var6;
                    this.T = 1;
                    obj = me4Var6.J(3, this, "/search/multi", "&query=" + strEncode2 + "&page=" + i2);
                    if (obj != arrayList) {
                        me4Var2 = me4Var6;
                    }
                    return arrayList;
                }
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                me4Var2 = this.S;
                o56.d(obj);
                List listM0 = me4.m0(me4Var2, (tw1) obj);
                arrayList = new ArrayList();
                for (Object obj2 : listM0) {
                    if (jc0.v("movie", "tv").contains(((TmdbMovie) obj2).getMediaType())) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            default:
                tk0 tk0Var2 = tk0.R;
                int i5 = this.T;
                if (i5 == 0) {
                    o56.d(obj);
                    String strEncode3 = URLEncoder.encode(str, "UTF-8");
                    me4 me4Var7 = me4.a;
                    this.S = me4Var7;
                    this.T = 1;
                    obj = me4Var7.J(3, this, "/search/tv", "&query=" + strEncode3 + "&page=" + i2);
                    if (obj == tk0Var2) {
                        return tk0Var2;
                    }
                    me4Var3 = me4Var7;
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    me4Var3 = this.S;
                    o56.d(obj);
                }
                me4 me4Var8 = me4.a;
                me4Var3.getClass();
                return me4.l0((tw1) obj, "tv");
        }
    }
}
