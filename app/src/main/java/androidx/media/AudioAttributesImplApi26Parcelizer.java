package androidx.media;

import android.media.AudioAttributes;
import defpackage.mx4;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(mx4 mx4Var) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) mx4Var.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = mx4Var.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, mx4 mx4Var) {
        mx4Var.getClass();
        mx4Var.k(audioAttributesImplApi26.a, 1);
        mx4Var.j(audioAttributesImplApi26.b, 2);
    }
}
