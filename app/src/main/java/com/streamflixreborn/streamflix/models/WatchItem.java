package com.streamflixreborn.streamflix.models;

import defpackage.cd2;
import defpackage.t00;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public interface WatchItem {

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class WatchHistory {
        private final long durationMillis;
        private final long lastEngagementTimeUtcMillis;
        private final long lastPlaybackPositionMillis;

        public WatchHistory(long j, long j2, long j3) {
            this.lastEngagementTimeUtcMillis = j;
            this.lastPlaybackPositionMillis = j2;
            this.durationMillis = j3;
        }

        public static /* synthetic */ WatchHistory copy$default(WatchHistory watchHistory, long j, long j2, long j3, int i, Object obj) {
            if ((i & 1) != 0) {
                j = watchHistory.lastEngagementTimeUtcMillis;
            }
            long j4 = j;
            if ((i & 2) != 0) {
                j2 = watchHistory.lastPlaybackPositionMillis;
            }
            long j5 = j2;
            if ((i & 4) != 0) {
                j3 = watchHistory.durationMillis;
            }
            return watchHistory.copy(j4, j5, j3);
        }

        public final long component1() {
            return this.lastEngagementTimeUtcMillis;
        }

        public final long component2() {
            return this.lastPlaybackPositionMillis;
        }

        public final long component3() {
            return this.durationMillis;
        }

        public final WatchHistory copy(long j, long j2, long j3) {
            return new WatchHistory(j, j2, j3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WatchHistory)) {
                return false;
            }
            WatchHistory watchHistory = (WatchHistory) obj;
            return this.lastEngagementTimeUtcMillis == watchHistory.lastEngagementTimeUtcMillis && this.lastPlaybackPositionMillis == watchHistory.lastPlaybackPositionMillis && this.durationMillis == watchHistory.durationMillis;
        }

        public final long getDurationMillis() {
            return this.durationMillis;
        }

        public final long getLastEngagementTimeUtcMillis() {
            return this.lastEngagementTimeUtcMillis;
        }

        public final long getLastPlaybackPositionMillis() {
            return this.lastPlaybackPositionMillis;
        }

        public int hashCode() {
            return Long.hashCode(this.durationMillis) + cd2.h(this.lastPlaybackPositionMillis, Long.hashCode(this.lastEngagementTimeUtcMillis) * 31, 31);
        }

        public String toString() {
            long j = this.lastEngagementTimeUtcMillis;
            long j2 = this.lastPlaybackPositionMillis;
            long j3 = this.durationMillis;
            StringBuilder sbR = t00.r("WatchHistory(lastEngagementTimeUtcMillis=", j, ", lastPlaybackPositionMillis=");
            sbR.append(j2);
            sbR.append(", durationMillis=");
            sbR.append(j3);
            sbR.append(")");
            return sbR.toString();
        }
    }

    WatchHistory getWatchHistory();

    Calendar getWatchedDate();

    boolean isWatched();

    void setWatchHistory(WatchHistory watchHistory);

    void setWatched(boolean z);

    void setWatchedDate(Calendar calendar);
}
