package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.mlkit.common.MlKitException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class s85 implements mu2 {
    public final ki1 R;
    public final int S;
    public final sc T;
    public final long U;
    public final long V;

    public s85(ki1 ki1Var, int i, sc scVar, long j, long j2) {
        this.R = ki1Var;
        this.S = i;
        this.T = scVar;
        this.U = j;
        this.V = j2;
    }

    public static eh0 a(k85 k85Var, tr trVar, int i) {
        eh0 telemetryConfiguration = trVar.getTelemetryConfiguration();
        if (telemetryConfiguration == null || !telemetryConfiguration.S) {
            return null;
        }
        int[] iArr = telemetryConfiguration.U;
        int i2 = 0;
        if (iArr != null) {
            while (i2 < iArr.length) {
                if (iArr[i2] != i) {
                    i2++;
                }
            }
            return null;
        }
        int[] iArr2 = telemetryConfiguration.W;
        if (iArr2 != null) {
            while (i2 < iArr2.length) {
                if (iArr2[i2] == i) {
                    return null;
                }
                i2++;
            }
        }
        if (k85Var.p < telemetryConfiguration.V) {
            return telemetryConfiguration;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008c A[PHI: r9
  0x008c: PHI (r9v3 int) = (r9v0 int), (r9v2 int) binds: [B:38:0x008a, B:44:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.mu2
    public final void onComplete(g94 g94Var) {
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        long j2;
        if (this.R.a()) {
            in3 in3Var = (in3) hn3.u().S;
            if (in3Var == null || in3Var.S) {
                k85 k85Var = (k85) this.R.a0.get(this.T);
                if (k85Var != null) {
                    Object obj = k85Var.f;
                    if (obj instanceof tr) {
                        tr trVar = (tr) obj;
                        int i5 = 0;
                        boolean z = this.U > 0;
                        int gCoreServiceId = trVar.getGCoreServiceId();
                        int i6 = 100;
                        if (in3Var != null) {
                            z &= in3Var.T;
                            int i7 = in3Var.U;
                            int i8 = in3Var.V;
                            i = in3Var.R;
                            if (trVar.hasConnectionInfo() && !trVar.isConnecting()) {
                                eh0 eh0VarA = a(k85Var, trVar, this.S);
                                if (eh0VarA == null) {
                                    return;
                                }
                                boolean z2 = eh0VarA.T && this.U > 0;
                                i8 = eh0VarA.V;
                                z = z2;
                            }
                            i3 = i7;
                            i2 = i8;
                        } else {
                            i = 0;
                            i2 = 100;
                            i3 = 5000;
                        }
                        ki1 ki1Var = this.R;
                        int iElapsedRealtime = -1;
                        if (g94Var.l()) {
                            i4 = 0;
                        } else if (((pi6) g94Var).d) {
                            i5 = i6;
                            i4 = -1;
                        } else {
                            Exception excI = g94Var.i();
                            if (excI instanceof nc) {
                                Status status = ((nc) excI).R;
                                i6 = status.R;
                                yg0 yg0Var = status.U;
                                if (yg0Var == null) {
                                    i5 = i6;
                                    i4 = -1;
                                } else {
                                    i4 = yg0Var.S;
                                    i5 = i6;
                                }
                            } else {
                                i5 = MlKitException.NOT_ENOUGH_SPACE;
                                i4 = -1;
                            }
                        }
                        if (z) {
                            long j3 = this.U;
                            long j4 = this.V;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j4);
                            j2 = jCurrentTimeMillis;
                            j = j3;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        t85 t85Var = new t85(new kl2(this.S, i5, i4, j, j2, null, null, gCoreServiceId, iElapsedRealtime), i, i3, i2);
                        ui3 ui3Var = ki1Var.d0;
                        ui3Var.sendMessage(ui3Var.obtainMessage(18, t85Var));
                    }
                }
            }
        }
    }
}
