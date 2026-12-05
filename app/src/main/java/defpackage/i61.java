package defpackage;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import com.google.mlkit.common.MlKitException;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class i61 {
    public static final String[] E;
    public static final int[] F;
    public static final byte[] G;
    public static final f61 H;
    public static final f61[][] I;
    public static final f61[] J;
    public static final HashMap[] K;
    public static final HashMap[] L;
    public static final HashSet M;
    public static final HashMap N;
    public static final Charset O;
    public static final byte[] P;
    public static final byte[] Q;
    public final String a;
    public final FileDescriptor b;
    public final AssetManager.AssetInputStream c;
    public int d;
    public final HashMap[] e;
    public final HashSet f;
    public ByteOrder g;
    public boolean h;
    public int i;
    public int j;
    public int k;
    public int l;
    public static final boolean m = Log.isLoggable("ExifInterface", 3);
    public static final List n = Arrays.asList(1, 6, 3, 8);
    public static final List o = Arrays.asList(2, 7, 4, 5);
    public static final int[] p = {8, 8, 8};
    public static final int[] q = {8};
    public static final byte[] r = {-1, -40, -1};
    public static final byte[] s = {102, 116, 121, 112};
    public static final byte[] t = {109, 105, 102, 49};
    public static final byte[] u = {104, 101, 105, 99};
    public static final byte[] v = {79, 76, 89, 77, 80, 0};
    public static final byte[] w = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] x = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] y = {101, 88, 73, 102};
    public static final byte[] z = {73, 72, 68, 82};
    public static final byte[] A = {73, 69, 78, 68};
    public static final byte[] B = {82, 73, 70, 70};
    public static final byte[] C = {87, 69, 66, 80};
    public static final byte[] D = {69, 88, 73, 70};

    static {
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        E = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        F = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        G = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        f61[] f61VarArr = {new f61("NewSubfileType", 254, 4), new f61("SubfileType", 255, 4), new f61(256, "ImageWidth", 3, 4), new f61(257, "ImageLength", 3, 4), new f61("BitsPerSample", 258, 3), new f61("Compression", 259, 3), new f61("PhotometricInterpretation", 262, 3), new f61("ImageDescription", 270, 2), new f61("Make", 271, 2), new f61("Model", 272, 2), new f61(273, "StripOffsets", 3, 4), new f61("Orientation", 274, 3), new f61("SamplesPerPixel", 277, 3), new f61(278, "RowsPerStrip", 3, 4), new f61(279, "StripByteCounts", 3, 4), new f61("XResolution", 282, 5), new f61("YResolution", 283, 5), new f61("PlanarConfiguration", 284, 3), new f61("ResolutionUnit", 296, 3), new f61("TransferFunction", MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, 3), new f61("Software", 305, 2), new f61("DateTime", 306, 2), new f61("Artist", 315, 2), new f61("WhitePoint", 318, 5), new f61("PrimaryChromaticities", 319, 5), new f61("SubIFDPointer", 330, 4), new f61("JPEGInterchangeFormat", 513, 4), new f61("JPEGInterchangeFormatLength", 514, 4), new f61("YCbCrCoefficients", 529, 5), new f61("YCbCrSubSampling", 530, 3), new f61("YCbCrPositioning", 531, 3), new f61("ReferenceBlackWhite", 532, 5), new f61("Copyright", 33432, 2), new f61("ExifIFDPointer", 34665, 4), new f61("GPSInfoIFDPointer", 34853, 4), new f61("SensorTopBorder", 4, 4), new f61("SensorLeftBorder", 5, 4), new f61("SensorBottomBorder", 6, 4), new f61("SensorRightBorder", 7, 4), new f61("ISO", 23, 3), new f61("JpgFromRaw", 46, 7), new f61("Xmp", 700, 1)};
        f61[] f61VarArr2 = {new f61("ExposureTime", 33434, 5), new f61("FNumber", 33437, 5), new f61("ExposureProgram", 34850, 3), new f61("SpectralSensitivity", 34852, 2), new f61("PhotographicSensitivity", 34855, 3), new f61("OECF", 34856, 7), new f61("SensitivityType", 34864, 3), new f61("StandardOutputSensitivity", 34865, 4), new f61("RecommendedExposureIndex", 34866, 4), new f61("ISOSpeed", 34867, 4), new f61("ISOSpeedLatitudeyyy", 34868, 4), new f61("ISOSpeedLatitudezzz", 34869, 4), new f61("ExifVersion", 36864, 2), new f61("DateTimeOriginal", 36867, 2), new f61("DateTimeDigitized", 36868, 2), new f61("OffsetTime", 36880, 2), new f61("OffsetTimeOriginal", 36881, 2), new f61("OffsetTimeDigitized", 36882, 2), new f61("ComponentsConfiguration", 37121, 7), new f61("CompressedBitsPerPixel", 37122, 5), new f61("ShutterSpeedValue", 37377, 10), new f61("ApertureValue", 37378, 5), new f61("BrightnessValue", 37379, 10), new f61("ExposureBiasValue", 37380, 10), new f61("MaxApertureValue", 37381, 5), new f61("SubjectDistance", 37382, 5), new f61("MeteringMode", 37383, 3), new f61("LightSource", 37384, 3), new f61("Flash", 37385, 3), new f61("FocalLength", 37386, 5), new f61("SubjectArea", 37396, 3), new f61("MakerNote", 37500, 7), new f61("UserComment", 37510, 7), new f61("SubSecTime", 37520, 2), new f61("SubSecTimeOriginal", 37521, 2), new f61("SubSecTimeDigitized", 37522, 2), new f61("FlashpixVersion", 40960, 7), new f61("ColorSpace", 40961, 3), new f61(40962, "PixelXDimension", 3, 4), new f61(40963, "PixelYDimension", 3, 4), new f61("RelatedSoundFile", 40964, 2), new f61("InteroperabilityIFDPointer", 40965, 4), new f61("FlashEnergy", 41483, 5), new f61("SpatialFrequencyResponse", 41484, 7), new f61("FocalPlaneXResolution", 41486, 5), new f61("FocalPlaneYResolution", 41487, 5), new f61("FocalPlaneResolutionUnit", 41488, 3), new f61("SubjectLocation", 41492, 3), new f61("ExposureIndex", 41493, 5), new f61("SensingMethod", 41495, 3), new f61("FileSource", 41728, 7), new f61("SceneType", 41729, 7), new f61("CFAPattern", 41730, 7), new f61("CustomRendered", 41985, 3), new f61("ExposureMode", 41986, 3), new f61("WhiteBalance", 41987, 3), new f61("DigitalZoomRatio", 41988, 5), new f61("FocalLengthIn35mmFilm", 41989, 3), new f61("SceneCaptureType", 41990, 3), new f61("GainControl", 41991, 3), new f61("Contrast", 41992, 3), new f61("Saturation", 41993, 3), new f61("Sharpness", 41994, 3), new f61("DeviceSettingDescription", 41995, 7), new f61("SubjectDistanceRange", 41996, 3), new f61("ImageUniqueID", 42016, 2), new f61("CameraOwnerName", 42032, 2), new f61("BodySerialNumber", 42033, 2), new f61("LensSpecification", 42034, 5), new f61("LensMake", 42035, 2), new f61("LensModel", 42036, 2), new f61("Gamma", 42240, 5), new f61("DNGVersion", 50706, 1), new f61(50720, "DefaultCropSize", 3, 4)};
        f61[] f61VarArr3 = {new f61("GPSVersionID", 0, 1), new f61("GPSLatitudeRef", 1, 2), new f61(2, "GPSLatitude", 5, 10), new f61("GPSLongitudeRef", 3, 2), new f61(4, "GPSLongitude", 5, 10), new f61("GPSAltitudeRef", 5, 1), new f61("GPSAltitude", 6, 5), new f61("GPSTimeStamp", 7, 5), new f61("GPSSatellites", 8, 2), new f61("GPSStatus", 9, 2), new f61("GPSMeasureMode", 10, 2), new f61("GPSDOP", 11, 5), new f61("GPSSpeedRef", 12, 2), new f61("GPSSpeed", 13, 5), new f61("GPSTrackRef", 14, 2), new f61("GPSTrack", 15, 5), new f61("GPSImgDirectionRef", 16, 2), new f61("GPSImgDirection", 17, 5), new f61("GPSMapDatum", 18, 2), new f61("GPSDestLatitudeRef", 19, 2), new f61("GPSDestLatitude", 20, 5), new f61("GPSDestLongitudeRef", 21, 2), new f61("GPSDestLongitude", 22, 5), new f61("GPSDestBearingRef", 23, 2), new f61("GPSDestBearing", 24, 5), new f61("GPSDestDistanceRef", 25, 2), new f61("GPSDestDistance", 26, 5), new f61("GPSProcessingMethod", 27, 7), new f61("GPSAreaInformation", 28, 7), new f61("GPSDateStamp", 29, 2), new f61("GPSDifferential", 30, 3), new f61("GPSHPositioningError", 31, 5)};
        f61[] f61VarArr4 = {new f61("InteroperabilityIndex", 1, 2)};
        f61[] f61VarArr5 = {new f61("NewSubfileType", 254, 4), new f61("SubfileType", 255, 4), new f61(256, "ThumbnailImageWidth", 3, 4), new f61(257, "ThumbnailImageLength", 3, 4), new f61("BitsPerSample", 258, 3), new f61("Compression", 259, 3), new f61("PhotometricInterpretation", 262, 3), new f61("ImageDescription", 270, 2), new f61("Make", 271, 2), new f61("Model", 272, 2), new f61(273, "StripOffsets", 3, 4), new f61("ThumbnailOrientation", 274, 3), new f61("SamplesPerPixel", 277, 3), new f61(278, "RowsPerStrip", 3, 4), new f61(279, "StripByteCounts", 3, 4), new f61("XResolution", 282, 5), new f61("YResolution", 283, 5), new f61("PlanarConfiguration", 284, 3), new f61("ResolutionUnit", 296, 3), new f61("TransferFunction", MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, 3), new f61("Software", 305, 2), new f61("DateTime", 306, 2), new f61("Artist", 315, 2), new f61("WhitePoint", 318, 5), new f61("PrimaryChromaticities", 319, 5), new f61("SubIFDPointer", 330, 4), new f61("JPEGInterchangeFormat", 513, 4), new f61("JPEGInterchangeFormatLength", 514, 4), new f61("YCbCrCoefficients", 529, 5), new f61("YCbCrSubSampling", 530, 3), new f61("YCbCrPositioning", 531, 3), new f61("ReferenceBlackWhite", 532, 5), new f61("Copyright", 33432, 2), new f61("ExifIFDPointer", 34665, 4), new f61("GPSInfoIFDPointer", 34853, 4), new f61("DNGVersion", 50706, 1), new f61(50720, "DefaultCropSize", 3, 4)};
        H = new f61("StripOffsets", 273, 3);
        I = new f61[][]{f61VarArr, f61VarArr2, f61VarArr3, f61VarArr4, f61VarArr5, f61VarArr, new f61[]{new f61("ThumbnailImage", 256, 7), new f61("CameraSettingsIFDPointer", 8224, 4), new f61("ImageProcessingIFDPointer", 8256, 4)}, new f61[]{new f61("PreviewImageStart", 257, 4), new f61("PreviewImageLength", 258, 4)}, new f61[]{new f61("AspectFrame", 4371, 3)}, new f61[]{new f61("ColorSpace", 55, 3)}};
        J = new f61[]{new f61("SubIFDPointer", 330, 4), new f61("ExifIFDPointer", 34665, 4), new f61("GPSInfoIFDPointer", 34853, 4), new f61("InteroperabilityIFDPointer", 40965, 4), new f61("CameraSettingsIFDPointer", 8224, 1), new f61("ImageProcessingIFDPointer", 8256, 1)};
        K = new HashMap[10];
        L = new HashMap[10];
        M = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        N = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        O = charsetForName;
        P = "Exif\u0000\u0000".getBytes(charsetForName);
        Q = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            f61[][] f61VarArr6 = I;
            if (i >= f61VarArr6.length) {
                HashMap map = N;
                f61[] f61VarArr7 = J;
                map.put(Integer.valueOf(f61VarArr7[0].a), 5);
                map.put(Integer.valueOf(f61VarArr7[1].a), 1);
                map.put(Integer.valueOf(f61VarArr7[2].a), 2);
                map.put(Integer.valueOf(f61VarArr7[3].a), 3);
                map.put(Integer.valueOf(f61VarArr7[4].a), 7);
                map.put(Integer.valueOf(f61VarArr7[5].a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            K[i] = new HashMap();
            L[i] = new HashMap();
            for (f61 f61Var : f61VarArr6[i]) {
                K[i].put(Integer.valueOf(f61Var.a), f61Var);
                L[i].put(f61Var.b, f61Var);
            }
            i++;
        }
    }

    public i61(InputStream inputStream) throws Throwable {
        f61[][] f61VarArr = I;
        this.e = new HashMap[f61VarArr.length];
        this.f = new HashSet(f61VarArr.length);
        this.g = ByteOrder.BIG_ENDIAN;
        this.a = null;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.c = (AssetManager.AssetInputStream) inputStream;
            this.b = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                k61.c(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.c = null;
                this.b = fileInputStream.getFD();
            } catch (Exception unused) {
                this.c = null;
                this.b = null;
            }
        } else {
            this.c = null;
            this.b = null;
        }
        boolean z2 = m;
        for (int i = 0; i < I.length; i++) {
            try {
                this.e[i] = new HashMap();
            } catch (IOException | UnsupportedOperationException unused2) {
                a();
                if (!z2) {
                    return;
                }
            } catch (Throwable th) {
                a();
                if (z2) {
                    q();
                }
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        int iG = g(bufferedInputStream);
        this.d = iG;
        if (iG == 4 || iG == 9 || iG == 13 || iG == 14) {
            d61 d61Var = new d61(bufferedInputStream);
            int i2 = this.d;
            if (i2 == 4) {
                f(d61Var, 0, 0);
            } else if (i2 == 13) {
                i(d61Var);
            } else if (i2 == 9) {
                j(d61Var);
            } else if (i2 == 14) {
                m(d61Var);
            }
        } else {
            h61 h61Var = new h61(bufferedInputStream);
            int i3 = this.d;
            if (i3 == 12) {
                e(h61Var);
            } else if (i3 == 7) {
                h(h61Var);
            } else if (i3 == 10) {
                l(h61Var);
            } else {
                k(h61Var);
            }
            h61Var.d(this.i);
            v(h61Var);
        }
        a();
        if (!z2) {
            return;
        }
        q();
    }

    public static ByteOrder r(d61 d61Var) throws IOException {
        short s2 = d61Var.readShort();
        if (s2 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s2));
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap[] mapArr = this.e;
        if (strB != null && b("DateTime") == null) {
            mapArr[0].put("DateTime", e61.a(strB));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", e61.b(0L, this.g));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", e61.b(0L, this.g));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", e61.b(0L, this.g));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", e61.b(0L, this.g));
        }
    }

    public final String b(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        e61 e61VarD = d(str);
        if (e61VarD != null) {
            if (!M.contains(str)) {
                return e61VarD.g(this.g);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = e61VarD.a;
                if (i == 5 || i == 10) {
                    g61[] g61VarArr = (g61[]) e61VarD.h(this.g);
                    if (g61VarArr == null || g61VarArr.length != 3) {
                        Arrays.toString(g61VarArr);
                        return null;
                    }
                    g61 g61Var = g61VarArr[0];
                    Integer numValueOf = Integer.valueOf((int) (g61Var.a / g61Var.b));
                    g61 g61Var2 = g61VarArr[1];
                    Integer numValueOf2 = Integer.valueOf((int) (g61Var2.a / g61Var2.b));
                    g61 g61Var3 = g61VarArr[2];
                    return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (g61Var3.a / g61Var3.b)));
                }
            } else {
                try {
                    return Double.toString(e61VarD.e(this.g));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    public final int c(int i, String str) {
        e61 e61VarD = d(str);
        if (e61VarD == null) {
            return i;
        }
        try {
            return e61VarD.f(this.g);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public final e61 d(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < I.length; i++) {
            e61 e61Var = (e61) this.e[i].get(str);
            if (e61Var != null) {
                return e61Var;
            }
        }
        return null;
    }

    public final void e(h61 h61Var) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                l61.a(mediaMetadataRetriever, new c61(h61Var));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.e;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", e61.d(Integer.parseInt(strExtractMetadata), this.g));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", e61.d(Integer.parseInt(strExtractMetadata2), this.g));
                }
                if (strExtractMetadata3 != null) {
                    int i2 = Integer.parseInt(strExtractMetadata3);
                    if (i2 == 90) {
                        i = 6;
                    } else if (i2 != 180) {
                        i = i2 != 270 ? 1 : 8;
                    } else {
                        i = 3;
                    }
                    mapArr[0].put("Orientation", e61.d(i, this.g));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata4);
                    int i4 = Integer.parseInt(strExtractMetadata5);
                    if (i4 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    h61Var.d(i3);
                    byte[] bArr = new byte[6];
                    if (h61Var.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i5 = i3 + 6;
                    int i6 = i4 - 6;
                    if (!Arrays.equals(bArr, P)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i6];
                    if (h61Var.read(bArr2) != i6) {
                        throw new IOException("Can't read exif");
                    }
                    this.i = i5;
                    s(0, bArr2);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x006a A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    /* JADX WARN: Code duplicated, block: B:41:0x008b  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fa A[LOOP:2: B:69:0x00ee->B:74:0x00fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x010c  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void f(defpackage.d61 r22, int r23, int r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i61.f(d61, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0126 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x0129  */
    /* JADX WARN: Code duplicated, block: B:107:0x012f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0137 A[LOOP:2: B:105:0x012a->B:110:0x0137, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x013d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x0140  */
    /* JADX WARN: Code duplicated, block: B:118:0x0146  */
    /* JADX WARN: Code duplicated, block: B:121:0x014e A[LOOP:3: B:116:0x0141->B:121:0x014e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x0157  */
    /* JADX WARN: Code duplicated, block: B:128:0x0161 A[LOOP:4: B:123:0x0152->B:128:0x0161, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x0167 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:146:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x014c A[EDGE_INSN: B:158:0x014c->B:120:0x014c BREAK  A[LOOP:3: B:116:0x0141->B:121:0x014e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x014c A[EDGE_INSN: B:160:0x014c->B:120:0x014c BREAK  A[LOOP:3: B:116:0x0141->B:121:0x014e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x0107  */
    /* JADX WARN: Code duplicated, block: B:87:0x0109  */
    public final int g(BufferedInputStream bufferedInputStream) throws Throwable {
        d61 d61Var;
        d61 d61Var2;
        d61 d61Var3;
        d61 d61Var4;
        boolean z2;
        d61 d61Var5;
        d61 d61Var6;
        boolean z3;
        int i;
        byte[] bArr;
        boolean z4;
        int i2;
        byte[] bArr2;
        int i3;
        byte[] bArr3;
        boolean z5;
        d61 d61Var7;
        short s2;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i4 = 0;
        while (true) {
            byte[] bArr5 = r;
            if (i4 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i4] != bArr5[i4]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i5 = 0; i5 < bytes.length; i5++) {
                    if (bArr4[i5] != bytes[i5]) {
                        try {
                            d61Var2 = new d61(bArr4);
                            try {
                                long j2 = d61Var2.readInt();
                                byte[] bArr6 = new byte[4];
                                d61Var2.read(bArr6);
                                if (Arrays.equals(bArr6, s)) {
                                    if (j2 == 1) {
                                        j2 = d61Var2.readLong();
                                        j = 16;
                                        if (j2 < 16) {
                                        }
                                    } else {
                                        j = 8;
                                    }
                                    long j3 = 5000;
                                    if (j2 > j3) {
                                        j2 = j3;
                                    }
                                    long j4 = j2 - j;
                                    if (j4 >= 8) {
                                        byte[] bArr7 = new byte[4];
                                        boolean z6 = false;
                                        boolean z7 = false;
                                        for (long j5 = 0; j5 < j4 / 4 && d61Var2.read(bArr7) == 4; j5++) {
                                            if (j5 != 1) {
                                                if (Arrays.equals(bArr7, t)) {
                                                    z6 = true;
                                                } else if (Arrays.equals(bArr7, u)) {
                                                    z7 = true;
                                                }
                                                if (z6 && z7) {
                                                    d61Var2.close();
                                                    return 12;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                                if (d61Var2 != null) {
                                }
                                d61Var4 = new d61(bArr4);
                                ByteOrder byteOrderR = r(d61Var4);
                                this.g = byteOrderR;
                                d61Var4.S = byteOrderR;
                                s2 = d61Var4.readShort();
                                if (s2 != 20306) {
                                    z2 = true;
                                } else {
                                    z2 = true;
                                }
                                d61Var4.close();
                                if (z2) {
                                    return 7;
                                }
                                try {
                                    d61Var7 = new d61(bArr4);
                                    try {
                                        ByteOrder byteOrderR2 = r(d61Var7);
                                        this.g = byteOrderR2;
                                        d61Var7.S = byteOrderR2;
                                        if (d61Var7.readShort() == 85) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        d61Var7.close();
                                    } catch (Exception unused2) {
                                        d61Var6 = d61Var7;
                                        if (d61Var6 != null) {
                                            d61Var6.close();
                                        }
                                        z3 = false;
                                    } catch (Throwable th) {
                                        th = th;
                                        d61Var5 = d61Var7;
                                        if (d61Var5 != null) {
                                            d61Var5.close();
                                        }
                                        throw th;
                                    }
                                } catch (Exception unused3) {
                                    d61Var6 = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    d61Var5 = null;
                                }
                                if (z3) {
                                    return 10;
                                }
                                i = 0;
                                while (true) {
                                    bArr = x;
                                    if (i < bArr.length) {
                                        z4 = true;
                                        break;
                                    }
                                    if (bArr4[i] != bArr[i]) {
                                        z4 = false;
                                        break;
                                    }
                                    i++;
                                }
                                if (z4) {
                                    return 13;
                                }
                                i2 = 0;
                                while (true) {
                                    bArr2 = B;
                                    if (i2 < bArr2.length) {
                                        i3 = 0;
                                        while (true) {
                                            bArr3 = C;
                                            if (i3 < bArr3.length) {
                                                z5 = true;
                                                break;
                                            }
                                            if (bArr4[bArr2.length + i3 + 4] != bArr3[i3]) {
                                                break;
                                            }
                                            i3++;
                                        }
                                        if (z5) {
                                            return 14;
                                        }
                                        return 0;
                                    }
                                    if (bArr4[i2] != bArr2[i2]) {
                                        break;
                                    }
                                    i2++;
                                }
                                z5 = false;
                                if (z5) {
                                    return 14;
                                }
                                return 0;
                            } catch (Throwable th3) {
                                th = th3;
                                d61Var = d61Var2;
                                if (d61Var != null) {
                                    d61Var.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused4) {
                            d61Var2 = null;
                        } catch (Throwable th4) {
                            th = th4;
                            d61Var = null;
                        }
                        d61Var2.close();
                        try {
                            d61Var4 = new d61(bArr4);
                            try {
                                ByteOrder byteOrderR3 = r(d61Var4);
                                this.g = byteOrderR3;
                                d61Var4.S = byteOrderR3;
                                s2 = d61Var4.readShort();
                                if (s2 != 20306 || s2 == 21330) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                d61Var4.close();
                            } catch (Exception unused5) {
                                if (d61Var4 != null) {
                                    d61Var4.close();
                                }
                                z2 = false;
                            } catch (Throwable th5) {
                                th = th5;
                                d61Var3 = d61Var4;
                                if (d61Var3 != null) {
                                    d61Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused6) {
                            d61Var4 = null;
                        } catch (Throwable th6) {
                            th = th6;
                            d61Var3 = null;
                        }
                        if (z2) {
                            return 7;
                        }
                        d61Var7 = new d61(bArr4);
                        ByteOrder byteOrderR4 = r(d61Var7);
                        this.g = byteOrderR4;
                        d61Var7.S = byteOrderR4;
                        if (d61Var7.readShort() == 85) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        d61Var7.close();
                        if (z3) {
                            return 10;
                        }
                        i = 0;
                        while (true) {
                            bArr = x;
                            if (i < bArr.length) {
                                z4 = true;
                                break;
                            }
                            if (bArr4[i] != bArr[i]) {
                                z4 = false;
                                break;
                            }
                            i++;
                        }
                        if (z4) {
                            return 13;
                        }
                        i2 = 0;
                        while (true) {
                            bArr2 = B;
                            if (i2 < bArr2.length) {
                                i3 = 0;
                                while (true) {
                                    bArr3 = C;
                                    if (i3 < bArr3.length) {
                                        z5 = true;
                                        break;
                                    }
                                    if (bArr4[bArr2.length + i3 + 4] != bArr3[i3]) {
                                        break;
                                        break;
                                    }
                                    i3++;
                                }
                                if (z5) {
                                    return 14;
                                }
                                return 0;
                            }
                            if (bArr4[i2] != bArr2[i2]) {
                                break;
                                break;
                            }
                            i2++;
                        }
                        z5 = false;
                        if (z5) {
                            return 14;
                        }
                        return 0;
                    }
                }
                return 9;
            }
            i4++;
        }
    }

    public final void h(h61 h61Var) throws Throwable {
        int i;
        int i2;
        k(h61Var);
        HashMap[] mapArr = this.e;
        e61 e61Var = (e61) mapArr[1].get("MakerNote");
        if (e61Var != null) {
            h61 h61Var2 = new h61(e61Var.d);
            h61Var2.S = this.g;
            byte[] bArr = v;
            byte[] bArr2 = new byte[bArr.length];
            h61Var2.readFully(bArr2);
            h61Var2.d(0L);
            byte[] bArr3 = w;
            byte[] bArr4 = new byte[bArr3.length];
            h61Var2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                h61Var2.d(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                h61Var2.d(12L);
            }
            t(h61Var2, 6);
            e61 e61Var2 = (e61) mapArr[7].get("PreviewImageStart");
            e61 e61Var3 = (e61) mapArr[7].get("PreviewImageLength");
            if (e61Var2 != null && e61Var3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", e61Var2);
                mapArr[5].put("JPEGInterchangeFormatLength", e61Var3);
            }
            e61 e61Var4 = (e61) mapArr[8].get("AspectFrame");
            if (e61Var4 != null) {
                int[] iArr = (int[]) e61Var4.h(this.g);
                if (iArr == null || iArr.length != 4) {
                    Arrays.toString(iArr);
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                e61 e61VarD = e61.d(i5, this.g);
                e61 e61VarD2 = e61.d(i6, this.g);
                mapArr[0].put("ImageWidth", e61VarD);
                mapArr[0].put("ImageLength", e61VarD2);
            }
        }
    }

    public final void i(d61 d61Var) throws Throwable {
        if (m) {
            Objects.toString(d61Var);
        }
        d61Var.S = ByteOrder.BIG_ENDIAN;
        byte[] bArr = x;
        d61Var.a(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i = d61Var.readInt();
                byte[] bArr2 = new byte[4];
                if (d61Var.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i2 = length + 8;
                if (i2 == 16 && !Arrays.equals(bArr2, z)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, A)) {
                    return;
                }
                if (Arrays.equals(bArr2, y)) {
                    byte[] bArr3 = new byte[i];
                    if (d61Var.read(bArr3) != i) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + ra6.a(bArr2));
                    }
                    int i3 = d61Var.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i3) {
                        this.i = i2;
                        s(0, bArr3);
                        y();
                        v(new d61(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i3 + ", calculated CRC value: " + crc32.getValue());
                }
                int i4 = i + 4;
                d61Var.a(i4);
                length = i2 + i4;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void j(d61 d61Var) throws Throwable {
        if (m) {
            Objects.toString(d61Var);
        }
        d61Var.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        d61Var.read(bArr);
        d61Var.read(bArr2);
        d61Var.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        d61Var.a(i - d61Var.T);
        d61Var.read(bArr4);
        f(new d61(bArr4), i, 5);
        d61Var.a(i3 - d61Var.T);
        d61Var.S = ByteOrder.BIG_ENDIAN;
        int i4 = d61Var.readInt();
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = d61Var.readUnsignedShort();
            int unsignedShort2 = d61Var.readUnsignedShort();
            if (unsignedShort == H.a) {
                short s2 = d61Var.readShort();
                short s3 = d61Var.readShort();
                e61 e61VarD = e61.d(s2, this.g);
                e61 e61VarD2 = e61.d(s3, this.g);
                HashMap[] mapArr = this.e;
                mapArr[0].put("ImageLength", e61VarD);
                mapArr[0].put("ImageWidth", e61VarD2);
                return;
            }
            d61Var.a(unsignedShort2);
        }
    }

    public final void k(h61 h61Var) throws Throwable {
        p(h61Var);
        t(h61Var, 0);
        x(h61Var, 0);
        x(h61Var, 5);
        x(h61Var, 4);
        y();
        if (this.d == 8) {
            HashMap[] mapArr = this.e;
            e61 e61Var = (e61) mapArr[1].get("MakerNote");
            if (e61Var != null) {
                h61 h61Var2 = new h61(e61Var.d);
                h61Var2.S = this.g;
                h61Var2.a(6);
                t(h61Var2, 9);
                e61 e61Var2 = (e61) mapArr[9].get("ColorSpace");
                if (e61Var2 != null) {
                    mapArr[1].put("ColorSpace", e61Var2);
                }
            }
        }
    }

    public final void l(h61 h61Var) throws Throwable {
        if (m) {
            Objects.toString(h61Var);
        }
        k(h61Var);
        HashMap[] mapArr = this.e;
        e61 e61Var = (e61) mapArr[0].get("JpgFromRaw");
        if (e61Var != null) {
            f(new d61(e61Var.d), (int) e61Var.c, 5);
        }
        e61 e61Var2 = (e61) mapArr[0].get("ISO");
        e61 e61Var3 = (e61) mapArr[1].get("PhotographicSensitivity");
        if (e61Var2 == null || e61Var3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", e61Var2);
    }

    public final void m(d61 d61Var) throws Throwable {
        if (m) {
            Objects.toString(d61Var);
        }
        d61Var.S = ByteOrder.LITTLE_ENDIAN;
        d61Var.a(B.length);
        int i = d61Var.readInt() + 8;
        byte[] bArr = C;
        d61Var.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (d61Var.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i2 = d61Var.readInt();
                int i3 = length + 8;
                if (Arrays.equals(D, bArr2)) {
                    byte[] bArr3 = new byte[i2];
                    if (d61Var.read(bArr3) == i2) {
                        this.i = i3;
                        s(0, bArr3);
                        v(new d61(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + ra6.a(bArr2));
                    }
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                d61Var.a(i2);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void n(d61 d61Var, HashMap map) throws Throwable {
        e61 e61Var = (e61) map.get("JPEGInterchangeFormat");
        e61 e61Var2 = (e61) map.get("JPEGInterchangeFormatLength");
        if (e61Var == null || e61Var2 == null) {
            return;
        }
        int iF = e61Var.f(this.g);
        int iF2 = e61Var2.f(this.g);
        if (this.d == 7) {
            iF += this.j;
        }
        if (iF > 0 && iF2 > 0 && this.a == null && this.c == null && this.b == null) {
            d61Var.skip(iF);
            d61Var.read(new byte[iF2]);
        }
    }

    public final boolean o(HashMap map) {
        e61 e61Var = (e61) map.get("ImageLength");
        e61 e61Var2 = (e61) map.get("ImageWidth");
        if (e61Var == null || e61Var2 == null) {
            return false;
        }
        return e61Var.f(this.g) <= 512 && e61Var2.f(this.g) <= 512;
    }

    public final void p(h61 h61Var) throws IOException {
        ByteOrder byteOrderR = r(h61Var);
        this.g = byteOrderR;
        h61Var.S = byteOrderR;
        int unsignedShort = h61Var.readUnsignedShort();
        int i = this.d;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i2 = h61Var.readInt();
        if (i2 < 8) {
            throw new IOException(cd2.l(i2, "Invalid first Ifd offset: "));
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            h61Var.a(i3);
        }
    }

    public final void q() throws Throwable {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.e;
            if (i >= mapArr.length) {
                return;
            }
            mapArr[i].size();
            for (Map.Entry entry : mapArr[i].entrySet()) {
                e61 e61Var = (e61) entry.getValue();
                e61Var.toString();
                e61Var.g(this.g);
            }
            i++;
        }
    }

    public final void s(int i, byte[] bArr) throws IOException {
        h61 h61Var = new h61(bArr);
        p(h61Var);
        t(h61Var, i);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0077  */
    public final void t(h61 h61Var, int i) throws IOException {
        boolean z2;
        HashMap[] mapArr;
        HashMap[] mapArr2;
        f61 f61Var;
        long j;
        int i2;
        boolean z3;
        HashMap[] mapArr3;
        f61 f61Var2;
        int unsignedShort;
        long j2;
        Integer numValueOf = Integer.valueOf(h61Var.T);
        HashSet hashSet = this.f;
        hashSet.add(numValueOf);
        short s2 = h61Var.readShort();
        if (s2 <= 0) {
            return;
        }
        short s3 = 0;
        while (true) {
            z2 = m;
            mapArr = this.e;
            if (s3 >= s2) {
                break;
            }
            int unsignedShort2 = h61Var.readUnsignedShort();
            int unsignedShort3 = h61Var.readUnsignedShort();
            int i3 = h61Var.readInt();
            short s4 = s3;
            long j3 = ((long) h61Var.T) + 4;
            f61 f61Var3 = (f61) K[i].get(Integer.valueOf(unsignedShort2));
            if (z2) {
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), f61Var3 != null ? f61Var3.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i3));
            }
            if (f61Var3 != null && unsignedShort3 > 0) {
                int[] iArr = F;
                if (unsignedShort3 < iArr.length) {
                    int i4 = f61Var3.c;
                    if (i4 == 7 || unsignedShort3 == 7 || i4 == unsignedShort3 || (i2 = f61Var3.d) == unsignedShort3 || (((i4 == 4 || i2 == 4) && unsignedShort3 == 3) || (((i4 == 9 || i2 == 9) && unsignedShort3 == 8) || ((i4 == 12 || i2 == 12) && unsignedShort3 == 11)))) {
                        if (unsignedShort3 == 7) {
                            unsignedShort3 = i4;
                        }
                        mapArr2 = mapArr;
                        f61Var = f61Var3;
                        j = ((long) i3) * ((long) iArr[unsignedShort3]);
                        z3 = j >= 0 && j <= 2147483647L;
                    } else {
                        if (z2 != 0) {
                            String str = E[unsignedShort3];
                        }
                        f61Var = f61Var3;
                        mapArr2 = mapArr;
                        j = 0;
                    }
                } else {
                    f61Var = f61Var3;
                    mapArr2 = mapArr;
                    j = 0;
                }
            } else {
                f61Var = f61Var3;
                mapArr2 = mapArr;
                j = 0;
            }
            if (z3) {
                if (j > 4) {
                    int i5 = h61Var.readInt();
                    if (this.d == 7) {
                        mapArr3 = mapArr2;
                        f61Var2 = f61Var;
                        if ("MakerNote".equals(f61Var2.b)) {
                            this.j = i5;
                        } else {
                            if (i == 6 && "ThumbnailImage".equals(f61Var2.b)) {
                                this.k = i5;
                                this.l = i3;
                                e61 e61VarD = e61.d(6, this.g);
                                unsignedShort2 = unsignedShort2;
                                e61 e61VarB = e61.b(this.k, this.g);
                                e61 e61VarB2 = e61.b(this.l, this.g);
                                mapArr3[4].put("Compression", e61VarD);
                                mapArr3[4].put("JPEGInterchangeFormat", e61VarB);
                                mapArr3[4].put("JPEGInterchangeFormatLength", e61VarB2);
                            }
                            h61Var.d(i5);
                        }
                    } else {
                        mapArr3 = mapArr2;
                        f61Var2 = f61Var;
                    }
                    h61Var.d(i5);
                } else {
                    mapArr3 = mapArr2;
                    unsignedShort2 = unsignedShort2;
                    f61Var2 = f61Var;
                    i3 = i3;
                }
                Integer num = (Integer) N.get(Integer.valueOf(unsignedShort2));
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j2 = ((long) h61Var.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            unsignedShort = h61Var.readShort();
                        } else if (unsignedShort3 == 9 || unsignedShort3 == 13) {
                            unsignedShort = h61Var.readInt();
                        } else {
                            j2 = -1;
                        }
                        if (z2) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(j2), f61Var2.b);
                        }
                        if (j2 > 0 && !hashSet.contains(Integer.valueOf((int) j2))) {
                            h61Var.d(j2);
                            t(h61Var, num.intValue());
                        }
                        h61Var.d(j3);
                    } else {
                        unsignedShort = h61Var.readUnsignedShort();
                    }
                    j2 = unsignedShort;
                    if (z2) {
                        String.format("Offset: %d, tagName: %s", Long.valueOf(j2), f61Var2.b);
                    }
                    if (j2 > 0) {
                        h61Var.d(j2);
                        t(h61Var, num.intValue());
                    }
                    h61Var.d(j3);
                } else {
                    int i6 = h61Var.T + this.i;
                    byte[] bArr = new byte[(int) j];
                    h61Var.readFully(bArr);
                    e61 e61Var = new e61(i6, bArr, unsignedShort3, i3);
                    HashMap map = mapArr3[i];
                    String str2 = f61Var2.b;
                    map.put(str2, e61Var);
                    if ("DNGVersion".equals(str2)) {
                        this.d = 3;
                    }
                    if ((("Make".equals(str2) || "Model".equals(str2)) && e61Var.g(this.g).contains("PENTAX")) || ("Compression".equals(str2) && e61Var.f(this.g) == 65535)) {
                        this.d = 8;
                    }
                    if (h61Var.T != j3) {
                        h61Var.d(j3);
                    }
                }
            } else {
                h61Var.d(j3);
            }
            s3 = (short) (s4 + 1);
            s2 = s2;
        }
        int i7 = h61Var.readInt();
        if (z2) {
            String.format("nextIfdOffset: %d", Integer.valueOf(i7));
        }
        long j4 = i7;
        if (j4 <= 0 || hashSet.contains(Integer.valueOf(i7))) {
            return;
        }
        h61Var.d(j4);
        if (mapArr[4].isEmpty()) {
            t(h61Var, 4);
        } else if (mapArr[5].isEmpty()) {
            t(h61Var, 5);
        }
    }

    public final void u(int i, String str, String str2) {
        HashMap[] mapArr = this.e;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, map.get(str));
        mapArr[i].remove(str);
    }

    public final void v(d61 d61Var) throws Throwable {
        e61 e61Var;
        HashMap map = this.e[4];
        e61 e61Var2 = (e61) map.get("Compression");
        if (e61Var2 == null) {
            n(d61Var, map);
            return;
        }
        int iF = e61Var2.f(this.g);
        if (iF != 1) {
            if (iF == 6) {
                n(d61Var, map);
                return;
            } else if (iF != 7) {
                return;
            }
        }
        e61 e61Var3 = (e61) map.get("BitsPerSample");
        if (e61Var3 != null) {
            int[] iArr = (int[]) e61Var3.h(this.g);
            int[] iArr2 = p;
            if (!Arrays.equals(iArr2, iArr)) {
                if (this.d != 3 || (e61Var = (e61) map.get("PhotometricInterpretation")) == null) {
                    return;
                }
                int iF2 = e61Var.f(this.g);
                if ((iF2 != 1 || !Arrays.equals(iArr, q)) && (iF2 != 6 || !Arrays.equals(iArr, iArr2))) {
                    return;
                }
            }
            e61 e61Var4 = (e61) map.get("StripOffsets");
            e61 e61Var5 = (e61) map.get("StripByteCounts");
            if (e61Var4 == null || e61Var5 == null) {
                return;
            }
            long[] jArrB = ra6.b(e61Var4.h(this.g));
            long[] jArrB2 = ra6.b(e61Var5.h(this.g));
            if (jArrB == null || jArrB.length == 0 || jArrB2 == null || jArrB2.length == 0 || jArrB.length != jArrB2.length) {
                return;
            }
            long j = 0;
            for (long j2 : jArrB2) {
                j += j2;
            }
            byte[] bArr = new byte[(int) j];
            this.h = true;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < jArrB.length; i3++) {
                int i4 = (int) jArrB[i3];
                int i5 = (int) jArrB2[i3];
                if (i3 < jArrB.length - 1 && i4 + i5 != jArrB[i3 + 1]) {
                    this.h = false;
                }
                int i6 = i4 - i;
                if (i6 < 0) {
                    return;
                }
                long j3 = i6;
                if (d61Var.skip(j3) != j3) {
                    return;
                }
                int i7 = i + i6;
                byte[] bArr2 = new byte[i5];
                if (d61Var.read(bArr2) != i5) {
                    return;
                }
                i = i7 + i5;
                System.arraycopy(bArr2, 0, bArr, i2, i5);
                i2 += i5;
            }
            if (this.h) {
                long j4 = jArrB[0];
            }
        }
    }

    public final void w(int i, int i2) throws Throwable {
        HashMap[] mapArr = this.e;
        if (mapArr[i].isEmpty() || mapArr[i2].isEmpty()) {
            return;
        }
        e61 e61Var = (e61) mapArr[i].get("ImageLength");
        e61 e61Var2 = (e61) mapArr[i].get("ImageWidth");
        e61 e61Var3 = (e61) mapArr[i2].get("ImageLength");
        e61 e61Var4 = (e61) mapArr[i2].get("ImageWidth");
        if (e61Var == null || e61Var2 == null || e61Var3 == null || e61Var4 == null) {
            return;
        }
        int iF = e61Var.f(this.g);
        int iF2 = e61Var2.f(this.g);
        int iF3 = e61Var3.f(this.g);
        int iF4 = e61Var4.f(this.g);
        if (iF >= iF3 || iF2 >= iF4) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void x(h61 h61Var, int i) throws Throwable {
        e61 e61VarD;
        e61 e61VarD2;
        HashMap[] mapArr = this.e;
        e61 e61Var = (e61) mapArr[i].get("DefaultCropSize");
        e61 e61Var2 = (e61) mapArr[i].get("SensorTopBorder");
        e61 e61Var3 = (e61) mapArr[i].get("SensorLeftBorder");
        e61 e61Var4 = (e61) mapArr[i].get("SensorBottomBorder");
        e61 e61Var5 = (e61) mapArr[i].get("SensorRightBorder");
        if (e61Var != null) {
            if (e61Var.a == 5) {
                g61[] g61VarArr = (g61[]) e61Var.h(this.g);
                if (g61VarArr == null || g61VarArr.length != 2) {
                    Arrays.toString(g61VarArr);
                    return;
                }
                e61VarD = e61.c(new g61[]{g61VarArr[0]}, this.g);
                e61VarD2 = e61.c(new g61[]{g61VarArr[1]}, this.g);
            } else {
                int[] iArr = (int[]) e61Var.h(this.g);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    e61VarD = e61.d(iArr[0], this.g);
                    e61VarD2 = e61.d(iArr[1], this.g);
                }
            }
            mapArr[i].put("ImageWidth", e61VarD);
            mapArr[i].put("ImageLength", e61VarD2);
            return;
        }
        if (e61Var2 != null && e61Var3 != null && e61Var4 != null && e61Var5 != null) {
            int iF = e61Var2.f(this.g);
            int iF2 = e61Var4.f(this.g);
            int iF3 = e61Var5.f(this.g);
            int iF4 = e61Var3.f(this.g);
            if (iF2 <= iF || iF3 <= iF4) {
                return;
            }
            e61 e61VarD3 = e61.d(iF2 - iF, this.g);
            e61 e61VarD4 = e61.d(iF3 - iF4, this.g);
            mapArr[i].put("ImageLength", e61VarD3);
            mapArr[i].put("ImageWidth", e61VarD4);
            return;
        }
        e61 e61Var6 = (e61) mapArr[i].get("ImageLength");
        e61 e61Var7 = (e61) mapArr[i].get("ImageWidth");
        if (e61Var6 == null || e61Var7 == null) {
            e61 e61Var8 = (e61) mapArr[i].get("JPEGInterchangeFormat");
            e61 e61Var9 = (e61) mapArr[i].get("JPEGInterchangeFormatLength");
            if (e61Var8 == null || e61Var9 == null) {
                return;
            }
            int iF5 = e61Var8.f(this.g);
            int iF6 = e61Var8.f(this.g);
            h61Var.d(iF5);
            byte[] bArr = new byte[iF6];
            h61Var.read(bArr);
            f(new d61(bArr), iF5, i);
        }
    }

    public final void y() throws Throwable {
        w(0, 5);
        w(0, 4);
        w(5, 4);
        HashMap[] mapArr = this.e;
        e61 e61Var = (e61) mapArr[1].get("PixelXDimension");
        e61 e61Var2 = (e61) mapArr[1].get("PixelYDimension");
        if (e61Var != null && e61Var2 != null) {
            mapArr[0].put("ImageWidth", e61Var);
            mapArr[0].put("ImageLength", e61Var2);
        }
        if (mapArr[4].isEmpty() && o(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        o(mapArr[4]);
        u(0, "ThumbnailOrientation", "Orientation");
        u(0, "ThumbnailImageLength", "ImageLength");
        u(0, "ThumbnailImageWidth", "ImageWidth");
        u(5, "ThumbnailOrientation", "Orientation");
        u(5, "ThumbnailImageLength", "ImageLength");
        u(5, "ThumbnailImageWidth", "ImageWidth");
        u(4, "Orientation", "ThumbnailOrientation");
        u(4, "ImageLength", "ThumbnailImageLength");
        u(4, "ImageWidth", "ThumbnailImageWidth");
    }
}
