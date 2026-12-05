package defpackage;

import android.media.AudioAttributes;
import android.media.AudioTrack;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gp0 {
    public final mc1 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final tj i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    public gp0(mc1 mc1Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, tj tjVar, boolean z, boolean z2, boolean z3) {
        this.a = mc1Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = tjVar;
        this.j = z;
        this.k = z2;
        this.l = z3;
    }

    public static AudioAttributes c(ui uiVar, boolean z) {
        return z ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : (AudioAttributes) uiVar.b().S;
    }

    public final AudioTrack a(ui uiVar, int i) {
        int i2 = this.c;
        try {
            AudioTrack audioTrackB = b(uiVar, i);
            int state = audioTrackB.getState();
            if (state == 1) {
                return audioTrackB;
            }
            try {
                audioTrackB.release();
            } catch (Exception unused) {
            }
            throw new ek(state, this.e, this.f, this.h, this.a, i2 == 1, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new ek(0, this.e, this.f, this.h, this.a, i2 == 1, e);
        }
    }

    public final AudioTrack b(ui uiVar, int i) {
        int i2;
        int i3 = lw4.a;
        int i4 = 0;
        boolean z = this.l;
        int i5 = this.g;
        int i6 = this.f;
        int i7 = this.e;
        if (i3 >= 29) {
            return new AudioTrack.Builder().setAudioAttributes(c(uiVar, z)).setAudioFormat(lw4.o(i7, i6, i5)).setTransferMode(1).setBufferSizeInBytes(this.h).setSessionId(i).setOffloadedPlayback(this.c == 1).build();
        }
        if (i3 >= 21) {
            return new AudioTrack(c(uiVar, z), lw4.o(i7, i6, i5), this.h, 1, i);
        }
        int i8 = uiVar.c;
        if (i8 != 13) {
            switch (i8) {
                case 2:
                    break;
                case 3:
                    i4 = 8;
                    break;
                case 4:
                    i4 = 4;
                    break;
                case 5:
                case 7:
                case 8:
                case 9:
                case 10:
                    i4 = 5;
                    break;
                case 6:
                    i4 = 2;
                    break;
                default:
                    i4 = 3;
                    break;
            }
            i2 = i4;
        } else {
            i2 = 1;
        }
        if (i == 0) {
            return new AudioTrack(i2, this.e, this.f, this.g, this.h, 1);
        }
        return new AudioTrack(i2, this.e, this.f, this.g, this.h, 1, i);
    }
}
