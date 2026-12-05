package androidx.media3.decoder.ffmpeg;

import defpackage.b5;
import defpackage.qi5;
import defpackage.uc2;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class FfmpegLibrary {
    public static final b5 a;
    public static String b;
    public static int c;

    static {
        uc2.a("media3.decoder.ffmpeg");
        b5 b5Var = new b5();
        b5Var.T = new String[]{"ffmpegJNI"};
        a = b5Var;
        c = -1;
    }

    public static String a(String str) {
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/eac3":
                return "eac3";
            case "video/hevc":
                return "hevc";
            case "audio/amr-wb":
                return "amrwb";
            case "audio/vnd.dts":
            case "audio/vnd.dts.hd":
                return "dca";
            case "audio/vorbis":
                return "vorbis";
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "audio/mpeg":
                return "mp3";
            case "audio/mp4a-latm":
                return "aac";
            case "audio/ac3":
                return "ac3";
            case "video/avc":
                return "h264";
            case "audio/3gpp":
                return "amrnb";
            case "audio/alac":
                return "alac";
            case "audio/flac":
                return "flac";
            case "audio/opus":
                return "opus";
            case "audio/true-hd":
                return "truehd";
            case "audio/g711-alaw":
                return "pcm_alaw";
            case "audio/g711-mlaw":
                return "pcm_mulaw";
            default:
                return null;
        }
    }

    public static int b() {
        if (!d()) {
            return -1;
        }
        if (c == -1) {
            c = ffmpegGetInputBufferPaddingSize();
        }
        return c;
    }

    public static String c() {
        if (!d()) {
            return null;
        }
        if (b == null) {
            b = ffmpegGetVersion();
        }
        return b;
    }

    public static boolean d() {
        b5 b5Var = a;
        synchronized (b5Var) {
            if (b5Var.R) {
                return b5Var.S;
            }
            b5Var.R = true;
            try {
                for (String str : (String[]) b5Var.T) {
                    System.loadLibrary(str);
                }
                b5Var.S = true;
            } catch (UnsatisfiedLinkError unused) {
                qi5.g("Failed to load " + Arrays.toString((String[]) b5Var.T));
            }
            return b5Var.S;
        }
    }

    public static boolean e(String str) {
        String strA;
        if (!d() || (strA = a(str)) == null) {
            return false;
        }
        if (ffmpegHasDecoder(strA)) {
            return true;
        }
        qi5.g("No " + strA + " decoder available. Check the FFmpeg build configuration.");
        return false;
    }

    private static native int ffmpegGetInputBufferPaddingSize();

    private static native String ffmpegGetVersion();

    private static native boolean ffmpegHasDecoder(String str);
}
