package defpackage;

import android.os.SystemClock;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c50 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    public /* synthetic */ c50(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.R = i;
        this.V = obj;
        this.S = obj2;
        this.T = obj3;
        this.U = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pi6 pi6VarD;
        String str;
        v36 v36Var;
        long j;
        switch (this.R) {
            case 0:
                e50 e50Var = (e50) ((hn3) this.V).S;
                dk2 dk2Var = (dk2) this.T;
                d50 d50Var = (d50) this.S;
                if (d50Var != null) {
                    e50Var.q0 = true;
                    d50Var.b.c(false);
                    e50Var.q0 = false;
                }
                if (dk2Var.isEnabled() && dk2Var.hasSubMenu()) {
                    ((zj2) this.U).q(dk2Var, null, 4);
                    return;
                }
                return;
            case 1:
                ((qd1) this.S).b0((ff2) this.V, (oe2) this.T, (Collection) this.U);
                return;
            case 2:
                ((qd1) this.S).b0((ff2) this.V, (oe2) this.T, (ArrayList) this.U);
                return;
            case 3:
                lg5 lg5Var = (lg5) this.S;
                tf2 tf2Var = (tf2) this.T;
                tf2 tf2Var2 = (tf2) this.U;
                wz wzVar = (wz) this.V;
                th5 th5Var = lg5Var.a;
                th5Var.getClass();
                a72 a72Var = th5.i;
                Set set = th5Var.b;
                ut3 ut3Var = null;
                if (new HashSet(set).isEmpty()) {
                    a72Var.a("No need to prepare transfer without any callback", new Object[0]);
                    wzVar.a(null);
                    return;
                }
                int i = 1;
                if (tf2Var.k != 1) {
                    a72Var.a("No need to prepare transfer when transferring from local", new Object[0]);
                    wzVar.a(null);
                    return;
                }
                sj3 sj3VarA = th5Var.a();
                if (sj3VarA == null || !sj3VarA.h()) {
                    a72Var.a("No need to prepare transfer when there is no media session", new Object[0]);
                    wzVar.a(null);
                    return;
                }
                a72Var.a("Prepare route transfer for changing endpoint", new Object[0]);
                if (tf2Var2.k == 0) {
                    u56.a(t26.CAST_TRANSFER_TO_LOCAL_USED);
                } else {
                    i = CastDevice.d(tf2Var2.r) == null ? 3 : 2;
                }
                th5Var.e = i;
                th5Var.g = wzVar;
                a72Var.a("notify transferring with type = %d", Integer.valueOf(i));
                for (cx5 cx5Var : new HashSet(set)) {
                    int i2 = th5Var.e;
                    switch (cx5Var.a) {
                        case 0:
                            jz5.j.a("onTransferring with type = %d", Integer.valueOf(i2));
                            jz5 jz5Var = (jz5) cx5Var.b;
                            jz5Var.i = true;
                            jz5Var.c();
                            n46 n46VarB = jz5Var.c.b(jz5Var.g);
                            z36 z36VarM = b46.m(n46VarB.e());
                            z36VarM.c();
                            b46.v((b46) z36VarM.S, i2);
                            n46VarB.g((b46) z36VarM.a());
                            jz5Var.a.a((p46) n46VarB.a(), 230);
                            break;
                        default:
                            ne1 ne1Var = new ne1(10, 19);
                            qc0 qc0Var = (qc0) cx5Var.b;
                            ne1Var.U = Boolean.valueOf(((sc5) qc0Var.T).h == 2);
                            qc0.z(qc0Var, new nk6(ne1Var));
                            pj6 pj6VarA = qc0Var.A();
                            ia5 ia5Var = new ia5(new z62(i2, false));
                            ia5Var.c = pj6VarA.h;
                            pj6VarA.c.add(ia5Var);
                            break;
                    }
                }
                th5Var.h = null;
                k26.c();
                if (sj3VarA.y()) {
                    sj3VarA.g = new i94();
                    sj3.k.a("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo mediaInfoD = sj3VarA.d();
                    pj2 pj2VarE = sj3VarA.e();
                    if (mediaInfoD != null && pj2VarE != null) {
                        Boolean bool = Boolean.TRUE;
                        long jA = sj3VarA.a();
                        od2 od2Var = pj2VarE.m0;
                        double d = pj2VarE.U;
                        if (Double.compare(d, 2.0d) > 0 || Double.compare(d, 0.5d) < 0) {
                            throw new IllegalArgumentException("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                        }
                        ut3Var = new ut3(new yc2(mediaInfoD, od2Var, bool, jA, d, pj2VarE.b0, pj2VarE.f0, null, null, null, null, 0L), null);
                    }
                    if (ut3Var != null) {
                        sj3VarA.g.b(ut3Var);
                    } else {
                        sj3VarA.g.a(new qe5());
                    }
                    pi6VarD = sj3VarA.g.a;
                } else {
                    pi6VarD = q86.d(new qe5());
                }
                dh5 dh5Var = new dh5(th5Var);
                pi6VarD.getClass();
                pi6VarD.f(j94.a, dh5Var);
                pi6VarD.d(new j85(th5Var, 5));
                ui3 ui3Var = th5Var.c;
                k26.h(ui3Var);
                jh5 jh5Var = th5Var.d;
                k26.h(jh5Var);
                ui3Var.postDelayed(jh5Var, ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS);
                return;
            case 4:
                he6 he6Var = (he6) this.S;
                v06 v06Var = (v06) this.T;
                f36 f36Var = (f36) this.U;
                String str2 = (String) this.V;
                he6Var.getClass();
                jl2 jl2Var = (jl2) v06Var.S;
                jl2Var.b = f36Var;
                fb6 fb6Var = (fb6) jl2Var.a;
                if (fb6Var == null || (str = fb6Var.d) == null || str.isEmpty()) {
                    str = "NA";
                }
                v06Var.T = he6Var.c(str, str2);
                he6Var.c.a(v06Var);
                return;
            default:
                he6 he6Var2 = (he6) this.S;
                v06 v06Var2 = (v06) this.T;
                od6 od6Var = (od6) this.U;
                RemoteModel remoteModel = (RemoteModel) this.V;
                f36 f36Var2 = f36.MODEL_DOWNLOAD;
                jl2 jl2Var2 = (jl2) v06Var2.S;
                jl2Var2.b = f36Var2;
                g94 g94Var = he6Var2.e;
                v06Var2.T = he6Var2.c("NA", g94Var.l() ? (String) g94Var.j() : n22.c.a(he6Var2.g));
                SharedPrefManager sharedPrefManager = he6Var2.d;
                ci1 ci1Var = af6.a;
                ModelType modelType = od6Var.d;
                String modelHash = remoteModel.getModelHash();
                f34 f34Var = new f34(16);
                i65 i65Var = new i65();
                i65Var.a = remoteModel.getModelNameForBackend();
                i65Var.b = x36.CLOUD;
                if (modelHash == null) {
                    modelHash = "";
                }
                i65Var.c = modelHash;
                int iOrdinal = modelType.ordinal();
                if (iOrdinal == 2) {
                    v36Var = v36.BASE_TRANSLATE;
                } else if (iOrdinal != 4) {
                    v36Var = iOrdinal != 5 ? v36.TYPE_UNKNOWN : v36.BASE_DIGITAL_INK;
                } else {
                    v36Var = v36.CUSTOM;
                }
                i65Var.d = v36Var;
                f34Var.S = new c46(i65Var);
                i46 i46Var = new i46(f34Var);
                jl2 jl2Var3 = new jl2();
                jl2Var3.c = od6Var.a;
                jl2Var3.e = od6Var.e;
                jl2Var3.f = Long.valueOf(od6Var.f);
                jl2Var3.a = i46Var;
                if (od6Var.b) {
                    long modelDownloadBeginTimeMs = sharedPrefManager.getModelDownloadBeginTimeMs(remoteModel);
                    if (modelDownloadBeginTimeMs == 0) {
                        ci1Var.d("Model downloaded without its beginning time recorded.");
                        j = Long.MAX_VALUE;
                    } else {
                        long modelFirstUseTimeMs = sharedPrefManager.getModelFirstUseTimeMs(remoteModel);
                        if (modelFirstUseTimeMs == 0) {
                            j = Long.MAX_VALUE;
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            sharedPrefManager.setModelFirstUseTimeMs(remoteModel, jElapsedRealtime);
                            modelFirstUseTimeMs = jElapsedRealtime;
                        } else {
                            j = Long.MAX_VALUE;
                        }
                        jl2Var3.b = Long.valueOf((modelFirstUseTimeMs - modelDownloadBeginTimeMs) & j);
                    }
                } else {
                    j = Long.MAX_VALUE;
                }
                if (od6Var.c) {
                    long modelDownloadBeginTimeMs2 = sharedPrefManager.getModelDownloadBeginTimeMs(remoteModel);
                    if (modelDownloadBeginTimeMs2 == 0) {
                        ci1Var.d("Model downloaded without its beginning time recorded.");
                    } else {
                        jl2Var3.d = Long.valueOf((SystemClock.elapsedRealtime() - modelDownloadBeginTimeMs2) & j);
                    }
                }
                jl2Var2.c = new s36(jl2Var3);
                he6Var2.c.a(v06Var2);
                return;
        }
    }

    public /* synthetic */ c50(Object obj, Object obj2, Object obj3, Object obj4, int i, boolean z) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
        this.V = obj4;
    }
}
