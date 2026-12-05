package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.RandomAccess;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ws0 extends d82 {
    public static final ov2 j = new vd0(new ts(3));
    public final Object c;
    public final Context d;
    public final mv5 e;
    public final boolean f;
    public qs0 g;
    public final qa1 h;
    public ui i;

    public ws0(PlayerActivity playerActivity) {
        mv5 mv5Var = new mv5(16);
        String str = qs0.r0;
        qs0 qs0Var = new qs0(new ps0(playerActivity));
        this.c = new Object();
        this.d = playerActivity.getApplicationContext();
        this.e = mv5Var;
        this.g = qs0Var;
        this.i = ui.g;
        boolean zO = lw4.O(playerActivity);
        this.f = zO;
        if (!zO && lw4.a >= 32) {
            AudioManager audioManager = (AudioManager) playerActivity.getSystemService("audio");
            this.h = audioManager == null ? null : new qa1(audioManager.getSpatializer());
        }
        boolean z = this.g.m0;
    }

    public static void c(bj4 bj4Var, qs0 qs0Var, HashMap map) {
        for (int i = 0; i < bj4Var.a; i++) {
            fj4 fj4Var = (fj4) qs0Var.A.get(bj4Var.a(i));
            if (fj4Var != null) {
                aj4 aj4Var = fj4Var.a;
                fj4 fj4Var2 = (fj4) map.get(Integer.valueOf(aj4Var.c));
                if (fj4Var2 == null || (fj4Var2.b.isEmpty() && !fj4Var.b.isEmpty())) {
                    map.put(Integer.valueOf(aj4Var.c), fj4Var);
                }
            }
        }
    }

    public static int d(mc1 mc1Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(mc1Var.d)) {
            return 4;
        }
        String strG = g(str);
        String strG2 = g(mc1Var.d);
        if (strG2 == null || strG == null) {
            return (z && strG2 == null) ? 1 : 0;
        }
        if (strG2.startsWith(strG) || strG.startsWith(strG2)) {
            return 3;
        }
        int i = lw4.a;
        return strG2.split("-", 2)[0].equals(strG.split("-", 2)[0]) ? 2 : 0;
    }

    public static String g(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static boolean h(qs0 qs0Var, int i, mc1 mc1Var) {
        if ((i & 3584) == 0) {
            return false;
        }
        hj4 hj4Var = qs0Var.s;
        if (hj4Var.c && (i & 2048) == 0) {
            return false;
        }
        if (hj4Var.b) {
            boolean z = (mc1Var.D == 0 && mc1Var.E == 0) ? false : true;
            boolean z2 = (i & 1024) != 0;
            if (z && !z2) {
                return false;
            }
        }
        return true;
    }

    public static Pair i(int i, c82 c82Var, int[][][] iArr, ts0 ts0Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccessQ;
        c82 c82Var2 = c82Var;
        ArrayList arrayList = new ArrayList();
        int i3 = c82Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == c82Var2.b[i4]) {
                bj4 bj4Var = c82Var2.c[i4];
                for (int i5 = 0; i5 < bj4Var.a; i5++) {
                    aj4 aj4VarA = bj4Var.a(i5);
                    dj3 dj3VarI = ts0Var.i(i4, aj4VarA, iArr[i4][i5]);
                    int i6 = aj4VarA.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        us0 us0Var = (us0) dj3VarI.get(i7);
                        int iA = us0Var.a();
                        if (zArr[i7] || iA == 0) {
                            i2 = i3;
                        } else {
                            if (iA == 1) {
                                randomAccessQ = st1.q(us0Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(us0Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    us0 us0Var2 = (us0) dj3VarI.get(i8);
                                    int i9 = i3;
                                    if (us0Var2.a() == 2 && us0Var.b(us0Var2)) {
                                        arrayList2.add(us0Var2);
                                        zArr[i8] = true;
                                    }
                                    i8++;
                                    i3 = i9;
                                }
                                randomAccessQ = arrayList2;
                            }
                            i2 = i3;
                            arrayList.add(randomAccessQ);
                        }
                        i7++;
                        i3 = i2;
                    }
                }
            }
            i4++;
            c82Var2 = c82Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((us0) list.get(i10)).T;
        }
        us0 us0Var3 = (us0) list.get(0);
        return Pair.create(new o71(0, us0Var3.S, iArr2), Integer.valueOf(us0Var3.R));
    }

    @Override // defpackage.d82
    public final void a(ui uiVar) {
        boolean zEquals;
        synchronized (this.c) {
            zEquals = this.i.equals(uiVar);
            this.i = uiVar;
        }
        if (zEquals) {
            return;
        }
        f();
    }

    @Override // defpackage.d82
    public final void b(jj4 jj4Var) {
        if (jj4Var instanceof qs0) {
            j((qs0) jj4Var);
        }
        ps0 ps0Var = new ps0(e());
        ps0Var.f(jj4Var);
        j(new qs0(ps0Var));
    }

    public final qs0 e() {
        qs0 qs0Var;
        synchronized (this.c) {
            qs0Var = this.g;
        }
        return qs0Var;
    }

    public final void f() {
        boolean z;
        n71 n71Var;
        qa1 qa1Var;
        synchronized (this.c) {
            try {
                z = this.g.m0 && !this.f && lw4.a >= 32 && (qa1Var = this.h) != null && qa1Var.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || (n71Var = this.a) == null) {
            return;
        }
        n71Var.Y.e(10);
    }

    public final void j(qs0 qs0Var) {
        boolean zEquals;
        qs0Var.getClass();
        synchronized (this.c) {
            zEquals = this.g.equals(qs0Var);
            this.g = qs0Var;
        }
        if (zEquals) {
            return;
        }
        if (qs0Var.m0 && this.d == null) {
            qi5.g("Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        n71 n71Var = this.a;
        if (n71Var != null) {
            n71Var.Y.e(10);
        }
    }
}
