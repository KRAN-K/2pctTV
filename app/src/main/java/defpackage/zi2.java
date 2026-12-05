package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface zi2 {
    cj2 createMediaSource(tc2 tc2Var);

    int[] getSupportedTypes();

    zi2 setDrmSessionManagerProvider(vy0 vy0Var);

    zi2 setLoadErrorHandlingPolicy(q52 q52Var);

    default zi2 experimentalParseSubtitlesDuringExtraction(boolean z) {
        return this;
    }

    default zi2 setSubtitleParserFactory(o34 o34Var) {
        return this;
    }
}
