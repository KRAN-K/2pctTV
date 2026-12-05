package defpackage;

import android.content.Context;
import java.io.Serializable;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w64 extends v54 implements rf1 {
    public th3 R;
    public go2 S;
    public Serializable T;
    public Context U;
    public Set V;
    public Set W;
    public th3 X;
    public int Y;
    public int Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ Context c0;
    public final /* synthetic */ String d0;
    public final /* synthetic */ Set e0;
    public final /* synthetic */ Set f0;
    public final /* synthetic */ df1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w64(Context context, String str, Set set, Set set2, df1 df1Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.c0 = context;
        this.d0 = str;
        this.e0 = set;
        this.f0 = set2;
        this.g0 = df1Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        w64 w64Var = new w64(this.c0, this.d0, this.e0, this.f0, this.g0, qj0Var);
        w64Var.b0 = obj;
        return w64Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((w64) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0268 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0250 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:25:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:28:0x0103 A[Catch: all -> 0x0120, TRY_LEAVE, TryCatch #0 {all -> 0x0120, blocks: (B:26:0x00ff, B:28:0x0103, B:44:0x0166), top: B:101:0x0166 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x010c A[PHI: r1 r2 r3 r4 r9 r10 r12 r13 r14 r15 r16
  0x010c: PHI (r1v28 int) = (r1v5 int), (r1v30 int) binds: [B:44:0x0166, B:29:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x010c: PHI (r2v30 int) = (r2v8 int), (r2v32 int) binds: [B:44:0x0166, B:29:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x010c: PHI (r3v28 th3) = (r3v6 th3), (r3v29 th3) binds: [B:44:0x0166, B:29:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x010c: PHI (r4v18 go2) = (r4v25 go2), (r4v26 go2) binds: [B:44:0x0166, B:29:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x010c: PHI (r9v19 th3) = (r9v4 th3), (r9v21 th3) binds: [B:44:0x0166, B:29:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x010c: PHI (r10v10 sk0) = (r10v4 sk0), (r10v12 sk0) binds: [B:44:0x0166, B:29:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x010c: PHI (r12v14 java.util.Set) = (r12v6 java.util.Set), (r12v15 java.util.Set) binds: [B:44:0x0166, B:29:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x010c: PHI (r13v9 android.content.Context) = (r13v3 android.content.Context), (r13v11 android.content.Context) binds: [B:44:0x0166, B:29:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x010c: PHI (r14v13 java.util.Set) = (r14v5 java.util.Set), (r14v14 java.util.Set) binds: [B:44:0x0166, B:29:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x010c: PHI (r15v11 java.lang.String) = (r15v5 java.lang.String), (r15v13 java.lang.String) binds: [B:44:0x0166, B:29:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x010c: PHI (r16v12 int) = (r16v6 int), (r16v13 int) binds: [B:44:0x0166, B:29:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x016e A[Catch: all -> 0x01a9, TRY_LEAVE, TryCatch #3 {all -> 0x01a9, blocks: (B:46:0x016a, B:48:0x016e), top: B:107:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0191  */
    /* JADX WARN: Code duplicated, block: B:54:0x019e  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x01bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:75:0x0202  */
    /* JADX WARN: Code duplicated, block: B:78:0x020b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x021d A[LOOP:0: B:80:0x0217->B:82:0x021d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:86:0x0256  */
    /* JADX WARN: Code duplicated, block: B:91:0x0273 A[LOOP:2: B:90:0x0271->B:91:0x0273, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x02a7 A[PHI: r0
  0x02a7: PHI (r0v42 th3) = (r0v19 th3), (r0v46 th3) binds: [B:94:0x02a4, B:7:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01e4 -> B:66:0x01e6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x01eb -> B:68:0x01ed). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 726
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w64.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
