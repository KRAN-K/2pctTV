package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.internal.zzoo;
import com.google.ads.interactivemedia.v3.internal.zzqf;
import com.google.ads.interactivemedia.v3.internal.zzqi;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@zzoo(zza = zzba.class, zzb = {"extraParams", "isTv", "ignoreStrictModeFalsePositives"})
public abstract class TestingConfiguration {
    public static final String PARAMETER_KEY = "tcnfp";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Builder {
        TestingConfiguration build();

        Builder disableExperiments(boolean z);

        Builder disableOnScreenDetection(boolean z);

        Builder disableSkipFadeTransition(boolean z);

        Builder enableMonitorAppLifecycle(boolean z);

        Builder extraParams(zzqi<String, Object> zzqiVar);

        Builder forceAndroidTvMode(boolean z);

        Builder forceExperimentIds(zzqf<Integer> zzqfVar);

        Builder forceTvMode(boolean z);

        Builder ignoreStrictModeFalsePositives(boolean z);

        Builder useTestStreamManager(boolean z);

        Builder useVideoElementMock(boolean z);

        Builder videoElementMockDuration(float f);
    }

    public static Builder builder() {
        zzay zzayVar = new zzay();
        zzayVar.disableExperiments(true);
        zzayVar.disableOnScreenDetection(false);
        zzayVar.disableSkipFadeTransition(true);
        zzayVar.useVideoElementMock(false);
        zzayVar.videoElementMockDuration(30.0f);
        zzayVar.useTestStreamManager(false);
        zzayVar.ignoreStrictModeFalsePositives(false);
        zzayVar.forceTvMode(false);
        zzayVar.forceAndroidTvMode(false);
        zzayVar.forceExperimentIds(null);
        zzayVar.enableMonitorAppLifecycle(true);
        return zzayVar;
    }

    public Builder copy() {
        zzay zzayVar = new zzay();
        zzayVar.disableExperiments(disableExperiments());
        zzayVar.disableOnScreenDetection(disableOnScreenDetection());
        zzayVar.disableSkipFadeTransition(disableSkipFadeTransition());
        zzayVar.useVideoElementMock(useVideoElementMock());
        zzayVar.videoElementMockDuration(videoElementMockDuration());
        zzayVar.useTestStreamManager(useTestStreamManager());
        zzayVar.forceExperimentIds(forceExperimentIds());
        zzayVar.enableMonitorAppLifecycle(enableMonitorAppLifecycle());
        zzayVar.forceTvMode(forceTvMode());
        zzayVar.forceAndroidTvMode(forceAndroidTvMode());
        zzayVar.ignoreStrictModeFalsePositives(ignoreStrictModeFalsePositives());
        zzayVar.extraParams(extraParams());
        return zzayVar;
    }

    public abstract boolean disableExperiments();

    public abstract boolean disableOnScreenDetection();

    public abstract boolean disableSkipFadeTransition();

    public abstract boolean enableMonitorAppLifecycle();

    public abstract zzqi<String, Object> extraParams();

    public abstract boolean forceAndroidTvMode();

    public abstract zzqf<Integer> forceExperimentIds();

    public abstract boolean forceTvMode();

    public abstract boolean ignoreStrictModeFalsePositives();

    public abstract boolean useTestStreamManager();

    public abstract boolean useVideoElementMock();

    public abstract float videoElementMockDuration();
}
