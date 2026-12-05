package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class je3 implements qm0 {
    public static final String[] b0 = {"_data"};
    public final Context R;
    public final hm2 S;
    public final hm2 T;
    public final Uri U;
    public final int V;
    public final int W;
    public final lv2 X;
    public final Class Y;
    public volatile boolean Z;
    public volatile qm0 a0;

    public je3(Context context, hm2 hm2Var, hm2 hm2Var2, Uri uri, int i, int i2, lv2 lv2Var, Class cls) {
        this.R = context.getApplicationContext();
        this.S = hm2Var;
        this.T = hm2Var2;
        this.U = uri;
        this.V = i;
        this.W = i2;
        this.X = lv2Var;
        this.Y = cls;
    }

    @Override // defpackage.qm0
    public final Class a() {
        return this.Y;
    }

    public final qm0 b() throws Throwable {
        gm2 gm2VarB;
        boolean zIsExternalStorageLegacy = Environment.isExternalStorageLegacy();
        Cursor cursor = null;
        lv2 lv2Var = this.X;
        int i = this.W;
        int i2 = this.V;
        Context context = this.R;
        if (zIsExternalStorageLegacy) {
            Uri uri = this.U;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, b0, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            if (TextUtils.isEmpty(string)) {
                                throw new FileNotFoundException("File path was empty in media store for: " + uri);
                            }
                            File file = new File(string);
                            cursorQuery.close();
                            gm2VarB = this.S.b(file, i2, i, lv2Var);
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            int iCheckSelfPermission = context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION");
            Uri requireOriginal = this.U;
            if (iCheckSelfPermission == 0) {
                requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
            }
            gm2VarB = this.T.b(requireOriginal, i2, i, lv2Var);
        }
        if (gm2VarB != null) {
            return gm2VarB.c;
        }
        return null;
    }

    @Override // defpackage.qm0
    public final void c() {
        qm0 qm0Var = this.a0;
        if (qm0Var != null) {
            qm0Var.c();
        }
    }

    @Override // defpackage.qm0
    public final void cancel() {
        this.Z = true;
        qm0 qm0Var = this.a0;
        if (qm0Var != null) {
            qm0Var.cancel();
        }
    }

    @Override // defpackage.qm0
    public final void d(sa3 sa3Var, pm0 pm0Var) throws Throwable {
        try {
            qm0 qm0VarB = b();
            if (qm0VarB == null) {
                pm0Var.f(new IllegalArgumentException("Failed to build fetcher for: " + this.U));
            } else {
                this.a0 = qm0VarB;
                if (this.Z) {
                    cancel();
                } else {
                    qm0VarB.d(sa3Var, pm0Var);
                }
            }
        } catch (FileNotFoundException e) {
            pm0Var.f(e);
        }
    }

    @Override // defpackage.qm0
    public final int e() {
        return 1;
    }
}
