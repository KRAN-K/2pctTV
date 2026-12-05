package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fd implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ Context S;

    public /* synthetic */ fd(Context context, int i) {
        this.R = i;
        this.S = context;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006c  */
    @Override // java.lang.Runnable
    public final void run() {
        j62 j62Var;
        switch (this.R) {
            case 0:
                int i = Build.VERSION.SDK_INT;
                if (i >= 33) {
                    Context context = this.S;
                    ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (i >= 33) {
                            Object objB = jd.b();
                            if (objB != null) {
                                j62Var = new j62(new k62(hd.a(objB)));
                            } else {
                                j62Var = j62.b;
                            }
                        } else {
                            j62Var = jd.T;
                            if (j62Var == null) {
                                j62Var = j62.b;
                            }
                        }
                        if (j62Var.a.a.isEmpty()) {
                            String strE = gv1.e(context);
                            Object systemService = context.getSystemService("locale");
                            if (systemService != null) {
                                hd.b(systemService, gd.a(strE));
                            }
                        }
                        context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                jd.W = true;
                break;
            case 1:
                jd.o(this.S);
                break;
            case 2:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new fd(this.S, 3));
                break;
            default:
                nj5.e(this.S, new z7(3), nj5.a, false);
                break;
        }
    }
}
