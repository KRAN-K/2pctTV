package defpackage;

import android.webkit.WebView;
import org.clipbox.player.tv.TvCategoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rc4 extends v54 implements rf1 {
    public final /* synthetic */ int R = 0;
    public int S;
    public String T;
    public final /* synthetic */ Object U;
    public int V;
    public int W;
    public Object X;
    public Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc4(int i, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.W = i;
        this.U = str;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                rc4 rc4Var = new rc4(this.W, (String) this.U, qj0Var);
                rc4Var.Y = obj;
                return rc4Var;
            case 1:
                return new rc4(this.T, (String) this.U, this.V, this.W, (String) this.X, (TvCategoryActivity) this.Y, qj0Var);
            default:
                return new rc4((WebView) this.U, this.T, qj0Var);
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
        }
        return ((rc4) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0226  */
    /* JADX WARN: Code duplicated, block: B:118:0x020b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x01e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0088  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d0 A[Catch: all -> 0x0237, TryCatch #3 {all -> 0x0237, blocks: (B:80:0x01c9, B:82:0x01d0, B:84:0x01de, B:85:0x01e0, B:91:0x01f9, B:94:0x0200, B:96:0x0208, B:97:0x020a, B:99:0x020e, B:103:0x0212, B:104:0x0213, B:90:0x01f5, B:111:0x0231, B:112:0x0236, B:69:0x018b, B:72:0x0198, B:98:0x020b, B:87:0x01e8), top: B:124:0x0160, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01de A[Catch: all -> 0x0237, TryCatch #3 {all -> 0x0237, blocks: (B:80:0x01c9, B:82:0x01d0, B:84:0x01de, B:85:0x01e0, B:91:0x01f9, B:94:0x0200, B:96:0x0208, B:97:0x020a, B:99:0x020e, B:103:0x0212, B:104:0x0213, B:90:0x01f5, B:111:0x0231, B:112:0x0236, B:69:0x018b, B:72:0x0198, B:98:0x020b, B:87:0x01e8), top: B:124:0x0160, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:96:0x0208 A[Catch: all -> 0x0237, TryCatch #3 {all -> 0x0237, blocks: (B:80:0x01c9, B:82:0x01d0, B:84:0x01de, B:85:0x01e0, B:91:0x01f9, B:94:0x0200, B:96:0x0208, B:97:0x020a, B:99:0x020e, B:103:0x0212, B:104:0x0213, B:90:0x01f5, B:111:0x0231, B:112:0x0236, B:69:0x018b, B:72:0x0198, B:98:0x020b, B:87:0x01e8), top: B:124:0x0160, inners: #0, #2 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00de -> B:10:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 600
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc4(WebView webView, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = webView;
        this.T = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc4(String str, String str2, int i, int i2, String str3, TvCategoryActivity tvCategoryActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = str;
        this.U = str2;
        this.V = i;
        this.W = i2;
        this.X = str3;
        this.Y = tvCategoryActivity;
    }
}
