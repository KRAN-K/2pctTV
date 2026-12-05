package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ne extends uc1 {
    public final /* synthetic */ ue a0;
    public final /* synthetic */ xe b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne(xe xeVar, xe xeVar2, ue ueVar) {
        super(xeVar2);
        this.b0 = xeVar;
        this.a0 = ueVar;
    }

    @Override // defpackage.uc1
    public final nv3 b() {
        return this.a0;
    }

    @Override // defpackage.uc1
    public final boolean c() {
        xe xeVar = this.b0;
        if (xeVar.getInternalPopup().a()) {
            return true;
        }
        xeVar.W.n(xeVar.getTextDirection(), xeVar.getTextAlignment());
        return true;
    }
}
