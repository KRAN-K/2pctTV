package defpackage;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class nc extends Exception {
    public final Status R;

    /* JADX WARN: Illegal instructions before constructor call */
    public nc(Status status) {
        int i = status.R;
        String str = status.S;
        super(t00.l(i, ": ", str == null ? "" : str));
        this.R = status;
    }
}
