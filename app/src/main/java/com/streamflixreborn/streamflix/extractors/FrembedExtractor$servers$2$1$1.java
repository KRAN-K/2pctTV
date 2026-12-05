package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import defpackage.c24;
import defpackage.k24;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.tl3;
import defpackage.v54;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@rn0(c = "com.streamflixreborn.streamflix.extractors.FrembedExtractor$servers$2$1$1", f = "FrembedExtractor.kt", l = {160}, m = "invokeSuspend")
public final class FrembedExtractor$servers$2$1$1 extends v54 implements rf1 {
    final /* synthetic */ Video.Server $server;
    int label;
    final /* synthetic */ FrembedExtractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrembedExtractor$servers$2$1$1(Video.Server server, FrembedExtractor frembedExtractor, qj0<? super FrembedExtractor$servers$2$1$1> qj0Var) {
        super(2, qj0Var);
        this.$server = server;
        this.this$0 = frembedExtractor;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new FrembedExtractor$servers$2$1$1(this.$server, this.this$0, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super Video.Server> qj0Var) {
        return ((FrembedExtractor$servers$2$1$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0065 A[Catch: Exception -> 0x006b, TryCatch #1 {Exception -> 0x006b, blocks: (B:17:0x0047, B:19:0x0055, B:22:0x005c, B:24:0x0065, B:28:0x006e, B:30:0x00a6, B:14:0x0040), top: B:38:0x0040 }] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        FrembedExtractor$servers$2$1$1 frembedExtractor$servers$2$1$1;
        Exception exc;
        String strD;
        tk0 tk0Var = tk0.R;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                o56.d(obj);
                frembedExtractor$servers$2$1$1 = this;
                strD = ((tl3) obj).a.W.d("Location");
                if (strD != null && strD.length() != 0) {
                    if (k24.u(strD, "//", false)) {
                        strD = "https:".concat(strD);
                    }
                    String str = strD;
                    String name = frembedExtractor$servers$2$1$1.$server.getName();
                    String strF0 = c24.f0(name, " (", name);
                    String strI0 = c24.i0(strF0, ")", strF0);
                    String str2 = frembedExtractor$servers$2$1$1.this$0.getExtractorName(str) + " (" + strI0 + ")";
                    frembedExtractor$servers$2$1$1.$server.getName();
                    return Video.Server.copy$default(frembedExtractor$servers$2$1$1.$server, null, str2, str, 1, null);
                }
                frembedExtractor$servers$2$1$1.$server.getName();
                return frembedExtractor$servers$2$1$1.$server;
            } catch (Exception e) {
                exc = e;
                frembedExtractor$servers$2$1$1 = this;
                frembedExtractor$servers$2$1$1.$server.getName();
                exc.getMessage();
                return frembedExtractor$servers$2$1$1.$server;
            }
        }
        o56.d(obj);
        try {
            this.$server.getName();
            this.$server.getSrc();
            FrembedExtractor.Service service = this.this$0.service;
            String src = this.$server.getSrc();
            this.label = 1;
            frembedExtractor$servers$2$1$1 = this;
            try {
                obj = FrembedExtractor.Service.DefaultImpls.getStreamLinks$default(service, src, null, frembedExtractor$servers$2$1$1, 2, null);
                if (obj == tk0Var) {
                    return tk0Var;
                }
                strD = ((tl3) obj).a.W.d("Location");
                if (strD != null) {
                    if (k24.u(strD, "//", false)) {
                        strD = "https:".concat(strD);
                    }
                    String str3 = strD;
                    String name2 = frembedExtractor$servers$2$1$1.$server.getName();
                    String strF1 = c24.f0(name2, " (", name2);
                    String strI1 = c24.i0(strF1, ")", strF1);
                    String str4 = frembedExtractor$servers$2$1$1.this$0.getExtractorName(str3) + " (" + strI1 + ")";
                    frembedExtractor$servers$2$1$1.$server.getName();
                    return Video.Server.copy$default(frembedExtractor$servers$2$1$1.$server, null, str4, str3, 1, null);
                }
                frembedExtractor$servers$2$1$1.$server.getName();
                return frembedExtractor$servers$2$1$1.$server;
            } catch (Exception e2) {
                e = e2;
                exc = e;
                frembedExtractor$servers$2$1$1.$server.getName();
                exc.getMessage();
                return frembedExtractor$servers$2$1$1.$server;
            }
        } catch (Exception e3) {
            e = e3;
            frembedExtractor$servers$2$1$1 = this;
        }
    }
}
