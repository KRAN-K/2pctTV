package androidx.media;

import defpackage.mx4;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(mx4 mx4Var) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = mx4Var.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = mx4Var.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = mx4Var.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = mx4Var.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, mx4 mx4Var) {
        mx4Var.getClass();
        mx4Var.j(audioAttributesImplBase.a, 1);
        mx4Var.j(audioAttributesImplBase.b, 2);
        mx4Var.j(audioAttributesImplBase.c, 3);
        mx4Var.j(audioAttributesImplBase.d, 4);
    }
}
