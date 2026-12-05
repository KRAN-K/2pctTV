package defpackage;

import android.os.Build;
import com.google.crypto.tink.subtle.Base64;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.clipbox.player.ClipBoxApplication;
import org.clipbox.player.subtitle.WebRtcVad;
import org.clipbox.player.subtitle.WhisperNative;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ic4 extends u02 implements bf1 {
    public static final ic4 S;
    public static final ic4 T;
    public static final ic4 U;
    public static final ic4 V;
    public static final ic4 W;
    public static final ic4 X;
    public static final ic4 Y;
    public static final ic4 Z;
    public static final ic4 a0;
    public static final ic4 b0;
    public static final ic4 c0;
    public static final ic4 d0;
    public static final ic4 e0;
    public static final ic4 f0;
    public static final ic4 g0;
    public static final ic4 h0;
    public static final ic4 i0;
    public static final ic4 j0;
    public static final ic4 k0;
    public static final ic4 l0;
    public static final ic4 m0;
    public static final ic4 n0;
    public static final ic4 o0;
    public static final ic4 p0;
    public static final ic4 q0;
    public final /* synthetic */ int R;

    static {
        int i = 0;
        S = new ic4(i, 0);
        T = new ic4(i, 1);
        U = new ic4(i, 2);
        V = new ic4(i, 3);
        W = new ic4(i, 4);
        X = new ic4(i, 5);
        Y = new ic4(i, 6);
        Z = new ic4(i, 7);
        a0 = new ic4(i, 8);
        b0 = new ic4(i, 9);
        c0 = new ic4(i, 10);
        d0 = new ic4(i, 11);
        e0 = new ic4(i, 12);
        f0 = new ic4(i, 13);
        g0 = new ic4(i, 14);
        h0 = new ic4(i, 15);
        i0 = new ic4(i, 16);
        j0 = new ic4(i, 17);
        k0 = new ic4(i, 18);
        l0 = new ic4(i, 19);
        m0 = new ic4(i, 20);
        n0 = new ic4(i, 21);
        o0 = new ic4(i, 22);
        p0 = new ic4(i, 23);
        q0 = new ic4(i, 24);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ic4(int i, int i2) {
        super(i);
        this.R = i2;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:86:0x0157  */
    @Override // defpackage.bf1
    public final Object invoke() {
        Object objA;
        Object obj;
        Object objA2;
        Object obj2;
        Object objA3;
        Object objA4;
        int i = this.R;
        n21 n21Var = n21.R;
        int i2 = 2;
        pu4 pu4Var = pu4.a;
        switch (i) {
            case 0:
                tt2 tt2Var = new tt2();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2Var.b(3L, timeUnit);
                tt2Var.e(3L, timeUnit);
                tt2Var.a(4L, timeUnit);
                ConcurrentHashMap concurrentHashMap = v04.a;
                tt2Var.c(v04.d());
                return new ut2(tt2Var);
            case 1:
                return "ClipBox/1.6.3.2 (https://clipbox.mov) okhttp";
            case 2:
                me4 me4Var = me4.a;
                try {
                    ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
                    InputStream inputStreamOpen = r66.c().getAssets().open("erotic_titles.txt");
                    xv1.e(inputStreamOpen, "open(...)");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, u80.a), 8192);
                    try {
                        na1 na1VarE = as3.e(as3.k(new nh0(new zg(bufferedReader, i2)), uc4.S), uc4.T);
                        HashSet hashSet = new HashSet();
                        Iterator it = na1VarE.iterator();
                        while (true) {
                            ma1 ma1Var = (ma1) it;
                            if (!ma1Var.hasNext()) {
                                bufferedReader.close();
                                objA = hashSet;
                                obj = n21Var;
                                if (!(objA instanceof dm3)) {
                                    obj = objA;
                                }
                                return (Set) obj;
                            }
                            hashSet.add(ma1Var.next());
                            objA = o56.a(th);
                            obj = n21Var;
                            if (!(objA instanceof dm3)) {
                                obj = objA;
                            }
                            return (Set) obj;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            s66.a(bufferedReader, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    objA = o56.a(th3);
                }
                break;
            case 3:
                me4 me4Var2 = me4.a;
                try {
                    ClipBoxApplication clipBoxApplication2 = ClipBoxApplication.Z;
                    InputStream inputStreamOpen2 = r66.c().getAssets().open("no_source_titles.txt");
                    xv1.e(inputStreamOpen2, "open(...)");
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStreamOpen2, u80.a), 8192);
                    try {
                        na1 na1VarE2 = as3.e(as3.k(new nh0(new zg(bufferedReader2, i2)), uc4.U), uc4.V);
                        HashSet hashSet2 = new HashSet();
                        Iterator it2 = na1VarE2.iterator();
                        while (true) {
                            ma1 ma1Var2 = (ma1) it2;
                            if (!ma1Var2.hasNext()) {
                                bufferedReader2.close();
                                objA2 = hashSet2;
                                obj2 = n21Var;
                                if (!(objA2 instanceof dm3)) {
                                    obj2 = objA2;
                                }
                                return (Set) obj2;
                            }
                            hashSet2.add(ma1Var2.next());
                            objA2 = o56.a(th);
                            obj2 = n21Var;
                            if (!(objA2 instanceof dm3)) {
                                obj2 = objA2;
                            }
                            return (Set) obj2;
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            s66.a(bufferedReader2, th4);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    objA2 = o56.a(th6);
                }
                break;
            case 4:
                return pu4Var;
            case 5:
                return null;
            case 6:
                return pu4Var;
            case 7:
            case 8:
            case 9:
                return "›";
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                return "";
            case Base64.Encoder.LINE_GROUPS /* 19 */:
            case 20:
                return "›";
            case 21:
                tt2 tt2Var2 = new tt2();
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                tt2Var2.b(6L, timeUnit2);
                tt2Var2.e(6L, timeUnit2);
                ConcurrentHashMap concurrentHashMap2 = v04.a;
                tt2Var2.c(v04.d());
                return new ut2(tt2Var2);
            case 22:
                f74 f74Var = WebRtcVad.S;
                try {
                    System.loadLibrary("clipbox-vad");
                    objA3 = Boolean.TRUE;
                    break;
                } catch (Throwable th7) {
                    objA3 = o56.a(th7);
                }
                Throwable thA = em3.a(objA3);
                if (thA != null) {
                    thA.getMessage();
                }
                Boolean bool = Boolean.FALSE;
                if (objA3 instanceof dm3) {
                    objA3 = bool;
                }
                return (Boolean) objA3;
            case 23:
                return Boolean.FALSE;
            default:
                WhisperNative whisperNative = WhisperNative.a;
                try {
                    System.loadLibrary("clipbox-whisper");
                    objA4 = Boolean.TRUE;
                    break;
                } catch (Throwable th8) {
                    objA4 = o56.a(th8);
                }
                if (em3.a(objA4) != null) {
                    String[] strArr = Build.SUPPORTED_ABIS;
                    xv1.e(strArr, "SUPPORTED_ABIS");
                    if (strArr.length != 0) {
                        String str = strArr[0];
                    }
                    objA4 = Boolean.FALSE;
                }
                return (Boolean) objA4;
        }
    }
}
