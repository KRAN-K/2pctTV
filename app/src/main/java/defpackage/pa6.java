package defpackage;

import android.content.Context;
import java.lang.reflect.Method;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class pa6 {
    public static void a(Throwable th, Throwable th2) {
        xv1.f(th, "<this>");
        xv1.f(th2, "exception");
        if (th != th2) {
            Integer num = pw1.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = zy2.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static qw2 b(Context context) {
        float f = context.getResources().getDisplayMetrics().density;
        j93 j93Var = j93.a;
        return j93.p0(context) ? new qw2(Integer.valueOf(j93.R(context, 220.0f)), Integer.valueOf(j93.R(context, 124.0f))) : new qw2(Integer.valueOf(j93.R(context, context.getResources().getDimension(R.dimen.tv_poster_width) / f)), Integer.valueOf(j93.R(context, context.getResources().getDimension(R.dimen.tv_poster_height) / f)));
    }
}
