package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pw4 {
    public static final /* synthetic */ int a = 0;

    static {
        String[] strArr = {"org.mozilla.javascript.VMBridge_custom", "org.mozilla.javascript.jdk18.VMBridge_jdk18"};
        for (int i = 0; i != 2; i++) {
            Class clsA = uh5.a(strArr[i]);
            if (clsA != null) {
                Object objNewInstance = null;
                try {
                    objNewInstance = clsA.getDeclaredConstructor(null).newInstance(null);
                } catch (IllegalAccessException | InstantiationException | LinkageError | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
                }
                if (objNewInstance != null) {
                    throw new ClassCastException();
                }
            }
        }
        throw new IllegalStateException("Failed to create VMBridge instance");
    }
}
