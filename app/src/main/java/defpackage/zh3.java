package defpackage;

import android.os.Build;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zh3 extends gl0 {
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zh3(int i) {
        super(25);
        this.S = i;
    }

    @Override // defpackage.gl0
    public String t(Method method, int i) {
        switch (this.S) {
            case 1:
                Parameter parameter = method.getParameters()[i];
                if (!parameter.isNamePresent()) {
                    return super.t(method, i);
                }
                return "parameter '" + parameter.getName() + '\'';
            default:
                return super.t(method, i);
        }
    }

    @Override // defpackage.gl0
    public final Object w(Method method, Class cls, Object obj, Object[] objArr) {
        switch (this.S) {
            case 0:
                if (Build.VERSION.SDK_INT >= 26) {
                    return u86.a(method, cls, obj, objArr);
                }
                throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
            default:
                return u86.a(method, cls, obj, objArr);
        }
    }

    @Override // defpackage.gl0
    public final boolean y(Method method) {
        switch (this.S) {
            case 0:
                break;
        }
        return method.isDefault();
    }
}
