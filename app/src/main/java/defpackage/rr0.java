package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rr0 implements zi2 {
    public final pr0 a;
    public final an0 b;
    public gl0 c;
    public q52 d;
    public final long e;
    public final long f;
    public final long g;
    public final float h;
    public final float i;
    public boolean j;

    public rr0(an0 an0Var, x71 x71Var) {
        this.b = an0Var;
        gl0 gl0Var = new gl0(3);
        this.c = gl0Var;
        pr0 pr0Var = new pr0(x71Var, gl0Var);
        this.a = pr0Var;
        if (an0Var != ((an0) pr0Var.e)) {
            pr0Var.e = an0Var;
            ((HashMap) pr0Var.c).clear();
            ((HashMap) pr0Var.d).clear();
        }
        this.e = -9223372036854775807L;
        this.f = -9223372036854775807L;
        this.g = -9223372036854775807L;
        this.h = -3.4028235E38f;
        this.i = -3.4028235E38f;
        this.j = true;
    }

    public static zi2 a(Class cls, an0 an0Var) {
        try {
            return (zi2) cls.getConstructor(an0.class).newInstance(an0Var);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    public final void b(q52 q52Var) {
        r26.e(q52Var, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.d = q52Var;
        pr0 pr0Var = this.a;
        pr0Var.h = q52Var;
        Iterator it = ((HashMap) pr0Var.d).values().iterator();
        while (it.hasNext()) {
            ((zi2) it.next()).setLoadErrorHandlingPolicy(q52Var);
        }
    }

    @Override // defpackage.zi2
    public final cj2 createMediaSource(tc2 tc2Var) {
        fq0 fq0VarG;
        uy0 uy0Var;
        tc2 tc2VarA = tc2Var;
        tc2VarA.b.getClass();
        String scheme = tc2VarA.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        if (Objects.equals(tc2VarA.b.b, "application/x-image-uri")) {
            long j = tc2VarA.b.h;
            int i = lw4.a;
            throw null;
        }
        oc2 oc2Var = tc2VarA.b;
        int iJ = lw4.J(oc2Var.a, oc2Var.b);
        if (tc2VarA.b.h != -9223372036854775807L) {
            x71 x71Var = (x71) this.a.b;
            if (x71Var instanceof nq0) {
                nq0 nq0Var = (nq0) x71Var;
                synchronized (nq0Var) {
                    nq0Var.U = 1;
                }
            }
        }
        try {
            zi2 zi2VarA = this.a.a(iJ);
            mc2 mc2VarA = tc2VarA.c.a();
            nc2 nc2Var = tc2VarA.c;
            if (nc2Var.a == -9223372036854775807L) {
                mc2VarA.a = this.e;
            }
            if (nc2Var.d == -3.4028235E38f) {
                mc2VarA.d = this.h;
            }
            if (nc2Var.e == -3.4028235E38f) {
                mc2VarA.e = this.i;
            }
            if (nc2Var.b == -9223372036854775807L) {
                mc2VarA.b = this.f;
            }
            if (nc2Var.c == -9223372036854775807L) {
                mc2VarA.c = this.g;
            }
            nc2 nc2Var2 = new nc2(mc2VarA);
            if (!nc2Var2.equals(tc2VarA.c)) {
                gc2 gc2VarA = tc2VarA.a();
                gc2VarA.l = nc2Var2.a();
                tc2VarA = gc2VarA.a();
            }
            cj2 cj2VarCreateMediaSource = zi2VarA.createMediaSource(tc2VarA);
            st1 st1Var = tc2VarA.b.g;
            if (!st1Var.isEmpty()) {
                cj2[] cj2VarArr = new cj2[st1Var.size() + 1];
                cj2VarArr[0] = cj2VarCreateMediaSource;
                for (int i2 = 0; i2 < st1Var.size(); i2++) {
                    if (this.j) {
                        lc1 lc1Var = new lc1();
                        lc1Var.l = nl2.n(((sc2) st1Var.get(i2)).b);
                        lc1Var.d = ((sc2) st1Var.get(i2)).c;
                        lc1Var.e = ((sc2) st1Var.get(i2)).d;
                        lc1Var.f = ((sc2) st1Var.get(i2)).e;
                        lc1Var.b = ((sc2) st1Var.get(i2)).f;
                        lc1Var.a = ((sc2) st1Var.get(i2)).g;
                        int i3 = 8;
                        p00 p00Var = new p00(this, new mc1(lc1Var), i3);
                        an0 an0Var = this.b;
                        li2 li2Var = new li2(p00Var, i3);
                        Object obj = new Object();
                        im0 im0Var = new im0(2);
                        q52 q52Var = this.d;
                        q52 q52Var2 = q52Var != null ? q52Var : im0Var;
                        int i4 = i2 + 1;
                        String string = ((sc2) st1Var.get(i2)).a.toString();
                        hc2 hc2Var = new hc2();
                        kc2 kc2Var = new kc2();
                        List list = Collections.EMPTY_LIST;
                        dj3 dj3Var = dj3.V;
                        mc2 mc2Var = new mc2();
                        pc2 pc2Var = pc2.d;
                        Uri uri = string == null ? null : Uri.parse(string);
                        r26.g(((Uri) kc2Var.e) == null || ((UUID) kc2Var.d) != null);
                        oc2 oc2Var2 = uri != null ? new oc2(uri, null, ((UUID) kc2Var.d) != null ? new lc2(kc2Var) : null, null, list, null, dj3Var, -9223372036854775807L) : null;
                        tc2 tc2Var2 = new tc2("", new jc2(hc2Var), oc2Var2, new nc2(mc2Var), bd2.J, pc2Var);
                        oc2Var2.getClass();
                        tc2Var2.b.getClass();
                        lc2 lc2Var = tc2Var2.b.c;
                        if (lc2Var == null) {
                            uy0Var = uy0.a;
                        } else {
                            synchronized (obj) {
                                try {
                                    fq0VarG = !lc2Var.equals(null) ? l65.g(lc2Var) : null;
                                    fq0VarG.getClass();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            uy0Var = fq0VarG;
                        }
                        cj2VarArr[i4] = new vc3(tc2Var2, an0Var, li2Var, uy0Var, q52Var2, 1048576);
                    } else {
                        an0 an0Var2 = this.b;
                        an0Var2.getClass();
                        q52 im0Var2 = new im0(2);
                        q52 q52Var3 = this.d;
                        if (q52Var3 != null) {
                            im0Var2 = q52Var3;
                        }
                        cj2VarArr[i2 + 1] = new hw3((sc2) st1Var.get(i2), an0Var2, im0Var2);
                    }
                }
                cj2VarCreateMediaSource = new xk2(cj2VarArr);
            }
            cj2 wb0Var = cj2VarCreateMediaSource;
            jc2 jc2Var = tc2VarA.e;
            long j2 = jc2Var.b;
            if (j2 != 0 || jc2Var.d != Long.MIN_VALUE || jc2Var.f) {
                wb0Var = new wb0(wb0Var, j2, jc2Var.d, !jc2Var.g, jc2Var.e, jc2Var.f);
            }
            tc2VarA.b.getClass();
            if (tc2VarA.b.d == null) {
                return wb0Var;
            }
            qi5.g("Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return wb0Var;
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // defpackage.zi2
    public final zi2 experimentalParseSubtitlesDuringExtraction(boolean z) {
        this.j = z;
        pr0 pr0Var = this.a;
        pr0Var.a = z;
        ((x71) pr0Var.b).d(z);
        Iterator it = ((HashMap) pr0Var.d).values().iterator();
        while (it.hasNext()) {
            ((zi2) it.next()).experimentalParseSubtitlesDuringExtraction(z);
        }
        return this;
    }

    @Override // defpackage.zi2
    public final int[] getSupportedTypes() {
        pr0 pr0Var = this.a;
        pr0Var.getClass();
        try {
            pr0Var.b(0);
        } catch (ClassNotFoundException unused) {
        }
        try {
            pr0Var.b(1);
        } catch (ClassNotFoundException unused2) {
        }
        try {
            pr0Var.b(2);
        } catch (ClassNotFoundException unused3) {
        }
        try {
            pr0Var.b(3);
        } catch (ClassNotFoundException unused4) {
        }
        try {
            pr0Var.b(4);
        } catch (ClassNotFoundException unused5) {
        }
        return ex2.i(((HashMap) pr0Var.c).keySet());
    }

    @Override // defpackage.zi2
    public final zi2 setDrmSessionManagerProvider(vy0 vy0Var) {
        r26.e(vy0Var, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        pr0 pr0Var = this.a;
        pr0Var.g = vy0Var;
        Iterator it = ((HashMap) pr0Var.d).values().iterator();
        while (it.hasNext()) {
            ((zi2) it.next()).setDrmSessionManagerProvider(vy0Var);
        }
        return this;
    }

    @Override // defpackage.zi2
    public final /* bridge */ /* synthetic */ zi2 setLoadErrorHandlingPolicy(q52 q52Var) {
        b(q52Var);
        return this;
    }

    @Override // defpackage.zi2
    public final zi2 setSubtitleParserFactory(o34 o34Var) {
        gl0 gl0Var = (gl0) o34Var;
        this.c = gl0Var;
        pr0 pr0Var = this.a;
        pr0Var.f = gl0Var;
        ((x71) pr0Var.b).j(gl0Var);
        Iterator it = ((HashMap) pr0Var.d).values().iterator();
        while (it.hasNext()) {
            ((zi2) it.next()).setSubtitleParserFactory(o34Var);
        }
        return this;
    }
}
