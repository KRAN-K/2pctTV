package defpackage;

import android.app.job.JobParameters;
import android.net.Network;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class v74 {
    public static Network a(JobParameters jobParameters) {
        return jobParameters.getNetwork();
    }
}
