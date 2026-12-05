package com.streamflixreborn.streamflix.providers;

import android.util.Base64;
import com.streamflixreborn.streamflix.models.Video;
import defpackage.bq1;
import defpackage.c11;
import defpackage.c24;
import defpackage.k24;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.u80;
import defpackage.v54;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.Cine24hProvider$getServers$2$1$1", f = "Cine24hProvider.kt", l = {186}, m = "invokeSuspend")
public final class Cine24hProvider$getServers$2$1$1 extends v54 implements rf1 {
    final /* synthetic */ c11 $el;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cine24hProvider$getServers$2$1$1(c11 c11Var, qj0<? super Cine24hProvider$getServers$2$1$1> qj0Var) {
        super(2, qj0Var);
        this.$el = c11Var;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new Cine24hProvider$getServers$2$1$1(this.$el, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super Video.Server> qj0Var) {
        return ((Cine24hProvider$getServers$2$1$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        String string;
        String str;
        String str2;
        String strD0;
        tk0 tk0Var = tk0.R;
        int i = this.label;
        try {
            if (i == 0) {
                o56.d(obj);
                c11 c11VarB0 = this.$el.b0("button");
                if (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null) {
                    string = "";
                } else {
                    c11 c11VarB1 = this.$el.b0(".nmopt");
                    String strD1 = c11VarB1 != null ? c11VarB1.d0() : null;
                    if (strD1 == null) {
                        strD1 = "";
                    }
                    string = c24.p0(k24.q(strD0, strD1, "", false)).toString();
                    if (string == null) {
                        string = "";
                    }
                }
                String strH = this.$el.h("data-src");
                xv1.c(strH);
                if (strH.length() > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(strH, 0);
                        xv1.e(bArrDecode, "decode(...)");
                        str = new String(bArrDecode, u80.a);
                    } catch (Exception unused) {
                        str = "";
                    }
                } else {
                    str = "";
                }
                if (!c24.J(str)) {
                    Cine24hProvider cine24hProvider = Cine24hProvider.INSTANCE;
                    this.L$0 = string;
                    this.label = 1;
                    Object iframeOptimized = cine24hProvider.getIframeOptimized(str, this);
                    if (iframeOptimized == tk0Var) {
                        return tk0Var;
                    }
                    str2 = string;
                    obj = iframeOptimized;
                }
                return null;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) this.L$0;
            o56.d(obj);
            String str3 = (String) obj;
            if (str3 != null) {
                bq1 bq1Var = new bq1();
                bq1Var.f(null, str3);
                String strQ = k24.q(bq1Var.c().d, "www.", "", false);
                return new Video.Server(str3, c24.i0(strQ, ".", strQ) + " (" + str2 + ")", str3);
            }
            return null;
        } catch (Exception unused2) {
            return null;
        }
    }
}
