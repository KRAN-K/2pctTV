package defpackage;

import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionUriBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class c8 {
    public static volatile int b;
    public static volatile boolean c;
    public static volatile boolean d;
    public static volatile boolean e;
    public static volatile b8 g;
    public static final c8 a = new c8();
    public static final ArrayList f = new ArrayList();
    public static final ExecutorService h = Executors.newCachedThreadPool(new x7(0));
    public static final List i = jc0.v("clipbox.mov", "aqle3.com", "sootoarathus.net", "chagnougroalry.net", "dd133.com", "fedoq.com", "my.rtmark.net");

    public static Socket a(int i2, String str) throws SocketException {
        Object objA;
        Object objA2;
        try {
            ConcurrentHashMap concurrentHashMap = v04.a;
            objA = v04.d().lookup(str);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Throwable thA = em3.a(objA);
        if (thA != null) {
            thA.getMessage();
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        List<InetAddress> list = (List) objA;
        if (list == null) {
            list = j21.R;
        }
        for (InetAddress inetAddress : list) {
            Socket socket = new Socket();
            try {
                socket.connect(new InetSocketAddress(inetAddress, i2), ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS);
                objA2 = pu4.a;
            } catch (Throwable th2) {
                objA2 = o56.a(th2);
            }
            if (!(objA2 instanceof dm3)) {
                socket.setSoTimeout(0);
                return socket;
            }
            try {
                socket.close();
            } catch (Throwable th3) {
                o56.a(th3);
            }
        }
        return null;
    }

    public static void c(Socket socket, Socket socket2) {
        byte[] bArr = new byte[16384];
        try {
            InputStream inputStream = socket.getInputStream();
            OutputStream outputStream = socket2.getOutputStream();
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 < 0) {
                    return;
                }
                outputStream.write(bArr, 0, i2);
                outputStream.flush();
            }
        } catch (Throwable th) {
            o56.a(th);
        }
    }

    public static void d(String str) {
        if (k24.u(str, "https://", true)) {
            b8 b8Var = g;
            if (b8Var == null || !((String) b8Var.R).equals(str) || System.currentTimeMillis() - b8Var.S >= 150000) {
                h.execute(new y7(str, 0));
            }
        }
    }

    public static String e(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        do {
            int i2 = inputStream.read();
            if (i2 < 0) {
                if (sb.length() == 0) {
                    return null;
                }
                return sb.toString();
            }
            if (i2 == 10) {
                String string = sb.toString();
                xv1.e(string, "toString(...)");
                return c24.s0(string, '\r');
            }
            sb.append((char) i2);
        } while (sb.length() <= 16384);
        return null;
    }

    public static void f(Socket socket) {
        try {
            OutputStream outputStream = socket.getOutputStream();
            byte[] bytes = "HTTP/1.1 502 Bad Gateway\r\nContent-Length: 0\r\n\r\n".getBytes(u80.a);
            xv1.e(bytes, "getBytes(...)");
            outputStream.write(bytes);
        } catch (Throwable th) {
            o56.a(th);
        }
        try {
            socket.close();
        } catch (Throwable th2) {
            o56.a(th2);
        }
    }

    public static void g(Socket socket, Socket socket2) {
        try {
            socket.setSoTimeout(0);
        } catch (Throwable th) {
            o56.a(th);
        }
        h.execute(new g(socket2, socket, 2));
        try {
            c(socket, socket2);
        } catch (Throwable th2) {
            o56.a(th2);
        }
        try {
            socket.close();
        } catch (Throwable th3) {
            o56.a(th3);
        }
        try {
            socket2.close();
        } catch (Throwable th4) {
            o56.a(th4);
        }
    }

    public final synchronized void b() {
        Object objA;
        try {
            if (c || d) {
                return;
            }
            try {
                if (!bd6.d("PROXY_OVERRIDE")) {
                    return;
                }
                if (b == 0) {
                    try {
                        ServerSocket serverSocket = new ServerSocket();
                        serverSocket.bind(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), 0), 64);
                        h.execute(new d3(serverSocket, 3));
                        objA = Integer.valueOf(serverSocket.getLocalPort());
                    } catch (Throwable th) {
                        objA = o56.a(th);
                    }
                    if (objA instanceof dm3) {
                        objA = 0;
                    }
                    b = ((Number) objA).intValue();
                }
                if (b == 0) {
                    return;
                }
                try {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList.add(new be3("127.0.0.1:" + b));
                    arrayList2.add("127.0.0.1");
                    arrayList2.add("localhost");
                    arrayList2.add("[::1]");
                    k65 k65Var = new k65(13, arrayList, arrayList2, false);
                    if (!bd6.d("PROXY_OVERRIDE")) {
                        throw new UnsupportedOperationException("Proxy override not supported");
                    }
                    tj5.a.g0(k65Var, new z7(0), new d3(this, 1));
                    c = true;
                    Iterator it = i.iterator();
                    while (it.hasNext()) {
                        h.execute(new y7((String) it.next(), 1));
                    }
                } catch (Throwable th2) {
                    o56.a(th2);
                }
            } catch (Throwable th3) {
                d = true;
                th3.toString();
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
