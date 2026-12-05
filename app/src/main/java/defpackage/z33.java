package defpackage;

import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z33 extends v54 implements rf1 {
    public long R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ v54 U;
    public final /* synthetic */ MovieInfo V;
    public final /* synthetic */ int W;
    public final /* synthetic */ PlayerActivity X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ u02 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z33(rf1 rf1Var, MovieInfo movieInfo, int i, PlayerActivity playerActivity, String str, bf1 bf1Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = (v54) rf1Var;
        this.V = movieInfo;
        this.W = i;
        this.X = playerActivity;
        this.Y = str;
        this.Z = (u02) bf1Var;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [rf1, v54] */
    /* JADX WARN: Type inference failed for: r6v0, types: [bf1, u02] */
    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        z33 z33Var = new z33(this.U, this.V, this.W, this.X, this.Y, this.Z, qj0Var);
        z33Var.T = obj;
        return z33Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((z33) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        if (defpackage.l46.g(r13, r3, r12) == r1) goto L29;
     */
    /* JADX WARN: Type inference failed for: r10v0, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r13v3, types: [rf1, v54] */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            tk0 r1 = defpackage.tk0.R
            int r0 = r12.S
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L21
            if (r0 == r3) goto L18
            if (r0 != r2) goto L10
            defpackage.o56.d(r13)
            goto L6b
        L10:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L18:
            long r3 = r12.R
            defpackage.o56.d(r13)     // Catch: java.lang.Throwable -> L1e
            goto L3c
        L1e:
            r0 = move-exception
            r13 = r0
            goto L43
        L21:
            defpackage.o56.d(r13)
            java.lang.Object r13 = r12.T
            sk0 r13 = (defpackage.sk0) r13
            long r4 = android.os.SystemClock.elapsedRealtime()
            v54 r13 = r12.U
            org.clipbox.player.scraper.MovieInfo r0 = r12.V
            r12.R = r4     // Catch: java.lang.Throwable -> L40
            r12.S = r3     // Catch: java.lang.Throwable -> L40
            java.lang.Object r13 = r13.invoke(r0, r12)     // Catch: java.lang.Throwable -> L40
            if (r13 != r1) goto L3b
            goto L6a
        L3b:
            r3 = r4
        L3c:
            org.clipbox.player.scraper.StreamSource r13 = (org.clipbox.player.scraper.StreamSource) r13     // Catch: java.lang.Throwable -> L1e
        L3e:
            r8 = r3
            goto L48
        L40:
            r0 = move-exception
            r13 = r0
            r3 = r4
        L43:
            dm3 r13 = defpackage.o56.a(r13)
            goto L3e
        L48:
            boolean r0 = r13 instanceof defpackage.dm3
            if (r0 == 0) goto L4d
            r13 = 0
        L4d:
            r7 = r13
            org.clipbox.player.scraper.StreamSource r7 = (org.clipbox.player.scraper.StreamSource) r7
            yr0 r13 = defpackage.jw0.a
            vj1 r13 = defpackage.r72.a
            i23 r3 = new i23
            u02 r10 = r12.Z
            r11 = 0
            int r4 = r12.W
            org.clipbox.player.ui.PlayerActivity r5 = r12.X
            java.lang.String r6 = r12.Y
            r3.<init>(r4, r5, r6, r7, r8, r10, r11)
            r12.S = r2
            java.lang.Object r13 = defpackage.l46.g(r13, r3, r12)
            if (r13 != r1) goto L6b
        L6a:
            return r1
        L6b:
            pu4 r13 = defpackage.pu4.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z33.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
