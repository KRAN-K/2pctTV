package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class te6 implements td6 {
    public final y12 a;
    public final ld6 b;

    public te6(Context context, ld6 ld6Var) {
        this.b = ld6Var;
        xy xyVar = xy.e;
        qk4.b(context);
        final ah2 ah2VarC = qk4.a().c(xyVar);
        if (xy.d.contains(new n31("json"))) {
            final int i = 0;
            new y12(new gd3() { // from class: pe6
                @Override // defpackage.gd3
                public final Object get() {
                    switch (i) {
                        case 0:
                            return ah2VarC.M("FIREBASE_ML_SDK", new n31("json"), new n34());
                        default:
                            return ah2VarC.M("FIREBASE_ML_SDK", new n31("proto"), new t14(16));
                    }
                }
            });
        }
        final int i2 = 1;
        this.a = new y12(new gd3() { // from class: pe6
            @Override // defpackage.gd3
            public final Object get() {
                switch (i2) {
                    case 0:
                        return ah2VarC.M("FIREBASE_ML_SDK", new n31("json"), new n34());
                    default:
                        return ah2VarC.M("FIREBASE_ML_SDK", new n31("proto"), new t14(16));
                }
            }
        });
    }

    @Override // defpackage.td6
    public final void a(v06 v06Var) {
        ld6 ld6Var = this.b;
        ld6Var.getClass();
        pk4 pk4Var = (pk4) this.a.get();
        ld6Var.getClass();
        mv5 mv5Var = mv5.a0;
        jl2 jl2Var = (jl2) v06Var.S;
        ((db6) v06Var.T).i = false;
        db6 db6Var = (db6) v06Var.T;
        db6Var.g = Boolean.FALSE;
        jl2Var.a = new fb6(db6Var);
        try {
            df6.z();
            i36 i36Var = new i36(jl2Var);
            l65 l65Var = new l65(1);
            mv5Var.configure(l65Var);
            HashMap map = new HashMap((HashMap) l65Var.S);
            HashMap map2 = new HashMap((HashMap) l65Var.T);
            tg5 tg5Var = (tg5) l65Var.U;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                xg5 xg5Var = new xg5(byteArrayOutputStream, map, map2, tg5Var);
                at2 at2Var = (at2) map.get(i36.class);
                if (at2Var == null) {
                    throw new o31("No encoder for ".concat(String.valueOf(i36.class)));
                }
                at2Var.encode(i36Var, xg5Var);
                pk4Var.a(new ul(null, byteArrayOutputStream.toByteArray(), ra3.S));
            } catch (IOException unused) {
            }
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
