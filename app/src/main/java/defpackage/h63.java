package defpackage;

import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class h63 extends v54 implements rf1 {
    public long R;
    public int S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ PlayerActivity V;
    public final /* synthetic */ String W;
    public final /* synthetic */ th3 X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h63(PlayerActivity playerActivity, String str, th3 th3Var, String str2, qj0 qj0Var) {
        super(2, qj0Var);
        this.V = playerActivity;
        this.W = str;
        this.X = th3Var;
        this.Y = str2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        h63 h63Var = new h63(this.V, this.W, this.X, this.Y, qj0Var);
        h63Var.U = obj;
        return h63Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((h63) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0042 A[Catch: all -> 0x002c, TryCatch #1 {all -> 0x002c, blocks: (B:41:0x0095, B:45:0x009b, B:54:0x00bb, B:56:0x00cb, B:64:0x00e4, B:73:0x00fd, B:40:0x0091, B:13:0x0028, B:28:0x0063, B:19:0x003c, B:21:0x0042, B:25:0x0052, B:29:0x0066, B:31:0x006c, B:34:0x007a, B:18:0x0036, B:6:0x0010, B:38:0x008e, B:35:0x007e), top: B:97:0x000a, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0066 A[Catch: all -> 0x002c, TryCatch #1 {all -> 0x002c, blocks: (B:41:0x0095, B:45:0x009b, B:54:0x00bb, B:56:0x00cb, B:64:0x00e4, B:73:0x00fd, B:40:0x0091, B:13:0x0028, B:28:0x0063, B:19:0x003c, B:21:0x0042, B:25:0x0052, B:29:0x0066, B:31:0x006c, B:34:0x007a, B:18:0x0036, B:6:0x0010, B:38:0x008e, B:35:0x007e), top: B:97:0x000a, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x006c A[Catch: all -> 0x002c, TryCatch #1 {all -> 0x002c, blocks: (B:41:0x0095, B:45:0x009b, B:54:0x00bb, B:56:0x00cb, B:64:0x00e4, B:73:0x00fd, B:40:0x0091, B:13:0x0028, B:28:0x0063, B:19:0x003c, B:21:0x0042, B:25:0x0052, B:29:0x0066, B:31:0x006c, B:34:0x007a, B:18:0x0036, B:6:0x0010, B:38:0x008e, B:35:0x007e), top: B:97:0x000a, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0099  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b6 A[PHI: r13
  0x00b6: PHI (r13v20 org.clipbox.player.ui.PlayerActivity) = 
  (r13v11 org.clipbox.player.ui.PlayerActivity)
  (r13v14 org.clipbox.player.ui.PlayerActivity)
  (r13v19 org.clipbox.player.ui.PlayerActivity)
  (r13v24 org.clipbox.player.ui.PlayerActivity)
 binds: [B:79:0x0114, B:71:0x00fa, B:62:0x00e1, B:52:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00bb A[Catch: all -> 0x002c, TRY_ENTER, TryCatch #1 {all -> 0x002c, blocks: (B:41:0x0095, B:45:0x009b, B:54:0x00bb, B:56:0x00cb, B:64:0x00e4, B:73:0x00fd, B:40:0x0091, B:13:0x0028, B:28:0x0063, B:19:0x003c, B:21:0x0042, B:25:0x0052, B:29:0x0066, B:31:0x006c, B:34:0x007a, B:18:0x0036, B:6:0x0010, B:38:0x008e, B:35:0x007e), top: B:97:0x000a, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00cb A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #1 {all -> 0x002c, blocks: (B:41:0x0095, B:45:0x009b, B:54:0x00bb, B:56:0x00cb, B:64:0x00e4, B:73:0x00fd, B:40:0x0091, B:13:0x0028, B:28:0x0063, B:19:0x003c, B:21:0x0042, B:25:0x0052, B:29:0x0066, B:31:0x006c, B:34:0x007a, B:18:0x0036, B:6:0x0010, B:38:0x008e, B:35:0x007e), top: B:97:0x000a, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00df  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e4 A[Catch: all -> 0x002c, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x002c, blocks: (B:41:0x0095, B:45:0x009b, B:54:0x00bb, B:56:0x00cb, B:64:0x00e4, B:73:0x00fd, B:40:0x0091, B:13:0x0028, B:28:0x0063, B:19:0x003c, B:21:0x0042, B:25:0x0052, B:29:0x0066, B:31:0x006c, B:34:0x007a, B:18:0x0036, B:6:0x0010, B:38:0x008e, B:35:0x007e), top: B:97:0x000a, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fd A[Catch: all -> 0x002c, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x002c, blocks: (B:41:0x0095, B:45:0x009b, B:54:0x00bb, B:56:0x00cb, B:64:0x00e4, B:73:0x00fd, B:40:0x0091, B:13:0x0028, B:28:0x0063, B:19:0x003c, B:21:0x0042, B:25:0x0052, B:29:0x0066, B:31:0x006c, B:34:0x007a, B:18:0x0036, B:6:0x0010, B:38:0x008e, B:35:0x007e), top: B:97:0x000a, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x010c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0112  */
    /* JADX WARN: Code duplicated, block: B:83:0x0121  */
    /* JADX WARN: Code duplicated, block: B:85:0x0127  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008b, code lost:
    
        if (r13 == r1) goto L37;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0060 -> B:28:0x0063). Please report as a decompilation issue!!! */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 327
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h63.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
