package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c00 implements xz {
    public final /* synthetic */ int R;
    public final /* synthetic */ e00 S;

    public /* synthetic */ c00(e00 e00Var, int i) {
        this.R = i;
        this.S = e00Var;
    }

    @Override // defpackage.xz
    public final Object D(final wz wzVar) {
        switch (this.R) {
            case 0:
                final e00 e00Var = this.S;
                final int i = 1;
                ((ds3) e00Var.d).execute(new Runnable() { // from class: d00
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                e00 e00Var2 = e00Var;
                                e00Var2.b = true;
                                gk gkVar = new gk("Camera2CameraControl was updated with new options.");
                                wz wzVar2 = (wz) e00Var2.g;
                                if (wzVar2 != null) {
                                    wzVar2.b(gkVar);
                                    e00Var2.g = null;
                                }
                                e00Var2.g = wzVar;
                                if (e00Var2.a) {
                                    k00 k00Var = (k00) e00Var2.c;
                                    k00Var.getClass();
                                    di5.f(f56.a(new l7(k00Var, 1))).a(new d3(e00Var2, 8), (ds3) e00Var2.d);
                                    e00Var2.b = false;
                                }
                                break;
                            default:
                                e00 e00Var3 = e00Var;
                                e00Var3.b = true;
                                gk gkVar2 = new gk("Camera2CameraControl was updated with new options.");
                                wz wzVar3 = (wz) e00Var3.g;
                                if (wzVar3 != null) {
                                    wzVar3.b(gkVar2);
                                    e00Var3.g = null;
                                }
                                e00Var3.g = wzVar;
                                if (e00Var3.a) {
                                    k00 k00Var2 = (k00) e00Var3.c;
                                    k00Var2.getClass();
                                    di5.f(f56.a(new l7(k00Var2, 1))).a(new d3(e00Var3, 8), (ds3) e00Var3.d);
                                    e00Var3.b = false;
                                }
                                break;
                        }
                    }
                });
                return "addCaptureRequestOptions";
            default:
                final e00 e00Var2 = this.S;
                final int i2 = 0;
                ((ds3) e00Var2.d).execute(new Runnable() { // from class: d00
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                e00 e00Var3 = e00Var2;
                                e00Var3.b = true;
                                gk gkVar = new gk("Camera2CameraControl was updated with new options.");
                                wz wzVar2 = (wz) e00Var3.g;
                                if (wzVar2 != null) {
                                    wzVar2.b(gkVar);
                                    e00Var3.g = null;
                                }
                                e00Var3.g = wzVar;
                                if (e00Var3.a) {
                                    k00 k00Var = (k00) e00Var3.c;
                                    k00Var.getClass();
                                    di5.f(f56.a(new l7(k00Var, 1))).a(new d3(e00Var3, 8), (ds3) e00Var3.d);
                                    e00Var3.b = false;
                                }
                                break;
                            default:
                                e00 e00Var4 = e00Var2;
                                e00Var4.b = true;
                                gk gkVar2 = new gk("Camera2CameraControl was updated with new options.");
                                wz wzVar3 = (wz) e00Var4.g;
                                if (wzVar3 != null) {
                                    wzVar3.b(gkVar2);
                                    e00Var4.g = null;
                                }
                                e00Var4.g = wzVar;
                                if (e00Var4.a) {
                                    k00 k00Var2 = (k00) e00Var4.c;
                                    k00Var2.getClass();
                                    di5.f(f56.a(new l7(k00Var2, 1))).a(new d3(e00Var4, 8), (ds3) e00Var4.d);
                                    e00Var4.b = false;
                                }
                                break;
                        }
                    }
                });
                return "clearCaptureRequestOptions";
        }
    }
}
