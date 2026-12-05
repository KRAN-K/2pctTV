package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zv0 {
    public final String a;
    public final long[] b;
    public final ArrayList c;
    public final ArrayList d;
    public boolean e;
    public boolean f;
    public qa1 g;
    public int h;
    public long i;
    public final /* synthetic */ dw0 j;

    public zv0(dw0 dw0Var, String str) {
        xv1.f(str, "key");
        this.j = dw0Var;
        this.a = str;
        dw0Var.getClass();
        this.b = new long[2];
        this.c = new ArrayList();
        this.d = new ArrayList();
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i = 0; i < 2; i++) {
            sb.append(i);
            this.c.add(new File(this.j.R, sb.toString()));
            sb.append(".tmp");
            this.d.add(new File(this.j.R, sb.toString()));
            sb.setLength(length);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [nh] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    public final bw0 a() {
        byte[] bArr = kw4.a;
        if (!this.e) {
            return null;
        }
        dw0 dw0Var = this.j;
        if (!dw0Var.a0 && (this.g != null || this.f)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long[] jArr = (long[]) this.b.clone();
        int i = 0;
        for (int i2 = 0; i2 < 2; i2++) {
            try {
                File file = (File) this.c.get(i2);
                xv1.f(file, "file");
                Logger logger = wt2.a;
                ?? nhVar = new nh(new FileInputStream(file), sb4.d, 1);
                if (!dw0Var.a0) {
                    this.h++;
                    nhVar = new yv0(nhVar, dw0Var, this);
                }
                arrayList.add(nhVar);
            } catch (FileNotFoundException unused) {
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    kw4.d((rx3) obj);
                }
                try {
                    dw0Var.J(this);
                    return null;
                } catch (IOException unused2) {
                    return null;
                }
            }
        }
        return new bw0(this.j, this.a, this.i, arrayList, jArr);
    }
}
