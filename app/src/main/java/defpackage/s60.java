package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.DetailActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.ServerGateActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s60 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public int T;
    public Object U;
    public Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s60(int i, qj0 qj0Var, List list) {
        super(2, qj0Var);
        this.R = 4;
        this.W = list;
        this.T = i;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                s60 s60Var = new s60((CategoryActivity) this.V, this.T, (p60) this.W, qj0Var, 0);
                s60Var.U = obj;
                return s60Var;
            case 1:
                return new s60((jb1[]) this.U, this.T, (AtomicInteger) this.V, (mx) this.W, qj0Var);
            case 2:
                return new s60((DetailActivity) this.V, this.T, (String) this.W, qj0Var, 2);
            case 3:
                s60 s60Var2 = new s60((DetailActivity) this.V, this.T, (String) this.W, qj0Var, 3);
                s60Var2.U = obj;
                return s60Var2;
            case 4:
                s60 s60Var3 = new s60(this.T, qj0Var, (List) this.W);
                s60Var3.U = obj;
                return s60Var3;
            case 5:
                s60 s60Var4 = new s60((LinkedHashSet) this.V, (Context) this.W, this.T, qj0Var, 5);
                s60Var4.U = obj;
                return s60Var4;
            case 6:
                return new s60((PlayerActivity) this.V, (b34) this.W, qj0Var, 6);
            case 7:
                return new s60((PlayerActivity) this.U, (MovieInfo) this.V, this.T, (StreamSource) this.W, qj0Var);
            case 8:
                return new s60((bf1) this.U, (TextView) this.V, (PlayerActivity) this.W, this.S, this.T, qj0Var);
            case 9:
                s60 s60Var5 = new s60((PlayerActivity) this.V, (MovieInfo) this.W, this.T, qj0Var, 9);
                s60Var5.U = obj;
                return s60Var5;
            case 10:
                s60 s60Var6 = new s60((ServerGateActivity) this.V, (String) this.W, qj0Var, 10);
                s60Var6.U = obj;
                return s60Var6;
            case 11:
                s60 s60Var7 = new s60(this.T, (String) this.W, qj0Var);
                s60Var7.U = obj;
                return s60Var7;
            case 12:
                s60 s60Var8 = new s60((TvHomeActivity) this.U, (fm4) this.V, (String) this.W, qj0Var);
                s60Var8.T = ((Number) obj).intValue();
                return s60Var8;
            default:
                s60 s60Var9 = new s60(this.T, (String) this.V, (yh3) this.W, qj0Var);
                s60Var9.U = obj;
                return s60Var9;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((s60) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((s60) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 2:
                return ((s60) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 3:
                return ((s60) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 4:
                return ((s60) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 5:
                return ((s60) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 6:
                return ((s60) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 7:
                return ((s60) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 8:
                s60 s60Var = (s60) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var = pu4.a;
                s60Var.invokeSuspend(pu4Var);
                return pu4Var;
            case 9:
                return ((s60) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 10:
                return ((s60) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 11:
                return ((s60) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 12:
                return ((s60) create(Integer.valueOf(((Number) obj).intValue()), (qj0) obj2)).invokeSuspend(pu4.a);
            default:
                return ((s60) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01cb A[LOOP:2: B:101:0x01c5->B:103:0x01cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x0201  */
    /* JADX WARN: Code duplicated, block: B:115:0x0242 A[LOOP:1: B:113:0x023c->B:115:0x0242, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:170:0x033f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0344  */
    /* JADX WARN: Code duplicated, block: B:174:0x0347  */
    /* JADX WARN: Code duplicated, block: B:179:0x0383  */
    /* JADX WARN: Code duplicated, block: B:254:0x04e2 A[Catch: all -> 0x054e, TryCatch #7 {all -> 0x054e, blocks: (B:225:0x045a, B:285:0x057e, B:287:0x0588, B:288:0x0595, B:290:0x05b5, B:294:0x05bc, B:230:0x046e, B:252:0x04d1, B:254:0x04e2, B:255:0x04ef, B:257:0x04fe, B:259:0x0513, B:231:0x0474, B:240:0x049e, B:242:0x04a5, B:244:0x04ae, B:249:0x04b7, B:256:0x04fc, B:260:0x051a, B:262:0x0520, B:264:0x0535, B:265:0x0538, B:267:0x053c, B:272:0x0548, B:274:0x054c, B:277:0x055a, B:282:0x0563, B:289:0x05b3, B:295:0x05e6, B:297:0x05ea, B:300:0x05ef, B:302:0x05f3, B:303:0x060a, B:305:0x060e, B:307:0x0629, B:308:0x062b, B:309:0x0631, B:311:0x0638, B:315:0x0645, B:316:0x0653, B:234:0x047e), top: B:497:0x044c }] */
    /* JADX WARN: Code duplicated, block: B:259:0x0513 A[Catch: all -> 0x054e, TryCatch #7 {all -> 0x054e, blocks: (B:225:0x045a, B:285:0x057e, B:287:0x0588, B:288:0x0595, B:290:0x05b5, B:294:0x05bc, B:230:0x046e, B:252:0x04d1, B:254:0x04e2, B:255:0x04ef, B:257:0x04fe, B:259:0x0513, B:231:0x0474, B:240:0x049e, B:242:0x04a5, B:244:0x04ae, B:249:0x04b7, B:256:0x04fc, B:260:0x051a, B:262:0x0520, B:264:0x0535, B:265:0x0538, B:267:0x053c, B:272:0x0548, B:274:0x054c, B:277:0x055a, B:282:0x0563, B:289:0x05b3, B:295:0x05e6, B:297:0x05ea, B:300:0x05ef, B:302:0x05f3, B:303:0x060a, B:305:0x060e, B:307:0x0629, B:308:0x062b, B:309:0x0631, B:311:0x0638, B:315:0x0645, B:316:0x0653, B:234:0x047e), top: B:497:0x044c }] */
    /* JADX WARN: Code duplicated, block: B:292:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:293:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:501:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:503:0x01ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:533:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:534:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0184  */
    /* JADX WARN: Code duplicated, block: B:95:0x0198  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b5  */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0384, code lost:
    
        if (r0 == r7) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0579, code lost:
    
        if (r3 == r15) goto L284;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:109:0x0201, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [androidx.recyclerview.widget.LinearLayoutManager] */
    /* JADX WARN: Type inference failed for: r16v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:351:0x06fc -> B:341:0x06d2). Please report as a decompilation issue!!! */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 2460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s60.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s60(int i, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 11;
        this.T = i;
        this.W = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s60(int i, String str, yh3 yh3Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 13;
        this.T = i;
        this.V = str;
        this.W = yh3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s60(zc zcVar, int i, Object obj, qj0 qj0Var, int i2) {
        super(2, qj0Var);
        this.R = i2;
        this.V = zcVar;
        this.T = i;
        this.W = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s60(zc zcVar, Object obj, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.V = zcVar;
        this.W = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s60(bf1 bf1Var, TextView textView, PlayerActivity playerActivity, int i, int i2, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 8;
        this.U = bf1Var;
        this.V = textView;
        this.W = playerActivity;
        this.S = i;
        this.T = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s60(Object obj, Object obj2, int i, qj0 qj0Var, int i2) {
        super(2, qj0Var);
        this.R = i2;
        this.V = obj;
        this.W = obj2;
        this.T = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s60(TvHomeActivity tvHomeActivity, fm4 fm4Var, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 12;
        this.U = tvHomeActivity;
        this.V = fm4Var;
        this.W = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s60(PlayerActivity playerActivity, MovieInfo movieInfo, int i, StreamSource streamSource, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 7;
        this.U = playerActivity;
        this.V = movieInfo;
        this.T = i;
        this.W = streamSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s60(jb1[] jb1VarArr, int i, AtomicInteger atomicInteger, mx mxVar, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 1;
        this.U = jb1VarArr;
        this.T = i;
        this.V = atomicInteger;
        this.W = mxVar;
    }
}
