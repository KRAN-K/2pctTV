package defpackage;

import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pw extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ BrowseActivity T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pw(BrowseActivity browseActivity, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = browseActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new pw(this.T, qj0Var, 0);
            case 1:
                return new pw(this.T, qj0Var, 1);
            case 2:
                return new pw(this.T, qj0Var, 2);
            case 3:
                return new pw(this.T, qj0Var, 3);
            case 4:
                return new pw(this.T, qj0Var, 4);
            default:
                return new pw(this.T, qj0Var, 5);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((pw) create(Integer.valueOf(((Number) obj).intValue()), (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((pw) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 2:
                return ((pw) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 3:
                return ((pw) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 4:
                return ((pw) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            default:
                return ((pw) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        BrowseActivity browseActivity = this.T;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i2 = this.S;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                this.S = 1;
                Object objF = df6.f(20, 2, this, browseActivity);
                return objF == tk0Var ? tk0Var : objF;
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i3 = this.S;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return pu4Var;
                }
                o56.d(obj);
                f74 f74Var = sp3.a;
                this.S = 1;
                return l46.g(jw0.b, new rp3(browseActivity, null, 0), this) == tk0Var2 ? tk0Var2 : pu4Var;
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
                me4 me4Var = me4.a;
                int i5 = browseActivity.e1;
                this.S = 1;
                Object objL = me4.L("movies", 12, i5, this, 8);
                return objL == tk0Var3 ? tk0Var3 : objL;
            case 3:
                tk0 tk0Var4 = tk0.R;
                int i6 = this.S;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                me4 me4Var2 = me4.a;
                int i7 = browseActivity.e1;
                this.S = 1;
                Object objL2 = me4.L("trending", 12, i7, this, 8);
                return objL2 == tk0Var4 ? tk0Var4 : objL2;
            case 4:
                tk0 tk0Var5 = tk0.R;
                int i8 = this.S;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                me4 me4Var3 = me4.a;
                int i9 = browseActivity.e1;
                this.S = 1;
                Object objL3 = me4.L("tv", 12, i9, this, 8);
                return objL3 == tk0Var5 ? tk0Var5 : objL3;
            default:
                tk0 tk0Var6 = tk0.R;
                int i10 = this.S;
                if (i10 == 0) {
                    o56.d(obj);
                    oo2 oo2Var = oo2.a;
                    ww wwVar = new ww(3, 0, null);
                    this.S = 1;
                    if (oo2.a.b(browseActivity, jn1.W, jd0.W, wwVar, this) != tk0Var6) {
                    }
                    return tk0Var6;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return pu4Var;
                }
                o56.d(obj);
                d35 d35Var = d35.a;
                ww wwVar2 = new ww(3, 1, null);
                this.S = 2;
                if (d35.a.c(browseActivity, 40, wwVar2, this) != tk0Var6) {
                    return pu4Var;
                }
                return tk0Var6;
        }
    }
}
