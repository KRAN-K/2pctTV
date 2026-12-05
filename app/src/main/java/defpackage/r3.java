package defpackage;

import android.content.Context;
import org.clipbox.player.ui.AccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class r3 extends v54 implements rf1 {
    public final /* synthetic */ int R = 1;
    public int S;
    public final /* synthetic */ String T;
    public Object U;
    public Object V;
    public Object W;
    public Object X;
    public Object Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(Context context, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.a0 = context;
        this.T = str;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new r3(this.T, (String) this.Z, (String) this.a0, (AccountActivity) this.V, (yh3) this.X, qj0Var);
            default:
                r3 r3Var = new r3((Context) this.a0, this.T, qj0Var);
                r3Var.Z = obj;
                return r3Var;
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
        return ((r3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b4 A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #2 {all -> 0x0078, blocks: (B:20:0x0071, B:98:0x02ac, B:100:0x02b4, B:25:0x0090), top: B:159:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x02cd A[Catch: all -> 0x002b, TRY_ENTER, TryCatch #4 {all -> 0x002b, blocks: (B:9:0x0024, B:113:0x0324, B:115:0x032c, B:106:0x02ec, B:108:0x02f0, B:110:0x02fa, B:88:0x026e, B:90:0x027a, B:92:0x0280, B:94:0x0288, B:102:0x02cd, B:84:0x024b, B:81:0x022c, B:78:0x0213, B:74:0x01d9), top: B:159:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:105:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f0 A[Catch: all -> 0x002b, TryCatch #4 {all -> 0x002b, blocks: (B:9:0x0024, B:113:0x0324, B:115:0x032c, B:106:0x02ec, B:108:0x02f0, B:110:0x02fa, B:88:0x026e, B:90:0x027a, B:92:0x0280, B:94:0x0288, B:102:0x02cd, B:84:0x024b, B:81:0x022c, B:78:0x0213, B:74:0x01d9), top: B:159:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x02fa A[Catch: all -> 0x002b, PHI: r0 r2 r5
  0x02fa: PHI (r0v68 tw1) = (r0v61 tw1), (r0v65 tw1), (r0v70 tw1) binds: [B:91:0x027e, B:101:0x02ca, B:109:0x02f8] A[DONT_GENERATE, DONT_INLINE]
  0x02fa: PHI (r2v51 go2) = (r2v63 go2), (r2v48 go2), (r2v64 go2) binds: [B:91:0x027e, B:101:0x02ca, B:109:0x02f8] A[DONT_GENERATE, DONT_INLINE]
  0x02fa: PHI (r5v12 java.lang.String) = (r5v3 java.lang.String), (r5v9 java.lang.String), (r5v16 java.lang.String) binds: [B:91:0x027e, B:101:0x02ca, B:109:0x02f8] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x002b, blocks: (B:9:0x0024, B:113:0x0324, B:115:0x032c, B:106:0x02ec, B:108:0x02f0, B:110:0x02fa, B:88:0x026e, B:90:0x027a, B:92:0x0280, B:94:0x0288, B:102:0x02cd, B:84:0x024b, B:81:0x022c, B:78:0x0213, B:74:0x01d9), top: B:159:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:143:0x040c  */
    /* JADX WARN: Code duplicated, block: B:146:0x041e  */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0172  */
    /* JADX WARN: Code duplicated, block: B:54:0x018c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0199 A[Catch: all -> 0x01ac, TryCatch #5 {all -> 0x01ac, blocks: (B:72:0x01d5, B:55:0x018d, B:57:0x0199, B:59:0x019f), top: B:164:0x018d }] */
    /* JADX WARN: Code duplicated, block: B:59:0x019f A[Catch: all -> 0x01ac, TRY_LEAVE, TryCatch #5 {all -> 0x01ac, blocks: (B:72:0x01d5, B:55:0x018d, B:57:0x0199, B:59:0x019f), top: B:164:0x018d }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01a8 A[PHI: r2 r3 r9
  0x01a8: PHI (r2v21 java.lang.String) = (r2v16 java.lang.String), (r2v23 java.lang.String) binds: [B:60:0x01a5, B:72:0x01d5] A[DONT_GENERATE, DONT_INLINE]
  0x01a8: PHI (r3v22 go2) = (r3v66 go2), (r3v67 go2) binds: [B:60:0x01a5, B:72:0x01d5] A[DONT_GENERATE, DONT_INLINE]
  0x01a8: PHI (r9v16 android.content.Context) = (r9v11 android.content.Context), (r9v18 android.content.Context) binds: [B:60:0x01a5, B:72:0x01d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:76:0x0210  */
    /* JADX WARN: Code duplicated, block: B:77:0x0212  */
    /* JADX WARN: Code duplicated, block: B:80:0x022a  */
    /* JADX WARN: Code duplicated, block: B:81:0x022c A[Catch: all -> 0x002b, PHI: r0 r2 r3 r9 r10 r11
  0x022c: PHI (r0v55 tw1) = (r0v52 tw1), (r0v57 tw1) binds: [B:79:0x0228, B:34:0x00e4] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r2v34 go2) = (r2v67 go2), (r2v37 go2) binds: [B:79:0x0228, B:34:0x00e4] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r3v35 java.util.List) = (r3v32 java.util.List), (r3v37 java.util.List) binds: [B:79:0x0228, B:34:0x00e4] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r9v29 java.lang.String) = (r9v26 java.lang.String), (r9v31 java.lang.String) binds: [B:79:0x0228, B:34:0x00e4] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r10v16 android.content.Context) = (r10v13 android.content.Context), (r10v18 android.content.Context) binds: [B:79:0x0228, B:34:0x00e4] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r11v9 java.util.Map) = (r11v5 java.util.Map), (r11v12 java.util.Map) binds: [B:79:0x0228, B:34:0x00e4] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x002b, blocks: (B:9:0x0024, B:113:0x0324, B:115:0x032c, B:106:0x02ec, B:108:0x02f0, B:110:0x02fa, B:88:0x026e, B:90:0x027a, B:92:0x0280, B:94:0x0288, B:102:0x02cd, B:84:0x024b, B:81:0x022c, B:78:0x0213, B:74:0x01d9), top: B:159:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0249  */
    /* JADX WARN: Code duplicated, block: B:84:0x024b A[Catch: all -> 0x002b, PHI: r0 r2 r3 r9 r10 r11
  0x024b: PHI (r0v58 tw1) = (r0v55 tw1), (r0v60 tw1) binds: [B:82:0x0247, B:29:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x024b: PHI (r2v38 go2) = (r2v66 go2), (r2v41 go2) binds: [B:82:0x0247, B:29:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x024b: PHI (r3v38 java.util.List) = (r3v35 java.util.List), (r3v42 java.util.List) binds: [B:82:0x0247, B:29:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x024b: PHI (r9v32 java.lang.String) = (r9v29 java.lang.String), (r9v35 java.lang.String) binds: [B:82:0x0247, B:29:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x024b: PHI (r10v19 android.content.Context) = (r10v16 android.content.Context), (r10v21 android.content.Context) binds: [B:82:0x0247, B:29:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x024b: PHI (r11v13 java.util.Map) = (r11v9 java.util.Map), (r11v16 java.util.Map) binds: [B:82:0x0247, B:29:0x00b7] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x002b, blocks: (B:9:0x0024, B:113:0x0324, B:115:0x032c, B:106:0x02ec, B:108:0x02f0, B:110:0x02fa, B:88:0x026e, B:90:0x027a, B:92:0x0280, B:94:0x0288, B:102:0x02cd, B:84:0x024b, B:81:0x022c, B:78:0x0213, B:74:0x01d9), top: B:159:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0269  */
    /* JADX WARN: Code duplicated, block: B:87:0x026b  */
    /* JADX WARN: Code duplicated, block: B:90:0x027a A[Catch: all -> 0x002b, TryCatch #4 {all -> 0x002b, blocks: (B:9:0x0024, B:113:0x0324, B:115:0x032c, B:106:0x02ec, B:108:0x02f0, B:110:0x02fa, B:88:0x026e, B:90:0x027a, B:92:0x0280, B:94:0x0288, B:102:0x02cd, B:84:0x024b, B:81:0x022c, B:78:0x0213, B:74:0x01d9), top: B:159:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0288 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #4 {all -> 0x002b, blocks: (B:9:0x0024, B:113:0x0324, B:115:0x032c, B:106:0x02ec, B:108:0x02f0, B:110:0x02fa, B:88:0x026e, B:90:0x027a, B:92:0x0280, B:94:0x0288, B:102:0x02cd, B:84:0x024b, B:81:0x022c, B:78:0x0213, B:74:0x01d9), top: B:159:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x02a5  */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0320, code lost:
    
        if (r3 == r8) goto L112;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00bf: MOVE (r2 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:192), block:B:31:0x00bf */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v63 */
    /* JADX WARN: Type inference failed for: r3v65 */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1130
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(String str, String str2, String str3, AccountActivity accountActivity, yh3 yh3Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = str;
        this.Z = str2;
        this.a0 = str3;
        this.V = accountActivity;
        this.X = yh3Var;
    }
}
