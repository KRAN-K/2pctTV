package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class li extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ li(int i, int i2, qj0 qj0Var) {
        super(i, qj0Var);
        this.R = i2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new li(2, 0, qj0Var);
            case 1:
                return new li(2, 1, qj0Var);
            case 2:
                return new li(2, 2, qj0Var);
            case 3:
                return new li(2, 3, qj0Var);
            case 4:
                return new li(2, 4, qj0Var);
            case 5:
                return new li(2, 5, qj0Var);
            default:
                return new li(2, 6, qj0Var);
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
        }
        return ((li) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Context context;
        Object objQ;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                try {
                    if (i == 0) {
                        o56.d(obj);
                        ni niVar = ni.a;
                        this.S = 1;
                        if (ni.b(false, this) == tk0Var) {
                            return tk0Var;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    ni niVar2 = ni.a;
                    ni.e = false;
                    return pu4.a;
                } catch (Throwable th) {
                    ni niVar3 = ni.a;
                    ni.e = false;
                    throw th;
                }
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                if (i2 == 0) {
                    o56.d(obj);
                    ni niVar4 = ni.a;
                    this.S = 1;
                    if (ni.b(true, this) == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                if (ni.b != null && (context = ni.d) != null) {
                    mj3.b(context, null);
                }
                return pu4.a;
            case 2:
                tk0 tk0Var3 = tk0.R;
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
                this.S = 1;
                Object objL = me4.L("movies", 12, 0, this, 12);
                return objL == tk0Var3 ? tk0Var3 : objL;
            case 3:
                tk0 tk0Var4 = tk0.R;
                int i4 = this.S;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                me4 me4Var2 = me4.a;
                this.S = 1;
                Object objL2 = me4.L("trending", 12, 0, this, 12);
                return objL2 == tk0Var4 ? tk0Var4 : objL2;
            case 4:
                tk0 tk0Var5 = tk0.R;
                int i5 = this.S;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                me4 me4Var3 = me4.a;
                this.S = 1;
                Object objL3 = me4.L("tv", 12, 0, this, 12);
                return objL3 == tk0Var5 ? tk0Var5 : objL3;
            case 5:
                tk0 tk0Var6 = tk0.R;
                int i6 = this.S;
                if (i6 == 0) {
                    o56.d(obj);
                    cr crVar = cr.a;
                    this.S = 1;
                    objQ = crVar.q(this);
                    if (objQ == tk0Var6) {
                        return tk0Var6;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objQ = ((em3) obj).R;
                }
                return new em3(objQ);
            default:
                tk0 tk0Var7 = tk0.R;
                int i7 = this.S;
                if (i7 == 0) {
                    o56.d(obj);
                    this.S = 1;
                    if (dr2.d(this) == tk0Var7) {
                        return tk0Var7;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                x64 x64Var = x64.a;
                x64.j = false;
                return pu4.a;
        }
    }
}
