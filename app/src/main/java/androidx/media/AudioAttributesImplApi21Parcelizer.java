package androidx.media;

import android.media.AudioAttributes;
import defpackage.mx4;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(mx4 mx4Var) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) mx4Var.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = mx4Var.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, mx4 mx4Var) {
        mx4Var.getClass();
        mx4Var.k(audioAttributesImplApi21.a, 1);
        mx4Var.j(audioAttributesImplApi21.b, 2);
    }
}
