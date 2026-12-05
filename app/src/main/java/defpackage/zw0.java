package defpackage;

import java.io.EOFException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zw0 {
    public static final /* synthetic */ int a = 0;

    static {
        Charset charset = StandardCharsets.US_ASCII;
    }

    public static ArrayList a(uy uyVar, String str) throws EOFException, UnknownHostException {
        xv1.f(str, "hostname");
        xv1.f(uyVar, "byteString");
        ArrayList arrayList = new ArrayList();
        hx hxVar = new hx();
        hxVar.W(uyVar);
        hxVar.readShort();
        short s = hxVar.readShort();
        if (((s & 65535) >> 15) == 0) {
            throw new IllegalArgumentException("not a response");
        }
        int i = s & 15;
        if (i == 2) {
            throw new UnknownHostException(str.concat(": SERVFAIL"));
        }
        if (i == 3) {
            throw new UnknownHostException(str.concat(": NXDOMAIN"));
        }
        int i2 = hxVar.readShort() & 65535;
        int i3 = hxVar.readShort() & 65535;
        hxVar.readShort();
        hxVar.readShort();
        for (int i4 = 0; i4 < i2; i4++) {
            byte b = hxVar.readByte();
            if (b < 0) {
                hxVar.skip(1L);
            } else {
                while (b > 0) {
                    hxVar.skip(b);
                    b = hxVar.readByte();
                }
            }
            hxVar.readShort();
            hxVar.readShort();
        }
        for (int i5 = 0; i5 < i3; i5++) {
            byte b2 = hxVar.readByte();
            if (b2 < 0) {
                hxVar.skip(1L);
            } else {
                while (b2 > 0) {
                    hxVar.skip(b2);
                    b2 = hxVar.readByte();
                }
            }
            int i6 = hxVar.readShort() & 65535;
            hxVar.readShort();
            hxVar.readInt();
            int i7 = hxVar.readShort() & 65535;
            if (i6 == 1 || i6 == 28) {
                byte[] bArr = new byte[i7];
                hxVar.read(bArr, 0, i7);
                InetAddress byAddress = InetAddress.getByAddress(bArr);
                xv1.e(byAddress, "getByAddress(bytes)");
                arrayList.add(byAddress);
            } else {
                hxVar.skip(i7);
            }
        }
        return arrayList;
    }
}
