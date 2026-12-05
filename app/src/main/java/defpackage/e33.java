package defpackage;

import java.io.Serializable;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class e33 extends v54 implements rf1 {
    public final /* synthetic */ int R = 0;
    public int S;
    public int T;
    public final /* synthetic */ PlayerActivity U;
    public final /* synthetic */ int V;
    public final /* synthetic */ long W;
    public /* synthetic */ Object X;
    public final /* synthetic */ Serializable Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e33(int i, PlayerActivity playerActivity, h81 h81Var, long j, bf1 bf1Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.V = i;
        this.U = playerActivity;
        this.X = h81Var;
        this.W = j;
        this.Y = (u02) bf1Var;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [bf1, u02] */
    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new e33(this.V, this.U, (h81) this.X, this.W, (u02) this.Y, qj0Var);
            default:
                e33 e33Var = new e33(this.U, (yh3) this.Y, this.V, this.W, qj0Var);
                e33Var.X = obj;
                return e33Var;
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
        return ((e33) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x020d  */
    /* JADX WARN: Code duplicated, block: B:125:0x022d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x0231  */
    /* JADX WARN: Code duplicated, block: B:129:0x024d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0251  */
    /* JADX WARN: Code duplicated, block: B:132:0x0256  */
    /* JADX WARN: Code duplicated, block: B:135:0x025d  */
    /* JADX WARN: Code duplicated, block: B:138:0x026c  */
    /* JADX WARN: Code duplicated, block: B:146:0x0286  */
    /* JADX WARN: Code duplicated, block: B:148:0x028e  */
    /* JADX WARN: Code duplicated, block: B:177:0x016f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x016b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0106  */
    /* JADX WARN: Code duplicated, block: B:60:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x010a  */
    /* JADX WARN: Code duplicated, block: B:62:0x010d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0121  */
    /* JADX WARN: Code duplicated, block: B:69:0x0127 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001d, B:67:0x0122, B:69:0x0127, B:71:0x0131, B:73:0x0144, B:76:0x0151, B:82:0x0172, B:79:0x016c, B:83:0x018f, B:86:0x019d, B:88:0x01ad, B:90:0x01b1, B:92:0x01b7, B:94:0x01c1, B:96:0x01c5, B:97:0x01cb, B:99:0x01d1, B:16:0x0033, B:57:0x00fe, B:63:0x010f, B:19:0x0041, B:21:0x0057, B:23:0x0061, B:26:0x0068, B:28:0x006f, B:33:0x0090, B:35:0x009a, B:38:0x00a1, B:40:0x00a8, B:42:0x00c6, B:44:0x00cc, B:50:0x00da, B:52:0x00eb), top: B:174:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0131 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001d, B:67:0x0122, B:69:0x0127, B:71:0x0131, B:73:0x0144, B:76:0x0151, B:82:0x0172, B:79:0x016c, B:83:0x018f, B:86:0x019d, B:88:0x01ad, B:90:0x01b1, B:92:0x01b7, B:94:0x01c1, B:96:0x01c5, B:97:0x01cb, B:99:0x01d1, B:16:0x0033, B:57:0x00fe, B:63:0x010f, B:19:0x0041, B:21:0x0057, B:23:0x0061, B:26:0x0068, B:28:0x006f, B:33:0x0090, B:35:0x009a, B:38:0x00a1, B:40:0x00a8, B:42:0x00c6, B:44:0x00cc, B:50:0x00da, B:52:0x00eb), top: B:174:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0143  */
    /* JADX WARN: Code duplicated, block: B:76:0x0151 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001d, B:67:0x0122, B:69:0x0127, B:71:0x0131, B:73:0x0144, B:76:0x0151, B:82:0x0172, B:79:0x016c, B:83:0x018f, B:86:0x019d, B:88:0x01ad, B:90:0x01b1, B:92:0x01b7, B:94:0x01c1, B:96:0x01c5, B:97:0x01cb, B:99:0x01d1, B:16:0x0033, B:57:0x00fe, B:63:0x010f, B:19:0x0041, B:21:0x0057, B:23:0x0061, B:26:0x0068, B:28:0x006f, B:33:0x0090, B:35:0x009a, B:38:0x00a1, B:40:0x00a8, B:42:0x00c6, B:44:0x00cc, B:50:0x00da, B:52:0x00eb), top: B:174:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x016c A[Catch: all -> 0x0024, LOOP:0: B:74:0x014e->B:79:0x016c, LOOP_END, TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001d, B:67:0x0122, B:69:0x0127, B:71:0x0131, B:73:0x0144, B:76:0x0151, B:82:0x0172, B:79:0x016c, B:83:0x018f, B:86:0x019d, B:88:0x01ad, B:90:0x01b1, B:92:0x01b7, B:94:0x01c1, B:96:0x01c5, B:97:0x01cb, B:99:0x01d1, B:16:0x0033, B:57:0x00fe, B:63:0x010f, B:19:0x0041, B:21:0x0057, B:23:0x0061, B:26:0x0068, B:28:0x006f, B:33:0x0090, B:35:0x009a, B:38:0x00a1, B:40:0x00a8, B:42:0x00c6, B:44:0x00cc, B:50:0x00da, B:52:0x00eb), top: B:174:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0172 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001d, B:67:0x0122, B:69:0x0127, B:71:0x0131, B:73:0x0144, B:76:0x0151, B:82:0x0172, B:79:0x016c, B:83:0x018f, B:86:0x019d, B:88:0x01ad, B:90:0x01b1, B:92:0x01b7, B:94:0x01c1, B:96:0x01c5, B:97:0x01cb, B:99:0x01d1, B:16:0x0033, B:57:0x00fe, B:63:0x010f, B:19:0x0041, B:21:0x0057, B:23:0x0061, B:26:0x0068, B:28:0x006f, B:33:0x0090, B:35:0x009a, B:38:0x00a1, B:40:0x00a8, B:42:0x00c6, B:44:0x00cc, B:50:0x00da, B:52:0x00eb), top: B:174:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x019c  */
    /* JADX WARN: Code duplicated, block: B:86:0x019d A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001d, B:67:0x0122, B:69:0x0127, B:71:0x0131, B:73:0x0144, B:76:0x0151, B:82:0x0172, B:79:0x016c, B:83:0x018f, B:86:0x019d, B:88:0x01ad, B:90:0x01b1, B:92:0x01b7, B:94:0x01c1, B:96:0x01c5, B:97:0x01cb, B:99:0x01d1, B:16:0x0033, B:57:0x00fe, B:63:0x010f, B:19:0x0041, B:21:0x0057, B:23:0x0061, B:26:0x0068, B:28:0x006f, B:33:0x0090, B:35:0x009a, B:38:0x00a1, B:40:0x00a8, B:42:0x00c6, B:44:0x00cc, B:50:0x00da, B:52:0x00eb), top: B:174:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ad A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001d, B:67:0x0122, B:69:0x0127, B:71:0x0131, B:73:0x0144, B:76:0x0151, B:82:0x0172, B:79:0x016c, B:83:0x018f, B:86:0x019d, B:88:0x01ad, B:90:0x01b1, B:92:0x01b7, B:94:0x01c1, B:96:0x01c5, B:97:0x01cb, B:99:0x01d1, B:16:0x0033, B:57:0x00fe, B:63:0x010f, B:19:0x0041, B:21:0x0057, B:23:0x0061, B:26:0x0068, B:28:0x006f, B:33:0x0090, B:35:0x009a, B:38:0x00a1, B:40:0x00a8, B:42:0x00c6, B:44:0x00cc, B:50:0x00da, B:52:0x00eb), top: B:174:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01c1 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001d, B:67:0x0122, B:69:0x0127, B:71:0x0131, B:73:0x0144, B:76:0x0151, B:82:0x0172, B:79:0x016c, B:83:0x018f, B:86:0x019d, B:88:0x01ad, B:90:0x01b1, B:92:0x01b7, B:94:0x01c1, B:96:0x01c5, B:97:0x01cb, B:99:0x01d1, B:16:0x0033, B:57:0x00fe, B:63:0x010f, B:19:0x0041, B:21:0x0057, B:23:0x0061, B:26:0x0068, B:28:0x006f, B:33:0x0090, B:35:0x009a, B:38:0x00a1, B:40:0x00a8, B:42:0x00c6, B:44:0x00cc, B:50:0x00da, B:52:0x00eb), top: B:174:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01c5 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001d, B:67:0x0122, B:69:0x0127, B:71:0x0131, B:73:0x0144, B:76:0x0151, B:82:0x0172, B:79:0x016c, B:83:0x018f, B:86:0x019d, B:88:0x01ad, B:90:0x01b1, B:92:0x01b7, B:94:0x01c1, B:96:0x01c5, B:97:0x01cb, B:99:0x01d1, B:16:0x0033, B:57:0x00fe, B:63:0x010f, B:19:0x0041, B:21:0x0057, B:23:0x0061, B:26:0x0068, B:28:0x006f, B:33:0x0090, B:35:0x009a, B:38:0x00a1, B:40:0x00a8, B:42:0x00c6, B:44:0x00cc, B:50:0x00da, B:52:0x00eb), top: B:174:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01cb A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001d, B:67:0x0122, B:69:0x0127, B:71:0x0131, B:73:0x0144, B:76:0x0151, B:82:0x0172, B:79:0x016c, B:83:0x018f, B:86:0x019d, B:88:0x01ad, B:90:0x01b1, B:92:0x01b7, B:94:0x01c1, B:96:0x01c5, B:97:0x01cb, B:99:0x01d1, B:16:0x0033, B:57:0x00fe, B:63:0x010f, B:19:0x0041, B:21:0x0057, B:23:0x0061, B:26:0x0068, B:28:0x006f, B:33:0x0090, B:35:0x009a, B:38:0x00a1, B:40:0x00a8, B:42:0x00c6, B:44:0x00cc, B:50:0x00da, B:52:0x00eb), top: B:174:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01d1 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001d, B:67:0x0122, B:69:0x0127, B:71:0x0131, B:73:0x0144, B:76:0x0151, B:82:0x0172, B:79:0x016c, B:83:0x018f, B:86:0x019d, B:88:0x01ad, B:90:0x01b1, B:92:0x01b7, B:94:0x01c1, B:96:0x01c5, B:97:0x01cb, B:99:0x01d1, B:16:0x0033, B:57:0x00fe, B:63:0x010f, B:19:0x0041, B:21:0x0057, B:23:0x0061, B:26:0x0068, B:28:0x006f, B:33:0x0090, B:35:0x009a, B:38:0x00a1, B:40:0x00a8, B:42:0x00c6, B:44:0x00cc, B:50:0x00da, B:52:0x00eb), top: B:174:0x0013 }] */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0297, code lost:
    
        if (r0 == r9) goto L151;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x0229 -> B:124:0x022a). Please report as a decompilation issue!!! */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 838
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e33.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e33(PlayerActivity playerActivity, yh3 yh3Var, int i, long j, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = playerActivity;
        this.Y = yh3Var;
        this.V = i;
        this.W = j;
    }
}
