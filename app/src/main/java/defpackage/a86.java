package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class a86 {
    public static final kk0 a(kk0 kk0Var, kk0 kk0Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        jd0 jd0Var = jd0.V;
        boolean zBooleanValue = ((Boolean) kk0Var.q(bool, jd0Var)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) kk0Var2.q(bool, jd0Var)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return kk0Var.J(kk0Var2);
        }
        jd0 jd0Var2 = new jd0(2, 9);
        h21 h21Var = h21.R;
        kk0 kk0Var3 = (kk0) kk0Var.q(h21Var, jd0Var2);
        Object objQ = kk0Var2;
        if (zBooleanValue2) {
            objQ = kk0Var2.q(h21Var, jd0.U);
        }
        return kk0Var3.J((kk0) objQ);
    }

    public static final kk0 b(sk0 sk0Var, kk0 kk0Var) {
        kk0 kk0VarA = a(sk0Var.g(), kk0Var, true);
        yr0 yr0Var = jw0.a;
        return (kk0VarA == yr0Var || kk0VarA.K(oi1.W) != null) ? kk0VarA : kk0VarA.J(yr0Var);
    }

    public static boolean c(Context context) {
        ApplicationInfo applicationInfo;
        Intent intentPutExtra = new Intent().addFlags(268435456).setAction("com.android.settings.panel.action.MEDIA_OUTPUT").putExtra("com.android.settings.panel.extra.PACKAGE_NAME", context.getPackageName());
        Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intentPutExtra, 0).iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if (activityInfo != null && (applicationInfo = activityInfo.applicationInfo) != null && (applicationInfo.flags & 129) != 0) {
                context.startActivity(intentPutExtra);
                return true;
            }
        }
        return false;
    }

    public static final nu4 d(qj0 qj0Var, kk0 kk0Var, Object obj) {
        nu4 nu4Var = null;
        if ((qj0Var instanceof uk0) && kk0Var.K(ou4.R) != null) {
            uk0 callerFrame = (uk0) qj0Var;
            while (!(callerFrame instanceof hw0) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof nu4) {
                    nu4Var = (nu4) callerFrame;
                    break;
                }
            }
            if (nu4Var != null) {
                nu4Var.g0(kk0Var, obj);
            }
        }
        return nu4Var;
    }
}
