package defpackage;

import android.content.Context;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.net.SocketAddress;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.clipbox.player.R;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p50 extends v54 implements rf1 {
    public final /* synthetic */ int R = 0;
    public /* synthetic */ Object S;
    public final /* synthetic */ long T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p50(Context context, long j, df1 df1Var, sk0 sk0Var, LinkedHashMap linkedHashMap, Set set, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = context;
        this.T = j;
        this.V = df1Var;
        this.W = sk0Var;
        this.X = linkedHashMap;
        this.Y = set;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                p50 p50Var = new p50(this.U, this.T, (df1) this.V, (sk0) this.W, (LinkedHashMap) this.X, (Set) this.Y, qj0Var);
                p50Var.S = obj;
                return p50Var;
            default:
                p50 p50Var2 = new p50((PlayerActivity) this.U, (String) this.V, (k9) this.W, (vw0) this.X, this.T, (StreamSource) this.Y, qj0Var);
                p50Var2.S = obj;
                return p50Var2;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                return ((p50) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            default:
                p50 p50Var = (p50) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                p50Var.invokeSuspend(pu4Var);
                return pu4Var;
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        boolean z;
        boolean z2;
        String string;
        Object objA;
        String str;
        boolean z3 = false;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                sk0 sk0Var = (sk0) this.S;
                ConcurrentHashMap concurrentHashMap = u50.a;
                Context context = this.U;
                long j = this.T;
                o50 o50Var = new o50((df1) this.V, sk0Var, (sk0) this.W, (LinkedHashMap) this.X, (Set) this.Y, 0);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    InetAddress byName = InetAddress.getByName("239.255.255.250");
                    List listV = jc0.v("urn:schemas-upnp-org:service:AVTransport:1", "urn:schemas-upnp-org:device:MediaRenderer:1", "upnp:rootdevice");
                    MulticastSocket multicastSocket = new MulticastSocket((SocketAddress) null);
                    try {
                        multicastSocket.setReuseAddress(true);
                        multicastSocket.bind(new InetSocketAddress(0));
                        rm1 rm1Var = rm1.h;
                        String strB = ed6.b(context);
                        if (strB != null) {
                            try {
                                InetAddress byName2 = InetAddress.getByName(strB);
                                NetworkInterface byInetAddress = NetworkInterface.getByInetAddress(byName2);
                                if (byInetAddress != null) {
                                    multicastSocket.setNetworkInterface(byInetAddress);
                                    multicastSocket.setInterface(byName2);
                                }
                            } catch (Exception e) {
                                e.getMessage();
                            }
                            break;
                        }
                        multicastSocket.setSoTimeout(1000);
                        ArrayList arrayList2 = new ArrayList(kc0.B(listV, 10));
                        Iterator it = listV.iterator();
                        while (it.hasNext()) {
                            String str2 = "M-SEARCH * HTTP/1.1\r\nHOST: 239.255.255.250:1900\r\nMAN: \"ssdp:discover\"\r\nMX: 2\r\nST: " + ((String) it.next()) + "\r\nUSER-AGENT: ClipBox/1.0\r\n\r\n";
                            Charset charset = StandardCharsets.US_ASCII;
                            xv1.e(charset, "US_ASCII");
                            byte[] bytes = str2.getBytes(charset);
                            xv1.e(bytes, "getBytes(...)");
                            arrayList2.add(new DatagramPacket(bytes, bytes.length, byName, 1900));
                        }
                        u50.i(arrayList2, multicastSocket);
                        long jCurrentTimeMillis = System.currentTimeMillis() + j;
                        long j2 = 1200;
                        long jCurrentTimeMillis2 = System.currentTimeMillis() + j2;
                        int i = 2048;
                        byte[] bArr = new byte[2048];
                        while (System.currentTimeMillis() < jCurrentTimeMillis) {
                            if (System.currentTimeMillis() >= jCurrentTimeMillis2) {
                                u50.i(arrayList2, multicastSocket);
                                jCurrentTimeMillis2 = System.currentTimeMillis() + j2;
                            }
                            DatagramPacket datagramPacket = new DatagramPacket(bArr, i);
                            try {
                                multicastSocket.receive(datagramPacket);
                                byte[] data = datagramPacket.getData();
                                try {
                                    xv1.e(data, "getData(...)");
                                    int length = datagramPacket.getLength();
                                    Charset charset2 = StandardCharsets.US_ASCII;
                                    xv1.e(charset2, "US_ASCII");
                                    arrayList = arrayList2;
                                    try {
                                        z = false;
                                        try {
                                            Matcher matcher = Pattern.compile("(?i)LOCATION:\\s*(.*)").matcher(new String(data, 0, length, charset2));
                                            if (matcher.find()) {
                                                z2 = true;
                                                try {
                                                    String strGroup = matcher.group(1);
                                                    if (strGroup != null && (string = c24.p0(strGroup).toString()) != null && linkedHashSet.add(string)) {
                                                        o50Var.invoke(string);
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            } else {
                                                z2 = true;
                                            }
                                        } catch (Exception unused2) {
                                        }
                                    } catch (Exception unused3) {
                                        z = false;
                                    }
                                } catch (Exception unused4) {
                                    arrayList = arrayList2;
                                }
                            } catch (Exception unused5) {
                                arrayList = arrayList2;
                                z = z3;
                            }
                            arrayList2 = arrayList;
                            i = 2048;
                            z3 = z;
                            break;
                        }
                        multicastSocket.close();
                        return ic0.w0(linkedHashSet);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            s66.a(multicastSocket, th);
                            throw th2;
                        }
                    }
                } catch (Exception e2) {
                    sc0.r("SSDP search failed: ", e2.getMessage(), "CastManager");
                }
                break;
            default:
                pu4 pu4Var = pu4.a;
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                PlayerActivity playerActivity = (PlayerActivity) this.U;
                if (!playerActivity.J6) {
                    String str3 = (String) this.V;
                    if (str3 == null) {
                        try {
                            ((k9) this.W).dismiss();
                        } catch (Throwable th3) {
                            o56.a(th3);
                        }
                        PlayerActivity playerActivity2 = (PlayerActivity) this.U;
                        String string2 = playerActivity2.getString(R.string.cast_proxy_failed);
                        xv1.e(string2, "getString(...)");
                        df6.p(playerActivity2, string2, true);
                    } else {
                        playerActivity.L2 = str3;
                        rm1 rm1Var2 = rm1.h;
                        String str4 = playerActivity.G7;
                        if (str4 == null) {
                            str4 = TranslateLanguage.ENGLISH;
                        }
                        rm1.p = str4;
                        g71 g71Var = ((PlayerActivity) this.U).t0;
                        long duration = (g71Var != null ? g71Var.getDuration() : 0L) / ((long) 1000);
                        rm1.q = duration >= 0 ? duration : 0L;
                        PlayerActivity playerActivity3 = (PlayerActivity) this.U;
                        String str5 = playerActivity3.F7;
                        if (str5 != null) {
                            try {
                                String str6 = playerActivity3.L2;
                                if (str6 != null) {
                                    String strK0 = c24.k0(str6, '/', str6);
                                    rm1 rm1Var3 = rm1.h;
                                    byte[] bytes2 = playerActivity3.U0(playerActivity3.I7, str5).getBytes(u80.a);
                                    xv1.e(bytes2, "getBytes(...)");
                                    rm1.o = bytes2;
                                    int i2 = playerActivity3.l2 + 1;
                                    playerActivity3.l2 = i2;
                                    objA = cd2.m(i2, strK0, "/subtitle.srt?v=");
                                } else {
                                    objA = null;
                                }
                            } catch (Throwable th4) {
                                objA = o56.a(th4);
                            }
                            if (objA instanceof dm3) {
                                objA = null;
                            }
                            str = (String) objA;
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            rm1 rm1Var4 = rm1.h;
                            rm1.r = false;
                        } else {
                            rm1 rm1Var5 = rm1.h;
                            rm1.r = true;
                            PlayerActivity playerActivity4 = (PlayerActivity) this.U;
                            String str7 = playerActivity4.F7;
                            if (str7 != null) {
                                try {
                                    playerActivity4.y3(str7);
                                } catch (Throwable th5) {
                                    o56.a(th5);
                                }
                            }
                        }
                        PlayerActivity playerActivity5 = (PlayerActivity) this.U;
                        playerActivity5.N2 = str;
                        playerActivity5.I6 = playerActivity5.F7 != null;
                        l46.c(pi5.a(playerActivity5), null, new h23((PlayerActivity) this.U, (vw0) this.X, (String) this.V, str, this.T, (StreamSource) this.Y, (k9) this.W, null), 3);
                    }
                    break;
                } else {
                    try {
                        rm1 rm1Var6 = rm1.h;
                        ed6.d();
                    } catch (Throwable th6) {
                        o56.a(th6);
                    }
                    break;
                }
                return pu4Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p50(PlayerActivity playerActivity, String str, k9 k9Var, vw0 vw0Var, long j, StreamSource streamSource, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = playerActivity;
        this.V = str;
        this.W = k9Var;
        this.X = vw0Var;
        this.T = j;
        this.Y = streamSource;
    }
}
