package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class cj {
    public static st1 a(ui uiVar) {
        pt1 pt1VarL = st1.l();
        ut1 ut1Var = fj.e;
        wt1 wt1VarC = ut1Var.S;
        if (wt1VarC == null) {
            wt1VarC = ut1Var.c();
            ut1Var.S = wt1VarC;
        }
        uu4 it = wt1VarC.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int iIntValue = num.intValue();
            if (lw4.a >= lw4.n(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), (AudioAttributes) uiVar.b().S)) {
                pt1VarL.a(num);
            }
        }
        pt1VarL.a(2);
        return pt1VarL.f();
    }

    public static int b(int i, int i2, ui uiVar) {
        for (int i3 = 10; i3 > 0; i3--) {
            int iP = lw4.p(i3);
            if (iP != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(iP).build(), (AudioAttributes) uiVar.b().S)) {
                return i3;
            }
        }
        return 0;
    }
}
