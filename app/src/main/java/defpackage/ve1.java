package defpackage;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ve1 implements z44 {
    public final SQLiteProgram R;

    public ve1(SQLiteProgram sQLiteProgram) {
        xv1.f(sQLiteProgram, "delegate");
        this.R = sQLiteProgram;
    }

    @Override // defpackage.z44
    public final void H(int i) {
        this.R.bindNull(i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.R.close();
    }

    @Override // defpackage.z44
    public final void h(int i, String str) {
        xv1.f(str, "value");
        this.R.bindString(i, str);
    }

    @Override // defpackage.z44
    public final void i(int i, double d) {
        this.R.bindDouble(i, d);
    }

    @Override // defpackage.z44
    public final void p(int i, long j) {
        this.R.bindLong(i, j);
    }

    @Override // defpackage.z44
    public final void t(int i, byte[] bArr) {
        this.R.bindBlob(i, bArr);
    }
}
