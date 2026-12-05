package defpackage;

import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioProfile;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class dj {
    public static fj a(AudioManager audioManager, ui uiVar) {
        List directProfilesForAttributes = audioManager.getDirectProfilesForAttributes((AudioAttributes) uiVar.b().S);
        HashMap map = new HashMap();
        map.put(2, new HashSet(ex2.a(12)));
        for (int i = 0; i < directProfilesForAttributes.size(); i++) {
            AudioProfile audioProfileF = aj.f(directProfilesForAttributes.get(i));
            if (audioProfileF.getEncapsulationType() != 1) {
                int format = audioProfileF.getFormat();
                if (lw4.L(format) || fj.e.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        Set set = (Set) map.get(Integer.valueOf(format));
                        set.getClass();
                        set.addAll(ex2.a(audioProfileF.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(ex2.a(audioProfileF.getChannelMasks())));
                    }
                }
            }
        }
        pt1 pt1VarL = st1.l();
        for (Map.Entry entry : map.entrySet()) {
            pt1VarL.a(new ej(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return new fj(pt1VarL.f());
    }

    public static kj b(AudioManager audioManager, ui uiVar) {
        try {
            audioManager.getClass();
            List audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes((AudioAttributes) uiVar.b().S);
            if (audioDevicesForAttributes.isEmpty()) {
                return null;
            }
            return new kj((AudioDeviceInfo) audioDevicesForAttributes.get(0));
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
