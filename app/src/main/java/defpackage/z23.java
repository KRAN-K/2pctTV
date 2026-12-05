package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z23 extends v54 implements rf1 {
    public final /* synthetic */ PlayerActivity R;
    public final /* synthetic */ lj S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ long W;
    public final /* synthetic */ double X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z23(PlayerActivity playerActivity, lj ljVar, int i, int i2, boolean z, long j, double d, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = playerActivity;
        this.S = ljVar;
        this.T = i;
        this.U = i2;
        this.V = z;
        this.W = j;
        this.X = d;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new z23(this.R, this.S, this.T, this.U, this.V, this.W, this.X, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        z23 z23Var = (z23) create((sk0) obj, (qj0) obj2);
        pu4 pu4Var = pu4.a;
        z23Var.invokeSuspend(pu4Var);
        return pu4Var;
    }

    /* JADX WARN: Code duplicated, block: B:149:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:152:0x02fb  */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object next;
        PlayerActivity playerActivity;
        Object obj2;
        o13 o13Var;
        long j;
        PlayerActivity playerActivity2;
        double d;
        ?? r3;
        Long l;
        int iA;
        String str;
        tk0 tk0Var = tk0.R;
        o56.d(obj);
        PlayerActivity playerActivity3 = this.R;
        ArrayList arrayList = playerActivity3.I8;
        nj njVar = playerActivity3.N7;
        playerActivity3.d8 = false;
        pu4 pu4Var = pu4.a;
        lj ljVar = this.S;
        if (ljVar == null) {
            playerActivity3.z8++;
            njVar.a();
            if (this.V) {
                playerActivity3.r8 = null;
                return pu4Var;
            }
            if (!playerActivity3.w8 && !playerActivity3.g8 && !playerActivity3.T5 && !playerActivity3.C8 && playerActivity3.z8 >= playerActivity3.s8 && (iA = njVar.a()) >= playerActivity3.t8 && (str = playerActivity3.G7) != null) {
                List list = playerActivity3.m6;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    n13 n13Var = (n13) obj3;
                    if (xv1.a(PlayerActivity.x2(n13Var.b), PlayerActivity.x2(str)) && !n13Var.f) {
                        arrayList2.add(obj3);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    playerActivity3.w8 = true;
                    l46.c(pi5.a(playerActivity3), jw0.a, new w23(iA, playerActivity3, arrayList2, playerActivity3.q6, playerActivity3.F7, str, null), 2);
                    return pu4Var;
                }
            }
        } else {
            double d2 = ljVar.d;
            double d3 = ljVar.b;
            long j2 = ljVar.a;
            playerActivity3.z8 = 0;
            b34 b34Var = playerActivity3.K7;
            if (b34Var != null && b34Var.f()) {
                long j3 = ljVar.c;
                long j4 = (long) ((j3 - this.W) / this.X);
                long j5 = j3 + j2;
                PlayerActivity playerActivity4 = playerActivity3;
                playerActivity4.H3(new o13(j4, j5));
                if (!playerActivity4.g8 && playerActivity4.A8) {
                    if (Math.abs(j2) < playerActivity4.N8) {
                        playerActivity4.f8 = true;
                        playerActivity4.g8 = true;
                        playerActivity4.r5();
                        String.format("%.2f", Arrays.copyOf(new Object[]{new Double(d3)}, 1));
                        return pu4Var;
                    }
                    if (Math.abs(j2) > playerActivity4.H8 && ((l = playerActivity4.G8) == null || Math.abs(l.longValue() - j2) > 2000)) {
                        playerActivity4.G8 = new Long(j2);
                        String.format("%.2f", Arrays.copyOf(new Object[]{new Double(d3)}, 1));
                        return pu4Var;
                    }
                    playerActivity4.G8 = null;
                    playerActivity4.c8++;
                    lj ljVar2 = playerActivity4.R8;
                    if (ljVar2 == null || !PlayerActivity.T(playerActivity4, ljVar2, ljVar)) {
                        playerActivity4.R8 = ljVar;
                        String.format("%.4f", Arrays.copyOf(new Object[]{new Double(d2)}, 1));
                        return pu4Var;
                    }
                    playerActivity4.R8 = null;
                    playerActivity4.w0(ljVar);
                    if (d2 == 1.0d) {
                        r3 = 1;
                    } else {
                        r3 = 1;
                        playerActivity4.i8 = true;
                    }
                    playerActivity4.g8 = r3;
                    playerActivity4.A8 = false;
                    playerActivity4.r5();
                    String.format("%.5f", Arrays.copyOf(new Object[]{new Double(playerActivity4.J7)}, (int) r3));
                    String.format("%.2f", Arrays.copyOf(new Object[]{new Double(d3)}, (int) r3));
                    return pu4Var;
                }
                if (!playerActivity4.C8 && !playerActivity4.T5 && playerActivity4.q8 < playerActivity4.p8 && Math.abs(j2) >= playerActivity4.o8 && Math.abs(j2) <= playerActivity4.x8) {
                    lj ljVar3 = playerActivity4.R8;
                    if (ljVar3 == null || playerActivity4.g8) {
                        ljVar3 = null;
                    }
                    lj ljVar4 = playerActivity4.r8;
                    if (ljVar4 == null) {
                        ljVar4 = ljVar3;
                    }
                    if (ljVar4 != null) {
                        if (Math.abs(ljVar4.a - j2) > 300) {
                            playerActivity4 = playerActivity4;
                        } else {
                            playerActivity4.r8 = null;
                            playerActivity4.R8 = null;
                            playerActivity4.q8++;
                            playerActivity4.w0(new lj(ljVar.a, ljVar.b, ljVar.c, 1.0d));
                            arrayList.clear();
                            playerActivity4.H3(new o13(j4, j5));
                            String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(ljVar4.b)}, 1));
                            String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                            g71 g71Var = playerActivity4.t0;
                            if (g71Var != null) {
                                g71Var.P0();
                                return pu4Var;
                            }
                        }
                    }
                    if (ljVar3 != null && ljVar4 == ljVar3) {
                        playerActivity4.R8 = null;
                    }
                    playerActivity4.r8 = ljVar;
                    String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                    long j6 = playerActivity4.l8 / ((long) 1000);
                    return pu4Var;
                }
                playerActivity4.r8 = null;
                g71 g71Var2 = playerActivity4.t0;
                Long l2 = g71Var2 != null ? new Long(g71Var2.P0()) : null;
                if (arrayList.size() >= 2) {
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        next = it.next();
                        if (it.hasNext()) {
                            long j7 = ((o13) next).a;
                            do {
                                Object next2 = it.next();
                                long j8 = ((o13) next2).a;
                                if (j7 > j8) {
                                    next = next2;
                                    j7 = j8;
                                }
                            } while (it.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    o13 o13Var2 = (o13) next;
                    if (o13Var2 != null) {
                        long j9 = o13Var2.b;
                        long j10 = o13Var2.a;
                        Iterator it2 = arrayList.iterator();
                        if (it2.hasNext()) {
                            Object next3 = it2.next();
                            if (it2.hasNext()) {
                                long j11 = ((o13) next3).a;
                                while (true) {
                                    Object next4 = it2.next();
                                    playerActivity = playerActivity4;
                                    long j12 = ((o13) next4).a;
                                    if (j11 < j12) {
                                        next3 = next4;
                                        j11 = j12;
                                    }
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    playerActivity4 = playerActivity;
                                }
                                obj2 = next3;
                            } else {
                                obj2 = next3;
                            }
                            o13Var = (o13) obj2;
                            if (o13Var != null) {
                                j = o13Var.a - j10;
                                playerActivity2 = playerActivity;
                                if (j >= playerActivity2.M8) {
                                    double d4 = j;
                                    d = (o13Var.b - j9) / d4;
                                    if (!Double.isInfinite(d) || Double.isNaN(d) || 0.92d > d || d > 1.09d) {
                                        String.format("%.5f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                                        return pu4Var;
                                    }
                                    Long l3 = l2;
                                    if (Math.abs(d - playerActivity2.J7) * d4 < playerActivity2.L8 * 5.0d) {
                                        String.format("%.5f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                                        long j13 = j / ((long) 1000);
                                        return pu4Var;
                                    }
                                    long jLongValue = l3 == null ? j9 - ((long) (j10 * d)) : l3.longValue() - ((long) (((l3.longValue() - playerActivity2.I7) / playerActivity2.J7) * d));
                                    long j14 = j / ((long) 1000);
                                    String.format("%.5f", Arrays.copyOf(new Object[]{Double.valueOf(playerActivity2.J7)}, 1));
                                    String.format("%.5f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                                    playerActivity2.J7 = d;
                                    playerActivity2.I7 = jLongValue;
                                    playerActivity2.u5();
                                    playerActivity2.i8 = true;
                                    playerActivity2.r5();
                                    return pu4Var;
                                }
                            }
                        } else {
                            obj2 = null;
                        }
                        playerActivity = playerActivity4;
                        o13Var = (o13) obj2;
                        if (o13Var != null) {
                            j = o13Var.a - j10;
                            playerActivity2 = playerActivity;
                            if (j >= playerActivity2.M8) {
                                double d5 = j;
                                d = (o13Var.b - j9) / d5;
                                if (Double.isInfinite(d)) {
                                }
                                String.format("%.5f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                                return pu4Var;
                            }
                        }
                    }
                }
                return pu4Var;
            }
        }
        return pu4Var;
    }
}
