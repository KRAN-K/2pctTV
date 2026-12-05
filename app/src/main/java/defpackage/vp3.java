package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vp3 implements is1 {
    public final is1 a;
    public final Object b = new Object();
    public boolean c;

    public vp3(is1 is1Var) {
        this.a = is1Var;
    }

    public final void a() {
        pu4 pu4Var;
        synchronized (this.b) {
            try {
                if (this.c) {
                    is1 is1Var = this.a;
                    if (is1Var != null) {
                        is1Var.clear();
                        pu4Var = pu4.a;
                    } else {
                        pu4Var = null;
                    }
                    if (pu4Var == null) {
                        ej5.b("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    ej5.h("ScreenFlashWrapper");
                }
                this.c = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
        }
    }

    @Override // defpackage.is1
    public final void clear() {
        a();
    }
}
