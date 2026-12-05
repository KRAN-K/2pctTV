package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class j30 implements pm3 {
    public final /* synthetic */ int b;
    public final pm3 c;

    public j30(int i, long j) {
        this.b = i;
        switch (i) {
            case 1:
                this.c = new wb4(j, new i30(j));
                break;
            default:
                this.c = new j30(1, j);
                break;
        }
    }

    @Override // defpackage.pm3
    public final long a() {
        switch (this.b) {
            case 0:
                return ((wb4) ((j30) this.c).c).b;
            default:
                return ((wb4) this.c).b;
        }
    }

    @Override // defpackage.pm3
    public final om3 b(h30 h30Var) {
        switch (this.b) {
            case 0:
                if (((wb4) ((j30) this.c).c).b(h30Var).b) {
                    return om3.e;
                }
                Throwable th = (Throwable) h30Var.c;
                if (th instanceof t30) {
                    ej5.b("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                    if (((t30) th).R > 0) {
                        return om3.f;
                    }
                }
                return om3.d;
            default:
                return ((wb4) this.c).b(h30Var);
        }
    }
}
