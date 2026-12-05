package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t32 extends v32 {
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t32(x32 x32Var, int i) {
        super(x32Var);
        this.W = i;
    }

    @Override // defpackage.v32, java.util.Iterator
    public Object next() {
        switch (this.W) {
            case 1:
                return a().W;
            default:
                return super.next();
        }
    }
}
