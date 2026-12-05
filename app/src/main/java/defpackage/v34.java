package defpackage;

import org.clipbox.player.ui.SubtitleSyncCharacterView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v34 extends dg1 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ float S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v34(float f, int i) {
        super(1, wv1.class, "u", "onDraw$u(FF)F", 0);
        this.R = i;
        switch (i) {
            case 1:
                this.S = f;
                super(1, wv1.class, "u", "onDraw$u(FF)F", 0);
                break;
            case 2:
                this.S = f;
                super(1, wv1.class, "u", "onDraw$u(FF)F", 0);
                break;
            default:
                this.S = f;
                break;
        }
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        float f = this.S;
        switch (i) {
            case 0:
                float fFloatValue = ((Number) obj).floatValue();
                int i2 = SubtitleSyncCharacterView.a0;
                return Float.valueOf(fFloatValue * f);
            case 1:
                float fFloatValue2 = ((Number) obj).floatValue();
                int i3 = SubtitleSyncCharacterView.a0;
                return Float.valueOf(fFloatValue2 * f);
            default:
                float fFloatValue3 = ((Number) obj).floatValue();
                int i4 = SubtitleSyncCharacterView.a0;
                return Float.valueOf(fFloatValue3 * f);
        }
    }
}
