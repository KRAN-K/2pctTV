package defpackage;

import android.content.ContentResolver;
import android.content.res.AssetManager;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class gh implements qm0 {
    public final /* synthetic */ int R;
    public Object S;
    public final Comparable T;
    public final Object U;

    public /* synthetic */ gh(int i, Comparable comparable, Object obj) {
        this.R = i;
        this.U = obj;
        this.T = comparable;
    }

    @Override // defpackage.qm0
    public final void c() {
        switch (this.R) {
            case 0:
                Object obj = this.S;
                if (obj != null) {
                    try {
                        g(obj);
                    } catch (IOException unused) {
                        return;
                    }
                    break;
                }
                break;
            default:
                Object obj2 = this.S;
                if (obj2 != null) {
                    try {
                        g(obj2);
                    } catch (IOException unused2) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // defpackage.qm0
    public final void cancel() {
        int i = this.R;
    }

    @Override // defpackage.qm0
    public final void d(sa3 sa3Var, pm0 pm0Var) {
        switch (this.R) {
            case 0:
                try {
                    Object objI = i((AssetManager) this.U, (String) this.T);
                    this.S = objI;
                    pm0Var.g(objI);
                } catch (IOException e) {
                    Log.isLoggable("AssetPathFetcher", 3);
                    pm0Var.f(e);
                }
                break;
            default:
                try {
                    Object objH = h((ContentResolver) this.U, (Uri) this.T);
                    this.S = objH;
                    pm0Var.g(objH);
                } catch (FileNotFoundException e2) {
                    Log.isLoggable("LocalUriFetcher", 3);
                    pm0Var.f(e2);
                    return;
                }
                break;
        }
    }

    @Override // defpackage.qm0
    public final int e() {
        switch (this.R) {
        }
        return 1;
    }

    public abstract void g(Object obj);

    public abstract Object h(ContentResolver contentResolver, Uri uri);

    public abstract Object i(AssetManager assetManager, String str);

    private final void b() {
    }

    private final void f() {
    }
}
