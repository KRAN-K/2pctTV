package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lu4 extends or {
    public final int V;
    public final byte[] W;
    public final DatagramPacket X;
    public Uri Y;
    public DatagramSocket Z;
    public MulticastSocket a0;
    public InetAddress b0;
    public boolean c0;
    public int d0;

    public lu4() {
        super(true);
        this.V = 8000;
        byte[] bArr = new byte[2000];
        this.W = bArr;
        this.X = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // defpackage.bn0
    public final void close() {
        this.Y = null;
        MulticastSocket multicastSocket = this.a0;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.b0;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.a0 = null;
        }
        DatagramSocket datagramSocket = this.Z;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.Z = null;
        }
        this.b0 = null;
        this.d0 = 0;
        if (this.c0) {
            this.c0 = false;
            c();
        }
    }

    @Override // defpackage.bn0
    public final long e(in0 in0Var) throws ku4 {
        Uri uri = in0Var.a;
        this.Y = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.Y.getPort();
        g();
        try {
            this.b0 = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.b0, port);
            if (this.b0.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.a0 = multicastSocket;
                multicastSocket.joinGroup(this.b0);
                this.Z = this.a0;
            } else {
                this.Z = new DatagramSocket(inetSocketAddress);
            }
            this.Z.setSoTimeout(this.V);
            this.c0 = true;
            h(in0Var);
            return -1L;
        } catch (IOException e) {
            throw new ku4(2001, e);
        } catch (SecurityException e2) {
            throw new ku4(2006, e2);
        }
    }

    @Override // defpackage.bn0
    public final Uri getUri() {
        return this.Y;
    }

    @Override // defpackage.um0
    public final int read(byte[] bArr, int i, int i2) throws ku4 {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.d0;
        DatagramPacket datagramPacket = this.X;
        if (i3 == 0) {
            try {
                DatagramSocket datagramSocket = this.Z;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.d0 = length;
                a(length);
            } catch (SocketTimeoutException e) {
                throw new ku4(2002, e);
            } catch (IOException e2) {
                throw new ku4(2001, e2);
            }
        }
        int length2 = datagramPacket.getLength();
        int i4 = this.d0;
        int iMin = Math.min(i4, i2);
        System.arraycopy(this.W, length2 - i4, bArr, i, iMin);
        this.d0 -= iMin;
        return iMin;
    }
}
