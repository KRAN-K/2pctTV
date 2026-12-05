package defpackage;

import org.clipbox.player.tv.TvProfileEditActivity;
import org.clipbox.player.ui.ProfileEditActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lb3 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public yh3 S;
    public int T;
    public final /* synthetic */ Integer U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ int X;
    public final /* synthetic */ Integer Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ zc b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lb3(Integer num, zc zcVar, String str, String str2, int i, Integer num2, String str3, boolean z, qj0 qj0Var, int i2) {
        super(2, qj0Var);
        this.R = i2;
        this.U = num;
        this.b0 = zcVar;
        this.V = str;
        this.W = str2;
        this.X = i;
        this.Y = num2;
        this.Z = str3;
        this.a0 = z;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new lb3(this.U, (ProfileEditActivity) this.b0, this.V, this.W, this.X, this.Y, this.Z, this.a0, qj0Var, 0);
            default:
                return new lb3(this.U, (TvProfileEditActivity) this.b0, this.V, this.W, this.X, this.Y, this.Z, this.a0, qj0Var, 1);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((lb3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0298 A[Catch: all -> 0x02ab, TryCatch #2 {all -> 0x02ab, blocks: (B:130:0x02a7, B:125:0x028b, B:127:0x0298), top: B:204:0x028b }] */
    /* JADX WARN: Code duplicated, block: B:129:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:147:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:148:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:151:0x02fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:187:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:204:0x028b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00bb A[Catch: all -> 0x00ce, TryCatch #3 {all -> 0x00ce, blocks: (B:36:0x00ca, B:31:0x00ae, B:33:0x00bb), top: B:206:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:53:0x0110  */
    /* JADX WARN: Code duplicated, block: B:54:0x0115  */
    /* JADX WARN: Code duplicated, block: B:57:0x0122 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x01e4  */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x030e, code lost:
    
        if (r0 == r12) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0135, code lost:
    
        if (r0 == r9) goto L61;
     */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 1042
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
