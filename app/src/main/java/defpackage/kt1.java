package defpackage;

import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class kt1 extends ut1 implements st {
    @Override // defpackage.ut1
    public final mt1 d() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.st
    public final Object e(AdMediaInfo adMediaInfo, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ut1
    /* JADX INFO: renamed from: h */
    public final mt1 values() {
        cj3 cj3Var = ((cj3) this).Y;
        wt1 wt1Var = cj3Var.S;
        if (wt1Var != null) {
            return wt1Var;
        }
        gj3 gj3VarC = cj3Var.c();
        cj3Var.S = gj3VarC;
        return gj3VarC;
    }

    @Override // defpackage.ut1, java.util.Map
    public final Collection values() {
        cj3 cj3Var = ((cj3) this).Y;
        wt1 wt1Var = cj3Var.S;
        if (wt1Var != null) {
            return wt1Var;
        }
        gj3 gj3VarC = cj3Var.c();
        cj3Var.S = gj3VarC;
        return gj3VarC;
    }
}
