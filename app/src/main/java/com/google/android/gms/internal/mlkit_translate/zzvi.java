package com.google.android.gms.internal.mlkit_translate;

import android.content.Context;
import defpackage.ah2;
import defpackage.f51;
import defpackage.gd3;
import defpackage.n31;
import defpackage.pk4;
import defpackage.qk4;
import defpackage.ra3;
import defpackage.ul;
import defpackage.vj4;
import defpackage.xy;
import defpackage.y12;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzvi implements zzuq {
    private gd3 zza;
    private final gd3 zzb;
    private final zzus zzc;

    public zzvi(Context context, zzus zzusVar) {
        this.zzc = zzusVar;
        xy xyVar = xy.e;
        qk4.b(context);
        final ah2 ah2VarC = qk4.a().c(xyVar);
        if (xy.d.contains(new n31("json"))) {
            this.zza = new y12(new gd3() { // from class: com.google.android.gms.internal.mlkit_translate.zzvf
                @Override // defpackage.gd3
                public final Object get() {
                    return ((ah2) ah2VarC).M("FIREBASE_ML_SDK", new n31("json"), new vj4() { // from class: com.google.android.gms.internal.mlkit_translate.zzvh
                        @Override // defpackage.vj4
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.zzb = new y12(new gd3() { // from class: com.google.android.gms.internal.mlkit_translate.zzvg
            @Override // defpackage.gd3
            public final Object get() {
                return ((ah2) ah2VarC).M("FIREBASE_ML_SDK", new n31("proto"), new vj4() { // from class: com.google.android.gms.internal.mlkit_translate.zzve
                    @Override // defpackage.vj4
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    public static f51 zzb(zzus zzusVar, zzup zzupVar) {
        return new ul(null, zzupVar.zze(zzusVar.zza(), false), ra3.S);
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzuq
    public final void zza(zzup zzupVar) {
        if (this.zzc.zza() != 0) {
            ((pk4) this.zzb.get()).a(zzb(this.zzc, zzupVar));
            return;
        }
        gd3 gd3Var = this.zza;
        if (gd3Var != null) {
            ((pk4) gd3Var.get()).a(zzb(this.zzc, zzupVar));
        }
    }
}
