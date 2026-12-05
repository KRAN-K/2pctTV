package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class s35 {
    public static final t35 a;

    static {
        t35 df6Var;
        try {
            df6Var = new f34((WebViewProviderFactoryBoundaryInterface) kv.b(WebViewProviderFactoryBoundaryInterface.class, ed6.a()), 7);
        } catch (ClassNotFoundException unused) {
            df6Var = new df6(6);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
        a = df6Var;
    }
}
