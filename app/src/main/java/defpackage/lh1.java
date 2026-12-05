package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lh1 implements dl3 {
    public final /* synthetic */ int a = 1;
    public final Object b;

    public lh1(ju juVar) {
        this.b = juVar;
    }

    @Override // defpackage.dl3
    public final boolean a(Object obj, lv2 lv2Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((Uri) obj).getScheme().equals("android.resource");
        }
    }

    @Override // defpackage.dl3
    public final al3 b(Object obj, int i, int i2, lv2 lv2Var) {
        switch (this.a) {
            case 0:
                return ku.e((ju) this.b, ((vz3) obj).b());
            default:
                return c((Uri) obj);
        }
    }

    public al3 c(Uri uri) {
        Context contextCreatePackageContext;
        int identifier;
        Drawable drawableB;
        String authority = uri.getAuthority();
        Context context = (Context) this.b;
        if (authority.equals(context.getPackageName())) {
            contextCreatePackageContext = context;
        } else {
            try {
                contextCreatePackageContext = context.createPackageContext(authority, 0);
            } catch (PackageManager.NameNotFoundException e) {
                if (!authority.contains(context.getPackageName())) {
                    throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
                }
                contextCreatePackageContext = context;
            }
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            List<String> pathSegments2 = uri.getPathSegments();
            String authority2 = uri.getAuthority();
            String str = pathSegments2.get(0);
            String str2 = pathSegments2.get(1);
            identifier = contextCreatePackageContext.getResources().getIdentifier(str2, str, authority2);
            if (identifier == 0) {
                identifier = Resources.getSystem().getIdentifier(str2, str, "android");
            }
            if (identifier == 0) {
                throw new IllegalArgumentException("Failed to find resource id for: " + uri);
            }
        } else {
            if (pathSegments.size() != 1) {
                throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
            }
            try {
                identifier = Integer.parseInt(uri.getPathSegments().get(0));
            } catch (NumberFormatException e2) {
                throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e2);
            }
        }
        try {
            if (m96.a) {
                drawableB = l26.h(contextCreatePackageContext, identifier);
            } else {
                Resources.Theme theme = contextCreatePackageContext.getTheme();
                Resources resources = contextCreatePackageContext.getResources();
                ThreadLocal threadLocal = ql3.a;
                drawableB = ll3.a(resources, identifier, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e3) {
            if (context.getPackageName().equals(contextCreatePackageContext.getPackageName())) {
                throw e3;
            }
            drawableB = gj0.b(contextCreatePackageContext, identifier);
        } catch (NoClassDefFoundError unused2) {
            m96.a = false;
        }
        if (drawableB != null) {
            return new eh1(drawableB, 1);
        }
        return null;
    }

    public lh1(Context context) {
        this.b = context.getApplicationContext();
    }
}
