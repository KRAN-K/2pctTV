package defpackage;

import android.content.Context;
import android.media.AudioTrack;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ta2 extends db2 implements oa2 {
    public boolean A1;
    public boolean B1;
    public mc1 C1;
    public mc1 D1;
    public long E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public final Context w1;
    public final t65 x1;
    public final ik y1;
    public int z1;

    public ta2(PlayerActivity playerActivity, qa2 qa2Var, eb2 eb2Var, boolean z, Handler handler, d71 d71Var, ik ikVar) {
        super(1, qa2Var, eb2Var, z, 44100.0f);
        this.w1 = playerActivity.getApplicationContext();
        this.y1 = ikVar;
        this.I1 = -1000;
        this.x1 = new t65(handler, d71Var);
        ((np0) ikVar).s = new qd1(this, 9);
    }

    @Override // defpackage.db2
    public final ko0 E(wa2 wa2Var, mc1 mc1Var, mc1 mc1Var2) {
        ko0 ko0VarB = wa2Var.b(mc1Var, mc1Var2);
        int i = ko0VarB.e;
        if (this.w0 == null && r0(mc1Var2)) {
            i |= 32768;
        }
        if (x0(wa2Var, mc1Var2) > this.z1) {
            i |= 64;
        }
        int i2 = i;
        return new ko0(wa2Var.a, mc1Var, mc1Var2, i2 != 0 ? 0 : ko0VarB.d, i2);
    }

    @Override // defpackage.db2
    public final float P(float f, mc1[] mc1VarArr) {
        int iMax = -1;
        for (mc1 mc1Var : mc1VarArr) {
            int i = mc1Var.B;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    @Override // defpackage.db2
    public final ArrayList Q(eb2 eb2Var, mc1 mc1Var, boolean z) {
        dj3 dj3VarG;
        if (mc1Var.m == null) {
            dj3VarG = dj3.V;
        } else if (((np0) this.y1).A(mc1Var)) {
            List listE = jb2.e("audio/raw", false, false);
            wa2 wa2Var = listE.isEmpty() ? null : (wa2) listE.get(0);
            if (wa2Var != null) {
                dj3VarG = st1.q(wa2Var);
            } else {
                dj3VarG = jb2.g(eb2Var, mc1Var, z, false);
            }
        } else {
            dj3VarG = jb2.g(eb2Var, mc1Var, z, false);
        }
        Pattern pattern = jb2.a;
        ArrayList arrayList = new ArrayList(dj3VarG);
        Collections.sort(arrayList, new ae0(new l7(mc1Var, 26), 1));
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    @Override // defpackage.db2
    public final pa2 R(wa2 wa2Var, mc1 mc1Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        mc1[] mc1VarArr = this.a0;
        mc1VarArr.getClass();
        int iX0 = x0(wa2Var, mc1Var);
        String str = wa2Var.a;
        if (mc1VarArr.length != 1) {
            for (mc1 mc1Var2 : mc1VarArr) {
                if (wa2Var.b(mc1Var, mc1Var2).d != 0) {
                    iX0 = Math.max(iX0, x0(wa2Var, mc1Var2));
                }
            }
        }
        this.z1 = iX0;
        int i = lw4.a;
        if (i < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(lw4.c)) {
            String str2 = lw4.b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.A1 = z;
        this.B1 = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        String str3 = wa2Var.c;
        int i2 = this.z1;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str3);
        int i3 = mc1Var.A;
        String str4 = mc1Var.m;
        mediaFormat.setInteger("channel-count", i3);
        int i4 = mc1Var.B;
        mediaFormat.setInteger("sample-rate", i4);
        fk5.b(mediaFormat, mc1Var.p);
        fk5.a(mediaFormat, "max-input-size", i2);
        if (i >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f) {
                if (i == 23) {
                    String str5 = lw4.d;
                    if (!"ZTE B2017G".equals(str5) && !"AXON 7 mini".equals(str5)) {
                        mediaFormat.setFloat("operating-rate", f);
                    }
                } else {
                    mediaFormat.setFloat("operating-rate", f);
                }
            }
        }
        if (i <= 28 && "audio/ac4".equals(str4)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i >= 24) {
            if (((np0) this.y1).h(lw4.z(4, mc1Var.A, i4)) == 2) {
                mediaFormat.setInteger("pcm-encoding", 4);
            }
        }
        if (i >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.I1));
        }
        this.D1 = (!"audio/raw".equals(wa2Var.b) || "audio/raw".equals(str4)) ? null : mc1Var;
        return new pa2(wa2Var, mediaFormat, mc1Var, null, mediaCrypto);
    }

    @Override // defpackage.db2
    public final void S(io0 io0Var) {
        mc1 mc1Var;
        gp0 gp0Var;
        if (lw4.a < 29 || (mc1Var = io0Var.T) == null || !Objects.equals(mc1Var.m, "audio/opus") || !this.a1) {
            return;
        }
        ByteBuffer byteBuffer = io0Var.Y;
        byteBuffer.getClass();
        mc1 mc1Var2 = io0Var.T;
        mc1Var2.getClass();
        int i = mc1Var2.D;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            np0 np0Var = (np0) this.y1;
            AudioTrack audioTrack = np0Var.w;
            if (audioTrack == null || !np0.o(audioTrack) || (gp0Var = np0Var.u) == null || !gp0Var.k) {
                return;
            }
            np0Var.w.setOffloadDelayPadding(i, i2);
        }
    }

    @Override // defpackage.db2
    public final void X(Exception exc) {
        qi5.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        t65 t65Var = this.x1;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new yj(t65Var, exc, 0));
        }
    }

    @Override // defpackage.db2
    public final void Y(long j, long j2, String str) {
        t65 t65Var = this.x1;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new zj(t65Var, str, j, j2, 0));
        }
    }

    @Override // defpackage.db2
    public final void Z(String str) {
        t65 t65Var = this.x1;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new xj(t65Var, str, 3));
        }
    }

    @Override // defpackage.db2
    public final ko0 a0(rt0 rt0Var) throws q61 {
        mc1 mc1Var = (mc1) rt0Var.T;
        mc1Var.getClass();
        this.C1 = mc1Var;
        ko0 ko0VarA0 = super.a0(rt0Var);
        t65 t65Var = this.x1;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new q7(t65Var, mc1Var, ko0VarA0, 4));
        }
        return ko0VarA0;
    }

    @Override // defpackage.oa2
    public final void b(gz2 gz2Var) {
        ((np0) this.y1).z(gz2Var);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0105 A[Catch: dk -> 0x0103, TryCatch #0 {dk -> 0x0103, blocks: (B:44:0x00d7, B:47:0x00df, B:49:0x00e3, B:51:0x00ec, B:55:0x00fd, B:58:0x0105, B:62:0x010f, B:63:0x0114), top: B:67:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x010d  */
    /* JADX WARN: Code duplicated, block: B:61:0x010e  */
    @Override // defpackage.db2
    public final void b0(mc1 mc1Var, MediaFormat mediaFormat) throws q61 {
        int iY;
        mc1 mc1Var2 = this.D1;
        boolean z = true;
        int[] iArr = null;
        if (mc1Var2 != null) {
            mc1Var = mc1Var2;
        } else if (this.C0 != null) {
            mediaFormat.getClass();
            String str = mc1Var.m;
            int i = mc1Var.A;
            if ("audio/raw".equals(str)) {
                iY = mc1Var.C;
            } else if (lw4.a < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iY = mediaFormat.containsKey("v-bits-per-sample") ? lw4.y(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iY = mediaFormat.getInteger("pcm-encoding");
            }
            lc1 lc1Var = new lc1();
            lc1Var.l = nl2.n("audio/raw");
            lc1Var.B = iY;
            lc1Var.C = mc1Var.D;
            lc1Var.D = mc1Var.E;
            lc1Var.j = mc1Var.k;
            lc1Var.a = mc1Var.a;
            lc1Var.b = mc1Var.b;
            lc1Var.c = st1.m(mc1Var.c);
            lc1Var.d = mc1Var.d;
            lc1Var.e = mc1Var.e;
            lc1Var.f = mc1Var.f;
            lc1Var.z = mediaFormat.getInteger("channel-count");
            lc1Var.A = mediaFormat.getInteger("sample-rate");
            mc1Var = new mc1(lc1Var);
            boolean z2 = this.A1;
            int i2 = mc1Var.A;
            if (z2 && i2 == 6 && i < 6) {
                iArr = new int[i];
                for (int i3 = 0; i3 < i; i3++) {
                    iArr[i3] = i3;
                }
            } else if (this.B1) {
                if (i2 == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i2 == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i2 == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i2 == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i2 == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
        }
        try {
            int i4 = lw4.a;
            ik ikVar = this.y1;
            if (i4 >= 29) {
                if (this.a1) {
                    uj3 uj3Var = this.U;
                    uj3Var.getClass();
                    if (uj3Var.a != 0) {
                        uj3 uj3Var2 = this.U;
                        uj3Var2.getClass();
                        int i5 = uj3Var2.a;
                        np0 np0Var = (np0) ikVar;
                        np0Var.getClass();
                        if (i4 < 29) {
                            z = false;
                        }
                        r26.g(z);
                        np0Var.l = i5;
                    } else {
                        np0 np0Var2 = (np0) ikVar;
                        np0Var2.getClass();
                        if (i4 >= 29) {
                            z = false;
                        }
                        r26.g(z);
                        np0Var2.l = 0;
                    }
                } else {
                    np0 np0Var3 = (np0) ikVar;
                    np0Var3.getClass();
                    if (i4 >= 29) {
                        z = false;
                    }
                    r26.g(z);
                    np0Var3.l = 0;
                }
            }
            ((np0) ikVar).b(mc1Var, iArr);
        } catch (dk e) {
            throw d(e, e.R, false, 5001);
        }
    }

    @Override // defpackage.ms, defpackage.g73
    public final void c(int i, Object obj) {
        ik ikVar = this.y1;
        if (i == 2) {
            obj.getClass();
            float fFloatValue = ((Float) obj).floatValue();
            np0 np0Var = (np0) ikVar;
            if (np0Var.P != fFloatValue) {
                np0Var.P = fFloatValue;
                if (np0Var.n()) {
                    if (lw4.a >= 21) {
                        np0Var.w.setVolume(np0Var.P);
                        return;
                    }
                    AudioTrack audioTrack = np0Var.w;
                    float f = np0Var.P;
                    audioTrack.setStereoVolume(f, f);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            ui uiVar = (ui) obj;
            uiVar.getClass();
            ((np0) ikVar).w(uiVar);
            return;
        }
        if (i == 6) {
            ym ymVar = (ym) obj;
            ymVar.getClass();
            ((np0) ikVar).y(ymVar);
            return;
        }
        if (i == 12) {
            if (lw4.a >= 23) {
                sa2.a(ikVar, obj);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.I1 = ((Integer) obj).intValue();
            ra2 ra2Var = this.C0;
            if (ra2Var != null && lw4.a >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.I1));
                ra2Var.d(bundle);
                return;
            }
            return;
        }
        if (i == 9) {
            obj.getClass();
            np0 np0Var2 = (np0) ikVar;
            np0Var2.E = ((Boolean) obj).booleanValue();
            hp0 hp0Var = new hp0(np0Var2.B() ? gz2.d : np0Var2.D, -9223372036854775807L, -9223372036854775807L);
            if (np0Var2.n()) {
                np0Var2.B = hp0Var;
                return;
            } else {
                np0Var2.C = hp0Var;
                return;
            }
        }
        if (i != 10) {
            if (i == 11) {
                this.x0 = (h71) obj;
                return;
            }
            return;
        }
        obj.getClass();
        int iIntValue = ((Integer) obj).intValue();
        np0 np0Var3 = (np0) ikVar;
        if (np0Var3.a0 != iIntValue) {
            np0Var3.a0 = iIntValue;
            np0Var3.Z = iIntValue != 0;
            np0Var3.e();
        }
    }

    @Override // defpackage.db2
    public final void c0() {
        this.y1.getClass();
    }

    @Override // defpackage.db2
    public final void e0() {
        ((np0) this.y1).M = true;
    }

    @Override // defpackage.ms
    public final String g() {
        return "MediaCodecAudioRenderer";
    }

    @Override // defpackage.ms
    public final boolean i() {
        if (!this.n1) {
            return false;
        }
        np0 np0Var = (np0) this.y1;
        if (np0Var.n()) {
            return np0Var.V && !np0Var.l();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    @Override // defpackage.db2
    public final boolean i0(long j, long j2, ra2 ra2Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, mc1 mc1Var) throws q61 {
        int i4;
        int i5;
        byteBuffer.getClass();
        if (this.D1 != null && (i2 & 2) != 0) {
            ra2Var.getClass();
            ra2Var.q(i, false);
            return true;
        }
        ik ikVar = this.y1;
        if (z) {
            if (ra2Var != null) {
                ra2Var.q(i, false);
            }
            this.r1.f += i3;
            ((np0) ikVar).M = true;
            return true;
        }
        try {
            if (!((np0) ikVar).k(byteBuffer, j3, i3)) {
                return false;
            }
            if (ra2Var != null) {
                ra2Var.q(i, false);
            }
            this.r1.e += i3;
            return true;
        } catch (ek e) {
            mc1 mc1Var2 = this.C1;
            if (this.a1) {
                uj3 uj3Var = this.U;
                uj3Var.getClass();
                if (uj3Var.a != 0) {
                    i5 = 5004;
                } else {
                    i5 = 5001;
                }
            } else {
                i5 = 5001;
            }
            throw d(e, mc1Var2, e.S, i5);
        } catch (hk e2) {
            if (this.a1) {
                uj3 uj3Var2 = this.U;
                uj3Var2.getClass();
                if (uj3Var2.a != 0) {
                    i4 = 5003;
                } else {
                    i4 = 5002;
                }
            } else {
                i4 = 5002;
            }
            throw d(e2, mc1Var, e2.S, i4);
        }
    }

    @Override // defpackage.oa2
    public final gz2 j() {
        return ((np0) this.y1).D;
    }

    @Override // defpackage.oa2
    public final long k() {
        if (this.Y == 2) {
            y0();
        }
        return this.E1;
    }

    @Override // defpackage.oa2
    public final boolean l() {
        boolean z = this.H1;
        this.H1 = false;
        return z;
    }

    @Override // defpackage.db2
    public final void l0() throws q61 {
        try {
            ((np0) this.y1).t();
        } catch (hk e) {
            throw d(e, e.T, e.S, this.a1 ? 5003 : 5002);
        }
    }

    @Override // defpackage.db2, defpackage.ms
    public final boolean n() {
        return ((np0) this.y1).l() || super.n();
    }

    @Override // defpackage.db2, defpackage.ms
    public final void o() {
        t65 t65Var = this.x1;
        this.G1 = true;
        this.C1 = null;
        try {
            ((np0) this.y1).e();
            try {
                super.o();
            } finally {
                t65Var.j(this.r1);
            }
        } catch (Throwable th) {
            try {
                super.o();
                throw th;
            } finally {
                t65Var.j(this.r1);
            }
        }
    }

    @Override // defpackage.ms
    public final void p(boolean z, boolean z2) {
        fo0 fo0Var = new fo0();
        this.r1 = fo0Var;
        t65 t65Var = this.x1;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new xj(t65Var, fo0Var, 0));
        }
        uj3 uj3Var = this.U;
        uj3Var.getClass();
        boolean z3 = uj3Var.b;
        ik ikVar = this.y1;
        if (z3) {
            ((np0) ikVar).d();
        } else {
            np0 np0Var = (np0) ikVar;
            if (np0Var.d0) {
                np0Var.d0 = false;
                np0Var.e();
            }
        }
        c73 c73Var = this.W;
        c73Var.getClass();
        np0 np0Var2 = (np0) ikVar;
        np0Var2.r = c73Var;
        yb0 yb0Var = this.X;
        yb0Var.getClass();
        np0Var2.i.J = yb0Var;
    }

    @Override // defpackage.db2, defpackage.ms
    public final void q(long j, boolean z) throws q61 {
        super.q(j, z);
        ((np0) this.y1).e();
        this.E1 = j;
        this.H1 = false;
        this.F1 = true;
    }

    @Override // defpackage.ms
    public final void r() {
        hj hjVar;
        jj jjVar = ((np0) this.y1).y;
        if (jjVar != null) {
            Context context = (Context) jjVar.c;
            if (jjVar.b) {
                jjVar.i = null;
                if (lw4.a >= 23 && (hjVar = (hj) jjVar.f) != null) {
                    gj.b(context, hjVar);
                }
                td tdVar = (td) jjVar.g;
                if (tdVar != null) {
                    context.unregisterReceiver(tdVar);
                }
                ij ijVar = (ij) jjVar.h;
                if (ijVar != null) {
                    ijVar.a.unregisterContentObserver(ijVar);
                }
                jjVar.b = false;
            }
        }
    }

    @Override // defpackage.db2
    public final boolean r0(mc1 mc1Var) {
        uj3 uj3Var = this.U;
        uj3Var.getClass();
        if (uj3Var.a != 0) {
            int iW0 = w0(mc1Var);
            if ((iW0 & 512) != 0) {
                uj3 uj3Var2 = this.U;
                uj3Var2.getClass();
                if (uj3Var2.a == 2 || (iW0 & 1024) != 0) {
                    return true;
                }
                if (mc1Var.D == 0 && mc1Var.E == 0) {
                    return true;
                }
            }
        }
        return ((np0) this.y1).A(mc1Var);
    }

    @Override // defpackage.ms
    public final void s() {
        ik ikVar = this.y1;
        this.H1 = false;
        try {
            try {
                G();
                k0();
                ny0.b(this.w0, null);
                this.w0 = null;
                if (this.G1) {
                    this.G1 = false;
                    ((np0) ikVar).v();
                }
            } catch (Throwable th) {
                ny0.b(this.w0, null);
                this.w0 = null;
                throw th;
            }
        } catch (Throwable th2) {
            if (this.G1) {
                this.G1 = false;
                ((np0) ikVar).v();
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ab  */
    @Override // defpackage.db2
    public final int s0(eb2 eb2Var, mc1 mc1Var) {
        int iW0;
        dj3 dj3VarG;
        boolean z;
        boolean z2;
        int iA = ms.a(1, 0, 0, 0);
        String str = mc1Var.m;
        String str2 = mc1Var.m;
        if (!nl2.j(str)) {
            return ms.a(0, 0, 0, 0);
        }
        int i = lw4.a >= 21 ? 32 : 0;
        int i2 = mc1Var.J;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        ik ikVar = this.y1;
        if (z4) {
            if (z3) {
                List listE = jb2.e("audio/raw", false, false);
                if ((listE.isEmpty() ? null : (wa2) listE.get(0)) == null) {
                    iW0 = 0;
                }
            }
            iW0 = w0(mc1Var);
            if (((np0) ikVar).A(mc1Var)) {
                return ms.a(4, 8, i, iW0);
            }
        } else {
            iW0 = 0;
        }
        if (!"audio/raw".equals(str2) || ((np0) ikVar).A(mc1Var)) {
            np0 np0Var = (np0) ikVar;
            if (np0Var.A(lw4.z(2, mc1Var.A, mc1Var.B))) {
                if (str2 == null) {
                    dj3VarG = dj3.V;
                } else if (np0Var.A(mc1Var)) {
                    List listE2 = jb2.e("audio/raw", false, false);
                    wa2 wa2Var = listE2.isEmpty() ? null : (wa2) listE2.get(0);
                    if (wa2Var != null) {
                        dj3VarG = st1.q(wa2Var);
                    } else {
                        dj3VarG = jb2.g(eb2Var, mc1Var, false, false);
                    }
                } else {
                    dj3VarG = jb2.g(eb2Var, mc1Var, false, false);
                }
                if (!dj3VarG.isEmpty()) {
                    if (!z4) {
                        return ms.a(2, 0, 0, 0);
                    }
                    wa2 wa2Var2 = (wa2) dj3VarG.get(0);
                    boolean zD = wa2Var2.d(mc1Var);
                    if (!zD) {
                        int i4 = 1;
                        while (true) {
                            if (i4 >= dj3VarG.U) {
                                z = zD;
                                z2 = true;
                                break;
                            }
                            wa2 wa2Var3 = (wa2) dj3VarG.get(i4);
                            if (wa2Var3.d(mc1Var)) {
                                z2 = false;
                                wa2Var2 = wa2Var3;
                                z = true;
                                break;
                            }
                            i4++;
                        }
                    } else {
                        z = zD;
                        z2 = true;
                        break;
                    }
                    int i5 = z ? 4 : 3;
                    if (z && wa2Var2.e(mc1Var)) {
                        i3 = 16;
                    }
                    return (wa2Var2.g ? 64 : 0) | i5 | i3 | i | (z2 ? 128 : 0) | iW0;
                }
            }
        }
        return iA;
    }

    @Override // defpackage.ms
    public final void t() {
        ((np0) this.y1).r();
    }

    @Override // defpackage.ms
    public final void u() {
        y0();
        ((np0) this.y1).q();
    }

    public final int w0(mc1 mc1Var) {
        sj sjVarG = ((np0) this.y1).g(mc1Var);
        if (!sjVarG.a) {
            return 0;
        }
        int i = sjVarG.b ? 1536 : 512;
        return sjVarG.c ? i | 2048 : i;
    }

    public final int x0(wa2 wa2Var, mc1 mc1Var) {
        int i;
        if (!"OMX.google.raw.decoder".equals(wa2Var.a) || (i = lw4.a) >= 24 || (i == 23 && lw4.O(this.w1))) {
            return mc1Var.n;
        }
        return -1;
    }

    public final void y0() {
        long jF = ((np0) this.y1).f(i());
        if (jF != Long.MIN_VALUE) {
            if (!this.F1) {
                jF = Math.max(this.E1, jF);
            }
            this.E1 = jF;
            this.F1 = false;
        }
    }

    @Override // defpackage.ms
    public final oa2 f() {
        return this;
    }
}
