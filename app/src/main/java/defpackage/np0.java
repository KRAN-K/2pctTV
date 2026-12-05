package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class np0 implements ik {
    public static final Object m0 = new Object();
    public static ExecutorService n0;
    public static int o0;
    public ui A;
    public hp0 B;
    public hp0 C;
    public gz2 D;
    public boolean E;
    public ByteBuffer F;
    public int G;
    public long H;
    public long I;
    public long J;
    public long K;
    public int L;
    public boolean M;
    public boolean N;
    public long O;
    public float P;
    public ByteBuffer Q;
    public int R;
    public ByteBuffer S;
    public byte[] T;
    public int U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final PlayerActivity a;
    public int a0;
    public final ah2 b;
    public ym b0;
    public final boolean c;
    public kj c0;
    public final a80 d;
    public boolean d0;
    public final uk4 e;
    public long e0;
    public final dj3 f;
    public long f0;
    public final dj3 g;
    public boolean g0;
    public final dg0 h;
    public boolean h0;
    public final mk i;
    public Looper i0;
    public final ArrayDeque j;
    public long j0;
    public final boolean k;
    public long k0;
    public int l;
    public Handler l0;
    public mp0 m;
    public final c90 n;
    public final c90 o;
    public final oi1 p;
    public final h93 q;
    public c73 r;
    public fk s;
    public gp0 t;
    public gp0 u;
    public tj v;
    public AudioTrack w;
    public fj x;
    public jj y;
    public jp0 z;

    public np0(pf0 pf0Var) {
        fj fjVarB;
        PlayerActivity playerActivity = (PlayerActivity) pf0Var.S;
        this.a = playerActivity;
        ui uiVar = ui.g;
        this.A = uiVar;
        if (playerActivity != null) {
            fj fjVar = fj.c;
            int i = lw4.a;
            fjVarB = fj.b(playerActivity, uiVar, null);
        } else {
            fjVarB = (fj) pf0Var.T;
        }
        this.x = fjVarB;
        this.b = (ah2) pf0Var.U;
        int i2 = lw4.a;
        this.c = false;
        this.k = false;
        this.l = 0;
        this.p = (oi1) pf0Var.V;
        h93 h93Var = (h93) pf0Var.W;
        h93Var.getClass();
        this.q = h93Var;
        dg0 dg0Var = new dg0();
        this.h = dg0Var;
        dg0Var.c();
        this.i = new mk(new m35(this, 22));
        a80 a80Var = new a80();
        this.d = a80Var;
        uk4 uk4Var = new uk4();
        uk4Var.m = lw4.f;
        this.e = uk4Var;
        se4 se4Var = new se4();
        qt1 qt1Var = st1.S;
        Object[] objArr = {se4Var, a80Var, uk4Var};
        z06.a(3, objArr);
        this.f = st1.k(3, objArr);
        this.g = st1.q(new re4());
        this.P = 1.0f;
        this.a0 = 0;
        this.b0 = new ym();
        gz2 gz2Var = gz2.d;
        this.C = new hp0(gz2Var, 0L, 0L);
        this.D = gz2Var;
        this.E = false;
        this.j = new ArrayDeque();
        this.n = new c90(2);
        this.o = new c90(2);
    }

    public static boolean o(AudioTrack audioTrack) {
        return lw4.a >= 29 && audioTrack.isOffloadedPlayback();
    }

    public final boolean A(mc1 mc1Var) {
        return h(mc1Var) != 0;
    }

    public final boolean B() {
        gp0 gp0Var = this.u;
        return gp0Var != null && gp0Var.j && lw4.a >= 23;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x013a  */
    public final void C(ByteBuffer byteBuffer, long j) throws Exception {
        ByteBuffer byteBuffer2;
        int iWrite;
        int iWrite2;
        fk fkVar;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer3 = this.S;
            boolean z = true;
            if (byteBuffer3 != null) {
                r26.c(byteBuffer3 == byteBuffer);
            } else {
                this.S = byteBuffer;
                if (lw4.a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.T;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.T = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.T, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.U = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            int i = lw4.a;
            if (i < 21) {
                long j2 = this.J;
                mk mkVar = this.i;
                int iB = mkVar.e - ((int) (j2 - (mkVar.b() * ((long) mkVar.d))));
                if (iB > 0) {
                    iWrite = this.w.write(this.T, this.U, Math.min(iRemaining2, iB));
                    if (iWrite > 0) {
                        this.U += iWrite;
                        byteBuffer.position(byteBuffer.position() + iWrite);
                    }
                } else {
                    iWrite = 0;
                }
                byteBuffer2 = byteBuffer;
            } else if (this.d0) {
                r26.g(j != -9223372036854775807L);
                if (j == Long.MIN_VALUE) {
                    j = this.e0;
                } else {
                    this.e0 = j;
                }
                AudioTrack audioTrack = this.w;
                if (i >= 26) {
                    byteBuffer2 = byteBuffer;
                    iWrite2 = audioTrack.write(byteBuffer2, iRemaining2, 1, j * 1000);
                } else {
                    byteBuffer2 = byteBuffer;
                    if (this.F == null) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                        this.F = byteBufferAllocate;
                        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
                        this.F.putInt(1431633921);
                    }
                    if (this.G == 0) {
                        this.F.putInt(4, iRemaining2);
                        this.F.putLong(8, j * 1000);
                        this.F.position(0);
                        this.G = iRemaining2;
                    }
                    int iRemaining3 = this.F.remaining();
                    if (iRemaining3 > 0) {
                        iWrite = audioTrack.write(this.F, iRemaining3, 1);
                        if (iWrite < 0) {
                            this.G = 0;
                        } else if (iWrite < iRemaining3) {
                            iWrite = 0;
                        }
                    }
                    iWrite2 = audioTrack.write(byteBuffer2, iRemaining2, 1);
                    if (iWrite2 < 0) {
                        this.G = 0;
                    } else {
                        this.G -= iWrite2;
                    }
                }
                iWrite = iWrite2;
            } else {
                byteBuffer2 = byteBuffer;
                iWrite = this.w.write(byteBuffer2, iRemaining2, 1);
            }
            this.f0 = SystemClock.elapsedRealtime();
            c90 c90Var = this.o;
            if (iWrite < 0) {
                if ((i < 24 || iWrite != -6) && iWrite != -32) {
                    z = false;
                } else if (j() <= 0) {
                    if (!o(this.w)) {
                        z = false;
                    } else if (this.u.c == 1) {
                        this.g0 = true;
                    }
                }
                hk hkVar = new hk(iWrite, this.u.a, z);
                fk fkVar2 = this.s;
                if (fkVar2 != null) {
                    fkVar2.z(hkVar);
                }
                if (hkVar.S) {
                    this.x = fj.c;
                    throw hkVar;
                }
                c90Var.H(hkVar);
                return;
            }
            c90Var.T = null;
            if (o(this.w)) {
                if (this.K > 0) {
                    this.h0 = false;
                }
                if (this.Y && (fkVar = this.s) != null && iWrite < iRemaining2 && !this.h0) {
                    fkVar.o();
                }
            }
            int i2 = this.u.c;
            if (i2 == 0) {
                this.J += (long) iWrite;
            }
            if (iWrite == iRemaining2) {
                if (i2 != 0) {
                    r26.g(byteBuffer2 == this.Q);
                    this.K = (((long) this.L) * ((long) this.R)) + this.K;
                }
                this.S = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    public final void a(long j) {
        gz2 gz2Var;
        boolean z;
        boolean zB = B();
        boolean z2 = this.c;
        ah2 ah2Var = this.b;
        if (zB) {
            gz2Var = gz2.d;
        } else {
            if (this.d0) {
                gz2Var = gz2.d;
            } else {
                gp0 gp0Var = this.u;
                if (gp0Var.c == 0) {
                    int i = gp0Var.a.C;
                    if (z2) {
                        int i2 = lw4.a;
                        if (i == 21 || i == 1342177280 || i == 22 || i == 1610612736 || i == 4) {
                            gz2Var = gz2.d;
                        }
                    }
                    gz2Var = this.D;
                    qx3 qx3Var = (qx3) ah2Var.T;
                    float f = gz2Var.a;
                    if (qx3Var.c != f) {
                        qx3Var.c = f;
                        qx3Var.i = true;
                    }
                    float f2 = gz2Var.b;
                    if (qx3Var.d != f2) {
                        qx3Var.d = f2;
                        qx3Var.i = true;
                    }
                } else {
                    gz2Var = gz2.d;
                }
            }
            this.D = gz2Var;
        }
        gz2 gz2Var2 = gz2Var;
        if (this.d0) {
            z = false;
        } else {
            gp0 gp0Var2 = this.u;
            if (gp0Var2.c == 0) {
                int i3 = gp0Var2.a.C;
                if (z2) {
                    int i4 = lw4.a;
                    if (i3 == 21 || i3 == 1342177280 || i3 == 22 || i3 == 1610612736 || i3 == 4) {
                        z = false;
                    }
                }
                z = this.E;
                ((tv3) ah2Var.S).o = z;
            } else {
                z = false;
            }
        }
        this.E = z;
        long jMax = Math.max(0L, j);
        gp0 gp0Var3 = this.u;
        this.j.add(new hp0(gz2Var2, jMax, lw4.W(gp0Var3.e, j())));
        tj tjVar = this.u.i;
        this.v = tjVar;
        tjVar.a();
        fk fkVar = this.s;
        if (fkVar != null) {
            fkVar.onSkipSilenceEnabledChanged(this.E);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r14v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v7 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v8 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r18v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r18v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r18v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r18v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r18v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r18v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r23v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v7 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r23v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v8 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public final void b(defpackage.mc1 r28, int[] r29) {
        /*
            Method dump skipped, instruction units count: 740
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np0.b(mc1, int[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049 A[RETURN] */
    public final boolean c() throws Exception {
        ByteBuffer byteBuffer;
        if (!this.v.d()) {
            ByteBuffer byteBuffer2 = this.S;
            if (byteBuffer2 != null) {
                C(byteBuffer2, Long.MIN_VALUE);
                if (this.S != null) {
                    return false;
                }
            }
            return true;
        }
        tj tjVar = this.v;
        if (tjVar.d() && !tjVar.d) {
            tjVar.d = true;
            ((wj) tjVar.b.get(0)).e();
        }
        u(Long.MIN_VALUE);
        if (!this.v.c() || ((byteBuffer = this.S) != null && byteBuffer.hasRemaining())) {
            return false;
        }
        return true;
    }

    public final void d() {
        r26.g(lw4.a >= 21);
        r26.g(this.Z);
        if (this.d0) {
            return;
        }
        this.d0 = true;
        e();
    }

    public final void e() {
        jp0 jp0Var;
        if (n()) {
            this.H = 0L;
            this.I = 0L;
            this.J = 0L;
            this.K = 0L;
            this.h0 = false;
            this.L = 0;
            this.C = new hp0(this.D, 0L, 0L);
            this.O = 0L;
            this.B = null;
            this.j.clear();
            this.Q = null;
            this.R = 0;
            this.S = null;
            this.W = false;
            this.V = false;
            this.X = false;
            this.F = null;
            this.G = 0;
            this.e.o = 0L;
            tj tjVar = this.u.i;
            this.v = tjVar;
            tjVar.a();
            AudioTrack audioTrack = this.i.c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.w.pause();
            }
            if (o(this.w)) {
                mp0 mp0Var = this.m;
                mp0Var.getClass();
                mp0Var.b(this.w);
            }
            int i = lw4.a;
            if (i < 21 && !this.Z) {
                this.a0 = 0;
            }
            this.u.getClass();
            jv5 jv5Var = new jv5(18);
            gp0 gp0Var = this.t;
            if (gp0Var != null) {
                this.u = gp0Var;
                this.t = null;
            }
            mk mkVar = this.i;
            mkVar.d();
            mkVar.c = null;
            mkVar.f = null;
            if (i >= 24 && (jp0Var = this.z) != null) {
                jp0Var.c();
                this.z = null;
            }
            AudioTrack audioTrack2 = this.w;
            dg0 dg0Var = this.h;
            fk fkVar = this.s;
            dg0Var.b();
            Handler handler = new Handler(Looper.myLooper());
            synchronized (m0) {
                try {
                    if (n0 == null) {
                        n0 = Executors.newSingleThreadExecutor(new zf0("ExoPlayer:AudioTrackReleaseThread", 1));
                    }
                    o0++;
                    n0.execute(new pg0(audioTrack2, fkVar, handler, jv5Var, dg0Var, 1));
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.w = null;
        }
        this.o.T = null;
        this.n.T = null;
        this.j0 = 0L;
        this.k0 = 0L;
        Handler handler2 = this.l0;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
    }

    public final long f(boolean z) {
        ArrayDeque arrayDeque;
        long jW;
        if (!n() || this.N) {
            return Long.MIN_VALUE;
        }
        long jMin = Math.min(this.i.a(z), lw4.W(this.u.e, j()));
        while (true) {
            arrayDeque = this.j;
            if (arrayDeque.isEmpty() || jMin < ((hp0) arrayDeque.getFirst()).c) {
                break;
            }
            this.C = (hp0) arrayDeque.remove();
        }
        long jY = jMin - this.C.c;
        boolean zIsEmpty = arrayDeque.isEmpty();
        ah2 ah2Var = this.b;
        if (zIsEmpty) {
            qx3 qx3Var = (qx3) ah2Var.T;
            if (qx3Var.a()) {
                if (qx3Var.o >= 1024) {
                    long j = qx3Var.n;
                    px3 px3Var = qx3Var.j;
                    px3Var.getClass();
                    long j2 = j - ((long) ((px3Var.k * px3Var.b) * 2));
                    int i = qx3Var.h.a;
                    int i2 = qx3Var.g.a;
                    jY = i == i2 ? lw4.Y(jY, j2, qx3Var.o, RoundingMode.FLOOR) : lw4.Y(jY, j2 * ((long) i), qx3Var.o * ((long) i2), RoundingMode.FLOOR);
                } else {
                    jY = (long) (((double) qx3Var.c) * jY);
                }
            }
            jW = this.C.b + jY;
        } else {
            hp0 hp0Var = (hp0) arrayDeque.getFirst();
            jW = hp0Var.b - lw4.w(hp0Var.c - jMin, this.C.a.a);
        }
        long j3 = ((tv3) ah2Var.S).q;
        long jW2 = lw4.W(this.u.e, j3) + jW;
        long j4 = this.j0;
        if (j3 > j4) {
            long jW3 = lw4.W(this.u.e, j3 - j4);
            this.j0 = j3;
            this.k0 += jW3;
            if (this.l0 == null) {
                this.l0 = new Handler(Looper.myLooper());
            }
            this.l0.removeCallbacksAndMessages(null);
            this.l0.postDelayed(new dp0(this, 0), 100L);
        }
        return jW2;
    }

    public final sj g(mc1 mc1Var) {
        boolean zBooleanValue;
        AudioManager audioManager;
        if (this.g0) {
            return sj.d;
        }
        ui uiVar = this.A;
        h93 h93Var = this.q;
        h93Var.getClass();
        mc1Var.getClass();
        int i = mc1Var.B;
        uiVar.getClass();
        int i2 = lw4.a;
        if (i2 < 29 || i == -1) {
            return sj.d;
        }
        Context context = (Context) h93Var.S;
        Boolean bool = (Boolean) h93Var.T;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            if (context == null || (audioManager = (AudioManager) context.getSystemService("audio")) == null) {
                h93Var.T = Boolean.FALSE;
            } else {
                String parameters = audioManager.getParameters("offloadVariableRateSupported");
                h93Var.T = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            }
            zBooleanValue = ((Boolean) h93Var.T).booleanValue();
        }
        String str = mc1Var.m;
        str.getClass();
        int iC = nl2.c(str, mc1Var.j);
        if (iC == 0 || i2 < lw4.n(iC)) {
            return sj.d;
        }
        int iP = lw4.p(mc1Var.A);
        if (iP == 0) {
            return sj.d;
        }
        try {
            AudioFormat audioFormatO = lw4.o(i, iP, iC);
            return i2 >= 31 ? cp0.a(audioFormatO, (AudioAttributes) uiVar.b().S, zBooleanValue) : bp0.a(audioFormatO, (AudioAttributes) uiVar.b().S, zBooleanValue);
        } catch (IllegalArgumentException unused) {
            return sj.d;
        }
    }

    public final int h(mc1 mc1Var) {
        p();
        String str = mc1Var.m;
        int i = mc1Var.C;
        if ("audio/raw".equals(str)) {
            if (!lw4.L(i)) {
                cd2.w(i, "Invalid PCM encoding: ");
                return 0;
            }
            if (i != 2 && (!this.c || i != 4)) {
                return 1;
            }
        } else if (this.x.d(this.A, mc1Var) == null) {
            return 0;
        }
        return 2;
    }

    public final long i() {
        gp0 gp0Var = this.u;
        return gp0Var.c == 0 ? this.H / ((long) gp0Var.b) : this.I;
    }

    public final long j() {
        gp0 gp0Var = this.u;
        if (gp0Var.c != 0) {
            return this.K;
        }
        long j = this.J;
        long j2 = gp0Var.d;
        int i = lw4.a;
        return ((j + j2) - 1) / j2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0173  */
    /* JADX WARN: Code duplicated, block: B:102:0x0178  */
    /* JADX WARN: Code duplicated, block: B:104:0x0184  */
    /* JADX WARN: Code duplicated, block: B:105:0x019d  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ce A[LOOP:0: B:108:0x01af->B:116:0x01ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:120:0x01db  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:123:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:126:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:127:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:129:0x020c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0210  */
    /* JADX WARN: Code duplicated, block: B:133:0x0221  */
    /* JADX WARN: Code duplicated, block: B:136:0x022b  */
    /* JADX WARN: Code duplicated, block: B:138:0x0230  */
    /* JADX WARN: Code duplicated, block: B:161:0x0262  */
    /* JADX WARN: Code duplicated, block: B:163:0x0268  */
    /* JADX WARN: Code duplicated, block: B:165:0x0276  */
    /* JADX WARN: Code duplicated, block: B:168:0x0287  */
    /* JADX WARN: Code duplicated, block: B:170:0x029d  */
    /* JADX WARN: Code duplicated, block: B:171:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:173:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:191:0x0328  */
    /* JADX WARN: Code duplicated, block: B:193:0x0332  */
    /* JADX WARN: Code duplicated, block: B:194:0x0334  */
    /* JADX WARN: Code duplicated, block: B:196:0x0340 A[LOOP:1: B:195:0x033e->B:196:0x0340, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x0353 A[LOOP:2: B:198:0x0351->B:199:0x0353, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:203:0x0373  */
    /* JADX WARN: Code duplicated, block: B:204:0x0379  */
    /* JADX WARN: Code duplicated, block: B:211:0x0390  */
    /* JADX WARN: Code duplicated, block: B:214:0x0398  */
    /* JADX WARN: Code duplicated, block: B:217:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:221:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:225:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:228:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:230:0x0400  */
    /* JADX WARN: Code duplicated, block: B:235:0x040d  */
    /* JADX WARN: Code duplicated, block: B:236:0x0418  */
    /* JADX WARN: Code duplicated, block: B:238:0x0426  */
    /* JADX WARN: Code duplicated, block: B:240:0x0431  */
    /* JADX WARN: Code duplicated, block: B:242:0x0438  */
    /* JADX WARN: Code duplicated, block: B:244:0x0447  */
    /* JADX WARN: Code duplicated, block: B:248:0x045f  */
    /* JADX WARN: Code duplicated, block: B:251:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:61:0x00da  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:70:0x0100  */
    /* JADX WARN: Code duplicated, block: B:71:0x0102  */
    /* JADX WARN: Code duplicated, block: B:74:0x010c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0116 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x012c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0141  */
    /* JADX WARN: Code duplicated, block: B:85:0x0149  */
    /* JADX WARN: Code duplicated, block: B:86:0x014b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0157  */
    /* JADX WARN: Code duplicated, block: B:92:0x015d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0168  */
    /* JADX WARN: Code duplicated, block: B:98:0x016e  */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0389, code lost:
    
        if (r13 == 0) goto L208;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean k(java.nio.ByteBuffer r26, long r27, int r29) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1164
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np0.k(java.nio.ByteBuffer, long, int):boolean");
    }

    public final boolean l() {
        if (n()) {
            return !(lw4.a >= 29 && this.w.isOffloadedPlayback() && this.X) && this.i.c(j());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x017e  */
    public final boolean m() throws ek {
        boolean z;
        AudioTrack audioTrackA;
        jj jjVar;
        c73 c73Var;
        dg0 dg0Var = this.h;
        synchronized (dg0Var) {
            z = dg0Var.a;
        }
        if (!z) {
            return false;
        }
        try {
            gp0 gp0Var = this.u;
            gp0Var.getClass();
            try {
                audioTrackA = gp0Var.a(this.A, this.a0);
            } catch (ek e) {
                fk fkVar = this.s;
                if (fkVar != null) {
                    fkVar.z(e);
                }
                throw e;
            }
        } catch (ek e2) {
            gp0 gp0Var2 = this.u;
            if (gp0Var2.h > 1000000) {
                gp0 gp0Var3 = new gp0(gp0Var2.a, gp0Var2.b, gp0Var2.c, gp0Var2.d, gp0Var2.e, gp0Var2.f, gp0Var2.g, 1000000, gp0Var2.i, gp0Var2.j, gp0Var2.k, gp0Var2.l);
                try {
                    try {
                        audioTrackA = gp0Var3.a(this.A, this.a0);
                        this.u = gp0Var3;
                    } catch (ek e3) {
                        fk fkVar2 = this.s;
                        if (fkVar2 != null) {
                            fkVar2.z(e3);
                        }
                        throw e3;
                    }
                } catch (ek e4) {
                    e2.addSuppressed(e4);
                    if (this.u.c == 1) {
                        throw e2;
                    }
                    this.g0 = true;
                    throw e2;
                }
            }
            if (this.u.c == 1) {
                throw e2;
            }
            this.g0 = true;
            throw e2;
        }
        this.w = audioTrackA;
        if (o(audioTrackA)) {
            AudioTrack audioTrack = this.w;
            if (this.m == null) {
                this.m = new mp0(this);
            }
            this.m.a(audioTrack);
            gp0 gp0Var4 = this.u;
            if (gp0Var4.k) {
                AudioTrack audioTrack2 = this.w;
                mc1 mc1Var = gp0Var4.a;
                audioTrack2.setOffloadDelayPadding(mc1Var.D, mc1Var.E);
            }
        }
        int i = lw4.a;
        if (i >= 31 && (c73Var = this.r) != null) {
            fp0.a(this.w, c73Var);
        }
        this.a0 = this.w.getAudioSessionId();
        mk mkVar = this.i;
        AudioTrack audioTrack3 = this.w;
        gp0 gp0Var5 = this.u;
        boolean z2 = gp0Var5.c == 2;
        int i2 = gp0Var5.g;
        int i3 = gp0Var5.d;
        int i4 = gp0Var5.h;
        mkVar.c = audioTrack3;
        mkVar.d = i3;
        mkVar.e = i4;
        mkVar.f = new lk(audioTrack3);
        mkVar.g = audioTrack3.getSampleRate();
        mkVar.h = z2 && i < 23 && (i2 == 5 || i2 == 6);
        boolean zL = lw4.L(i2);
        mkVar.q = zL;
        mkVar.i = zL ? lw4.W(mkVar.g, i4 / i3) : -9223372036854775807L;
        mkVar.t = 0L;
        mkVar.u = 0L;
        mkVar.H = false;
        mkVar.I = 0L;
        mkVar.v = 0L;
        mkVar.p = false;
        mkVar.y = -9223372036854775807L;
        mkVar.z = -9223372036854775807L;
        mkVar.r = 0L;
        mkVar.o = 0L;
        mkVar.j = 1.0f;
        if (n()) {
            if (i >= 21) {
                this.w.setVolume(this.P);
            } else {
                AudioTrack audioTrack4 = this.w;
                float f = this.P;
                audioTrack4.setStereoVolume(f, f);
            }
        }
        this.b0.getClass();
        kj kjVar = this.c0;
        if (kjVar != null && i >= 23) {
            ep0.a(this.w, kjVar);
            jj jjVar2 = this.y;
            if (jjVar2 != null) {
                jjVar2.i(this.c0.a);
            }
        }
        if (i >= 24 && (jjVar = this.y) != null) {
            this.z = new jp0(this.w, jjVar);
        }
        this.N = true;
        fk fkVar3 = this.s;
        if (fkVar3 != null) {
            this.u.getClass();
            fkVar3.F(new jv5(18));
        }
        return true;
    }

    public final boolean n() {
        return this.w != null;
    }

    public final void p() {
        PlayerActivity playerActivity;
        fj fjVarC;
        hj hjVar;
        if (this.y != null || (playerActivity = this.a) == null) {
            return;
        }
        this.i0 = Looper.myLooper();
        jj jjVar = new jj(playerActivity, new l7(this, 10), this.A, this.c0);
        this.y = jjVar;
        td tdVar = (td) jjVar.g;
        Handler handler = (Handler) jjVar.e;
        Context context = (Context) jjVar.c;
        if (jjVar.b) {
            fjVarC = (fj) jjVar.i;
            fjVarC.getClass();
        } else {
            jjVar.b = true;
            ij ijVar = (ij) jjVar.h;
            if (ijVar != null) {
                ijVar.a.registerContentObserver(ijVar.b, false, ijVar);
            }
            if (lw4.a >= 23 && (hjVar = (hj) jjVar.f) != null) {
                gj.a(context, hjVar, handler);
            }
            fjVarC = fj.c(context, tdVar != null ? context.registerReceiver(tdVar, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler) : null, (ui) jjVar.k, (kj) jjVar.j);
            jjVar.i = fjVarC;
        }
        this.x = fjVarC;
    }

    public final void q() {
        this.Y = false;
        if (n()) {
            mk mkVar = this.i;
            mkVar.d();
            if (mkVar.y == -9223372036854775807L) {
                lk lkVar = mkVar.f;
                lkVar.getClass();
                lkVar.a();
            } else {
                mkVar.A = mkVar.b();
                if (!o(this.w)) {
                    return;
                }
            }
            this.w.pause();
        }
    }

    public final void r() {
        this.Y = true;
        if (n()) {
            mk mkVar = this.i;
            if (mkVar.y != -9223372036854775807L) {
                ((i74) mkVar.J).getClass();
                mkVar.y = lw4.Q(SystemClock.elapsedRealtime());
            }
            lk lkVar = mkVar.f;
            lkVar.getClass();
            lkVar.a();
            this.w.play();
        }
    }

    public final void s() {
        if (this.W) {
            return;
        }
        this.W = true;
        long j = j();
        mk mkVar = this.i;
        mkVar.A = mkVar.b();
        ((i74) mkVar.J).getClass();
        mkVar.y = lw4.Q(SystemClock.elapsedRealtime());
        mkVar.B = j;
        if (o(this.w)) {
            this.X = false;
        }
        this.w.stop();
        this.G = 0;
    }

    public final void t() {
        if (!this.V && n() && c()) {
            s();
            this.V = true;
        }
    }

    public final void u(long j) throws Exception {
        ByteBuffer byteBuffer;
        if (!this.v.d()) {
            ByteBuffer byteBuffer2 = this.Q;
            if (byteBuffer2 == null) {
                byteBuffer2 = wj.a;
            }
            C(byteBuffer2, j);
            return;
        }
        while (!this.v.c()) {
            do {
                tj tjVar = this.v;
                if (tjVar.d()) {
                    ByteBuffer byteBuffer3 = tjVar.c[tjVar.b()];
                    if (byteBuffer3.hasRemaining()) {
                        byteBuffer = byteBuffer3;
                    } else {
                        tjVar.e(wj.a);
                        byteBuffer = tjVar.c[tjVar.b()];
                    }
                } else {
                    byteBuffer = wj.a;
                }
                if (byteBuffer.hasRemaining()) {
                    C(byteBuffer, j);
                } else {
                    ByteBuffer byteBuffer4 = this.Q;
                    if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                        return;
                    }
                    tj tjVar2 = this.v;
                    ByteBuffer byteBuffer5 = this.Q;
                    if (tjVar2.d() && !tjVar2.d) {
                        tjVar2.e(byteBuffer5);
                    }
                }
            } while (!byteBuffer.hasRemaining());
            return;
        }
    }

    public final void v() {
        e();
        qt1 qt1VarListIterator = this.f.listIterator(0);
        while (qt1VarListIterator.hasNext()) {
            ((wj) qt1VarListIterator.next()).reset();
        }
        qt1 qt1VarListIterator2 = this.g.listIterator(0);
        while (qt1VarListIterator2.hasNext()) {
            ((wj) qt1VarListIterator2.next()).reset();
        }
        tj tjVar = this.v;
        if (tjVar != null) {
            st1 st1Var = tjVar.a;
            for (int i = 0; i < st1Var.size(); i++) {
                wj wjVar = (wj) st1Var.get(i);
                wjVar.flush();
                wjVar.reset();
            }
            tjVar.c = new ByteBuffer[0];
            uj ujVar = uj.e;
            tjVar.d = false;
        }
        this.Y = false;
        this.g0 = false;
    }

    public final void w(ui uiVar) {
        if (this.A.equals(uiVar)) {
            return;
        }
        this.A = uiVar;
        if (this.d0) {
            return;
        }
        jj jjVar = this.y;
        if (jjVar != null) {
            jjVar.k = uiVar;
            jjVar.h(fj.b((Context) jjVar.c, uiVar, (kj) jjVar.j));
        }
        e();
    }

    public final void x() {
        if (n()) {
            try {
                this.w.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.D.a).setPitch(this.D.b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                qi5.h("Failed to set playback params", e);
            }
            gz2 gz2Var = new gz2(this.w.getPlaybackParams().getSpeed(), this.w.getPlaybackParams().getPitch());
            this.D = gz2Var;
            float f = gz2Var.a;
            mk mkVar = this.i;
            mkVar.j = f;
            lk lkVar = mkVar.f;
            if (lkVar != null) {
                lkVar.a();
            }
            mkVar.d();
        }
    }

    public final void y(ym ymVar) {
        if (this.b0.equals(ymVar)) {
            return;
        }
        ymVar.getClass();
        if (this.w != null) {
            this.b0.getClass();
        }
        this.b0 = ymVar;
    }

    public final void z(gz2 gz2Var) {
        this.D = new gz2(lw4.g(gz2Var.a, 0.1f, 8.0f), lw4.g(gz2Var.b, 0.1f, 8.0f));
        if (B()) {
            x();
            return;
        }
        hp0 hp0Var = new hp0(gz2Var, -9223372036854775807L, -9223372036854775807L);
        if (n()) {
            this.B = hp0Var;
        } else {
            this.C = hp0Var;
        }
    }
}
