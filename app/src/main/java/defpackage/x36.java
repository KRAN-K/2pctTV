package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public enum x36 implements jg5 {
    /* JADX INFO: Fake field, exist only in values array */
    SOURCE_UNKNOWN(0),
    /* JADX INFO: Fake field, exist only in values array */
    APP_ASSET(1),
    /* JADX INFO: Fake field, exist only in values array */
    LOCAL(2),
    CLOUD(3),
    /* JADX INFO: Fake field, exist only in values array */
    SDK_BUILT_IN(4),
    /* JADX INFO: Fake field, exist only in values array */
    URI(5);

    public final int R;

    x36(int i) {
        this.R = i;
    }

    @Override // defpackage.jg5
    public final int zza() {
        return this.R;
    }
}
