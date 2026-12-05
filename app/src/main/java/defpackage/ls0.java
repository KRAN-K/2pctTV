package defpackage;

import android.media.Spatializer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ls0 implements d93 {
    public final /* synthetic */ ws0 R;

    /* JADX WARN: Code duplicated, block: B:40:0x0062 A[Catch: all -> 0x008f, FALL_THROUGH, TryCatch #0 {all -> 0x008f, blocks: (B:4:0x0007, B:6:0x000e, B:8:0x0012, B:10:0x0017, B:34:0x0056, B:36:0x005a, B:38:0x005e, B:40:0x0062, B:42:0x0066, B:44:0x006a, B:46:0x006e, B:48:0x0078, B:50:0x0084, B:56:0x0092), top: B:60:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    @Override // defpackage.d93
    public final boolean apply(Object obj) {
        boolean z;
        qa1 qa1Var;
        qa1 qa1Var2;
        ws0 ws0Var = this.R;
        mc1 mc1Var = (mc1) obj;
        synchronized (ws0Var.c) {
            try {
                z = true;
                if (ws0Var.g.m0 && !ws0Var.f) {
                    if (mc1Var.A > 2) {
                        String str = mc1Var.m;
                        if (str != null) {
                            switch (str) {
                                case "audio/eac3-joc":
                                case "audio/ac3":
                                case "audio/ac4":
                                case "audio/eac3":
                                    if (lw4.a >= 32 && (qa1Var2 = ws0Var.h) != null && qa1Var2.c) {
                                    }
                                default:
                                    if (lw4.a < 32) {
                                        z = false;
                                        break;
                                    } else {
                                        z = false;
                                        break;
                                    }
                                    break;
                            }
                        } else if (lw4.a < 32 || (qa1Var = ws0Var.h) == null || !qa1Var.c || !((Spatializer) qa1Var.b).isAvailable() || !((Spatializer) ws0Var.h.b).isEnabled() || !ws0Var.h.d(ws0Var.i, mc1Var)) {
                            z = false;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
