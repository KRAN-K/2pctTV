package defpackage;

import android.content.Context;
import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bo5 extends gq5 {
    public static final lm0 j = new lm0(2);
    public final Context h;
    public final ov5 i;

    public bo5(sm5 sm5Var, sb6 sb6Var, int i, Context context, ov5 ov5Var) {
        super(sm5Var, "hhtrMjcGMTQSGdrv1+l2gakNTe0Pfchc8VT5kRHtsehlafuJ8JEE4iewNV4y5I/U", "o5W1eROpLyVNcsDGW3Y0lGc2x/V+mDPvMXouv3gbW6M=", sb6Var, i, 27);
        this.h = context;
        this.i = ov5Var;
    }

    @Override // defpackage.gq5
    public final void a() {
        Boolean boolValueOf;
        int i;
        nh5 nh5Var;
        AtomicReference atomicReferenceB = j.b(this.h.getPackageName());
        synchronized (atomicReferenceB) {
            try {
                nh5 nh5Var2 = (nh5) atomicReferenceB.get();
                if (nh5Var2 == null || ym5.c(nh5Var2.b) || nh5Var2.b.equals("E") || nh5Var2.b.equals("0000000000000000000000000000000000000000000000000000000000000000")) {
                    ov5 ov5Var = this.i;
                    boolean z = true;
                    if (ym5.c((ov5Var == null || !ov5Var.q() || ym5.c(ov5Var.o().n())) ? null : ov5Var.o().n())) {
                        ov5 ov5Var2 = this.i;
                        if (ym5.c((ov5Var2 == null || !ov5Var2.q() || ym5.c(ov5Var2.o().n())) ? null : ov5Var2.o().n())) {
                            boolValueOf = Boolean.valueOf(ov5Var2 != null && ov5Var2.p() && ov5Var2.n().n() == 4);
                        } else {
                            boolValueOf = Boolean.FALSE;
                        }
                        i = (boolValueOf.booleanValue() && this.a.n) ? 4 : 3;
                    } else {
                        i = 5;
                    }
                    if (i != 3) {
                        z = false;
                    }
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    sr5 sr5Var = at5.b;
                    pr5 pr5Var = pr5.d;
                    Boolean bool = (Boolean) pr5Var.c.a(sr5Var);
                    String strC = ((Boolean) pr5Var.c.a(at5.a)).booleanValue() ? c() : null;
                    if (bool.booleanValue() && this.a.n && ym5.c(strC)) {
                        strC = d();
                    }
                    nh5 nh5Var3 = new nh5((String) this.e.invoke(null, this.h, boolValueOf2, strC));
                    if (ym5.c(nh5Var3.b) || nh5Var3.b.equals("E")) {
                        int i2 = i - 1;
                        if (i2 == 3) {
                            String strD = d();
                            if (!ym5.c(strD)) {
                                nh5Var3.b = strD;
                            }
                        } else if (i2 == 4) {
                            nh5Var3.b = this.i.o().n();
                        }
                    }
                    atomicReferenceB.set(nh5Var3);
                }
                nh5Var = (nh5) atomicReferenceB.get();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.d) {
            if (nh5Var != null) {
                try {
                    sb6 sb6Var = this.d;
                    String str = nh5Var.b;
                    if (sb6Var.T) {
                        sb6Var.h();
                        sb6Var.T = false;
                    }
                    uc5.t0((uc5) sb6Var.S, str);
                    sb6 sb6Var2 = this.d;
                    long j2 = nh5Var.c;
                    if (sb6Var2.T) {
                        sb6Var2.h();
                        sb6Var2.T = false;
                    }
                    uc5.m((uc5) sb6Var2.S, j2);
                    sb6 sb6Var3 = this.d;
                    String str2 = nh5Var.d;
                    if (sb6Var3.T) {
                        sb6Var3.h();
                        sb6Var3.T = false;
                    }
                    uc5.y0((uc5) sb6Var3.S, str2);
                    sb6 sb6Var4 = this.d;
                    String str3 = nh5Var.e;
                    if (sb6Var4.T) {
                        sb6Var4.h();
                        sb6Var4.T = false;
                    }
                    uc5.v((uc5) sb6Var4.S, str3);
                    sb6 sb6Var5 = this.d;
                    String str4 = nh5Var.f;
                    if (sb6Var5.T) {
                        sb6Var5.h();
                        sb6Var5.T = false;
                    }
                    uc5.w((uc5) sb6Var5.S, str4);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [jq5] */
    public final String c() {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            sr5 sr5Var = at5.c;
            pr5 pr5Var = pr5.d;
            byte[] bArrD = ym5.d((String) pr5Var.c.a(sr5Var));
            ArrayList arrayList = new ArrayList();
            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(bArrD)));
            if (!Build.TYPE.equals("user")) {
                arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(ym5.d((String) pr5Var.c.a(at5.d)))));
            }
            Context context = this.h;
            String packageName = context.getPackageName();
            this.a.getClass();
            if (Build.VERSION.SDK_INT <= 30 && !Build.VERSION.CODENAME.equals("S")) {
                return null;
            }
            final py5 py5Var = new py5();
            context.getPackageManager().requestChecksums(packageName, false, 8, arrayList, new PackageManager$OnChecksumsReadyListener() { // from class: jq5
                public final void onChecksumsReady(List list) {
                    py5 py5Var2 = py5Var;
                    if (list == null) {
                        py5Var2.j(null);
                        return;
                    }
                    try {
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            ApkChecksum apkChecksumD = pt4.d(list.get(i));
                            if (apkChecksumD.getType() == 8) {
                                byte[] value = apkChecksumD.getValue();
                                char[] cArr = ym5.a;
                                int length = value.length;
                                char[] cArr2 = new char[length + length];
                                for (int i2 = 0; i2 < value.length; i2++) {
                                    byte b = value[i2];
                                    int i3 = i2 + i2;
                                    char[] cArr3 = ym5.a;
                                    cArr2[i3] = cArr3[(b & 255) >>> 4];
                                    cArr2[i3 + 1] = cArr3[b & 15];
                                }
                                py5Var2.j(new String(cArr2));
                                return;
                            }
                        }
                        py5Var2.j(null);
                    } catch (Throwable unused) {
                        py5Var2.j(null);
                    }
                }
            });
            return (String) py5Var.get();
        } catch (PackageManager.NameNotFoundException | InterruptedException | NoClassDefFoundError | CertificateEncodingException | CertificateException | ExecutionException unused) {
            return null;
        }
    }

    public final String d() {
        try {
            Future future = this.a.k;
            if (future != null) {
                future.get();
            }
            uc5 uc5Var = this.a.j;
            if (uc5Var == null || !uc5Var.U()) {
                return null;
            }
            return uc5Var.e0();
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }
}
