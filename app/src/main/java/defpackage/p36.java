package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public enum p36 implements jg5 {
    UNKNOWN_STATUS(0),
    EXPLICITLY_REQUESTED(1),
    /* JADX INFO: Fake field, exist only in values array */
    IMPLICITLY_REQUESTED(2),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_INFO_RETRIEVAL_SUCCEEDED(3),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_INFO_RETRIEVAL_FAILED(4),
    SCHEDULED(5),
    DOWNLOADING(6),
    SUCCEEDED(7),
    FAILED(8),
    LIVE(9),
    UPDATE_AVAILABLE(10),
    /* JADX INFO: Fake field, exist only in values array */
    DOWNLOADED(11),
    /* JADX INFO: Fake field, exist only in values array */
    STARTED(12);

    public final int R;

    p36(int i) {
        this.R = i;
    }

    @Override // defpackage.jg5
    public final int zza() {
        return this.R;
    }
}
