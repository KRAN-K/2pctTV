package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rw0 implements lb1 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public rw0(sw0 sw0Var, yh3 yh3Var, lb1 lb1Var) {
        this.b = yh3Var;
        this.c = lb1Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    @Override // defpackage.lb1
    public final Object a(Object obj, sj0 sj0Var) {
        qw0 qw0Var;
        switch (this.a) {
            case 0:
                yh3 yh3Var = (yh3) this.b;
                if (sj0Var instanceof qw0) {
                    qw0Var = (qw0) sj0Var;
                    int i = qw0Var.T;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        qw0Var.T = i - Integer.MIN_VALUE;
                    } else {
                        qw0Var = new qw0(this, sj0Var);
                    }
                } else {
                    qw0Var = new qw0(this, sj0Var);
                }
                Object obj2 = qw0Var.R;
                tk0 tk0Var = tk0.R;
                int i2 = qw0Var.T;
                pu4 pu4Var = pu4.a;
                if (i2 == 0) {
                    o56.d(obj2);
                    Object obj3 = yh3Var.R;
                    if (obj3 == kj5.a || !xv1.a(obj3, obj)) {
                        yh3Var.R = obj;
                        lb1 lb1Var = (lb1) this.c;
                        qw0Var.T = 1;
                        if (lb1Var.a(obj, qw0Var) == tk0Var) {
                            return tk0Var;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj2);
                }
                return pu4Var;
            default:
                ((ou2) this.b).a((q65) this.c, (qi0) obj);
                return pu4.a;
        }
    }

    public rw0(ou2 ou2Var, q65 q65Var) {
        this.b = ou2Var;
        this.c = q65Var;
    }
}
