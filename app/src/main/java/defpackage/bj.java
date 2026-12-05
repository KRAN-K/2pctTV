package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class bj {
    private static wt1 a() {
        vt1 vt1Var = new vt1(4);
        Integer[] numArr = {8, 7};
        z06.a(2, numArr);
        vt1Var.e(vt1Var.b + 2);
        System.arraycopy(numArr, 0, vt1Var.a, vt1Var.b, 2);
        vt1Var.b += 2;
        int i = lw4.a;
        if (i >= 31) {
            Integer[] numArr2 = {26, 27};
            z06.a(2, numArr2);
            vt1Var.e(vt1Var.b + 2);
            System.arraycopy(numArr2, 0, vt1Var.a, vt1Var.b, 2);
            vt1Var.b += 2;
        }
        if (i >= 33) {
            vt1Var.a(30);
        }
        return vt1Var.f();
    }

    public static boolean b(AudioManager audioManager, kj kjVar) {
        AudioDeviceInfo[] devices;
        if (kjVar == null) {
            audioManager.getClass();
            devices = audioManager.getDevices(2);
        } else {
            devices = new AudioDeviceInfo[]{kjVar.a};
        }
        wt1 wt1VarA = a();
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            if (wt1VarA.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                return true;
            }
        }
        return false;
    }
}
