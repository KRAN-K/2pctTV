package defpackage;

import java.util.ArrayList;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class a33 extends v54 implements rf1 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ PlayerActivity T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ b34 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ double Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a33(PlayerActivity playerActivity, boolean z, b34 b34Var, int i, int i2, long j, double d, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = playerActivity;
        this.U = z;
        this.V = b34Var;
        this.W = i;
        this.X = i2;
        this.Y = j;
        this.Z = d;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        a33 a33Var = new a33(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, qj0Var);
        a33Var.S = obj;
        return a33Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((a33) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x008b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa A[RETURN] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        Object objA;
        vj1 vj1Var;
        z23 z23Var;
        boolean z;
        tk0 tk0Var = tk0.R;
        int i3 = this.R;
        if (i3 == 0) {
            o56.d(obj);
            PlayerActivity playerActivity = this.T;
            int iA = playerActivity.N7.a();
            lj ljVar = playerActivity.R8;
            Long l = ljVar != null ? new Long(ljVar.a) : playerActivity.G8;
            try {
                if (l != null) {
                    long jAbs = Math.abs(l.longValue()) + 5000;
                    if (jAbs < 20000) {
                        jAbs = 20000;
                    }
                    i = (int) jAbs;
                } else {
                    if (this.U || playerActivity.i8 || iA < 240) {
                        i2 = 20000;
                    } else {
                        i = 60000;
                    }
                    b34 b34Var = this.V;
                    int i4 = i2;
                    int i5 = this.W;
                    int i6 = this.X;
                    nj njVar = playerActivity.N7;
                    ArrayList arrayListD = b34Var.d();
                    if (playerActivity.A8 || playerActivity.g8) {
                        z = false;
                    } else {
                        z = true;
                    }
                    objA = nj.h(njVar, arrayListD, i5, i4, z, null, i6, 48);
                    if (objA instanceof dm3) {
                        objA = null;
                    }
                    lj ljVar2 = (lj) objA;
                    yr0 yr0Var = jw0.a;
                    vj1Var = r72.a;
                    z23Var = new z23(playerActivity, ljVar2, this.W, i4, this.U, this.Y, this.Z, null);
                    this.R = 1;
                    if (l46.g(vj1Var, z23Var, this) == tk0Var) {
                        return tk0Var;
                    }
                }
                nj njVar2 = playerActivity.N7;
                ArrayList arrayListD2 = b34Var.d();
                if (playerActivity.A8) {
                    z = false;
                } else {
                    z = false;
                }
                objA = nj.h(njVar2, arrayListD2, i5, i4, z, null, i6, 48);
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            i2 = i;
            b34 b34Var2 = this.V;
            int i7 = i2;
            int i8 = this.W;
            int i9 = this.X;
            if (objA instanceof dm3) {
                objA = null;
            }
            lj ljVar3 = (lj) objA;
            yr0 yr0Var2 = jw0.a;
            vj1Var = r72.a;
            z23Var = new z23(playerActivity, ljVar3, this.W, i7, this.U, this.Y, this.Z, null);
            this.R = 1;
            if (l46.g(vj1Var, z23Var, this) == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        return pu4.a;
    }
}
