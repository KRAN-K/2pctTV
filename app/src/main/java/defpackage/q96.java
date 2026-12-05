package defpackage;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q96 implements fm3 {
    public final Status R;
    public final bg S;
    public final String T;
    public final String U;
    public final boolean V;

    public q96(Status status, bg bgVar, String str, String str2, boolean z) {
        this.R = status;
        this.S = bgVar;
        this.T = str;
        this.U = str2;
        this.V = z;
    }

    @Override // defpackage.fm3
    public final Status getStatus() {
        return this.R;
    }
}
