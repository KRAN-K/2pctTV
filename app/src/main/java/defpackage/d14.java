package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.view.Surface;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.subtitle.WebRtcVad;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class d14 {
    public static final d14 a = new d14();
    public static final float[] b;
    public static final double[] c;
    public static final f74 d;

    static {
        float[] fArr = new float[27];
        for (int i = 0; i < 27; i++) {
            double d2 = ((double) (i - 13)) / 4.24d;
            fArr[i] = (float) Math.exp((-0.5d) * d2 * d2);
        }
        b = fArr;
        c = new double[]{0.5d, 0.3d, 0.7d, 0.12d, 0.88d};
        d = di5.e(l3.v0);
    }

    public static final a14 a(StreamSource streamSource) {
        Object obj;
        String str;
        String str2;
        String str3 = new String(c(streamSource.getUrl(), streamSource), u80.a);
        boolean z = false;
        if (k24.u(str3, "#EXTM3U", false)) {
            List listO = as3.o(as3.e(as3.k(c24.M(str3), p93.n0), p93.o0));
            if (!listO.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listO) {
                    String str4 = (String) obj2;
                    ni3 ni3Var = ni3.IGNORE_CASE;
                    Pattern patternCompile = Pattern.compile("comment|descri|public\\.accessibility", hl0.y(2));
                    xv1.e(patternCompile, "compile(...)");
                    xv1.f(str4, "input");
                    if (!patternCompile.matcher(str4).find()) {
                        arrayList.add(obj2);
                    }
                }
                int size = arrayList.size();
                int i = 0;
                do {
                    if (i >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i);
                    i++;
                } while (!c24.w((String) obj, "DEFAULT=YES", false));
                String str5 = (String) obj;
                if (str5 != null || (str5 = (String) ic0.V(arrayList)) != null) {
                    String str6 = "matcher(...)";
                    b92 b92VarA = b56.a(t00.x("URI=\"([^\"]+)\"", "compile(...)", str5, "matcher(...)"), 0, str5);
                    if (b92VarA != null && (str = (String) ((z82) b92VarA.a()).get(1)) != null) {
                        String strG = g(streamSource.getUrl(), str);
                        String str7 = new String(c(strG, streamSource), u80.a);
                        if (k24.u(str7, "#EXTM3U", false)) {
                            ArrayList arrayList2 = new ArrayList(4096);
                            xj4 xj4VarM = c24.M(str7);
                            Iterator it = xj4VarM.a.iterator();
                            String strG2 = null;
                            double d2 = 0.0d;
                            while (true) {
                                double dDoubleValue = 0.0d;
                                while (true) {
                                    if (!it.hasNext()) {
                                        if (arrayList2.size() < 10) {
                                            return null;
                                        }
                                        return new a14((long) (d2 * ((double) 1000)), strG2, arrayList2);
                                    }
                                    String string = c24.p0((String) xj4VarM.b.invoke(it.next())).toString();
                                    if ((k24.u(string, "#EXT-X-KEY", z) && !c24.w(string, "METHOD=NONE", z)) || k24.u(string, "#EXT-X-BYTERANGE", z)) {
                                        return null;
                                    }
                                    if (k24.u(string, "#EXT-X-MAP", z)) {
                                        b92 b92VarA2 = b56.a(t00.x("URI=\"([^\"]+)\"", "compile(...)", string, str6), z ? 1 : 0, string);
                                        strG2 = (b92VarA2 == null || (str2 = (String) ((z82) b92VarA2.a()).get(1)) == null) ? null : g(strG, str2);
                                    } else if (k24.u(string, "#EXTINF:", z)) {
                                        String strSubstring = string.substring(8);
                                        xv1.e(strSubstring, "substring(...)");
                                        Double dG = i24.g(c24.j0(strSubstring, ','));
                                        if (dG != null) {
                                            dDoubleValue = dG.doubleValue();
                                        }
                                    } else {
                                        if (string.length() > 0 && !k24.u(string, "#", z)) {
                                            arrayList2.add(new y04((long) (((double) 1000) * d2), g(strG, string)));
                                            d2 += dDoubleValue;
                                        }
                                        str6 = str6;
                                        z = false;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0139  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e A[Catch: all -> 0x0022, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0022, blocks: (B:9:0x001e, B:172:0x02ec), top: B:198:0x001c }] */
    public static final int[] b(File file) throws Throwable {
        MediaExtractor mediaExtractor;
        Throwable th;
        MediaFormat trackFormat;
        Object objA;
        Object objA2;
        MediaCodec.BufferInfo bufferInfo;
        short[] sArr;
        byte[] bArr;
        double d2;
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        double d3;
        int iIntValue;
        boolean[] zArr;
        int i5;
        boolean z2;
        boolean z3;
        Object objA3;
        Object objA4;
        MediaExtractor mediaExtractor2 = new MediaExtractor();
        WebRtcVad webRtcVad = new WebRtcVad();
        int[] iArrF = null;
        iArrF = null;
        MediaCodec mediaCodec = null;
        try {
            try {
                if (webRtcVad.R != 0) {
                    mediaExtractor2.setDataSource(file.getPath());
                    int trackCount = mediaExtractor2.getTrackCount();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= trackCount) {
                            i6 = -1;
                            trackFormat = null;
                            break;
                        }
                        try {
                            trackFormat = mediaExtractor2.getTrackFormat(i6);
                            xv1.e(trackFormat, "getTrackFormat(...)");
                            String string = trackFormat.getString("mime");
                            if (string != null && k24.u(string, "audio/", false)) {
                                break;
                            }
                            i6++;
                        } catch (Throwable th2) {
                            th = th2;
                            mediaExtractor = mediaExtractor2;
                        }
                    }
                    if (trackFormat == null) {
                        mediaExtractor2.release();
                    } else {
                        mediaExtractor2.selectTrack(i6);
                        String string2 = trackFormat.getString("mime");
                        xv1.c(string2);
                        MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string2);
                        xv1.e(mediaCodecCreateDecoderByType, "createDecoderByType(...)");
                        try {
                            mediaCodecCreateDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                            mediaCodecCreateDecoderByType.start();
                            try {
                                try {
                                    objA = Integer.valueOf(trackFormat.getInteger("sample-rate"));
                                    while (true) {
                                        if (z || i >= 2000) {
                                            mediaExtractor = mediaExtractor2;
                                            int i7 = i2;
                                            if (i7 < 200) {
                                                try {
                                                    mediaCodecCreateDecoderByType.stop();
                                                } catch (Throwable th3) {
                                                    o56.a(th3);
                                                }
                                                try {
                                                    mediaCodecCreateDecoderByType.release();
                                                } catch (Throwable th4) {
                                                    o56.a(th4);
                                                }
                                                try {
                                                    mediaExtractor.release();
                                                } catch (Throwable th5) {
                                                    o56.a(th5);
                                                }
                                                webRtcVad.close();
                                                return null;
                                            }
                                            iArrF = f(zArr, i7);
                                            try {
                                                mediaCodecCreateDecoderByType.stop();
                                            } catch (Throwable th6) {
                                                o56.a(th6);
                                            }
                                            try {
                                                mediaCodecCreateDecoderByType.release();
                                            } catch (Throwable th7) {
                                                o56.a(th7);
                                            }
                                            mediaExtractor.release();
                                        } else {
                                            if (z2) {
                                                z3 = z2;
                                            } else {
                                                try {
                                                    int iDequeueInputBuffer = mediaCodecCreateDecoderByType.dequeueInputBuffer(1000L);
                                                    if (iDequeueInputBuffer >= 0) {
                                                        ByteBuffer inputBuffer = mediaCodecCreateDecoderByType.getInputBuffer(iDequeueInputBuffer);
                                                        xv1.c(inputBuffer);
                                                        int sampleData = mediaExtractor2.readSampleData(inputBuffer, 0);
                                                        if (sampleData < 0) {
                                                            sArr = sArr;
                                                            mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                                            z3 = true;
                                                        } else {
                                                            long sampleTime = mediaExtractor2.getSampleTime();
                                                            if (sampleTime < 0) {
                                                                sampleTime = 0;
                                                            }
                                                            mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, sampleTime, 0);
                                                            mediaExtractor2.advance();
                                                        }
                                                    }
                                                    z3 = z2;
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    mediaExtractor = mediaExtractor2;
                                                }
                                            }
                                            sArr = sArr;
                                            int iDequeueOutputBuffer = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo, 1000L);
                                            if (iDequeueOutputBuffer >= 0) {
                                                if (bufferInfo.size > 0) {
                                                    ByteBuffer outputBuffer = mediaCodecCreateDecoderByType.getOutputBuffer(iDequeueOutputBuffer);
                                                    xv1.c(outputBuffer);
                                                    ShortBuffer shortBufferAsShortBuffer = outputBuffer.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
                                                    int i8 = bufferInfo.size / 2;
                                                    int i9 = bufferInfo.offset / 2;
                                                    int i10 = i8 + i9;
                                                    mediaExtractor = mediaExtractor2;
                                                    int i11 = i9;
                                                    int i12 = i2;
                                                    while (true) {
                                                        int i13 = i11 + i5;
                                                        if (i13 <= i10) {
                                                            i10 = i10;
                                                            i11 = i13;
                                                            int i14 = 0;
                                                            int i15 = 0;
                                                            while (i14 < i5) {
                                                                int i16 = i14;
                                                                try {
                                                                    i15 += shortBufferAsShortBuffer.get(i11 + i16);
                                                                    i14 = i16 + 1;
                                                                } catch (Throwable th9) {
                                                                    th = th9;
                                                                }
                                                            }
                                                            shortBufferAsShortBuffer = shortBufferAsShortBuffer;
                                                            d2 = (((double) i15) / ((double) i5)) + d2;
                                                            int i17 = i4 + 1;
                                                            d3 = (16000.0d / ((double) iIntValue)) + d3;
                                                            if (d3 >= 1.0d) {
                                                                d3 -= 1.0d;
                                                                int i18 = i3 + 1;
                                                                z3 = z3;
                                                                short[] sArr2 = sArr;
                                                                sArr2[i3] = (short) q46.d((int) (d2 / ((double) i17)), -32768, 32767);
                                                                if (i18 == 800) {
                                                                    sArr = sArr2;
                                                                    int iA = webRtcVad.a(sArr, 5, bArr);
                                                                    if (iA <= 0) {
                                                                        try {
                                                                            mediaCodecCreateDecoderByType.stop();
                                                                        } catch (Throwable th10) {
                                                                            o56.a(th10);
                                                                        }
                                                                        try {
                                                                            mediaCodecCreateDecoderByType.release();
                                                                        } catch (Throwable th11) {
                                                                            o56.a(th11);
                                                                        }
                                                                        mediaExtractor.release();
                                                                        webRtcVad.close();
                                                                        return null;
                                                                    }
                                                                    int i19 = 0;
                                                                    for (int i20 = 0; i20 < iA; i20++) {
                                                                        if (bArr[i20] != 0) {
                                                                            i19++;
                                                                        }
                                                                    }
                                                                    if (i12 == zArr.length) {
                                                                        boolean[] zArrCopyOf = Arrays.copyOf(zArr, zArr.length * 2);
                                                                        xv1.e(zArrCopyOf, "copyOf(...)");
                                                                        zArr = zArrCopyOf;
                                                                    }
                                                                    int i21 = i12 + 1;
                                                                    zArr[i12] = i19 * 2 > iA;
                                                                    i12 = i21;
                                                                    i3 = 0;
                                                                } else {
                                                                    i3 = i18;
                                                                    sArr = sArr2;
                                                                }
                                                                i4 = 0;
                                                            } else {
                                                                i4 = i17;
                                                                shortBufferAsShortBuffer = shortBufferAsShortBuffer;
                                                                i10 = i10;
                                                                i11 = i11;
                                                            }
                                                        } else {
                                                            i2 = i12;
                                                        }
                                                    }
                                                } else {
                                                    mediaExtractor = mediaExtractor2;
                                                }
                                                boolean z4 = z3;
                                                mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                                i = 0;
                                                mediaExtractor2 = mediaExtractor;
                                                if ((bufferInfo.flags & 4) != 0) {
                                                    z2 = z4;
                                                    z = true;
                                                } else {
                                                    z2 = z4;
                                                }
                                            } else {
                                                mediaExtractor = mediaExtractor2;
                                                boolean z5 = z3;
                                                if (iDequeueOutputBuffer == -2) {
                                                    MediaFormat outputFormat = mediaCodecCreateDecoderByType.getOutputFormat();
                                                    xv1.e(outputFormat, "getOutputFormat(...)");
                                                    try {
                                                        objA3 = Integer.valueOf(outputFormat.getInteger("sample-rate"));
                                                    } catch (Throwable th12) {
                                                        objA3 = o56.a(th12);
                                                    }
                                                    Integer numValueOf = Integer.valueOf(iIntValue);
                                                    boolean z6 = objA3 instanceof dm3;
                                                    Object obj = objA3;
                                                    if (z6) {
                                                        obj = numValueOf;
                                                    }
                                                    iIntValue = ((Number) obj).intValue();
                                                    try {
                                                        objA4 = Integer.valueOf(outputFormat.getInteger("channel-count"));
                                                    } catch (Throwable th13) {
                                                        objA4 = o56.a(th13);
                                                    }
                                                    Integer numValueOf2 = Integer.valueOf(i5);
                                                    boolean z7 = objA4 instanceof dm3;
                                                    Object obj2 = objA4;
                                                    if (z7) {
                                                        obj2 = numValueOf2;
                                                    }
                                                    int iIntValue2 = ((Number) obj2).intValue();
                                                    i5 = iIntValue2 < 1 ? 1 : iIntValue2;
                                                } else {
                                                    i++;
                                                }
                                                mediaExtractor2 = mediaExtractor;
                                                z2 = z5;
                                            }
                                        }
                                        th = th;
                                        mediaCodec = mediaCodecCreateDecoderByType;
                                        if (mediaCodec != null) {
                                            try {
                                                mediaCodec.stop();
                                            } catch (Throwable th14) {
                                                o56.a(th14);
                                            }
                                        }
                                        if (mediaCodec != null) {
                                            try {
                                                mediaCodec.release();
                                            } catch (Throwable th15) {
                                                o56.a(th15);
                                            }
                                        }
                                        try {
                                            mediaExtractor.release();
                                        } catch (Throwable th16) {
                                            o56.a(th16);
                                        }
                                        webRtcVad.close();
                                        throw th;
                                    }
                                } catch (Throwable th17) {
                                    objA = o56.a(th17);
                                }
                                objA2 = Integer.valueOf(trackFormat.getInteger("channel-count"));
                            } catch (Throwable th18) {
                                objA2 = o56.a(th18);
                            }
                            boolean z8 = objA instanceof dm3;
                            Object obj3 = objA;
                            if (z8) {
                                obj3 = 48000;
                            }
                            int iIntValue3 = ((Number) obj3).intValue();
                            boolean z9 = objA2 instanceof dm3;
                            Object obj4 = objA2;
                            if (z9) {
                                obj4 = 2;
                            }
                            int iIntValue4 = ((Number) obj4).intValue();
                            bufferInfo = new MediaCodec.BufferInfo();
                            sArr = new short[800];
                            bArr = new byte[5];
                            d2 = 0.0d;
                            i = 0;
                            z = false;
                            i2 = 0;
                            i3 = 0;
                            i4 = 0;
                            d2 = 0.0d;
                            d3 = 0.0d;
                            iIntValue = iIntValue3;
                            zArr = new boolean[1400];
                            i5 = iIntValue4;
                            z2 = false;
                        } catch (Throwable th19) {
                            th = th19;
                            mediaExtractor = mediaExtractor2;
                        }
                    }
                } else {
                    mediaExtractor2.release();
                }
            } catch (Throwable th20) {
                o56.a(th20);
            }
            webRtcVad.close();
            return iArrF;
        } catch (Throwable th21) {
            mediaExtractor = mediaExtractor2;
            th = th21;
            mediaCodec = null;
        }
    }

    public static byte[] c(String str, StreamSource streamSource) {
        ck3 ck3Var = new ck3();
        ck3Var.h(str);
        for (Map.Entry<String, String> entry : streamSource.getHeaders().entrySet()) {
            ck3Var.d(entry.getKey(), entry.getValue());
        }
        dk3 dk3VarB = ck3Var.b();
        ConcurrentHashMap concurrentHashMap = v04.a;
        gg3 gg3VarB = v04.c().b(dk3VarB);
        gg3VarB.U.g(8L, TimeUnit.SECONDS);
        ul3 ul3VarG = gg3VarB.g();
        try {
            if (!ul3VarG.f()) {
                throw new IOException("HTTP " + ul3VarG.U);
            }
            wl3 wl3Var = ul3VarG.X;
            if (wl3Var == null) {
                throw new IOException("no body");
            }
            byte[] bArrD = wl3Var.d();
            ul3VarG.close();
            return bArrD;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(ul3VarG, th);
                throw th2;
            }
        }
    }

    public static mk0 d() {
        return (mk0) d.getValue();
    }

    public static int[] f(boolean[] zArr, int i) {
        xv1.f(zArr, "mask");
        ArrayList arrayList = new ArrayList(128);
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (zArr[i3]) {
                if (i2 >= 8) {
                    arrayList.add(Integer.valueOf(i3));
                }
                i2 = 0;
            } else {
                i2++;
            }
        }
        return ic0.v0(arrayList);
    }

    public static String g(String str, String str2) {
        String string = new URI(str).resolve(k24.q(str2, " ", "%20", false)).toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    public static b14 h(long[] jArr, List list) {
        long[] jArr2 = jArr;
        xv1.f(list, "heard");
        if (jArr2.length < 20 || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(kc0.B(list, 10));
        Iterator it = list.iterator();
        while (true) {
            int i = 50;
            if (!it.hasNext()) {
                float[] fArr = new float[1201];
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    float[] fArr2 = (float[]) obj;
                    int length = fArr2.length;
                    for (int i3 = 0; i3 < length; i3++) {
                        fArr[i3] = fArr[i3] + fArr2[i3];
                    }
                }
                float fO = (float) yg.o(fArr);
                int i4 = 0;
                for (int i5 = 0; i5 < 1201; i5++) {
                    float f = fArr[i5] - fO;
                    fArr[i5] = f;
                    if (f > fArr[i4]) {
                        i4 = i5;
                    }
                }
                if (fArr[i4] <= 0.0f) {
                    return null;
                }
                float f2 = 0.0f;
                for (int i6 = 0; i6 < 1201; i6++) {
                    if (Math.abs(i6 - i4) > 40) {
                        float f3 = fArr[i6];
                        if (f3 > f2) {
                            f2 = f3;
                        }
                    }
                }
                double d2 = f2 > 0.0f ? fArr[i4] / f2 : 9.0d;
                int size2 = arrayList.size();
                int i7 = 0;
                int i8 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    float[] fArr3 = (float[]) obj2;
                    float fO2 = (float) yg.o(fArr3);
                    float f4 = 0.0f;
                    for (float f5 : fArr3) {
                        float f6 = f5 - fO2;
                        if (f6 > f4) {
                            f4 = f6;
                        }
                    }
                    if (f4 > 0.0f) {
                        int i9 = i4 - 10;
                        if (i9 < 0) {
                            i9 = 0;
                        }
                        int i10 = i4 + 10;
                        int length2 = fArr3.length - 1;
                        if (i10 > length2) {
                            i10 = length2;
                        }
                        float f7 = 0.0f;
                        if (i9 <= i10) {
                            while (true) {
                                float f8 = fArr3[i9] - fO2;
                                if (f8 > f7) {
                                    f7 = f8;
                                }
                                if (i9 == i10) {
                                    break;
                                }
                                i9++;
                            }
                        }
                        if (f7 >= f4 * 0.6f) {
                            i8++;
                        }
                    }
                }
                return new b14(((long) (i4 - 600)) * ((long) 50), d2, i8);
            }
            z04 z04Var = (z04) it.next();
            float[] fArr4 = new float[1201];
            int[] iArr = z04Var.b;
            int length3 = iArr.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length3) {
                float[] fArr5 = fArr4;
                long j = (((long) i) * ((long) iArr[i11])) + z04Var.a;
                while (i12 < jArr2.length && jArr2[i12] < j - 30000) {
                    i12++;
                }
                int i13 = i12;
                while (i13 < jArr2.length) {
                    long j2 = jArr2[i13];
                    if (j2 > j + 30000) {
                        break;
                    }
                    Iterator it2 = it;
                    double d3 = (j2 - j) / ((double) i);
                    if (Double.isNaN(d3)) {
                        throw new IllegalArgumentException("Cannot round NaN value.");
                    }
                    int iRound = (d3 > 2.147483647E9d ? Integer.MAX_VALUE : d3 < -2.147483648E9d ? Integer.MIN_VALUE : (int) Math.round(d3)) + 600;
                    float[] fArr6 = b;
                    int length4 = fArr6.length;
                    for (int i14 = 0; i14 < length4; i14++) {
                        int i15 = (iRound + i14) - 13;
                        if (i15 >= 0 && i15 < 1201) {
                            fArr5[i15] = fArr5[i15] + fArr6[i14];
                        }
                    }
                    i13++;
                    i = 50;
                    jArr2 = jArr;
                    it = it2;
                }
                i11++;
                jArr2 = jArr;
                fArr4 = fArr5;
                it = it;
                i = 50;
            }
            arrayList.add(fArr4);
            jArr2 = jArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0471 A[Catch: all -> 0x0697, TRY_LEAVE, TryCatch #35 {all -> 0x0697, blocks: (B:131:0x046b, B:133:0x0471), top: B:347:0x046b }] */
    /* JADX WARN: Code duplicated, block: B:141:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:176:0x05b0 A[Catch: all -> 0x059f, TRY_LEAVE, TryCatch #38 {all -> 0x059f, blocks: (B:165:0x0563, B:176:0x05b0, B:182:0x0603), top: B:351:0x0563 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x062d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0067: MOVE (r10 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:18:0x0067 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:188:0x065b -> B:347:0x046b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:255:0x0825 -> B:341:0x0829). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:262:0x0844 -> B:263:0x0856). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable e(android.content.Context r36, org.clipbox.player.scraper.StreamSource r37, defpackage.c33 r38, defpackage.u13 r39, defpackage.zm r40, defpackage.sj0 r41) {
        /*
            Method dump skipped, instruction units count: 2282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d14.e(android.content.Context, org.clipbox.player.scraper.StreamSource, c33, u13, zm, sj0):java.io.Serializable");
    }
}
