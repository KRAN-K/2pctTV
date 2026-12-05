package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.CommonUtils;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class he6 {
    public static he5 i;
    public static final ve5 j = ve5.a(1, new Object[]{"optional-module-barcode", OptionalModuleUtils.BARCODE_MODULE_ID}, null);
    public final String a;
    public final String b;
    public final ce6 c;
    public final SharedPrefManager d;
    public final g94 e;
    public final g94 f;
    public final String g;
    public final int h;

    public he6(Context context, SharedPrefManager sharedPrefManager, ce6 ce6Var) {
        new HashMap();
        new HashMap();
        this.a = context.getPackageName();
        this.b = CommonUtils.getAppVersion(context);
        this.d = sharedPrefManager;
        this.c = ce6Var;
        df6.z();
        this.g = "common";
        this.e = MLTaskExecutor.getInstance().scheduleCallable(new wv0(this, 4));
        MLTaskExecutor mLTaskExecutor = MLTaskExecutor.getInstance();
        Objects.requireNonNull(sharedPrefManager);
        this.f = mLTaskExecutor.scheduleCallable(new wv0(sharedPrefManager, 5));
        ve5 ve5Var = j;
        this.h = ve5Var.containsKey("common") ? n01.c(context, (String) ve5Var.get("common"), false) : -1;
    }

    public final void a(v06 v06Var, RemoteModel remoteModel, int i2) {
        md6 md6VarA = od6.a();
        md6VarA.b = false;
        md6VarA.g = (byte) (md6VarA.g | 1);
        ModelType modelType = remoteModel.getModelType();
        if (modelType == null) {
            throw new NullPointerException("Null modelType");
        }
        md6VarA.d = modelType;
        md6VarA.e = p36.FAILED;
        md6VarA.a = e36.DOWNLOAD_FAILED;
        md6VarA.f = i2;
        md6VarA.g = (byte) (md6VarA.g | 4);
        MLTaskExecutor.workerThreadExecutor().execute(new c50(this, v06Var, md6VarA.a(), remoteModel, 5, false));
    }

    public final void b(v06 v06Var, RemoteModel remoteModel, e36 e36Var, boolean z, ModelType modelType, p36 p36Var) {
        md6 md6VarA = od6.a();
        md6VarA.b = z;
        md6VarA.g = (byte) (md6VarA.g | 1);
        if (modelType == null) {
            throw new NullPointerException("Null modelType");
        }
        md6VarA.d = modelType;
        md6VarA.a = e36Var;
        md6VarA.e = p36Var;
        MLTaskExecutor.workerThreadExecutor().execute(new c50(this, v06Var, md6VarA.a(), remoteModel, 5, false));
    }

    public final db6 c(String str, String str2) {
        he5 he5VarJ;
        db6 db6Var = new db6();
        db6Var.a = this.a;
        db6Var.b = this.b;
        synchronized (he6.class) {
            try {
                he5VarJ = i;
                if (he5VarJ == null) {
                    j62 j62Var = new j62(new k62(ig0.a(Resources.getSystem().getConfiguration())));
                    Object[] objArrCopyOf = new Object[4];
                    int i2 = 0;
                    int i3 = 0;
                    while (i2 < j62Var.c()) {
                        String strLanguageTagFromLocale = CommonUtils.languageTagFromLocale(j62Var.b(i2));
                        strLanguageTagFromLocale.getClass();
                        int i4 = i3 + 1;
                        int length = objArrCopyOf.length;
                        if (length < i4) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, bv2.f(length, i4));
                        }
                        objArrCopyOf[i3] = strLanguageTagFromLocale;
                        i2++;
                        i3 = i4;
                    }
                    he5VarJ = tc5.j(i3, objArrCopyOf);
                    i = he5VarJ;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        db6Var.e = he5VarJ;
        db6Var.h = Boolean.TRUE;
        db6Var.d = str;
        db6Var.c = str2;
        db6Var.f = this.f.l() ? (String) this.f.j() : this.d.getMlSdkInstanceId();
        db6Var.j = 10;
        db6Var.k = Integer.valueOf(this.h);
        return db6Var;
    }
}
