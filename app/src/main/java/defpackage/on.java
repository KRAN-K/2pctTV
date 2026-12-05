package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class on implements Supplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ on(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.a) {
            case 0:
                try {
                    Object obj = j02.a.submit(new cn0(this.b, 3)).get(3000L, TimeUnit.MILLISECONDS);
                    xv1.c(obj);
                    return (i02) obj;
                } catch (TimeoutException unused) {
                    return new i02("timeout", null);
                } catch (Throwable th) {
                    th = th;
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        th = cause;
                    }
                    return new i02(th.getClass().getName(), null);
                }
            default:
                return new z14(this.b);
        }
    }
}
