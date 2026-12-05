package defpackage;

import java.io.Closeable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bw0 implements Closeable {
    public final String R;
    public final long S;
    public final ArrayList T;
    public final /* synthetic */ dw0 U;

    public bw0(dw0 dw0Var, String str, long j, ArrayList arrayList, long[] jArr) {
        xv1.f(str, "key");
        xv1.f(jArr, "lengths");
        this.U = dw0Var;
        this.R = str;
        this.S = j;
        this.T = arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList = this.T;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            kw4.d((rx3) obj);
        }
    }
}
