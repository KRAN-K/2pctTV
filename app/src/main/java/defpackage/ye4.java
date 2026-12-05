package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ye4 extends ContextWrapper {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ye4(Context context, int i) {
        super(context);
        this.a = i;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        switch (this.a) {
            case 1:
                Context applicationContext = getBaseContext().getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = getBaseContext();
                }
                xv1.c(applicationContext);
                return new ye4(applicationContext, 0);
            default:
                return super.getApplicationContext();
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        switch (this.a) {
            case 0:
                xv1.f(str, "name");
                Object systemService = super.getSystemService(str);
                return (str.equals("window") && (systemService instanceof WindowManager)) ? new ze4((WindowManager) systemService) : systemService;
            default:
                return super.getSystemService(str);
        }
    }
}
