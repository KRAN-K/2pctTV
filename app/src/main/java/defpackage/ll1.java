package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ll1 implements bn0 {
    public final bn0 R;
    public boolean S = true;
    public byte[] T;
    public int U;
    public Uri V;

    public ll1(bn0 bn0Var) {
        this.R = bn0Var;
    }

    @Override // defpackage.bn0
    public final void close() {
        this.T = null;
        try {
            this.R.close();
        } catch (Throwable th) {
            o56.a(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x01ba  */
    @Override // defpackage.bn0
    public final long e(in0 in0Var) {
        String str;
        byte[] bytes;
        long j;
        b92 b92VarA;
        String str2;
        b92 b92VarA2;
        String str3;
        xv1.f(in0Var, "dataSpec");
        Uri uri = in0Var.a;
        String string = uri.toString();
        xv1.e(string, "toString(...)");
        boolean zM = k24.m(c24.j0(string, '?'), ".m3u8", true);
        bn0 bn0Var = this.R;
        if (!zM) {
            this.S = true;
            return bn0Var.e(in0Var);
        }
        this.S = false;
        this.V = uri;
        ConcurrentHashMap concurrentHashMap = o73.a;
        String string2 = uri.toString();
        xv1.e(string2, "toString(...)");
        ConcurrentHashMap concurrentHashMap2 = o73.a;
        qw2 qw2Var = (qw2) concurrentHashMap2.get(string2);
        if (qw2Var == null) {
            str = null;
        } else {
            long jLongValue = ((Number) qw2Var.R).longValue();
            str = (String) qw2Var.S;
            if (SystemClock.elapsedRealtime() - jLongValue > 20000) {
                concurrentHashMap2.remove(string2);
                str = null;
            }
        }
        long j2 = -1;
        if (str != null) {
            bytes = str.getBytes(u80.a);
            xv1.e(bytes, "getBytes(...)");
        } else {
            try {
                hn0 hn0VarA = in0Var.a();
                hn0VarA.b = 0L;
                hn0VarA.d = -1L;
                bn0Var.e(hn0VarA.d());
                Uri uri2 = bn0Var.getUri();
                if (uri2 != null) {
                    this.V = uri2;
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[16384];
                while (true) {
                    int i = bn0Var.read(bArr, 0, 16384);
                    if (i == -1) {
                        break;
                    }
                    if (i > 0) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                xv1.e(byteArray, "toByteArray(...)");
                try {
                    bn0Var.close();
                } catch (Throwable th) {
                    o56.a(th);
                }
                bytes = byteArray;
            } catch (Throwable th2) {
                try {
                    bn0Var.close();
                    throw th2;
                } catch (Throwable th3) {
                    o56.a(th3);
                    throw th2;
                }
            }
        }
        String str4 = new String(bytes, u80.a);
        if (c24.w(str4, "#EXT-X-STREAM-INF", false)) {
            String str5 = c24.w(str4, "\r\n", false) ? "\r\n" : "\n";
            List listA0 = c24.a0(str4, new String[]{"\n"}, 0, 6);
            ArrayList arrayList = new ArrayList(kc0.B(listA0, 10));
            Iterator it = listA0.iterator();
            while (it.hasNext()) {
                arrayList.add(c24.s0((String) it.next(), '\r'));
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                j = j2;
                if (i2 >= size) {
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                ArrayList arrayList3 = arrayList;
                String str6 = (String) obj;
                if (!k24.u(str6, "#EXT-X-MEDIA:", false) || !c24.w(str6, "TYPE=SUBTITLES", false) || (b92VarA = b56.a(t00.x("URI=\"([^\"]*)\"", "compile(...)", str6, "matcher(...)"), 0, str6)) == null || (str2 = (String) ((z82) b92VarA.a()).get(1)) == null) {
                    arrayList2.add(obj);
                } else {
                    String lowerCase = c24.j0(str2, '?').toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase, "toLowerCase(...)");
                    boolean z = k24.m(lowerCase, ".vtt", false) || k24.m(lowerCase, ".srt", false) || k24.m(lowerCase, ".ass", false) || k24.m(lowerCase, ".webvtt", false);
                    if (z && (b92VarA2 = b56.a(t00.x("GROUP-ID=\"([^\"]*)\"", "compile(...)", str6, "matcher(...)"), 0, str6)) != null && (str3 = (String) ((z82) b92VarA2.a()).get(1)) != null) {
                        hashSet.add(str3);
                    }
                    if (!z) {
                        arrayList2.add(obj);
                    }
                }
                j2 = j;
                arrayList = arrayList3;
            }
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                int i4 = size2;
                String str7 = (String) obj2;
                if (k24.u(str7, "#EXT-X-MEDIA:", false) && c24.w(str7, "TYPE=SUBTITLES", false)) {
                    arrayList4.add(obj2);
                }
                size2 = i4;
            }
            ArrayList arrayList5 = new ArrayList();
            int size3 = arrayList4.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList4.get(i5);
                i5++;
                String str8 = (String) obj3;
                Matcher matcherY = t00.y("GROUP-ID=\"([^\"]*)\"", "compile(...)", str8, "input", str8);
                xv1.e(matcherY, "matcher(...)");
                b92 b92VarA3 = b56.a(matcherY, 0, str8);
                String str9 = b92VarA3 != null ? (String) ((z82) b92VarA3.a()).get(1) : null;
                if (str9 != null) {
                    arrayList5.add(str9);
                }
            }
            str4 = ic0.a0(arrayList2, str5, null, null, new q60(2, cu3.e(hashSet, ic0.B0(arrayList5))), 30);
        } else {
            j = -1;
        }
        byte[] bytes2 = str4.getBytes(u80.a);
        xv1.e(bytes2, "getBytes(...)");
        this.T = bytes2;
        int iD = q46.d((int) in0Var.e, 0, bytes2.length);
        this.U = iD;
        long length = bytes2.length - iD;
        long j3 = in0Var.f;
        return j3 != j ? Math.min(j3, length) : length;
    }

    @Override // defpackage.bn0
    public final void f(pj4 pj4Var) {
        xv1.f(pj4Var, "transferListener");
        this.R.f(pj4Var);
    }

    @Override // defpackage.bn0
    public final Uri getUri() {
        return this.S ? this.R.getUri() : this.V;
    }

    @Override // defpackage.bn0
    public final Map o() {
        if (!this.S) {
            return k21.R;
        }
        Map mapO = this.R.o();
        xv1.e(mapO, "getResponseHeaders(...)");
        return mapO;
    }

    @Override // defpackage.um0
    public final int read(byte[] bArr, int i, int i2) {
        int i3;
        xv1.f(bArr, "buffer");
        if (this.S) {
            return this.R.read(bArr, i, i2);
        }
        if (i2 == 0) {
            return 0;
        }
        byte[] bArr2 = this.T;
        if (bArr2 == null || (i3 = this.U) >= bArr2.length) {
            return -1;
        }
        int iMin = Math.min(i2, bArr2.length - i3);
        System.arraycopy(bArr2, this.U, bArr, i, iMin);
        this.U += iMin;
        return iMin;
    }
}
