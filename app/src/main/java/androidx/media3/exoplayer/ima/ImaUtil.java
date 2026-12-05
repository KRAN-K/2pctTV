package androidx.media3.exoplayer.ima;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdPodInfo;
import com.google.ads.interactivemedia.v3.api.AdsLoader;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.api.FriendlyObstruction;
import com.google.ads.interactivemedia.v3.api.FriendlyObstructionPurpose;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.api.UiElement;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import defpackage.c7;
import defpackage.d7;
import defpackage.hx0;
import defpackage.in0;
import defpackage.lw4;
import defpackage.nb4;
import defpackage.pb4;
import defpackage.q86;
import defpackage.qb4;
import defpackage.r26;
import defpackage.r66;
import defpackage.st1;
import defpackage.tc2;
import defpackage.ut1;
import defpackage.w7;
import defpackage.zm0;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class ImaUtil {
    public static final int BITRATE_UNSET = -1;
    public static final int TIMEOUT_UNSET = -1;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Configuration {
        public final List<String> adMediaMimeTypes;
        public final long adPreloadTimeoutMs;
        public final Set<UiElement> adUiElements;
        public final AdErrorEvent.AdErrorListener applicationAdErrorListener;
        public final AdEvent.AdEventListener applicationAdEventListener;
        public final VideoAdPlayer.VideoAdPlayerCallback applicationVideoAdPlayerCallback;
        public final Collection<CompanionAdSlot> companionAdSlots;
        public final boolean debugModeEnabled;
        public final Boolean enableContinuousPlayback;
        public final boolean focusSkipButtonWhenAvailable;
        public final ImaSdkSettings imaSdkSettings;
        public final int mediaBitrate;
        public final int mediaLoadTimeoutMs;
        public final boolean playAdBeforeStartPosition;
        public final int vastLoadTimeoutMs;

        public Configuration(long j, int i, int i2, boolean z, boolean z2, int i3, Boolean bool, List<String> list, Set<UiElement> set, Collection<CompanionAdSlot> collection, AdErrorEvent.AdErrorListener adErrorListener, AdEvent.AdEventListener adEventListener, VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback, ImaSdkSettings imaSdkSettings, boolean z3) {
            this.adPreloadTimeoutMs = j;
            this.vastLoadTimeoutMs = i;
            this.mediaLoadTimeoutMs = i2;
            this.focusSkipButtonWhenAvailable = z;
            this.playAdBeforeStartPosition = z2;
            this.mediaBitrate = i3;
            this.enableContinuousPlayback = bool;
            this.adMediaMimeTypes = list;
            this.adUiElements = set;
            this.companionAdSlots = collection;
            this.applicationAdErrorListener = adErrorListener;
            this.applicationAdEventListener = adEventListener;
            this.applicationVideoAdPlayerCallback = videoAdPlayerCallback;
            this.imaSdkSettings = imaSdkSettings;
            this.debugModeEnabled = z3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface ImaFactory {
        AdDisplayContainer createAdDisplayContainer(ViewGroup viewGroup, VideoAdPlayer videoAdPlayer);

        AdsLoader createAdsLoader(Context context, ImaSdkSettings imaSdkSettings, AdDisplayContainer adDisplayContainer);

        AdsRenderingSettings createAdsRenderingSettings();

        AdsRequest createAdsRequest();

        AdDisplayContainer createAudioAdDisplayContainer(Context context, VideoAdPlayer videoAdPlayer);

        FriendlyObstruction createFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str);

        ImaSdkSettings createImaSdkSettings();
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class ServerSideAdInsertionConfiguration {
        public final w7 adViewProvider;
        public final AdErrorEvent.AdErrorListener applicationAdErrorListener;
        public final AdEvent.AdEventListener applicationAdEventListener;
        public final st1 companionAdSlots;
        public final boolean debugModeEnabled;
        public final boolean focusSkipButtonWhenAvailable;
        public final ImaSdkSettings imaSdkSettings;
        public final ImaServerSideAdInsertionMediaSource.StreamEventListener streamEventListener;

        public ServerSideAdInsertionConfiguration(w7 w7Var, ImaSdkSettings imaSdkSettings, ImaServerSideAdInsertionMediaSource.StreamEventListener streamEventListener, AdEvent.AdEventListener adEventListener, AdErrorEvent.AdErrorListener adErrorListener, List<CompanionAdSlot> list, boolean z, boolean z2) {
            this.imaSdkSettings = imaSdkSettings;
            this.adViewProvider = w7Var;
            this.streamEventListener = streamEventListener;
            this.applicationAdEventListener = adEventListener;
            this.applicationAdErrorListener = adErrorListener;
            this.companionAdSlots = st1.m(list);
            this.focusSkipButtonWhenAvailable = z;
            this.debugModeEnabled = z2;
        }
    }

    private ImaUtil() {
    }

    public static d7 addLiveAdBreak(long j, long j2, int i, long j3, int i2, d7 d7Var) {
        d7 d7VarN = d7Var;
        r26.c(i > 0);
        long jF = r66.f(j, -1, d7VarN);
        int iD = d7VarN.d(jF, -9223372036854775807L);
        if (iD == -1) {
            long[] jArrUpdateAdDurationAndPropagate = updateAdDurationAndPropagate(new long[i2 - (i - 1)], 0, j2, j3);
            d7 d7VarA = r66.a(d7VarN, j, lw4.c0(jArrUpdateAdDurationAndPropagate), jArrUpdateAdDurationAndPropagate);
            int iD2 = d7VarA.d(jF, -9223372036854775807L);
            return iD2 != -1 ? d7VarA.j(iD2, 0, tc2.c(Uri.EMPTY)).n(iD2, i2) : d7VarA;
        }
        c7 c7VarB = d7VarN.b(iD);
        long[] jArr = c7VarB.g;
        int i3 = c7VarB.b;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i3);
        int nextUnavailableAdIndex = getNextUnavailableAdIndex(c7VarB);
        if (c7VarB.c < i2 || nextUnavailableAdIndex == i3) {
            int i4 = nextUnavailableAdIndex + 1;
            int iMax = Math.max(i2, i4);
            d7VarN = d7VarN.g(iD, iMax).n(iD, iMax);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, iMax);
            jArrCopyOf[nextUnavailableAdIndex] = j3;
            Arrays.fill(jArrCopyOf, i4, iMax, 0L);
        }
        long[] jArr2 = jArrCopyOf;
        updateAdDurationAndPropagate(jArr2, nextUnavailableAdIndex, j2, Math.max(j2, jArr2[nextUnavailableAdIndex]));
        return d7VarN.h(jArr2, iD).j(iD, nextUnavailableAdIndex, tc2.c(Uri.EMPTY)).k(iD, lw4.c0(jArr2));
    }

    public static d7 expandAdGroupPlaceholder(int i, long j, int i2, long j2, int i3, d7 d7Var) {
        r26.c(i2 < i3);
        long[] jArrUpdateAdDurationAndPropagate = updateAdDurationAndPropagate(new long[i3], i2, j2, j);
        return d7Var.g(i, jArrUpdateAdDurationAndPropagate.length).h(jArrUpdateAdDurationAndPropagate, i);
    }

    public static Pair<Integer, Integer> getAdGroupAndIndexInLiveMultiPeriodTimeline(int i, d7 d7Var, qb4 qb4Var) {
        int i2 = 0;
        pb4 window = qb4Var.getWindow(0, new pb4());
        r26.c(window.a());
        nb4 nb4Var = new nb4();
        qb4Var.getPeriod(i, nb4Var, true);
        long windowStartTimeUs = getWindowStartTimeUs(window.f, window.p) + nb4Var.e;
        int iD = d7Var.d(windowStartTimeUs, -9223372036854775807L);
        if (iD != -1) {
            c7 c7VarB = d7Var.b(iD);
            while (true) {
                int[] iArr = c7VarB.f;
                if (i2 >= iArr.length) {
                    break;
                }
                int i3 = iArr[i2];
                if (i3 == 1 || i3 == 0) {
                    return new Pair<>(Integer.valueOf(iD), Integer.valueOf(i2));
                }
                i2++;
            }
        }
        throw new IllegalStateException(String.format("No unplayed ad group found before or at the start time us %d of the period with index %d", Long.valueOf(windowStartTimeUs), Integer.valueOf(i)));
    }

    public static Pair<Integer, Integer> getAdGroupAndIndexInVodMultiPeriodTimeline(int i, d7 d7Var, qb4 qb4Var) {
        int i2 = 0;
        pb4 window = qb4Var.getWindow(0, new pb4());
        boolean z = true;
        r26.c(qb4Var.getWindowCount() == 1);
        long windowStartTimeUs = window.a() ? getWindowStartTimeUs(window.f, window.p) - window.p : 0L;
        nb4 nb4Var = new nb4();
        int i3 = d7Var.e;
        int i4 = 0;
        while (i3 < d7Var.b) {
            c7 c7VarB = d7Var.b(i3);
            long jC0 = lw4.c0(c7VarB.g);
            int i5 = i2;
            int i6 = i3;
            int i7 = i4;
            long j = 0;
            while (i4 < Math.min(qb4Var.getPeriodCount(), i + 1)) {
                qb4Var.getPeriod(i4, nb4Var, z);
                long j2 = c7VarB.a;
                if (windowStartTimeUs >= j2) {
                    long j3 = nb4Var.d;
                    if (windowStartTimeUs + j + j3 > j2 + jC0) {
                        windowStartTimeUs = Math.min(j, c7VarB.h) + windowStartTimeUs;
                        break;
                    }
                    if (i4 == i) {
                        return new Pair<>(Integer.valueOf(i6), Integer.valueOf(i5));
                    }
                    j += j3;
                    i5++;
                } else {
                    windowStartTimeUs += nb4Var.d;
                }
                i7++;
                i4++;
                z = true;
            }
            i3 = i6 + 1;
            i4 = i7;
            i2 = 0;
            z = true;
        }
        throw new IllegalStateException();
    }

    public static long getAdGroupDurationUsForLiveAdPeriodIndex(qb4 qb4Var, AdPodInfo adPodInfo, int i, pb4 pb4Var, nb4 nb4Var) {
        long j;
        qb4Var.getPeriod(i, nb4Var);
        qb4Var.getWindow(nb4Var.c, pb4Var);
        r26.c(pb4Var.a());
        int adPosition = adPodInfo.getAdPosition() - 1;
        int i2 = i - adPosition;
        int totalAds = ((adPodInfo.getTotalAds() - adPosition) - 1) + i;
        if (pb4Var.n > i2 || totalAds >= pb4Var.o) {
            j = -9223372036854775807L;
            break;
        }
        nb4 nb4Var2 = new nb4();
        j = 0;
        while (i2 <= totalAds) {
            long j2 = qb4Var.getPeriod(i2, nb4Var2).d;
            if (j2 == -9223372036854775807L) {
                j = -9223372036854775807L;
                break;
            }
            j += j2;
            i2++;
        }
        return j != -9223372036854775807L ? j : secToUsRounded(adPodInfo.getMaxDuration());
    }

    public static long[] getAdGroupTimesUsForCuePoints(List<Float> list) {
        if (list.isEmpty()) {
            return new long[]{0};
        }
        int size = list.size();
        long[] jArr = new long[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            double dFloatValue = list.get(i2).floatValue();
            if (dFloatValue == -1.0d) {
                jArr[size - 1] = Long.MIN_VALUE;
            } else {
                jArr[i] = Math.round(dFloatValue * 1000000.0d);
                i++;
            }
        }
        Arrays.sort(jArr, 0, i);
        return jArr;
    }

    public static AdsRequest getAdsRequestForAdTagDataSpec(ImaFactory imaFactory, in0 in0Var) throws IOException {
        AdsRequest adsRequestCreateAdsRequest = imaFactory.createAdsRequest();
        if (!"data".equals(in0Var.a.getScheme())) {
            adsRequestCreateAdsRequest.setAdTagUrl(in0Var.a.toString());
            return adsRequestCreateAdsRequest;
        }
        zm0 zm0Var = new zm0(false);
        try {
            zm0Var.e(in0Var);
            adsRequestCreateAdsRequest.setAdsResponse(lw4.m(q86.f(zm0Var)));
            return adsRequestCreateAdsRequest;
        } finally {
            zm0Var.close();
        }
    }

    public static FriendlyObstructionPurpose getFriendlyObstructionPurpose(int i) {
        if (i == 1) {
            return FriendlyObstructionPurpose.VIDEO_CONTROLS;
        }
        if (i != 2) {
            return i != 4 ? FriendlyObstructionPurpose.OTHER : FriendlyObstructionPurpose.NOT_VISIBLE;
        }
        return FriendlyObstructionPurpose.CLOSE_AD;
    }

    public static Looper getImaLooper() {
        return Looper.getMainLooper();
    }

    private static int getNextUnavailableAdIndex(c7 c7Var) {
        int i = 0;
        while (true) {
            int[] iArr = c7Var.f;
            if (i >= iArr.length) {
                return iArr.length;
            }
            if (iArr[i] == 0) {
                return i;
            }
            i++;
        }
    }

    public static String getStringForVideoProgressUpdate(VideoProgressUpdate videoProgressUpdate) {
        if (VideoProgressUpdate.VIDEO_TIME_NOT_READY.equals(videoProgressUpdate)) {
            return "not ready";
        }
        long currentTimeMs = videoProgressUpdate.getCurrentTimeMs();
        long durationMs = videoProgressUpdate.getDurationMs();
        int i = lw4.a;
        Locale locale = Locale.US;
        return currentTimeMs + " ms of " + durationMs + " ms";
    }

    public static long getWindowStartTimeUs(long j, long j2) {
        return (j2 % 1000) + lw4.Q(j);
    }

    public static d7 handleAdPeriodRemovedFromTimeline(int i, qb4 qb4Var, d7 d7Var) {
        d7 d7VarP = d7Var;
        nb4 period = qb4Var.getPeriod(i, new nb4());
        pb4 window = qb4Var.getWindow(period.c, new pb4());
        long windowStartTimeUs = getWindowStartTimeUs(window.f, window.p) + period.e;
        long j = -9223372036854775807L;
        int iD = d7VarP.d(windowStartTimeUs, -9223372036854775807L);
        int i2 = -1;
        if (iD != -1) {
            c7 c7VarB = d7VarP.b(iD);
            if (c7VarB.a + c7VarB.h <= windowStartTimeUs) {
                return markAdGroupAsPlayed(iD, true, d7VarP);
            }
            long j2 = 0;
            int i3 = 0;
            while (true) {
                int[] iArr = c7VarB.f;
                if (i3 >= iArr.length) {
                    break;
                }
                int i4 = iArr[i3];
                if (i4 == 1) {
                    i2 = i3;
                }
                long j3 = j;
                long j4 = c7VarB.a;
                if (windowStartTimeUs <= j4 + j2) {
                    if (windowStartTimeUs == j4 + j2) {
                        if (i4 != 1 && i4 != 3) {
                            if (i4 == 0 && i2 == i3 - 1) {
                                long j5 = period.d;
                                if (j5 == j3) {
                                    break;
                                }
                                d7 d7VarUpdateAdDurationInAdGroup = updateAdDurationInAdGroup(iD, i3, j5, d7VarP);
                                return d7VarUpdateAdDurationInAdGroup.k(iD, lw4.c0(d7VarUpdateAdDurationInAdGroup.b(iD).g));
                            }
                        } else {
                            break;
                            break;
                        }
                    }
                    d7 d7VarMarkAdGroupAsPlayed = markAdGroupAsPlayed(iD, false, d7VarP);
                    long j6 = period.d;
                    return j6 != j3 ? addLiveAdBreak(windowStartTimeUs, j6, 1, j6, 1, d7VarMarkAdGroupAsPlayed) : d7VarMarkAdGroupAsPlayed;
                }
                if (i4 == 1 || i4 == 0) {
                    d7VarP = d7VarP.p(iD, i3);
                }
                j2 += c7VarB.g[i3];
                i3++;
                j = j3;
            }
        }
        return d7VarP;
    }

    public static boolean isAdGroupLoadError(AdError adError) {
        return adError.getErrorCode() == AdError.AdErrorCode.VAST_LINEAR_ASSET_MISMATCH || adError.getErrorCode() == AdError.AdErrorCode.UNKNOWN_ERROR;
    }

    private static d7 markAdGroupAsPlayed(int i, boolean z, d7 d7Var) {
        c7 c7VarB = d7Var.b(i);
        int length = c7VarB.g.length;
        long[] jArr = new long[length];
        for (int i2 = 0; i2 < length; i2++) {
            jArr[i2] = z ? c7VarB.g[i2] : 0L;
            int i3 = c7VarB.f[i2];
            if (i3 == 1 || i3 == 0) {
                d7Var = d7Var.p(i, i2);
            }
        }
        return d7Var.h(jArr, i).k(i, lw4.c0(jArr));
    }

    public static d7 maybeCorrectPreviouslyUnknownAdDurations(qb4 qb4Var, d7 d7Var) {
        int i;
        d7 d7VarUpdateAdDurationInAdGroup = d7Var;
        pb4 window = qb4Var.getWindow(0, new pb4());
        if (window.n == window.o || d7VarUpdateAdDurationInAdGroup.b < 2) {
            return d7VarUpdateAdDurationInAdGroup;
        }
        nb4 nb4Var = new nb4();
        int i2 = window.o;
        if (qb4Var.getPeriod(i2, nb4Var).d == -9223372036854775807L) {
            i2--;
            qb4Var.getPeriod(i2, nb4Var);
        }
        long windowStartTimeUs = getWindowStartTimeUs(window.f, window.p);
        int iD = d7VarUpdateAdDurationInAdGroup.d(nb4Var.e + windowStartTimeUs, -9223372036854775807L);
        if (iD != -1) {
            c7 c7VarB = d7VarUpdateAdDurationInAdGroup.b(iD);
            long j = windowStartTimeUs - window.p;
            long j2 = c7VarB.a;
            long[] jArr = c7VarB.g;
            if (c7VarB.h + j2 > j) {
                int i3 = 0;
                while (true) {
                    if (j2 >= j) {
                        int i4 = window.n;
                        while (true) {
                            if (i4 > i2) {
                                i4 = -1;
                                break;
                            }
                            if (c7VarB.a <= j) {
                                break;
                            }
                            j += qb4Var.getPeriod(i4, nb4Var).d;
                            i4++;
                        }
                        r26.g(i4 != -1);
                        for (int i5 = i3; i5 < jArr.length && (i = (i5 - i3) + i4) <= i2; i5++) {
                            qb4Var.getPeriod(i, nb4Var);
                            long j3 = nb4Var.d;
                            if (j3 != jArr[i5]) {
                                d7VarUpdateAdDurationInAdGroup = updateAdDurationInAdGroup(iD, i5, j3, d7VarUpdateAdDurationInAdGroup);
                            }
                        }
                        return d7VarUpdateAdDurationInAdGroup.k(iD, lw4.c0(d7VarUpdateAdDurationInAdGroup.b(iD).g));
                    }
                    if (c7VarB.f[i3] != 1) {
                        j2 += jArr[i3];
                        i3++;
                    }
                }
            }
        }
        return d7VarUpdateAdDurationInAdGroup;
    }

    public static long secToMsRounded(double d) {
        return hx0.b(BigDecimal.valueOf(d).scaleByPowerOfTen(3).doubleValue(), RoundingMode.HALF_UP);
    }

    public static long secToUsRounded(double d) {
        return hx0.b(BigDecimal.valueOf(d).scaleByPowerOfTen(6).doubleValue(), RoundingMode.HALF_UP);
    }

    public static d7 splitAdGroup(c7 c7Var, int i, int i2, d7 d7Var) {
        int i3;
        int i4 = 0;
        r26.c(i2 > 0 && i2 < c7Var.b);
        d7 d7Var2 = d7Var;
        int i5 = 0;
        while (true) {
            int i6 = c7Var.b;
            i3 = c7Var.b;
            if (i5 >= i6 - i2) {
                break;
            }
            int i7 = i - d7Var2.e;
            c7[] c7VarArr = d7Var2.f;
            c7[] c7VarArr2 = (c7[]) lw4.S(c7VarArr.length, c7VarArr);
            c7 c7Var2 = c7VarArr2[i7];
            int[] iArr = c7Var2.f;
            int length = iArr.length - 1;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            tc2[] tc2VarArr = (tc2[]) Arrays.copyOf(c7Var2.e, length);
            long[] jArrCopyOf = c7Var2.g;
            if (jArrCopyOf.length > length) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, length);
            }
            long[] jArr = jArrCopyOf;
            c7VarArr2[i7] = new c7(c7Var2.a, length, c7Var2.c, iArrCopyOf, tc2VarArr, jArr, lw4.c0(jArr), c7Var2.i);
            i5++;
            d7Var2 = new d7(d7Var2.a, c7VarArr2, d7Var2.c, d7Var2.d, d7Var2.e);
        }
        c7 c7VarB = d7Var2.b(i);
        long j = c7VarB.a + c7VarB.h;
        int[] iArrCopyOfRange = Arrays.copyOfRange(c7Var.f, i2, i3);
        long[] jArrCopyOfRange = Arrays.copyOfRange(c7Var.g, i2, i3);
        d7 d7VarAddLiveAdBreak = d7Var2;
        long jC0 = lw4.c0(jArrCopyOfRange);
        while (i4 < iArrCopyOfRange.length && iArrCopyOfRange[i4] == 1) {
            int i8 = i4 + 1;
            d7VarAddLiveAdBreak = addLiveAdBreak(j, jArrCopyOfRange[i4], i8, jC0, jArrCopyOfRange.length, d7VarAddLiveAdBreak);
            jC0 -= jArrCopyOfRange[i4];
            i4 = i8;
        }
        return d7VarAddLiveAdBreak;
    }

    private static d7 splitAdGroupForPeriod(Object obj, c7 c7Var, long j, long j2, boolean z) {
        obj.getClass();
        d7 d7VarG = new d7(obj, 0).l(0).g(0, 1);
        if (z) {
            int i = d7VarG.b;
            d7VarG = d7VarG.m(i, Long.MIN_VALUE).l(i);
        }
        int i2 = 0;
        long j3 = 0;
        while (true) {
            int i3 = c7Var.b;
            long[] jArr = c7Var.g;
            if (i2 >= i3) {
                return d7VarG;
            }
            long j4 = j2 != -9223372036854775807L ? j2 : jArr[i2];
            long j5 = j + j4;
            j3 += jArr[i2];
            if (j5 <= c7Var.a + j3 + ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                d7 d7VarK = d7VarG.h(new long[]{j4}, 0).k(0, z ? j4 : 0L);
                int i4 = c7Var.f[i2];
                if (i4 == 1) {
                    return d7VarK.j(0, 0, tc2.c(Uri.EMPTY));
                }
                if (i4 == 2) {
                    return d7VarK.p(0, 0);
                }
                if (i4 != 3) {
                    return i4 != 4 ? d7VarK : d7VarK.i(0, 0);
                }
                return d7VarK.o(0, 0);
            }
            i2++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ut1 splitAdPlaybackStateForPeriods(d7 d7Var, qb4 qb4Var) {
        long windowStartTimeUs;
        pb4 pb4Var;
        d7 d7Var2;
        HashMap map;
        int i;
        c7 c7Var;
        int i2;
        d7 d7Var3 = d7Var;
        int i3 = 1;
        r26.c(!qb4Var.isEmpty());
        nb4 nb4Var = new nb4();
        pb4 window = qb4Var.getWindow(0, new pb4());
        Object obj = d7Var3.a;
        int i4 = d7Var3.b;
        obj.getClass();
        d7 d7Var4 = new d7(obj, new long[0]);
        long j = Long.MIN_VALUE;
        if (window.a()) {
            windowStartTimeUs = getWindowStartTimeUs(window.f, window.p) - window.p;
            int i5 = d7Var4.b;
            d7Var4 = d7Var4.m(i5, Long.MIN_VALUE).l(i5);
        } else {
            windowStartTimeUs = 0;
        }
        HashMap map2 = new HashMap();
        int i6 = d7Var3.e;
        int i7 = 0;
        while (i6 < i4) {
            c7 c7VarB = d7Var3.b(i6);
            long j2 = j;
            long j3 = c7VarB.a;
            if (j3 == j2) {
                r26.g(i6 == i4 - i3 ? i3 : 0);
                break;
            }
            long jC0 = lw4.c0(c7VarB.g);
            long j4 = windowStartTimeUs;
            int i8 = i7;
            int i9 = i8;
            long j5 = 0;
            int i10 = 0;
            while (true) {
                if (i8 < qb4Var.getPeriodCount()) {
                    qb4Var.getPeriod(i8, nb4Var, true);
                    if (j4 < j3) {
                        Object obj2 = nb4Var.b;
                        obj2.getClass();
                        map2.put(obj2, d7Var4);
                        j4 += nb4Var.d;
                        i9++;
                        d7 d7Var5 = d7Var4;
                        c7Var = c7VarB;
                        d7Var2 = d7Var5;
                        map = map2;
                        i = i6;
                        i2 = i10;
                        pb4Var = window;
                    } else {
                        long j6 = j4 + j5;
                        HashMap map3 = map2;
                        int i11 = i6;
                        long j7 = nb4Var.d;
                        if ((j7 == -9223372036854775807L || j6 + j7 > j3 + jC0) && (j7 != -9223372036854775807L || j5 >= jC0 || j6 >= j3 + jC0)) {
                            pb4Var = window;
                            d7Var2 = d7Var4;
                            map = map3;
                            i = i11;
                        } else {
                            Object obj3 = nb4Var.b;
                            obj3.getClass();
                            map = map3;
                            i = i11;
                            d7 d7Var6 = d7Var4;
                            c7Var = c7VarB;
                            d7Var2 = d7Var6;
                            map.put(obj3, splitAdGroupForPeriod(obj, c7Var, j6, j7, window.a()));
                            i9++;
                            i2 = i10 + 1;
                            j5 += j7;
                            int i12 = c7Var.c;
                            pb4Var = window;
                            int i13 = c7Var.b;
                            if ((i12 > i13 && i13 == i2) || j6 + j7 == j3 + jC0) {
                                if (pb4Var.a()) {
                                    j4 += j5;
                                }
                            }
                        }
                    }
                    c7 c7Var2 = c7Var;
                    d7Var4 = d7Var2;
                    c7VarB = c7Var2;
                    map2 = map;
                    i8++;
                    window = pb4Var;
                    i6 = i;
                    i10 = i2;
                } else {
                    pb4Var = window;
                    d7Var2 = d7Var4;
                    map = map2;
                    i = i6;
                }
                windowStartTimeUs = j4;
                i7 = i9;
                i6 = i + 1;
                d7Var3 = d7Var;
                map2 = map;
                d7Var4 = d7Var2;
                j = j2;
                window = pb4Var;
                i3 = 1;
            }
        }
        d7 d7Var7 = d7Var4;
        HashMap map4 = map2;
        while (i7 < qb4Var.getPeriodCount()) {
            qb4Var.getPeriod(i7, nb4Var, true);
            Object obj4 = nb4Var.b;
            obj4.getClass();
            map4.put(obj4, d7Var7);
            i7++;
        }
        return ut1.a(map4);
    }

    private static long[] updateAdDurationAndPropagate(long[] jArr, int i, long j, long j2) {
        jArr[i] = j;
        int length = (i + 1) % jArr.length;
        if (jArr[length] == 0) {
            jArr[length] = Math.max(0L, j2 - j);
        }
        return jArr;
    }

    public static d7 updateAdDurationInAdGroup(int i, int i2, long j, d7 d7Var) {
        c7 c7VarB = d7Var.b(i);
        long[] jArr = c7VarB.g;
        long[] jArr2 = c7VarB.g;
        r26.c(i2 < jArr.length);
        return d7Var.h(updateAdDurationAndPropagate(Arrays.copyOf(jArr2, jArr2.length), i2, j, jArr2[i2]), i);
    }
}
