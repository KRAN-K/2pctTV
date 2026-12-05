package defpackage;

import androidx.camera.core.ImageProcessingUtil;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vs1 implements rc1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ ws1 S;

    public /* synthetic */ vs1(ws1 ws1Var, ws1 ws1Var2, int i) {
        this.R = i;
        this.S = ws1Var2;
    }

    @Override // defpackage.rc1
    public final void a(sc1 sc1Var) throws Exception {
        int i = this.R;
        ws1 ws1Var = this.S;
        switch (i) {
            case 0:
                int i2 = ImageProcessingUtil.a;
                if (ws1Var != null) {
                    ws1Var.close();
                }
                break;
            default:
                int i3 = ImageProcessingUtil.a;
                ws1Var.close();
                break;
        }
    }
}
