package defpackage;

import org.clipbox.player.api.TmdbDetail;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ww extends v54 implements tf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ int T;
    public /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ww(int i, int i2, qj0 qj0Var) {
        super(i, qj0Var);
        this.R = i2;
    }

    @Override // defpackage.tf1
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.R;
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        qj0 qj0Var = (qj0) obj3;
        switch (i) {
            case 0:
                ww wwVar = new ww(3, 0, qj0Var);
                wwVar.T = iIntValue;
                wwVar.U = str;
                return wwVar.invokeSuspend(pu4.a);
            case 1:
                ww wwVar2 = new ww(3, 1, qj0Var);
                wwVar2.T = iIntValue;
                wwVar2.U = str;
                return wwVar2.invokeSuspend(pu4.a);
            case 2:
                ww wwVar3 = new ww(3, 2, qj0Var);
                wwVar3.T = iIntValue;
                wwVar3.U = str;
                return wwVar3.invokeSuspend(pu4.a);
            case 3:
                ww wwVar4 = new ww(3, 3, qj0Var);
                wwVar4.T = iIntValue;
                wwVar4.U = str;
                return wwVar4.invokeSuspend(pu4.a);
            default:
                ww wwVar5 = new ww(3, 4, qj0Var);
                wwVar5.T = iIntValue;
                wwVar5.U = str;
                return wwVar5.invokeSuspend(pu4.a);
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        TmdbMovie movie;
        TmdbMovie movie2;
        TmdbMovie movie3;
        TmdbMovie movie4;
        TmdbMovie movie5;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                if (i == 0) {
                    o56.d(obj);
                    int i2 = this.T;
                    String str = this.U;
                    me4 me4Var = me4.a;
                    this.S = 1;
                    obj = me4.z(i2, str, this);
                    if (obj == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                TmdbDetail tmdbDetail = (TmdbDetail) obj;
                if (tmdbDetail == null || (movie = tmdbDetail.getMovie()) == null) {
                    return null;
                }
                return new Double(movie.getVoteAverage());
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i3 = this.S;
                if (i3 == 0) {
                    o56.d(obj);
                    int i4 = this.T;
                    String str2 = this.U;
                    me4 me4Var2 = me4.a;
                    this.S = 1;
                    obj = me4.z(i4, str2, this);
                    if (obj == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                TmdbDetail tmdbDetail2 = (TmdbDetail) obj;
                if (tmdbDetail2 == null || (movie2 = tmdbDetail2.getMovie()) == null) {
                    return null;
                }
                return new Double(movie2.getVoteAverage());
            case 2:
                tk0 tk0Var3 = tk0.R;
                int i5 = this.S;
                if (i5 == 0) {
                    o56.d(obj);
                    int i6 = this.T;
                    String str3 = this.U;
                    me4 me4Var3 = me4.a;
                    this.S = 1;
                    obj = me4.z(i6, str3, this);
                    if (obj == tk0Var3) {
                        return tk0Var3;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                TmdbDetail tmdbDetail3 = (TmdbDetail) obj;
                if (tmdbDetail3 == null || (movie3 = tmdbDetail3.getMovie()) == null) {
                    return null;
                }
                return new Double(movie3.getVoteAverage());
            case 3:
                tk0 tk0Var4 = tk0.R;
                int i7 = this.S;
                if (i7 == 0) {
                    o56.d(obj);
                    int i8 = this.T;
                    String str4 = this.U;
                    me4 me4Var4 = me4.a;
                    this.S = 1;
                    obj = me4.z(i8, str4, this);
                    if (obj == tk0Var4) {
                        return tk0Var4;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                TmdbDetail tmdbDetail4 = (TmdbDetail) obj;
                if (tmdbDetail4 == null || (movie4 = tmdbDetail4.getMovie()) == null) {
                    return null;
                }
                return new Double(movie4.getVoteAverage());
            default:
                tk0 tk0Var5 = tk0.R;
                int i9 = this.S;
                if (i9 == 0) {
                    o56.d(obj);
                    int i10 = this.T;
                    String str5 = this.U;
                    me4 me4Var5 = me4.a;
                    this.S = 1;
                    obj = me4.z(i10, str5, this);
                    if (obj == tk0Var5) {
                        return tk0Var5;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                TmdbDetail tmdbDetail5 = (TmdbDetail) obj;
                if (tmdbDetail5 == null || (movie5 = tmdbDetail5.getMovie()) == null) {
                    return null;
                }
                return new Double(movie5.getVoteAverage());
        }
    }
}
