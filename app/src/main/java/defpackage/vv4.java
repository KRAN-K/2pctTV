package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vv4 {
    public final it3 a;
    public final xv4 b;
    public final nm c;
    public final List d;
    public boolean e = false;
    public boolean f = false;

    public vv4(it3 it3Var, xv4 xv4Var, nm nmVar, List list) {
        this.a = it3Var;
        this.b = xv4Var;
        this.c = nmVar;
        this.d = list;
    }

    public final String toString() {
        return "UseCaseAttachInfo{mSessionConfig=" + this.a + ", mUseCaseConfig=" + this.b + ", mStreamSpec=" + this.c + ", mCaptureTypes=" + this.d + ", mAttached=" + this.e + ", mActive=" + this.f + '}';
    }
}
