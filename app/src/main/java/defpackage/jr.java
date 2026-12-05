package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jr {
    public static final jr R;
    public static final /* synthetic */ jr[] S;

    /* JADX INFO: Fake field, exist only in values array */
    jr EF1;

    static {
        jr jrVar = new jr("AZTEC", 0);
        jr jrVar2 = new jr("CODABAR", 1);
        jr jrVar3 = new jr("CODE_39", 2);
        jr jrVar4 = new jr("CODE_93", 3);
        jr jrVar5 = new jr("CODE_128", 4);
        jr jrVar6 = new jr("DATA_MATRIX", 5);
        jr jrVar7 = new jr("EAN_8", 6);
        jr jrVar8 = new jr("EAN_13", 7);
        jr jrVar9 = new jr("ITF", 8);
        jr jrVar10 = new jr("MAXICODE", 9);
        jr jrVar11 = new jr("PDF_417", 10);
        jr jrVar12 = new jr("QR_CODE", 11);
        R = jrVar12;
        S = new jr[]{jrVar, jrVar2, jrVar3, jrVar4, jrVar5, jrVar6, jrVar7, jrVar8, jrVar9, jrVar10, jrVar11, jrVar12, new jr("RSS_14", 12), new jr("RSS_EXPANDED", 13), new jr("UPC_A", 14), new jr("UPC_E", 15), new jr("UPC_EAN_EXTENSION", 16)};
    }

    public static jr valueOf(String str) {
        return (jr) Enum.valueOf(jr.class, str);
    }

    public static jr[] values() {
        return (jr[]) S.clone();
    }
}
