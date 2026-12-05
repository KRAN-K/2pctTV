package defpackage;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.R;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.tv.TvProfilesActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.ProfilesActivity;
import org.clipbox.player.ui.ServerGateActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s81 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public long T;
    public Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s81(long j, qj0 qj0Var, vw0 vw0Var) {
        super(2, qj0Var);
        this.R = 2;
        this.V = vw0Var;
        this.T = j;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                s81 s81Var = new s81((StreamSource) this.V, this.S, this.T, qj0Var);
                s81Var.U = obj;
                return s81Var;
            case 1:
                return new s81((vw0) this.U, (PlayerActivity) this.V, this.T, qj0Var);
            case 2:
                s81 s81Var2 = new s81(this.T, qj0Var, (vw0) this.V);
                s81Var2.U = obj;
                return s81Var2;
            case 3:
                return new s81((ProfilesActivity) this.U, (xb3) this.V, qj0Var, 3);
            case 4:
                return new s81((ServerGateActivity) this.V, qj0Var);
            default:
                return new s81((TvProfilesActivity) this.U, (xb3) this.V, qj0Var, 5);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((s81) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:47:0x0109  */
    /* JADX WARN: Code duplicated, block: B:52:0x012a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0132  */
    /* JADX WARN: Code duplicated, block: B:57:0x0147  */
    /* JADX WARN: Code duplicated, block: B:59:0x014a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0168  */
    /* JADX WARN: Code duplicated, block: B:63:0x0174  */
    /* JADX WARN: Code duplicated, block: B:65:0x018f  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:78:0x0203  */
    /* JADX WARN: Code duplicated, block: B:82:0x020a  */
    /* JADX WARN: Code duplicated, block: B:84:0x020e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0212  */
    /* JADX WARN: Code duplicated, block: B:88:0x0216  */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objG;
        Object objG2;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        Object objG3;
        long j;
        Object obj2;
        ServerGateActivity serverGateActivity;
        boolean z;
        ServerGateActivity serverGateActivity2;
        qc0 qc0Var;
        ServerGateActivity serverGateActivity3;
        qc0 qc0Var2;
        qc0 qc0Var3;
        qc0 qc0Var4;
        ServerGateActivity serverGateActivity4;
        qc0 qc0Var5;
        long jCurrentTimeMillis3;
        ServerGateActivity serverGateActivity5;
        p3 p3Var;
        ServerGateActivity serverGateActivity6;
        long jCurrentTimeMillis4;
        int i = 2;
        qj0 qj0Var = null;
        int i2 = 1;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                try {
                    objA = z81.b((StreamSource) this.V, this.S, this.T);
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (objA instanceof dm3) {
                    return null;
                }
                return objA;
            case 1:
                PlayerActivity playerActivity = (PlayerActivity) this.V;
                vw0 vw0Var = (vw0) this.U;
                tk0 tk0Var2 = tk0.R;
                int i3 = this.S;
                try {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            o56.d(obj);
                            objG = obj;
                        } else {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            o56.d(obj);
                        }
                        return pu4.a;
                    }
                    o56.d(obj);
                    ConcurrentHashMap concurrentHashMap = u50.a;
                    this.S = 1;
                    objG = l46.g(jw0.b, new q50(0, null, vw0Var), this);
                    if (objG == tk0Var2) {
                        return tk0Var2;
                    }
                    qw2 qw2Var = (qw2) objG;
                    long jLongValue = (qw2Var != null ? ((Number) qw2Var.R).longValue() : playerActivity.t7) + this.T;
                    long j2 = jLongValue < 0 ? 0L : jLongValue;
                    playerActivity.t7 = j2;
                    ConcurrentHashMap concurrentHashMap2 = u50.a;
                    this.S = 2;
                    if (l46.g(jw0.b, new s50(j2, null, vw0Var), this) == tk0Var2) {
                        return tk0Var2;
                    }
                } catch (Throwable th2) {
                    Log.e("PlayerActivity", "coroutine crashed", th2);
                }
                return pu4.a;
            case 2:
                tk0 tk0Var3 = tk0.R;
                int i4 = this.S;
                try {
                    try {
                        if (i4 == 0) {
                            o56.d(obj);
                            vw0 vw0Var2 = (vw0) this.V;
                            long j3 = this.T;
                            ConcurrentHashMap concurrentHashMap3 = u50.a;
                            this.S = 1;
                            objG2 = l46.g(jw0.b, new s50(j3, null, vw0Var2), this);
                            if (objG2 == tk0Var3) {
                                return tk0Var3;
                            }
                        } else {
                            if (i4 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            o56.d(obj);
                            objG2 = obj;
                        }
                        ((Boolean) objG2).getClass();
                    } catch (Throwable th3) {
                        o56.a(th3);
                    }
                    break;
                } catch (Throwable th4) {
                    Log.e("PlayerActivity", "coroutine crashed", th4);
                }
                return pu4.a;
            case 3:
                tk0 tk0Var4 = tk0.R;
                int i5 = this.S;
                if (i5 != 0) {
                    if (i5 == 1) {
                        jCurrentTimeMillis = this.T;
                        o56.d(obj);
                    } else {
                        if (i5 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    ProfilesActivity profilesActivity = (ProfilesActivity) this.U;
                    int i6 = ProfilesActivity.w0;
                    profilesActivity.w();
                    return pu4.a;
                }
                o56.d(obj);
                jCurrentTimeMillis = System.currentTimeMillis();
                ic3 ic3Var = ic3.a;
                ProfilesActivity profilesActivity2 = (ProfilesActivity) this.U;
                int i7 = ((xb3) this.V).a;
                this.T = jCurrentTimeMillis;
                this.S = 1;
                if (l46.g(jw0.b, new o41(i7, (qj0) null, (Context) profilesActivity2, true), this) == tk0Var4) {
                    return tk0Var4;
                }
                List list = tb3.a;
                tb3.d = true;
                long jCurrentTimeMillis5 = ((long) 700) - (System.currentTimeMillis() - jCurrentTimeMillis);
                if (jCurrentTimeMillis5 > 0) {
                    this.S = 2;
                    if (x86.a(jCurrentTimeMillis5, this) == tk0Var4) {
                        return tk0Var4;
                    }
                }
                ProfilesActivity profilesActivity3 = (ProfilesActivity) this.U;
                int i8 = ProfilesActivity.w0;
                profilesActivity3.w();
                return pu4.a;
            case 4:
                tk0 tk0Var5 = tk0.R;
                int i9 = this.S;
                int i10 = 3;
                int i11 = 4;
                if (i9 != 0) {
                    if (i9 == 1) {
                        jCurrentTimeMillis2 = this.T;
                        o56.d(obj);
                    } else {
                        if (i9 == 2) {
                            j = this.T;
                            o56.d(obj);
                            objG3 = obj;
                            obj2 = ((em3) objG3).R;
                            serverGateActivity = (ServerGateActivity) this.V;
                            z = obj2 instanceof dm3;
                            if (!z) {
                                nj3 nj3Var = (nj3) obj2;
                                nj0 nj0Var = mj3.a;
                                xv1.f(nj3Var, "data");
                                mj3.b = nj3Var;
                                mj3.e(serverGateActivity, nj3Var);
                                mj3.a(nj3Var);
                                mj3.c = System.currentTimeMillis();
                            }
                            if (z) {
                                ServerGateActivity serverGateActivity7 = (ServerGateActivity) this.V;
                                int i12 = ServerGateActivity.t0;
                                serverGateActivity7.y();
                                serverGateActivity2 = (ServerGateActivity) this.V;
                                qc0Var = serverGateActivity2.q0;
                                if (qc0Var != null) {
                                    xv1.q("binding");
                                    throw null;
                                }
                                ((TextView) qc0Var.V).setText(serverGateActivity2.getString(R.string.gate_unavailable_title));
                                serverGateActivity3 = (ServerGateActivity) this.V;
                                qc0Var2 = serverGateActivity3.q0;
                                if (qc0Var2 != null) {
                                    xv1.q("binding");
                                    throw null;
                                }
                                ((TextView) qc0Var2.U).setText(serverGateActivity3.getString(R.string.gate_unavailable_message));
                                qc0Var3 = ((ServerGateActivity) this.V).q0;
                                if (qc0Var3 != null) {
                                    xv1.q("binding");
                                    throw null;
                                }
                                ((TextView) qc0Var3.U).setVisibility(0);
                                qc0Var4 = ((ServerGateActivity) this.V).q0;
                                if (qc0Var4 != null) {
                                    xv1.q("binding");
                                    throw null;
                                }
                                ((LinearLayout) qc0Var4.W).setVisibility(0);
                                if (c96.c((ServerGateActivity) this.V)) {
                                    serverGateActivity4 = (ServerGateActivity) this.V;
                                    qc0Var5 = serverGateActivity4.q0;
                                    if (qc0Var5 != null) {
                                        xv1.q("binding");
                                        throw null;
                                    }
                                    ((LinearLayout) qc0Var5.W).post(new ps3(serverGateActivity4, i10));
                                }
                            } else {
                                jCurrentTimeMillis3 = System.currentTimeMillis() - j;
                                if (jCurrentTimeMillis3 < 700) {
                                    this.S = 3;
                                    if (x86.a(((long) 700) - jCurrentTimeMillis3, this) == tk0Var5) {
                                        return tk0Var5;
                                    }
                                }
                                ServerGateActivity serverGateActivity8 = (ServerGateActivity) this.V;
                                int i13 = ServerGateActivity.t0;
                                serverGateActivity8.y();
                                serverGateActivity5 = (ServerGateActivity) this.V;
                                if (j93.a.d(serverGateActivity5) != null) {
                                    ic3 ic3Var2 = ic3.a;
                                    if (ic3.i(serverGateActivity5)) {
                                        l46.c(e86.a(jw0.b), null, new ac3(((ServerGateActivity) this.V).getApplicationContext(), qj0Var, i2), 3);
                                    } else {
                                        p3Var = new p3(serverGateActivity5, qj0Var, 8);
                                        this.U = serverGateActivity5;
                                        this.S = 4;
                                        if (d96.f(2500L, p3Var, this) == tk0Var5) {
                                            return tk0Var5;
                                        }
                                        serverGateActivity6 = serverGateActivity5;
                                    }
                                }
                                ic3 ic3Var3 = ic3.a;
                                if (ic3.l(serverGateActivity5)) {
                                    ((ServerGateActivity) this.V).startActivity(tb3.i(serverGateActivity5, true, false));
                                } else {
                                    ic3.c = true;
                                    ((ServerGateActivity) this.V).startActivity(new Intent(serverGateActivity5, (Class<?>) wa6.c(serverGateActivity5)));
                                }
                                ((ServerGateActivity) this.V).finish();
                            }
                            return pu4.a;
                        }
                        if (i9 == 3) {
                            o56.d(obj);
                            ServerGateActivity serverGateActivity9 = (ServerGateActivity) this.V;
                            int i14 = ServerGateActivity.t0;
                            serverGateActivity9.y();
                            serverGateActivity5 = (ServerGateActivity) this.V;
                            if (j93.a.d(serverGateActivity5) != null) {
                                ic3 ic3Var4 = ic3.a;
                                if (ic3.i(serverGateActivity5)) {
                                    p3Var = new p3(serverGateActivity5, qj0Var, 8);
                                    this.U = serverGateActivity5;
                                    this.S = 4;
                                    if (d96.f(2500L, p3Var, this) == tk0Var5) {
                                        return tk0Var5;
                                    }
                                    serverGateActivity6 = serverGateActivity5;
                                } else {
                                    l46.c(e86.a(jw0.b), null, new ac3(((ServerGateActivity) this.V).getApplicationContext(), qj0Var, i2), 3);
                                }
                            }
                            ic3 ic3Var5 = ic3.a;
                            if (ic3.l(serverGateActivity5)) {
                                ((ServerGateActivity) this.V).startActivity(tb3.i(serverGateActivity5, true, false));
                            } else {
                                ic3.c = true;
                                ((ServerGateActivity) this.V).startActivity(new Intent(serverGateActivity5, (Class<?>) wa6.c(serverGateActivity5)));
                            }
                            ((ServerGateActivity) this.V).finish();
                            return pu4.a;
                        }
                        if (i9 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        serverGateActivity6 = (ServerGateActivity) this.U;
                        o56.d(obj);
                    }
                    serverGateActivity5 = serverGateActivity6;
                    ic3 ic3Var6 = ic3.a;
                    if (ic3.l(serverGateActivity5)) {
                        ((ServerGateActivity) this.V).startActivity(tb3.i(serverGateActivity5, true, false));
                    } else {
                        ic3.c = true;
                        ((ServerGateActivity) this.V).startActivity(new Intent(serverGateActivity5, (Class<?>) wa6.c(serverGateActivity5)));
                    }
                    ((ServerGateActivity) this.V).finish();
                    return pu4.a;
                }
                o56.d(obj);
                jCurrentTimeMillis2 = System.currentTimeMillis();
                x33 x33Var = new x33(i, i11, qj0Var);
                this.T = jCurrentTimeMillis2;
                this.S = 1;
                if (d96.f(6000L, x33Var, this) == tk0Var5) {
                    return tk0Var5;
                }
                zq0 zq0Var = jw0.b;
                li liVar = new li(i, 5, qj0Var);
                this.T = jCurrentTimeMillis2;
                this.S = 2;
                objG3 = l46.g(zq0Var, liVar, this);
                if (objG3 == tk0Var5) {
                    return tk0Var5;
                }
                j = jCurrentTimeMillis2;
                obj2 = ((em3) objG3).R;
                serverGateActivity = (ServerGateActivity) this.V;
                z = obj2 instanceof dm3;
                if (!z) {
                    nj3 nj3Var2 = (nj3) obj2;
                    nj0 nj0Var2 = mj3.a;
                    xv1.f(nj3Var2, "data");
                    mj3.b = nj3Var2;
                    mj3.e(serverGateActivity, nj3Var2);
                    mj3.a(nj3Var2);
                    mj3.c = System.currentTimeMillis();
                }
                if (z) {
                    jCurrentTimeMillis3 = System.currentTimeMillis() - j;
                    if (jCurrentTimeMillis3 < 700) {
                        this.S = 3;
                        if (x86.a(((long) 700) - jCurrentTimeMillis3, this) == tk0Var5) {
                            return tk0Var5;
                        }
                    }
                    ServerGateActivity serverGateActivity10 = (ServerGateActivity) this.V;
                    int i15 = ServerGateActivity.t0;
                    serverGateActivity10.y();
                    serverGateActivity5 = (ServerGateActivity) this.V;
                    if (j93.a.d(serverGateActivity5) != null) {
                        ic3 ic3Var7 = ic3.a;
                        if (ic3.i(serverGateActivity5)) {
                            p3Var = new p3(serverGateActivity5, qj0Var, 8);
                            this.U = serverGateActivity5;
                            this.S = 4;
                            if (d96.f(2500L, p3Var, this) == tk0Var5) {
                                return tk0Var5;
                            }
                            serverGateActivity6 = serverGateActivity5;
                            serverGateActivity5 = serverGateActivity6;
                        } else {
                            l46.c(e86.a(jw0.b), null, new ac3(((ServerGateActivity) this.V).getApplicationContext(), qj0Var, i2), 3);
                        }
                    }
                    ic3 ic3Var8 = ic3.a;
                    if (ic3.l(serverGateActivity5)) {
                        ((ServerGateActivity) this.V).startActivity(tb3.i(serverGateActivity5, true, false));
                    } else {
                        ic3.c = true;
                        ((ServerGateActivity) this.V).startActivity(new Intent(serverGateActivity5, (Class<?>) wa6.c(serverGateActivity5)));
                    }
                    ((ServerGateActivity) this.V).finish();
                } else {
                    ServerGateActivity serverGateActivity11 = (ServerGateActivity) this.V;
                    int i16 = ServerGateActivity.t0;
                    serverGateActivity11.y();
                    serverGateActivity2 = (ServerGateActivity) this.V;
                    qc0Var = serverGateActivity2.q0;
                    if (qc0Var != null) {
                        xv1.q("binding");
                        throw null;
                    }
                    ((TextView) qc0Var.V).setText(serverGateActivity2.getString(R.string.gate_unavailable_title));
                    serverGateActivity3 = (ServerGateActivity) this.V;
                    qc0Var2 = serverGateActivity3.q0;
                    if (qc0Var2 != null) {
                        xv1.q("binding");
                        throw null;
                    }
                    ((TextView) qc0Var2.U).setText(serverGateActivity3.getString(R.string.gate_unavailable_message));
                    qc0Var3 = ((ServerGateActivity) this.V).q0;
                    if (qc0Var3 != null) {
                        xv1.q("binding");
                        throw null;
                    }
                    ((TextView) qc0Var3.U).setVisibility(0);
                    qc0Var4 = ((ServerGateActivity) this.V).q0;
                    if (qc0Var4 != null) {
                        xv1.q("binding");
                        throw null;
                    }
                    ((LinearLayout) qc0Var4.W).setVisibility(0);
                    if (c96.c((ServerGateActivity) this.V)) {
                        serverGateActivity4 = (ServerGateActivity) this.V;
                        qc0Var5 = serverGateActivity4.q0;
                        if (qc0Var5 != null) {
                            xv1.q("binding");
                            throw null;
                        }
                        ((LinearLayout) qc0Var5.W).post(new ps3(serverGateActivity4, i10));
                    }
                }
                return pu4.a;
            default:
                tk0 tk0Var6 = tk0.R;
                int i17 = this.S;
                if (i17 != 0) {
                    if (i17 == 1) {
                        jCurrentTimeMillis4 = this.T;
                        o56.d(obj);
                    } else {
                        if (i17 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    TvProfilesActivity tvProfilesActivity = (TvProfilesActivity) this.U;
                    int i18 = TvProfilesActivity.y0;
                    tvProfilesActivity.x();
                    return pu4.a;
                }
                o56.d(obj);
                jCurrentTimeMillis4 = System.currentTimeMillis();
                ic3 ic3Var9 = ic3.a;
                TvProfilesActivity tvProfilesActivity2 = (TvProfilesActivity) this.U;
                int i19 = ((xb3) this.V).a;
                this.T = jCurrentTimeMillis4;
                this.S = 1;
                if (l46.g(jw0.b, new o41(i19, (qj0) null, (Context) tvProfilesActivity2, true), this) == tk0Var6) {
                    return tk0Var6;
                }
                List list2 = tb3.a;
                tb3.d = true;
                long jCurrentTimeMillis6 = ((long) 700) - (System.currentTimeMillis() - jCurrentTimeMillis4);
                if (jCurrentTimeMillis6 > 0) {
                    this.S = 2;
                    if (x86.a(jCurrentTimeMillis6, this) == tk0Var6) {
                        return tk0Var6;
                    }
                }
                TvProfilesActivity tvProfilesActivity3 = (TvProfilesActivity) this.U;
                int i110 = TvProfilesActivity.y0;
                tvProfilesActivity3.x();
                return pu4.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s81(zc zcVar, xb3 xb3Var, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.U = zcVar;
        this.V = xb3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s81(vw0 vw0Var, PlayerActivity playerActivity, long j, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 1;
        this.U = vw0Var;
        this.V = playerActivity;
        this.T = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s81(StreamSource streamSource, int i, long j, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 0;
        this.V = streamSource;
        this.S = i;
        this.T = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s81(ServerGateActivity serverGateActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 4;
        this.V = serverGateActivity;
    }
}
