package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fj {
    public static final fj c = new fj(st1.q(ej.d));
    public static final dj3 d;
    public static final ut1 e;
    public final SparseArray a = new SparseArray();
    public final int b;

    static {
        Object[] objArr = {2, 5, 6};
        z06.a(3, objArr);
        d = st1.k(3, objArr);
        ne1 ne1Var = new ne1(4);
        ne1Var.D(5, 6);
        ne1Var.D(17, 6);
        ne1Var.D(7, 6);
        ne1Var.D(30, 10);
        ne1Var.D(18, 6);
        ne1Var.D(6, 8);
        ne1Var.D(8, 8);
        ne1Var.D(14, 8);
        e = ne1Var.h();
    }

    public fj(dj3 dj3Var) {
        for (int i = 0; i < dj3Var.U; i++) {
            ej ejVar = (ej) dj3Var.get(i);
            this.a.put(ejVar.a, ejVar);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            iMax = Math.max(iMax, ((ej) this.a.valueAt(i2)).b);
        }
        this.b = iMax;
    }

    public static dj3 a(int[] iArr, int i) {
        pt1 pt1VarL = st1.l();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            pt1VarL.a(new ej(i2, i));
        }
        return pt1VarL.f();
    }

    public static fj b(Context context, ui uiVar, kj kjVar) {
        return c(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), uiVar, kjVar);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    public static fj c(Context context, Intent intent, ui uiVar, kj kjVar) {
        Object systemService = context.getSystemService("audio");
        systemService.getClass();
        AudioManager audioManager = (AudioManager) systemService;
        if (kjVar == null) {
            kjVar = lw4.a >= 33 ? dj.b(audioManager, uiVar) : null;
        }
        int i = lw4.a;
        if (i >= 33 && (lw4.O(context) || (i >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) {
            return dj.a(audioManager, uiVar);
        }
        if (i >= 23 && bj.b(audioManager, kjVar)) {
            return c;
        }
        vt1 vt1Var = new vt1(4);
        vt1Var.a(2);
        if (i >= 29 && (lw4.O(context) || (i >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) {
            st1 st1VarA = cj.a(uiVar);
            st1VarA.getClass();
            vt1Var.c(st1VarA);
            return new fj(a(ex2.i(vt1Var.f()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = lw4.c;
            if ("Amazon".equals(str) || "Xiaomi".equals(str)) {
                if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                    dj3 dj3Var = d;
                    dj3Var.getClass();
                    vt1Var.c(dj3Var);
                }
            }
        } else if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            dj3 dj3Var2 = d;
            dj3Var2.getClass();
            vt1Var.c(dj3Var2);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new fj(a(ex2.i(vt1Var.f()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List listA = ex2.a(intArrayExtra);
            listA.getClass();
            vt1Var.c(listA);
        }
        return new fj(a(ex2.i(vt1Var.f()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00d1  */
    public final Pair d(ui uiVar, mc1 mc1Var) {
        String str = mc1Var.m;
        str.getClass();
        int iC = nl2.c(str, mc1Var.j);
        Integer numValueOf = Integer.valueOf(iC);
        ut1 ut1Var = e;
        if (!ut1Var.containsKey(numValueOf)) {
            return null;
        }
        int i = 6;
        if (iC == 18 && !e(18)) {
            iC = 6;
        } else if ((iC == 8 && !e(8)) || (iC == 30 && !e(30))) {
            iC = 7;
        }
        if (!e(iC)) {
            return null;
        }
        ej ejVar = (ej) this.a.get(iC);
        ejVar.getClass();
        int iIntValue = ejVar.b;
        wt1 wt1Var = ejVar.c;
        int i2 = mc1Var.A;
        boolean zContains = false;
        if (i2 == -1 || iC == 18) {
            int i3 = mc1Var.B;
            if (i3 == -1) {
                i3 = 48000;
            }
            int i4 = ejVar.a;
            if (wt1Var == null) {
                if (lw4.a >= 29) {
                    iIntValue = cj.b(i4, i3, uiVar);
                } else {
                    Object obj = ut1Var.get(Integer.valueOf(i4));
                    iIntValue = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
            i2 = iIntValue;
        } else if (!mc1Var.m.equals("audio/vnd.dts.uhd;profile=p2") || lw4.a >= 33) {
            if (wt1Var != null) {
                int iP = lw4.p(i2);
                if (iP != 0) {
                    zContains = wt1Var.contains(Integer.valueOf(iP));
                }
            } else if (i2 <= iIntValue) {
                zContains = true;
            }
            if (!zContains) {
                return null;
            }
        } else if (i2 > 10) {
            return null;
        }
        int i5 = lw4.a;
        if (i5 > 28) {
            i = i2;
        } else if (i2 == 7) {
            i = 8;
        } else if (i2 != 3 && i2 != 4 && i2 != 5) {
            i = i2;
        }
        if (i5 <= 26 && "fugu".equals(lw4.b) && i == 1) {
            i = 2;
        }
        int iP2 = lw4.p(i);
        if (iP2 == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iC), Integer.valueOf(iP2));
    }

    public final boolean e(int i) {
        int i2 = lw4.a;
        return this.a.indexOfKey(i) >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0018  */
    public final boolean equals(Object obj) {
        boolean zContentEquals;
        if (this != obj) {
            if (obj instanceof fj) {
                fj fjVar = (fj) obj;
                SparseArray sparseArray = fjVar.a;
                int i = lw4.a;
                SparseArray sparseArray2 = this.a;
                if (sparseArray2 == null) {
                    if (sparseArray == null) {
                        zContentEquals = true;
                    } else {
                        zContentEquals = false;
                    }
                } else if (sparseArray == null) {
                    zContentEquals = false;
                } else if (lw4.a >= 31) {
                    zContentEquals = sparseArray2.contentEquals(sparseArray);
                } else {
                    int size = sparseArray2.size();
                    if (size == sparseArray.size()) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                if (Objects.equals(sparseArray2.valueAt(i2), sparseArray.get(sparseArray2.keyAt(i2)))) {
                                    i2++;
                                }
                            } else {
                                zContentEquals = true;
                            }
                        }
                    }
                    zContentEquals = false;
                }
                if (!zContentEquals || this.b != fjVar.b) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode;
        int i = lw4.a;
        SparseArray sparseArray = this.a;
        if (i >= 31) {
            iHashCode = sparseArray.contentHashCode();
        } else {
            iHashCode = 17;
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                iHashCode = Objects.hashCode(sparseArray.valueAt(i2)) + ((sparseArray.keyAt(i2) + (iHashCode * 31)) * 31);
            }
        }
        return (iHashCode * 31) + this.b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + "]";
    }
}
