package defpackage;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.ui.AdPageActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class c26 {
    public static final void a(i83 i83Var, hf0 hf0Var, String str) {
        xv1.f(i83Var, "<this>");
        xv1.f(hf0Var, "decoder");
        hl0 hl0VarN = hf0Var.n();
        i83Var.getClass();
        hl0VarN.getClass();
        ft4.g(1, null);
        throw null;
    }

    public static void b(zc zcVar, Uri uri) {
        String lowerCase;
        Object objA;
        Object objA2;
        xv1.f(uri, "uri");
        if (o26.g(uri)) {
            o26.j(zcVar);
            return;
        }
        String scheme = uri.getScheme();
        if (scheme != null) {
            lowerCase = scheme.toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (xv1.a(lowerCase, "https") || xv1.a(lowerCase, "http")) {
            Intent intentAddCategory = new Intent("android.intent.action.VIEW", uri).addCategory("android.intent.category.BROWSABLE");
            xv1.e(intentAddCategory, "addCategory(...)");
            try {
                objA = zcVar.getPackageManager().queryIntentActivities(intentAddCategory, 0);
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            Collection collection = (List) objA;
            if (collection == null) {
                collection = j21.R;
            }
            if (!collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
                    String str = activityInfo != null ? activityInfo.packageName : null;
                    if (str == null) {
                        str = "";
                    }
                    if (!c24.w(str, "frameworkpackagestubs", true)) {
                        try {
                            zcVar.startActivity(intentAddCategory);
                            objA2 = pu4.a;
                        } catch (Throwable th2) {
                            objA2 = o56.a(th2);
                        }
                        if (objA2 instanceof dm3) {
                            break;
                        } else {
                            return;
                        }
                    }
                }
            }
            try {
                zcVar.startActivity(new Intent(zcVar, (Class<?>) AdPageActivity.class).putExtra("url", uri.toString()));
            } catch (Throwable th3) {
                o56.a(th3);
            }
        }
    }
}
