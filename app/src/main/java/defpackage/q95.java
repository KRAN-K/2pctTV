package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q95 extends h85 implements e95 {
    public final /* synthetic */ int f;
    public final /* synthetic */ i94 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q95(int i, i94 i94Var) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", 0);
        this.f = i;
        this.g = i94Var;
    }

    @Override // defpackage.e95
    public void T(Status status, km2 km2Var) {
        switch (this.f) {
            case 0:
                o86.a(status, km2Var, this.g);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.e95
    public void U(Status status, mm2 mm2Var) {
        switch (this.f) {
            case 1:
                o86.a(status, mm2Var, this.g);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.h85
    public final boolean z0(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            Status status = (Status) p85.a(parcel, Status.CREATOR);
            km2 km2Var = (km2) p85.a(parcel, km2.CREATOR);
            p85.b(parcel);
            T(status, km2Var);
            return true;
        }
        if (i == 2) {
            Status status2 = (Status) p85.a(parcel, Status.CREATOR);
            mm2 mm2Var = (mm2) p85.a(parcel, mm2.CREATOR);
            p85.b(parcel);
            U(status2, mm2Var);
            return true;
        }
        if (i == 3) {
            p85.b(parcel);
            throw new UnsupportedOperationException();
        }
        if (i != 4) {
            return false;
        }
        p85.b(parcel);
        throw new UnsupportedOperationException();
    }
}
