package defpackage;

import android.util.Log;
import com.google.ads.interactivemedia.v3.impl.data.zzck;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class yy2 {
    public static volatile yy2 a;
    public static final Logger b;

    /* JADX WARN: Code duplicated, block: B:26:0x0071 A[PHI: r2
  0x0071: PHI (r2v3 yy2) = (r2v1 yy2), (r2v4 yy2) binds: [B:65:0x0154, B:25:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00db  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x0158  */
    static {
        yy2 yy2Var;
        String property;
        yy2 bx1Var = null;
        if (gl0.x()) {
            for (Map.Entry entry : fa.b.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Logger logger = Logger.getLogger(str);
                if (fa.a.add(logger)) {
                    logger.setUseParentHandlers(false);
                    logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(ga.a);
                }
            }
            yy2Var = w9.d ? new w9() : null;
            if (yy2Var == null) {
                bx1Var = ja.e ? new ja() : null;
                xv1.c(bx1Var);
                yy2Var = bx1Var;
            }
        } else if ("Conscrypt".equals(Security.getProviders()[0].getName())) {
            yy2Var = jh0.d ? new jh0() : null;
            if (yy2Var == null) {
                if (!"BC".equals(Security.getProviders()[0].getName())) {
                    if (gv.d) {
                        yy2Var = new gv();
                    } else {
                        yy2Var = null;
                    }
                    if (yy2Var == null) {
                        if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                            if (cv2.d) {
                                yy2Var = new cv2();
                            } else {
                                yy2Var = null;
                            }
                            if (yy2Var == null) {
                                if (cx1.c) {
                                    yy2Var = new cx1();
                                } else {
                                    yy2Var = null;
                                }
                                if (yy2Var == null) {
                                    property = System.getProperty("java.specification.version", zzck.UNKNOWN_CONTENT_TYPE);
                                    xv1.e(property, "jvmVersion");
                                    if (Integer.parseInt(property) < 9) {
                                        Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                        Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                        Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                        Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                        Method method = cls.getMethod("put", SSLSocket.class, cls2);
                                        Method method2 = cls.getMethod("get", SSLSocket.class);
                                        Method method3 = cls.getMethod("remove", SSLSocket.class);
                                        xv1.e(method, "putMethod");
                                        xv1.e(method2, "getMethod");
                                        xv1.e(method3, "removeMethod");
                                        xv1.e(cls3, "clientProviderClass");
                                        xv1.e(cls4, "serverProviderClass");
                                        bx1Var = new bx1(method, method2, method3, cls3, cls4);
                                    }
                                    if (bx1Var != null) {
                                        yy2Var = bx1Var;
                                    } else {
                                        yy2Var = new yy2();
                                    }
                                }
                            }
                        } else {
                            if (cx1.c) {
                                yy2Var = new cx1();
                            } else {
                                yy2Var = null;
                            }
                            if (yy2Var == null) {
                                property = System.getProperty("java.specification.version", zzck.UNKNOWN_CONTENT_TYPE);
                                xv1.e(property, "jvmVersion");
                                if (Integer.parseInt(property) < 9) {
                                    Class<?> cls5 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                    Class<?> cls6 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                    Class<?> cls7 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                    Class<?> cls8 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                    Method method4 = cls5.getMethod("put", SSLSocket.class, cls6);
                                    Method method5 = cls5.getMethod("get", SSLSocket.class);
                                    Method method6 = cls5.getMethod("remove", SSLSocket.class);
                                    xv1.e(method4, "putMethod");
                                    xv1.e(method5, "getMethod");
                                    xv1.e(method6, "removeMethod");
                                    xv1.e(cls7, "clientProviderClass");
                                    xv1.e(cls8, "serverProviderClass");
                                    bx1Var = new bx1(method4, method5, method6, cls7, cls8);
                                }
                                if (bx1Var != null) {
                                    yy2Var = bx1Var;
                                } else {
                                    yy2Var = new yy2();
                                }
                            }
                        }
                    }
                } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                    if (cx1.c) {
                        yy2Var = new cx1();
                    } else {
                        yy2Var = null;
                    }
                    if (yy2Var == null) {
                        property = System.getProperty("java.specification.version", zzck.UNKNOWN_CONTENT_TYPE);
                        xv1.e(property, "jvmVersion");
                        if (Integer.parseInt(property) < 9) {
                            Class<?> cls9 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls10 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> cls11 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> cls12 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method method7 = cls9.getMethod("put", SSLSocket.class, cls10);
                            Method method8 = cls9.getMethod("get", SSLSocket.class);
                            Method method9 = cls9.getMethod("remove", SSLSocket.class);
                            xv1.e(method7, "putMethod");
                            xv1.e(method8, "getMethod");
                            xv1.e(method9, "removeMethod");
                            xv1.e(cls11, "clientProviderClass");
                            xv1.e(cls12, "serverProviderClass");
                            bx1Var = new bx1(method7, method8, method9, cls11, cls12);
                        }
                        if (bx1Var != null) {
                            yy2Var = bx1Var;
                        } else {
                            yy2Var = new yy2();
                        }
                    }
                } else {
                    if (cv2.d) {
                        yy2Var = new cv2();
                    } else {
                        yy2Var = null;
                    }
                    if (yy2Var == null) {
                        if (cx1.c) {
                            yy2Var = new cx1();
                        } else {
                            yy2Var = null;
                        }
                        if (yy2Var == null) {
                            property = System.getProperty("java.specification.version", zzck.UNKNOWN_CONTENT_TYPE);
                            xv1.e(property, "jvmVersion");
                            if (Integer.parseInt(property) < 9) {
                                Class<?> cls13 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                Class<?> cls14 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                Class<?> cls15 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                Class<?> cls16 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                Method method10 = cls13.getMethod("put", SSLSocket.class, cls14);
                                Method method11 = cls13.getMethod("get", SSLSocket.class);
                                Method method12 = cls13.getMethod("remove", SSLSocket.class);
                                xv1.e(method10, "putMethod");
                                xv1.e(method11, "getMethod");
                                xv1.e(method12, "removeMethod");
                                xv1.e(cls15, "clientProviderClass");
                                xv1.e(cls16, "serverProviderClass");
                                bx1Var = new bx1(method10, method11, method12, cls15, cls16);
                            }
                            if (bx1Var != null) {
                                yy2Var = bx1Var;
                            } else {
                                yy2Var = new yy2();
                            }
                        }
                    }
                }
            }
        } else if (!"BC".equals(Security.getProviders()[0].getName())) {
            if (gv.d) {
                yy2Var = new gv();
            } else {
                yy2Var = null;
            }
            if (yy2Var == null) {
                if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                    if (cx1.c) {
                        yy2Var = new cx1();
                    } else {
                        yy2Var = null;
                    }
                    if (yy2Var == null) {
                        property = System.getProperty("java.specification.version", zzck.UNKNOWN_CONTENT_TYPE);
                        xv1.e(property, "jvmVersion");
                        if (Integer.parseInt(property) < 9) {
                            Class<?> cls17 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls18 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> cls19 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> cls110 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method method13 = cls17.getMethod("put", SSLSocket.class, cls18);
                            Method method14 = cls17.getMethod("get", SSLSocket.class);
                            Method method15 = cls17.getMethod("remove", SSLSocket.class);
                            xv1.e(method13, "putMethod");
                            xv1.e(method14, "getMethod");
                            xv1.e(method15, "removeMethod");
                            xv1.e(cls19, "clientProviderClass");
                            xv1.e(cls110, "serverProviderClass");
                            bx1Var = new bx1(method13, method14, method15, cls19, cls110);
                        }
                        if (bx1Var != null) {
                            yy2Var = bx1Var;
                        } else {
                            yy2Var = new yy2();
                        }
                    }
                } else {
                    if (cv2.d) {
                        yy2Var = new cv2();
                    } else {
                        yy2Var = null;
                    }
                    if (yy2Var == null) {
                        if (cx1.c) {
                            yy2Var = new cx1();
                        } else {
                            yy2Var = null;
                        }
                        if (yy2Var == null) {
                            property = System.getProperty("java.specification.version", zzck.UNKNOWN_CONTENT_TYPE);
                            xv1.e(property, "jvmVersion");
                            if (Integer.parseInt(property) < 9) {
                                Class<?> cls111 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                Class<?> cls112 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                Class<?> cls113 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                Class<?> cls114 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                Method method16 = cls111.getMethod("put", SSLSocket.class, cls112);
                                Method method17 = cls111.getMethod("get", SSLSocket.class);
                                Method method18 = cls111.getMethod("remove", SSLSocket.class);
                                xv1.e(method16, "putMethod");
                                xv1.e(method17, "getMethod");
                                xv1.e(method18, "removeMethod");
                                xv1.e(cls113, "clientProviderClass");
                                xv1.e(cls114, "serverProviderClass");
                                bx1Var = new bx1(method16, method17, method18, cls113, cls114);
                            }
                            if (bx1Var != null) {
                                yy2Var = bx1Var;
                            } else {
                                yy2Var = new yy2();
                            }
                        }
                    }
                }
            }
        } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
            if (cx1.c) {
                yy2Var = new cx1();
            } else {
                yy2Var = null;
            }
            if (yy2Var == null) {
                property = System.getProperty("java.specification.version", zzck.UNKNOWN_CONTENT_TYPE);
                try {
                    xv1.e(property, "jvmVersion");
                    if (Integer.parseInt(property) < 9) {
                        try {
                            Class<?> cls115 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls116 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> cls117 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> cls118 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method method19 = cls115.getMethod("put", SSLSocket.class, cls116);
                            Method method110 = cls115.getMethod("get", SSLSocket.class);
                            Method method111 = cls115.getMethod("remove", SSLSocket.class);
                            xv1.e(method19, "putMethod");
                            xv1.e(method110, "getMethod");
                            xv1.e(method111, "removeMethod");
                            xv1.e(cls117, "clientProviderClass");
                            xv1.e(cls118, "serverProviderClass");
                            bx1Var = new bx1(method19, method110, method111, cls117, cls118);
                        } catch (ClassNotFoundException | NoSuchMethodException unused) {
                        }
                    }
                } catch (NumberFormatException unused2) {
                }
                if (bx1Var != null) {
                    yy2Var = bx1Var;
                } else {
                    yy2Var = new yy2();
                }
            }
        } else {
            if (cv2.d) {
                yy2Var = new cv2();
            } else {
                yy2Var = null;
            }
            if (yy2Var == null) {
                if (cx1.c) {
                    yy2Var = new cx1();
                } else {
                    yy2Var = null;
                }
                if (yy2Var == null) {
                    property = System.getProperty("java.specification.version", zzck.UNKNOWN_CONTENT_TYPE);
                    xv1.e(property, "jvmVersion");
                    if (Integer.parseInt(property) < 9) {
                        Class<?> cls119 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls1110 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> cls1111 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> cls1112 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method method112 = cls119.getMethod("put", SSLSocket.class, cls1110);
                        Method method113 = cls119.getMethod("get", SSLSocket.class);
                        Method method114 = cls119.getMethod("remove", SSLSocket.class);
                        xv1.e(method112, "putMethod");
                        xv1.e(method113, "getMethod");
                        xv1.e(method114, "removeMethod");
                        xv1.e(cls1111, "clientProviderClass");
                        xv1.e(cls1112, "serverProviderClass");
                        bx1Var = new bx1(method112, method113, method114, cls1111, cls1112);
                    }
                    if (bx1Var != null) {
                        yy2Var = bx1Var;
                    } else {
                        yy2Var = new yy2();
                    }
                }
            }
        }
        a = yy2Var;
        b = Logger.getLogger(ut2.class.getName());
    }

    public static void i(String str, int i, Throwable th) {
        xv1.f(str, "message");
        b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public static /* synthetic */ void j(yy2 yy2Var, String str, int i) {
        int i2 = (i & 2) != 0 ? 4 : 5;
        yy2Var.getClass();
        i(str, i2, null);
    }

    public k66 b(X509TrustManager x509TrustManager) {
        return new gt(c(x509TrustManager));
    }

    public xk4 c(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        xv1.e(acceptedIssuers, "trustManager.acceptedIssuers");
        return new jt((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void d(SSLSocket sSLSocket, String str, List list) {
        xv1.f(list, "protocols");
    }

    public void e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        xv1.f(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i);
    }

    public String f(SSLSocket sSLSocket) {
        return null;
    }

    public Object g() {
        if (b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public boolean h(String str) {
        xv1.f(str, "hostname");
        return true;
    }

    public void k(Object obj, String str) {
        xv1.f(str, "message");
        if (obj == null) {
            str = str.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        i(str, 5, (Throwable) obj);
    }

    public SSLContext l() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        xv1.e(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory m(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextL = l();
            sSLContextL.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextL.getSocketFactory();
            xv1.e(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS: " + e, e);
        }
    }

    public X509TrustManager n() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        xv1.c(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                xv1.d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        String string = Arrays.toString(trustManagers);
        xv1.e(string, "toString(this)");
        throw new IllegalStateException("Unexpected default trust managers: ".concat(string).toString());
    }

    public final String toString() {
        return getClass().getSimpleName();
    }

    public void a(SSLSocket sSLSocket) {
    }
}
