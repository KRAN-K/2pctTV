package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kn1 {
    public static final kn1 a = new kn1();
    public static final byte[] b = {120, 56, -70, -78, -53, 38, -1, 83, -101, 1, 45, -28, 113, 88, -20, -29};
    public static final f74 c = di5.e(l3.a0);
    public static volatile boolean d;
    public static volatile String e;
    public static volatile long f;
    public static volatile long g;
    public static volatile long h;
    public static volatile long i;

    public static void a(in1 in1Var) {
        Object objA;
        try {
            objA = Long.valueOf(i().getLong("c", 0L));
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = 0L;
        }
        if (in1Var.a < ((Number) objA).longValue() || in1Var.b <= System.currentTimeMillis() / ((long) 1000)) {
            return;
        }
        String str = in1Var.c;
        if (xv1.a(str, g("CvcuRQ=="))) {
            str = null;
        }
        e = str;
        f = in1Var.b;
        try {
            SharedPreferences.Editor editorPutLong = i().edit().putLong("c", in1Var.a).putLong("b", in1Var.b);
            if (str != null) {
                editorPutLong.putString("a", str);
            } else {
                editorPutLong.remove("a");
            }
            editorPutLong.apply();
        } catch (Throwable th2) {
            o56.a(th2);
        }
    }

    public static void b() {
        if (e == null) {
            return;
        }
        e = null;
        try {
            i().edit().remove("a").apply();
        } catch (Throwable th) {
            o56.a(th);
        }
    }

    public static String f(String str, byte[] bArr) throws NoSuchAlgorithmException {
        byte[] bArrDecode = Base64.decode(str, 10);
        xv1.e(bArrDecode, "decode(...)");
        byte[] bArr2 = new byte[bArrDecode.length];
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        int i2 = 0;
        int i3 = 0;
        while (i2 < bArrDecode.length) {
            messageDigest.reset();
            messageDigest.update(bArr);
            messageDigest.update(b);
            messageDigest.update((byte) i3);
            byte[] bArrDigest = messageDigest.digest();
            xv1.e(bArrDigest, "digest(...)");
            for (byte b2 : bArrDigest) {
                if (i2 == bArrDecode.length) {
                    break;
                }
                bArr2[i2] = (byte) (b2 ^ bArrDecode[i2]);
                i2++;
            }
            i3++;
        }
        return new String(bArr2, u80.a);
    }

    public static /* synthetic */ String g(String str) {
        return f(str, new byte[0]);
    }

    public static List h() {
        ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
        String strA = wf.a(r66.c());
        if (strA == null) {
            return j21.R;
        }
        byte[] bytes = strA.getBytes(u80.a);
        xv1.e(bytes, "getBytes(...)");
        List listZ = c24.Z(f("9FrwuYBTFXfd0ITbUcexm388EzG3jIiF4Rpi29fHK7oaIgbseFf6Q0tvlOj3KHHqUO8qxYf23Zq2qULN33evcrkFYWd2LjdM3sZfzwMBfhuuzIivxKNFgYotCmXLEZe2bu8rgj_qiQEOBGaO-E4lqWG9LTHx_wnhG7_vY112HSv__nlxPuT35EXLKLdr339Oc5UtJn_1iWEp_Ag2f0eflABw3F-b3QCDzFnAo5ZJMJrgXU57QNVIMs85sWM_CpyO9_oZLYXf-GraroPR0x1BW3pf-jGD", bytes), new char[]{'\n'}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listZ) {
            if (k24.u((String) obj, "https://", false)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static SharedPreferences i() {
        ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
        return r66.c().getSharedPreferences(g("DOAfQ02vrIw="), 0);
    }

    public final String c() {
        if (!d) {
            synchronized (this) {
                if (!d) {
                    try {
                        SharedPreferences sharedPreferencesI = i();
                        e = sharedPreferencesI.getString("a", null);
                        f = sharedPreferencesI.getLong("b", 0L);
                        i = sharedPreferencesI.getLong("d", 0L);
                    } catch (Throwable th) {
                        o56.a(th);
                    }
                    d = true;
                }
            }
        }
        String str = e;
        if (str != null && System.currentTimeMillis() / ((long) 1000) < f) {
            return str;
        }
        return null;
    }

    public final synchronized String d() {
        Object objA;
        Object obj;
        in1 in1Var;
        try {
            c();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (i == 0) {
                i = jCurrentTimeMillis;
                try {
                    i().edit().putLong("d", jCurrentTimeMillis).apply();
                } catch (Throwable th) {
                    o56.a(th);
                }
            }
            if (jCurrentTimeMillis - i < 300000) {
                return c();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (g != 0 && jElapsedRealtime - g < 600000) {
                return c();
            }
            try {
                objA = h();
            } catch (Throwable th2) {
                objA = o56.a(th2);
            }
            Object obj2 = j21.R;
            if (objA instanceof dm3) {
                objA = obj2;
            }
            List list = (List) objA;
            if (list.isEmpty()) {
                return c();
            }
            g = jElapsedRealtime;
            List listSynchronizedList = Collections.synchronizedList(new ArrayList());
            ArrayList arrayList = new ArrayList(kc0.B(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(c96.d(new s((String) it.next(), listSynchronizedList, 11)));
            }
            long j = jElapsedRealtime + 9000;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                Thread thread = (Thread) obj3;
                long jElapsedRealtime2 = j - SystemClock.elapsedRealtime();
                if (jElapsedRealtime2 < 1) {
                    jElapsedRealtime2 = 1;
                }
                thread.join(jElapsedRealtime2);
            }
            xv1.c(listSynchronizedList);
            synchronized (listSynchronizedList) {
                Iterator it2 = listSynchronizedList.iterator();
                if (it2.hasNext()) {
                    Object next = it2.next();
                    if (it2.hasNext()) {
                        long j2 = ((in1) next).a;
                        do {
                            Object next2 = it2.next();
                            long j3 = ((in1) next2).a;
                            if (j2 < j3) {
                                next = next2;
                                j2 = j3;
                            }
                        } while (it2.hasNext());
                    }
                    obj = next;
                } else {
                    obj = null;
                }
                in1Var = (in1) obj;
            }
            if (in1Var != null) {
                a(in1Var);
            }
            return c();
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final void e() {
        c();
        if (i == 0) {
            return;
        }
        i = 0L;
        try {
            i().edit().remove("d").apply();
        } catch (Throwable th) {
            o56.a(th);
        }
    }
}
