package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface cj2 {
    void addDrmEventListener(Handler handler, ry0 ry0Var);

    void addEventListener(Handler handler, gj2 gj2Var);

    default boolean canUpdateMediaItem(tc2 tc2Var) {
        return false;
    }

    jd2 createPeriod(aj2 aj2Var, p9 p9Var, long j);

    void disable(bj2 bj2Var);

    void enable(bj2 bj2Var);

    default qb4 getInitialTimeline() {
        return null;
    }

    tc2 getMediaItem();

    default boolean isSingleWindow() {
        return true;
    }

    void maybeThrowSourceInfoRefreshError();

    void prepareSource(bj2 bj2Var, pj4 pj4Var, c73 c73Var);

    void releasePeriod(jd2 jd2Var);

    void releaseSource(bj2 bj2Var);

    void removeDrmEventListener(ry0 ry0Var);

    void removeEventListener(gj2 gj2Var);

    default void updateMediaItem(tc2 tc2Var) {
    }
}
