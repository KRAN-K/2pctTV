package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xp0 implements bn0 {
    public final Context R;
    public final ArrayList S;
    public final bn0 T;
    public v91 U;
    public eh V;
    public wi0 W;
    public bn0 X;
    public lu4 Y;
    public zm0 Z;
    public xf3 a0;
    public bn0 b0;

    public xp0(Context context, bn0 bn0Var) {
        this.R = context.getApplicationContext();
        bn0Var.getClass();
        this.T = bn0Var;
        this.S = new ArrayList();
    }

    public static void c(bn0 bn0Var, pj4 pj4Var) {
        if (bn0Var != null) {
            bn0Var.f(pj4Var);
        }
    }

    public final void a(bn0 bn0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.S;
            if (i >= arrayList.size()) {
                return;
            }
            bn0Var.f((pj4) arrayList.get(i));
            i++;
        }
    }

    @Override // defpackage.bn0
    public final void close() {
        bn0 bn0Var = this.b0;
        if (bn0Var != null) {
            try {
                bn0Var.close();
            } finally {
                this.b0 = null;
            }
        }
    }

    @Override // defpackage.bn0
    public final long e(in0 in0Var) {
        r26.g(this.b0 == null);
        Uri uri = in0Var.a;
        String scheme = uri.getScheme();
        int i = lw4.a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.R;
        if (zIsEmpty || "file".equals(scheme2)) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.U == null) {
                    v91 v91Var = new v91(false);
                    this.U = v91Var;
                    a(v91Var);
                }
                this.b0 = this.U;
            } else {
                if (this.V == null) {
                    eh ehVar = new eh(context);
                    this.V = ehVar;
                    a(ehVar);
                }
                this.b0 = this.V;
            }
        } else if ("asset".equals(scheme)) {
            if (this.V == null) {
                eh ehVar2 = new eh(context);
                this.V = ehVar2;
                a(ehVar2);
            }
            this.b0 = this.V;
        } else if ("content".equals(scheme)) {
            if (this.W == null) {
                wi0 wi0Var = new wi0(context);
                this.W = wi0Var;
                a(wi0Var);
            }
            this.b0 = this.W;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            bn0 bn0Var = this.T;
            if (zEquals) {
                if (this.X == null) {
                    try {
                        bn0 bn0Var2 = (bn0) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.X = bn0Var2;
                        a(bn0Var2);
                    } catch (ClassNotFoundException unused) {
                        qi5.g("Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        throw new RuntimeException("Error instantiating RTMP extension", e);
                    }
                    if (this.X == null) {
                        this.X = bn0Var;
                    }
                }
                this.b0 = this.X;
            } else if ("udp".equals(scheme)) {
                if (this.Y == null) {
                    lu4 lu4Var = new lu4();
                    this.Y = lu4Var;
                    a(lu4Var);
                }
                this.b0 = this.Y;
            } else if ("data".equals(scheme)) {
                if (this.Z == null) {
                    zm0 zm0Var = new zm0(false);
                    this.Z = zm0Var;
                    a(zm0Var);
                }
                this.b0 = this.Z;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.a0 == null) {
                    xf3 xf3Var = new xf3(context);
                    this.a0 = xf3Var;
                    a(xf3Var);
                }
                this.b0 = this.a0;
            } else {
                this.b0 = bn0Var;
            }
        }
        return this.b0.e(in0Var);
    }

    @Override // defpackage.bn0
    public final void f(pj4 pj4Var) {
        pj4Var.getClass();
        this.T.f(pj4Var);
        this.S.add(pj4Var);
        c(this.U, pj4Var);
        c(this.V, pj4Var);
        c(this.W, pj4Var);
        c(this.X, pj4Var);
        c(this.Y, pj4Var);
        c(this.Z, pj4Var);
        c(this.a0, pj4Var);
    }

    @Override // defpackage.bn0
    public final Uri getUri() {
        bn0 bn0Var = this.b0;
        if (bn0Var == null) {
            return null;
        }
        return bn0Var.getUri();
    }

    @Override // defpackage.bn0
    public final Map o() {
        bn0 bn0Var = this.b0;
        return bn0Var == null ? Collections.EMPTY_MAP : bn0Var.o();
    }

    @Override // defpackage.um0
    public final int read(byte[] bArr, int i, int i2) {
        bn0 bn0Var = this.b0;
        bn0Var.getClass();
        return bn0Var.read(bArr, i, i2);
    }
}
