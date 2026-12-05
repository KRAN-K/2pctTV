package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class wh2 implements vh2 {
    public static final boolean c = ci2.b;
    public Context a;
    public ContentResolver b;

    public wh2(Context context) {
        this.a = context;
        this.b = context.getContentResolver();
        this.a = context;
    }

    @Override // defpackage.vh2
    public boolean a(zh2 zh2Var) {
        if (this.a.checkPermission("android.permission.MEDIA_CONTENT_CONTROL", zh2Var.b, zh2Var.c) == 0) {
            return true;
        }
        boolean z = false;
        try {
            if (this.a.getPackageManager().getApplicationInfo(zh2Var.a, 0) != null) {
                if (b(zh2Var, "android.permission.STATUS_BAR_SERVICE") || b(zh2Var, "android.permission.MEDIA_CONTENT_CONTROL") || zh2Var.c == 1000) {
                    z = true;
                    break;
                }
                String string = Settings.Secure.getString(this.b, "enabled_notification_listeners");
                if (string != null) {
                    for (String str : string.split(":")) {
                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                        if (componentNameUnflattenFromString != null && componentNameUnflattenFromString.getPackageName().equals(zh2Var.a)) {
                            z = true;
                            break;
                        }
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            if (c) {
                String str2 = zh2Var.a;
            }
        }
        return z;
    }

    public final boolean b(zh2 zh2Var, String str) {
        int i = zh2Var.b;
        if (i < 0) {
            return this.a.getPackageManager().checkPermission(str, zh2Var.a) == 0;
        }
        return this.a.checkPermission(str, i, zh2Var.c) == 0;
    }
}
