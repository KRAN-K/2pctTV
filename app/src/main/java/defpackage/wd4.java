package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wd4 extends v54 implements rf1 {
    public Object R;
    public Object S;
    public Object T;
    public Collection U;
    public List V;
    public Iterator W;
    public int X;
    public double Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ df1 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd4(int i, qj0 qj0Var, df1 df1Var, String str, boolean z) {
        super(2, qj0Var);
        this.b0 = str;
        this.c0 = i;
        this.d0 = z;
        this.e0 = df1Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        boolean z = this.d0;
        wd4 wd4Var = new wd4(this.c0, qj0Var, this.e0, this.b0, z);
        wd4Var.a0 = obj;
        return wd4Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((wd4) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0316  */
    /* JADX WARN: Code duplicated, block: B:103:0x0317 A[PHI: r0 r3 r6 r14
  0x0317: PHI (r0v46 java.util.List) = (r0v39 java.util.List), (r0v50 java.util.List) binds: [B:88:0x02c0, B:102:0x0316] A[DONT_GENERATE, DONT_INLINE]
  0x0317: PHI (r3v43 java.util.Set) = (r3v39 java.util.Set), (r3v46 java.util.Set) binds: [B:88:0x02c0, B:102:0x0316] A[DONT_GENERATE, DONT_INLINE]
  0x0317: PHI (r6v35 java.lang.String) = (r6v32 java.lang.String), (r6v40 java.lang.String) binds: [B:88:0x02c0, B:102:0x0316] A[DONT_GENERATE, DONT_INLINE]
  0x0317: PHI (r14v20 sk0) = (r14v15 sk0), (r14v23 sk0) binds: [B:88:0x02c0, B:102:0x0316] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:106:0x0330  */
    /* JADX WARN: Code duplicated, block: B:108:0x0347  */
    /* JADX WARN: Code duplicated, block: B:111:0x0363  */
    /* JADX WARN: Code duplicated, block: B:114:0x036a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0387  */
    /* JADX WARN: Code duplicated, block: B:126:0x039b  */
    /* JADX WARN: Code duplicated, block: B:134:0x03cf A[PHI: r0 r14
  0x03cf: PHI (r0v65 java.lang.Object) = (r0v59 java.lang.Object), (r0v111 java.lang.Object) binds: [B:132:0x03cb, B:19:0x0095] A[DONT_GENERATE, DONT_INLINE]
  0x03cf: PHI (r14v31 sk0) = (r14v26 sk0), (r14v32 sk0) binds: [B:132:0x03cb, B:19:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:142:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:145:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:146:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:148:0x0400  */
    /* JADX WARN: Code duplicated, block: B:149:0x0403  */
    /* JADX WARN: Code duplicated, block: B:156:0x042d  */
    /* JADX WARN: Code duplicated, block: B:160:0x043a  */
    /* JADX WARN: Code duplicated, block: B:167:0x0464  */
    /* JADX WARN: Code duplicated, block: B:171:0x0478  */
    /* JADX WARN: Code duplicated, block: B:172:0x047d  */
    /* JADX WARN: Code duplicated, block: B:175:0x0485  */
    /* JADX WARN: Code duplicated, block: B:179:0x048c  */
    /* JADX WARN: Code duplicated, block: B:182:0x0495  */
    /* JADX WARN: Code duplicated, block: B:188:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:190:0x04aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:202:0x04e1 A[Catch: all -> 0x0092, TRY_ENTER, TryCatch #2 {all -> 0x0092, blocks: (B:15:0x008b, B:202:0x04e1, B:204:0x04f0, B:212:0x0527), top: B:381:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:208:0x0506 A[Catch: all -> 0x056c, TRY_LEAVE, TryCatch #8 {all -> 0x056c, blocks: (B:199:0x04d0, B:200:0x04db, B:206:0x04f4, B:208:0x0506, B:210:0x0519), top: B:393:0x04d0 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0527 A[Catch: all -> 0x0092, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0092, blocks: (B:15:0x008b, B:202:0x04e1, B:204:0x04f0, B:212:0x0527), top: B:381:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:214:0x053e  */
    /* JADX WARN: Code duplicated, block: B:224:0x0587 A[Catch: all -> 0x0567, TryCatch #6 {all -> 0x0567, blocks: (B:215:0x0546, B:222:0x0575, B:224:0x0587, B:228:0x059a, B:230:0x05a9, B:231:0x05ad, B:243:0x05e0, B:234:0x05b9, B:237:0x05c4, B:238:0x05c9, B:241:0x05da), top: B:389:0x0546 }] */
    /* JADX WARN: Code duplicated, block: B:233:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:234:0x05b9 A[Catch: all -> 0x0567, TryCatch #6 {all -> 0x0567, blocks: (B:215:0x0546, B:222:0x0575, B:224:0x0587, B:228:0x059a, B:230:0x05a9, B:231:0x05ad, B:243:0x05e0, B:234:0x05b9, B:237:0x05c4, B:238:0x05c9, B:241:0x05da), top: B:389:0x0546 }] */
    /* JADX WARN: Code duplicated, block: B:236:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:237:0x05c4 A[Catch: all -> 0x0567, TryCatch #6 {all -> 0x0567, blocks: (B:215:0x0546, B:222:0x0575, B:224:0x0587, B:228:0x059a, B:230:0x05a9, B:231:0x05ad, B:243:0x05e0, B:234:0x05b9, B:237:0x05c4, B:238:0x05c9, B:241:0x05da), top: B:389:0x0546 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:250:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:253:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:260:0x0609  */
    /* JADX WARN: Code duplicated, block: B:263:0x060f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:279:0x0646  */
    /* JADX WARN: Code duplicated, block: B:283:0x064d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:285:0x0650  */
    /* JADX WARN: Code duplicated, block: B:286:0x0652  */
    /* JADX WARN: Code duplicated, block: B:288:0x0655 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:289:0x0657  */
    /* JADX WARN: Code duplicated, block: B:291:0x065f  */
    /* JADX WARN: Code duplicated, block: B:294:0x067a  */
    /* JADX WARN: Code duplicated, block: B:297:0x0681  */
    /* JADX WARN: Code duplicated, block: B:298:0x0683  */
    /* JADX WARN: Code duplicated, block: B:301:0x0689  */
    /* JADX WARN: Code duplicated, block: B:303:0x068d  */
    /* JADX WARN: Code duplicated, block: B:305:0x0692  */
    /* JADX WARN: Code duplicated, block: B:307:0x0696  */
    /* JADX WARN: Code duplicated, block: B:311:0x06be  */
    /* JADX WARN: Code duplicated, block: B:315:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:317:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:321:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:326:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:328:0x06fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:329:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:331:0x070e A[LOOP:2: B:330:0x070c->B:331:0x070e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:335:0x0736  */
    /* JADX WARN: Code duplicated, block: B:33:0x0173  */
    /* JADX WARN: Code duplicated, block: B:340:0x0755  */
    /* JADX WARN: Code duplicated, block: B:343:0x076d  */
    /* JADX WARN: Code duplicated, block: B:346:0x0773  */
    /* JADX WARN: Code duplicated, block: B:348:0x077b  */
    /* JADX WARN: Code duplicated, block: B:352:0x0785  */
    /* JADX WARN: Code duplicated, block: B:355:0x078a  */
    /* JADX WARN: Code duplicated, block: B:357:0x078d  */
    /* JADX WARN: Code duplicated, block: B:375:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:377:0x05f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:397:0x0377 A[EXC_TOP_SPLITTER, PHI: r3 r14
  0x0377: PHI (r3v50 java.util.List) = (r3v45 java.util.List), (r3v45 java.util.List), (r3v53 java.util.List) binds: [B:105:0x032e, B:107:0x0345, B:115:0x0376] A[DONT_GENERATE, DONT_INLINE]
  0x0377: PHI (r14v26 sk0) = (r14v21 sk0), (r14v21 sk0), (r14v28 sk0) binds: [B:105:0x032e, B:107:0x0345, B:115:0x0376] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:0x06eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:0x06ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:410:0x074c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:413:0x0730 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x04f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:418:0x04db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:434:0x0465 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:0x03aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:0x0395 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:443:0x0300 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:445:0x02e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:0x02aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:450:0x028f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:458:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:463:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:464:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x01bb A[LOOP:14: B:47:0x01b2->B:49:0x01bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:53:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:57:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:61:0x0211  */
    /* JADX WARN: Code duplicated, block: B:72:0x026a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x026c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0286  */
    /* JADX WARN: Code duplicated, block: B:79:0x028b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0295  */
    /* JADX WARN: Code duplicated, block: B:86:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:87:0x02be A[PHI: r4 r6 r10 r13 r14
  0x02be: PHI (r4v32 sk0) = (r4v28 sk0), (r4v36 sk0) binds: [B:72:0x026a, B:86:0x02bd] A[DONT_GENERATE, DONT_INLINE]
  0x02be: PHI (r6v31 java.lang.String) = (r6v26 java.lang.String), (r6v33 java.lang.String) binds: [B:72:0x026a, B:86:0x02bd] A[DONT_GENERATE, DONT_INLINE]
  0x02be: PHI (r10v42 at0) = (r10v37 at0), (r10v45 at0) binds: [B:72:0x026a, B:86:0x02bd] A[DONT_GENERATE, DONT_INLINE]
  0x02be: PHI (r13v12 java.util.Set) = (r13v7 java.util.Set), (r13v13 java.util.Set) binds: [B:72:0x026a, B:86:0x02bd] A[DONT_GENERATE, DONT_INLINE]
  0x02be: PHI (r14v13 java.util.List) = (r14v8 java.util.List), (r14v16 java.util.List) binds: [B:72:0x026a, B:86:0x02bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:92:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:95:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:98:0x02eb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [dc4] */
    /* JADX WARN: Type inference failed for: r0v161 */
    /* JADX WARN: Type inference failed for: r0v162 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [dc4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [dc4] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v85 */
    /* JADX WARN: Type inference failed for: r4v88 */
    /* JADX WARN: Type inference failed for: r4v89 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x022d -> B:64:0x0231). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v25 java.lang.Object, still in use, count: 2, list:
          (r6v25 java.lang.Object) from 0x016f: PHI (r6 I:??) = (r6v17 java.lang.Object), (r6v25 java.lang.Object) binds: [B:30:0x016e, B:456:0x016f] A[DONT_GENERATE, DONT_INLINE]
          (r6v25 java.lang.Object) from 0x0165: CHECK_CAST (java.lang.String) (r6v25 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r34) {
        /*
            Method dump skipped, instruction units count: 2044
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
