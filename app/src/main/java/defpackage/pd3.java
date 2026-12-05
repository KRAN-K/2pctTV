package defpackage;

import com.streamflixreborn.streamflix.providers.Provider;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pd3 extends v54 implements rf1 {
    public or3 R;
    public Provider S;
    public AtomicInteger T;
    public Object U;
    public String V;
    public Integer W;
    public Integer X;
    public Map Y;
    public Integer Z;
    public m63 a0;
    public int b0;
    public int c0;
    public boolean d0;
    public int e0;
    public final /* synthetic */ rr3 f0;
    public final /* synthetic */ int g0;
    public final /* synthetic */ Provider h0;
    public final /* synthetic */ AtomicInteger i0;
    public final /* synthetic */ String j0;
    public final /* synthetic */ String k0;
    public final /* synthetic */ boolean l0;
    public final /* synthetic */ Integer m0;
    public final /* synthetic */ Integer n0;
    public final /* synthetic */ Map o0;
    public final /* synthetic */ Integer p0;
    public final /* synthetic */ m63 q0;
    public final /* synthetic */ int r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd3(rr3 rr3Var, int i, Provider provider, AtomicInteger atomicInteger, String str, String str2, boolean z, Integer num, Integer num2, Map map, Integer num3, m63 m63Var, int i2, qj0 qj0Var) {
        super(2, qj0Var);
        this.f0 = rr3Var;
        this.g0 = i;
        this.h0 = provider;
        this.i0 = atomicInteger;
        this.j0 = str;
        this.k0 = str2;
        this.l0 = z;
        this.m0 = num;
        this.n0 = num2;
        this.o0 = map;
        this.p0 = num3;
        this.q0 = m63Var;
        this.r0 = i2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new pd3(this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((pd3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0101  */
    /* JADX WARN: Code duplicated, block: B:36:0x0103  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0124, code lost:
    
        if (defpackage.l46.g(r3, r6, r26) == r0) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
