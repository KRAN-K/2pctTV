package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class pj3 {
    private final String zza = "com.google.android.gms.ads.adshield.AdShieldCreatorImpl";
    private Object zzb;

    public abstract Object getRemoteCreator(IBinder iBinder);

    public final Object getRemoteCreatorInstance(Context context) throws oj3 {
        Context contextCreatePackageContext;
        if (this.zzb == null) {
            k26.h(context);
            int i = ni1.c;
            try {
                contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused) {
                contextCreatePackageContext = null;
            }
            if (contextCreatePackageContext == null) {
                throw new oj3("Could not get remote context.");
            }
            try {
                this.zzb = getRemoteCreator((IBinder) contextCreatePackageContext.getClassLoader().loadClass(this.zza).newInstance());
            } catch (ClassNotFoundException e) {
                throw new oj3("Could not load creator class.", e);
            } catch (IllegalAccessException e2) {
                throw new oj3("Could not access creator.", e2);
            } catch (InstantiationException e3) {
                throw new oj3("Could not instantiate creator.", e3);
            }
        }
        return this.zzb;
    }
}
