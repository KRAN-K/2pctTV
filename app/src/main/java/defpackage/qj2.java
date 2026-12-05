package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qj2 implements qm0 {
    public static final String[] U = {"_data"};
    public final /* synthetic */ int R;
    public final Object S;
    public final Object T;

    public /* synthetic */ qj2(Object obj, Object obj2, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    @Override // defpackage.qm0
    public final Class a() {
        switch (this.R) {
            case 0:
                return File.class;
            default:
                return ((hy) this.T).a();
        }
    }

    @Override // defpackage.qm0
    public final void c() {
        int i = this.R;
    }

    @Override // defpackage.qm0
    public final void cancel() {
        int i = this.R;
    }

    @Override // defpackage.qm0
    public final void d(sa3 sa3Var, pm0 pm0Var) {
        switch (this.R) {
            case 0:
                Cursor cursorQuery = ((Context) this.S).getContentResolver().query((Uri) this.T, U, null, null, null);
                String string = null;
                if (cursorQuery != null) {
                    try {
                        string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                        cursorQuery.close();
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                    break;
                }
                if (!TextUtils.isEmpty(string)) {
                    pm0Var.g(new File(string));
                    return;
                }
                pm0Var.f(new FileNotFoundException("Failed to find file path for: " + ((Uri) this.T)));
                return;
            default:
                pm0Var.g(((hy) this.T).e((byte[]) this.S));
                return;
        }
    }

    @Override // defpackage.qm0
    public final int e() {
        switch (this.R) {
        }
        return 1;
    }

    private final void b() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }
}
