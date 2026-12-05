package defpackage;

import android.os.Build;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dk1 {
    public static final File f = new File("/proc/self/fd");
    public static volatile dk1 g;
    public final boolean a;
    public final int b;
    public final int c;
    public int d;
    public boolean e = true;

    public dk1() {
        boolean z = true;
        String str = Build.MODEL;
        if (str != null && str.length() >= 7) {
            String strSubstring = str.substring(0, 7);
            strSubstring.getClass();
            switch (strSubstring) {
                case "SM-A520":
                case "SM-G930":
                case "SM-G935":
                case "SM-G960":
                case "SM-G965":
                case "SM-J720":
                case "SM-N935":
                    if (Build.VERSION.SDK_INT == 26) {
                        z = false;
                        break;
                    }
                    break;
            }
        }
        this.a = z;
        if (Build.VERSION.SDK_INT >= 28) {
            this.b = AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;
            this.c = 0;
        } else {
            this.b = 700;
            this.c = 128;
        }
    }

    public static dk1 a() {
        if (g == null) {
            synchronized (dk1.class) {
                try {
                    if (g == null) {
                        g = new dk1();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return g;
    }
}
