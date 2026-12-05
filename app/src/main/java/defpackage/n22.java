package defpackage;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class n22 {
    public static final ci1 b = new ci1("LibraryVersion");
    public static final n22 c = new n22();
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    public final String a(String str) throws Throwable {
        IOException e;
        ?? r3;
        InputStream resourceAsStream;
        ci1 ci1Var = b;
        k26.e(str, "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = this.a;
        if (concurrentHashMap.containsKey(str)) {
            return (String) concurrentHashMap.get(str);
        }
        Properties properties = new Properties();
        ?? r6 = 0;
        r6 = 0;
        r6 = 0;
        InputStream inputStream = null;
        try {
            try {
                resourceAsStream = n22.class.getResourceAsStream("/" + str + ".properties");
                try {
                    if (resourceAsStream != null) {
                        properties.load(resourceAsStream);
                        String property = properties.getProperty("version", null);
                        String str2 = str + " version is " + property;
                        r6 = property;
                        if (Log.isLoggable(ci1Var.a, 2)) {
                            ci1Var.e(str2);
                            r6 = property;
                        }
                    } else {
                        ci1Var.d("Failed to get app version for libraryName: " + str);
                    }
                } catch (IOException e2) {
                    e = e2;
                    ?? r9 = r6;
                    inputStream = resourceAsStream;
                    r3 = r9;
                    ci1Var.c("LibraryVersion", "Failed to get app version for libraryName: " + str, e);
                    InputStream inputStream2 = inputStream;
                    r6 = r3;
                    resourceAsStream = inputStream2;
                } catch (Throwable th) {
                    th = th;
                    r6 = resourceAsStream;
                    if (r6 != 0) {
                        sn0.a(r6);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
            r3 = 0;
        }
        if (resourceAsStream != null) {
            sn0.a(resourceAsStream);
        }
        if (r6 == 0) {
            ci1Var.a(".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
            r6 = "UNKNOWN";
        }
        concurrentHashMap.put(str, r6);
        return r6;
    }
}
