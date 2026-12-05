package androidx.media;

import defpackage.mx4;
import defpackage.ox4;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(mx4 mx4Var) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        ox4 ox4VarH = audioAttributesCompat.a;
        if (mx4Var.e(1)) {
            ox4VarH = mx4Var.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) ox4VarH;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, mx4 mx4Var) {
        mx4Var.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        mx4Var.i(1);
        mx4Var.l(audioAttributesImpl);
    }
}
