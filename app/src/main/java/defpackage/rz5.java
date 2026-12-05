package defpackage;

import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rz5 implements uz5 {
    public final /* synthetic */ iv3 a;

    public rz5(iv3 iv3Var) {
        this.a = iv3Var;
    }

    @Override // defpackage.uz5
    public final k65 zza(Class cls) throws GeneralSecurityException {
        try {
            return new k65(this.a, cls);
        } catch (IllegalArgumentException e) {
            throw new GeneralSecurityException("Primitive type not supported", e);
        }
    }

    @Override // defpackage.uz5
    public final k65 zzb() {
        iv3 iv3Var = this.a;
        return new k65(iv3Var, (Class) iv3Var.c);
    }

    @Override // defpackage.uz5
    public final Class zzc() {
        return this.a.getClass();
    }

    @Override // defpackage.uz5
    public final Class zzd() {
        return null;
    }

    @Override // defpackage.uz5
    public final Set zze() {
        return ((Map) this.a.b).keySet();
    }
}
