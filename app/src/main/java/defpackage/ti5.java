package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ti5 {
    public static final fh5 a = fh5.m(4, "http", "https", "mailto", "ftp");
    public static final fh5 b;
    public static final fi5 c;

    static {
        Object[] objArr = new Object[29];
        objArr[0] = "audio/3gpp2";
        objArr[1] = "audio/3gpp";
        objArr[2] = "audio/aac";
        objArr[3] = "audio/midi";
        objArr[4] = "audio/mp3";
        objArr[5] = "audio/mp4";
        System.arraycopy(new String[]{"audio/mpeg", "audio/oga", "audio/ogg", "audio/opus", "audio/x-m4a", "audio/x-matroska", "audio/x-wav", "audio/wav", "audio/webm", "image/bmp", "image/gif", "image/jpeg", "image/jpg", "image/png", "image/svg+xml", "image/tiff", "image/webp", "image/x-icon", "video/mpeg", "video/mp4", "video/ogg", "video/webm", "video/x-matroska"}, 0, objArr, 6, 23);
        b = fh5.m(29, objArr);
        c = fi5.Z;
    }
}
