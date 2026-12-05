package androidx.media3.ui;

import defpackage.d93;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements d93 {
    public final /* synthetic */ int R;

    public /* synthetic */ j(int i) {
        this.R = i;
    }

    @Override // defpackage.d93
    public final boolean apply(Object obj) {
        switch (this.R) {
            case 0:
                return SubtitleViewUtils.lambda$removeAllEmbeddedStyling$0(obj);
            default:
                return SubtitleViewUtils.lambda$removeEmbeddedFontSizes$1(obj);
        }
    }
}
