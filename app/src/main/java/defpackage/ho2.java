package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ho2 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ jo2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ho2(jo2 jo2Var, io2 io2Var, int i) {
        super(1);
        this.R = i;
        this.S = jo2Var;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                this.S.e(null);
                break;
            default:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = jo2.h;
                jo2 jo2Var = this.S;
                atomicReferenceFieldUpdater.set(jo2Var, null);
                jo2Var.e(null);
                break;
        }
        return pu4.a;
    }
}
