package defpackage;

import java.util.List;
import java.util.Set;
import org.clipbox.player.scraper.MovieInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class x33 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x33(int i, int i2, qj0 qj0Var) {
        super(i, qj0Var);
        this.R = i2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                x33 x33Var = new x33(2, 0, qj0Var);
                x33Var.T = obj;
                return x33Var;
            case 1:
                x33 x33Var2 = new x33(2, 1, qj0Var);
                x33Var2.T = obj;
                return x33Var2;
            case 2:
                x33 x33Var3 = new x33(2, 2, qj0Var);
                x33Var3.T = obj;
                return x33Var3;
            case 3:
                x33 x33Var4 = new x33(2, 3, qj0Var);
                x33Var4.T = obj;
                return x33Var4;
            case 4:
                x33 x33Var5 = new x33(2, 4, qj0Var);
                x33Var5.T = obj;
                return x33Var5;
            default:
                x33 x33Var6 = new x33(2, 5, qj0Var);
                x33Var6.T = obj;
                return x33Var6;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((x33) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((x33) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 2:
                return ((x33) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 3:
                return ((x33) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 4:
                return ((x33) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            default:
                return ((x33) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objA2;
        Object objA3;
        int i = this.R;
        Object obj2 = j21.R;
        Object objA4 = pu4.a;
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
                MovieInfo movieInfo = (MovieInfo) this.T;
                Set set = q21.a;
                this.S = 1;
                p21 p21VarA = q21.a();
                Object objJ = p21VarA != null ? p21VarA.j(movieInfo, this) : null;
                return objJ == tk0Var ? tk0Var : objJ;
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i3 = this.S;
                try {
                    if (i3 == 0) {
                        o56.d(obj);
                        me4 me4Var = me4.a;
                        this.S = 1;
                        obj = me4Var.n0(1, this);
                        if (obj == tk0Var2) {
                            return tk0Var2;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    objA = (List) obj;
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (!(objA instanceof dm3)) {
                    obj2 = objA;
                }
                return obj2;
            case 2:
                tk0 tk0Var3 = tk0.R;
                int i4 = this.S;
                try {
                    if (i4 == 0) {
                        o56.d(obj);
                        me4 me4Var2 = me4.a;
                        this.S = 1;
                        obj = me4Var2.A0(1, this);
                        if (obj == tk0Var3) {
                            return tk0Var3;
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    objA2 = (List) obj;
                    break;
                } catch (Throwable th2) {
                    objA2 = o56.a(th2);
                }
                if (!(objA2 instanceof dm3)) {
                    obj2 = objA2;
                }
                return obj2;
            case 3:
                tk0 tk0Var4 = tk0.R;
                int i5 = this.S;
                try {
                    if (i5 == 0) {
                        o56.d(obj);
                        me4 me4Var3 = me4.a;
                        this.S = 1;
                        obj = me4.v0("a", 1, this, 4);
                        if (obj == tk0Var4) {
                            return tk0Var4;
                        }
                    } else {
                        if (i5 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    return objA4;
                } catch (Throwable th3) {
                    o56.a(th3);
                    return objA4;
                }
            case 4:
                tk0 tk0Var5 = tk0.R;
                int i6 = this.S;
                try {
                    if (i6 == 0) {
                        o56.d(obj);
                        ni niVar = ni.a;
                        this.S = 1;
                        if (ni.b(true, this) == tk0Var5) {
                            return tk0Var5;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    break;
                } catch (Throwable th4) {
                    objA4 = o56.a(th4);
                }
                return new em3(objA4);
            default:
                tk0 tk0Var6 = tk0.R;
                int i7 = this.S;
                if (i7 == 0) {
                    o56.d(obj);
                    this.T = (sk0) this.T;
                    this.S = 1;
                    if (x86.a(3000L, this) == tk0Var6) {
                        return tk0Var6;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                try {
                    ec4.a();
                    objA3 = objA4;
                } catch (Throwable th5) {
                    objA3 = o56.a(th5);
                }
                Throwable thA = em3.a(objA3);
                if (thA == null) {
                    return objA4;
                }
                thA.getMessage();
                return objA4;
        }
    }
}
