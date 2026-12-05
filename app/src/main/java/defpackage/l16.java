package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class l16 implements ze0 {
    @Override // defpackage.ze0
    public Object a(Class cls) {
        gd3 gd3VarB = b(cls);
        if (gd3VarB == null) {
            return null;
        }
        return gd3VarB.get();
    }

    @Override // defpackage.ze0
    public Set d() {
        return (Set) c().get();
    }

    public abstract void e(ik3 ik3Var, Object obj);
}
