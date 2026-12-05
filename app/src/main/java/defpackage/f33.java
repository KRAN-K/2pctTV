package defpackage;

import android.content.Context;
import android.view.SurfaceView;
import com.google.mlkit.nl.translate.Translator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class f33 extends v54 implements rf1 {
    public final /* synthetic */ int R = 2;
    public int S;
    public int T;
    public int U;
    public Object V;
    public Object W;
    public Object X;
    public Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f33(Context context, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.Z = str;
        this.a0 = context;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new f33((PlayerActivity) this.X, (bz4) this.a0, (SurfaceView) this.Z, qj0Var);
            case 1:
                f33 f33Var = new f33((String[]) this.W, this.U, (List) this.X, (df1) this.Y, (AtomicInteger) this.Z, (Translator) this.a0, qj0Var);
                f33Var.V = obj;
                return f33Var;
            default:
                return new f33((Context) this.a0, (String) this.Z, qj0Var);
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
        return ((f33) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0393 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x0395  */
    /* JADX WARN: Code duplicated, block: B:154:0x03ab A[PHI: r4 r5 r7 r9 r10
  0x03ab: PHI (r4v1 int) = (r4v2 int), (r4v2 int), (r4v7 int) binds: [B:150:0x0393, B:152:0x03a8, B:147:0x036c] A[DONT_GENERATE, DONT_INLINE]
  0x03ab: PHI (r5v3 int) = (r5v4 int), (r5v4 int), (r5v10 int) binds: [B:150:0x0393, B:152:0x03a8, B:147:0x036c] A[DONT_GENERATE, DONT_INLINE]
  0x03ab: PHI (r7v3 android.view.SurfaceView) = (r7v4 android.view.SurfaceView), (r7v4 android.view.SurfaceView), (r7v8 android.view.SurfaceView) binds: [B:150:0x0393, B:152:0x03a8, B:147:0x036c] A[DONT_GENERATE, DONT_INLINE]
  0x03ab: PHI (r9v1 org.clipbox.player.ui.PlayerActivity) = 
  (r9v2 org.clipbox.player.ui.PlayerActivity)
  (r9v2 org.clipbox.player.ui.PlayerActivity)
  (r9v6 org.clipbox.player.ui.PlayerActivity)
 binds: [B:150:0x0393, B:152:0x03a8, B:147:0x036c] A[DONT_GENERATE, DONT_INLINE]
  0x03ab: PHI (r10v1 vh3) = (r10v2 vh3), (r10v2 vh3), (r10v5 vh3) binds: [B:150:0x0393, B:152:0x03a8, B:147:0x036c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:161:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:164:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x014c  */
    /* JADX WARN: Code duplicated, block: B:54:0x018d A[Catch: all -> 0x0192, TryCatch #2 {all -> 0x0192, blocks: (B:52:0x0189, B:54:0x018d, B:58:0x0196, B:61:0x019e, B:64:0x01a5, B:66:0x01bc, B:67:0x01cb), top: B:170:0x0189, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0195  */
    /* JADX WARN: Code duplicated, block: B:60:0x019c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x01dc A[Catch: all -> 0x01da, TRY_LEAVE, TryCatch #6 {all -> 0x01da, blocks: (B:51:0x0158, B:70:0x01d6, B:73:0x01dc, B:77:0x01e3, B:78:0x01e6, B:75:0x01e1, B:52:0x0189, B:54:0x018d, B:58:0x0196, B:61:0x019e, B:64:0x01a5, B:66:0x01bc, B:67:0x01cb), top: B:178:0x0158, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:88:0x0212 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0214  */
    /* JADX WARN: Code duplicated, block: B:92:0x0232  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v103 */
    /* JADX WARN: Type inference failed for: r0v76 */
    /* JADX WARN: Type inference failed for: r0v77, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:155:0x03bc -> B:157:0x03c0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00af -> B:30:0x00ca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c7 -> B:29:0x00c8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0212 -> B:94:0x0240). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0232 -> B:93:0x0239). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 1030
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f33.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f33(PlayerActivity playerActivity, bz4 bz4Var, SurfaceView surfaceView, qj0 qj0Var) {
        super(2, qj0Var);
        this.X = playerActivity;
        this.a0 = bz4Var;
        this.Z = surfaceView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f33(String[] strArr, int i, List list, df1 df1Var, AtomicInteger atomicInteger, Translator translator, qj0 qj0Var) {
        super(2, qj0Var);
        this.W = strArr;
        this.U = i;
        this.X = list;
        this.Y = df1Var;
        this.Z = atomicInteger;
        this.a0 = translator;
    }
}
