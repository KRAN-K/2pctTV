package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public enum v36 implements jg5 {
    TYPE_UNKNOWN(0),
    CUSTOM(1),
    /* JADX INFO: Fake field, exist only in values array */
    AUTOML_IMAGE_LABELING(2),
    BASE_TRANSLATE(3),
    /* JADX INFO: Fake field, exist only in values array */
    CUSTOM_OBJECT_DETECTION(4),
    /* JADX INFO: Fake field, exist only in values array */
    CUSTOM_IMAGE_LABELING(5),
    /* JADX INFO: Fake field, exist only in values array */
    BASE_ENTITY_EXTRACTION(6),
    BASE_DIGITAL_INK(7),
    /* JADX INFO: Fake field, exist only in values array */
    TOXICITY_DETECTION(8),
    /* JADX INFO: Fake field, exist only in values array */
    IMAGE_CAPTIONING(9),
    /* JADX INFO: Fake field, exist only in values array */
    DIGITAL_INK_SEGMENTATION(10);

    public final int R;

    v36(int i) {
        this.R = i;
    }

    @Override // defpackage.jg5
    public final int zza() {
        return this.R;
    }
}
