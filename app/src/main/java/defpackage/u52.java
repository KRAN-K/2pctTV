package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface u52 {
    void onLoadCanceled(x52 x52Var, long j, long j2, boolean z);

    void onLoadCompleted(x52 x52Var, long j, long j2);

    v52 onLoadError(x52 x52Var, long j, long j2, IOException iOException, int i);
}
