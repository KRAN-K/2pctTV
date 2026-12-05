package defpackage;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sh extends Handler {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ sh(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    private final void a(Message message) {
        pg2 pg2Var;
        mg2 mg2Var;
        sh shVar;
        if (message.what == 1) {
            synchronized (((mg2) this.b).b) {
                pg2Var = (pg2) ((mg2) this.b).d.get();
                mg2Var = (mg2) this.b;
                shVar = (sh) mg2Var.f;
            }
            if (pg2Var == null || mg2Var != pg2Var.b() || shVar == null) {
                return;
            }
            pg2Var.f((bi2) message.obj);
            ((mg2) this.b).b(pg2Var, shVar);
            pg2Var.f(null);
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Set set;
        og2 og2Var;
        mg2 mg2Var;
        sh shVar;
        th thVar = null;
        switch (this.a) {
            case 0:
                uh uhVar = (uh) this.b;
                int i = message.what;
                if (i == 1) {
                    th thVar2 = (th) message.obj;
                    try {
                        uhVar.R.queueInputBuffer(thVar2.a, 0, thVar2.b, thVar2.d, thVar2.e);
                        break;
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = uhVar.U;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                    thVar = thVar2;
                } else if (i == 2) {
                    th thVar3 = (th) message.obj;
                    int i2 = thVar3.a;
                    MediaCodec.CryptoInfo cryptoInfo = thVar3.c;
                    long j = thVar3.d;
                    int i3 = thVar3.e;
                    try {
                        synchronized (uh.Y) {
                            try {
                                uhVar.R.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    } catch (RuntimeException e2) {
                        AtomicReference atomicReference2 = uhVar.U;
                        while (!atomicReference2.compareAndSet(null, e2) && atomicReference2.get() == null) {
                        }
                    }
                    thVar = thVar3;
                } else if (i == 3) {
                    uhVar.V.c();
                } else if (i != 4) {
                    AtomicReference atomicReference3 = uhVar.U;
                    IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(message.what));
                    while (!atomicReference3.compareAndSet(null, illegalStateException) && atomicReference3.get() == null) {
                    }
                } else {
                    try {
                        uhVar.R.setParameters((Bundle) message.obj);
                        break;
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = uhVar.U;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                if (thVar != null) {
                    ArrayDeque arrayDeque = uh.X;
                    synchronized (arrayDeque) {
                        arrayDeque.add(thVar);
                        break;
                    }
                    return;
                }
                return;
            case 1:
                Pair pair = (Pair) message.obj;
                Object obj = pair.first;
                Object obj2 = pair.second;
                int i4 = message.what;
                if (i4 == 1) {
                    cq0 cq0Var = (cq0) this.b;
                    v06 v06Var = cq0Var.c;
                    if (obj == cq0Var.x) {
                        if (cq0Var.o == 2 || cq0Var.i()) {
                            cq0Var.x = null;
                            if (obj2 instanceof Exception) {
                                v06Var.v((Exception) obj2, false);
                                return;
                            }
                            try {
                                cq0Var.b.p((byte[]) obj2);
                                v06Var.T = null;
                                HashSet hashSet = (HashSet) v06Var.S;
                                st1 st1VarM = st1.m(hashSet);
                                hashSet.clear();
                                qt1 qt1VarListIterator = st1VarM.listIterator(0);
                                while (qt1VarListIterator.hasNext()) {
                                    cq0 cq0Var2 = (cq0) qt1VarListIterator.next();
                                    if (cq0Var2.l()) {
                                        cq0Var2.h(true);
                                    }
                                }
                                return;
                            } catch (Exception e4) {
                                v06Var.v(e4, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                if (i4 != 2) {
                    return;
                }
                cq0 cq0Var3 = (cq0) this.b;
                if (obj == cq0Var3.w && cq0Var3.i()) {
                    cq0Var3.w = null;
                    if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                        cq0Var3.k(false, (Throwable) obj2);
                        return;
                    }
                    try {
                        byte[] bArrN = cq0Var3.b.n(cq0Var3.u, (byte[]) obj2);
                        if (cq0Var3.v != null && bArrN != null && bArrN.length != 0) {
                            cq0Var3.v = bArrN;
                        }
                        cq0Var3.o = 4;
                        gk0 gk0Var = cq0Var3.h;
                        synchronized (gk0Var.R) {
                            set = gk0Var.T;
                            break;
                        }
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            ((qy0) it.next()).a();
                        }
                        return;
                    } catch (Exception e5) {
                        e = e5;
                        cq0Var3.k(true, e);
                        return;
                    } catch (NoSuchMethodError e6) {
                        e = e6;
                        cq0Var3.k(true, e);
                        return;
                    }
                }
                return;
            case 2:
                byte[] bArr = (byte[]) message.obj;
                if (bArr == null) {
                    return;
                }
                ArrayList arrayList = ((fq0) this.b).m;
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj3 = arrayList.get(i5);
                    i5++;
                    cq0 cq0Var4 = (cq0) obj3;
                    cq0Var4.n();
                    if (Arrays.equals(cq0Var4.u, bArr)) {
                        if (message.what == 2 && cq0Var4.o == 4) {
                            int i6 = lw4.a;
                            cq0Var4.h(false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 3:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj4 = message.obj;
                Bundle bundlePeekData = message.peekData();
                sd2 sd2Var = (sd2) this.b;
                vi3 vi3Var = (vi3) sd2Var.j.get(i8);
                if (vi3Var == null) {
                    return;
                }
                sd2Var.j.remove(i8);
                if (i7 == 3) {
                    vi3Var.a((Bundle) obj4);
                    return;
                } else {
                    if (i7 != 4) {
                        return;
                    }
                    if (bundlePeekData != null) {
                        bundlePeekData.getString("error");
                    }
                    Objects.toString((Bundle) obj4);
                    return;
                }
            case 4:
                ce2 ce2Var = (ce2) this.b;
                sh shVar2 = ce2Var.m0;
                int i9 = message.what;
                if (i9 == 1) {
                    ce2Var.g((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (ce2Var.Z.isEmpty()) {
                        ce2Var.j(2);
                        shVar2.removeMessages(2);
                        shVar2.removeMessages(3);
                        shVar2.sendMessageDelayed(shVar2.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && ce2Var.Z.isEmpty()) {
                    ce2Var.j(3);
                    shVar2.removeMessages(2);
                    shVar2.removeMessages(3);
                    shVar2.removeMessages(1);
                    ce2Var.W.i(ce2Var.X);
                    return;
                }
                return;
            case 5:
                if (message.what != 1) {
                    return;
                }
                we2 we2Var = (we2) this.b;
                List list = (List) message.obj;
                we2Var.g0 = SystemClock.uptimeMillis();
                we2Var.a0.clear();
                we2Var.a0.addAll(list);
                we2Var.b0.a();
                return;
            case 6:
                df2 df2Var = (df2) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    df2Var.n();
                    return;
                } else {
                    if (i10 == 2 && df2Var.n0 != null) {
                        df2Var.n0 = null;
                        df2Var.o();
                        return;
                    }
                    return;
                }
            case 7:
                hf2 hf2Var = (hf2) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 != 2) {
                        return;
                    }
                    hf2Var.W = false;
                    hf2Var.f(hf2Var.V);
                    return;
                }
                hf2Var.Y = false;
                ze1 ze1Var = hf2Var.U;
                if (ze1Var != null) {
                    if2 if2Var = hf2Var.X;
                    qf2 qf2Var = (qf2) ze1Var.S;
                    sf2 sf2VarD = qf2Var.d(hf2Var);
                    if (sf2VarD != null) {
                        qf2Var.n(sf2VarD, if2Var);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    synchronized (((mg2) this.b).b) {
                        og2Var = (og2) ((mg2) this.b).d.get();
                        mg2Var = (mg2) this.b;
                        shVar = (sh) mg2Var.f;
                        break;
                    }
                    if (og2Var == null || mg2Var != og2Var.b() || shVar == null) {
                        return;
                    }
                    og2Var.f((ai2) message.obj);
                    ((mg2) this.b).a(og2Var, shVar);
                    og2Var.f(null);
                    return;
                }
                return;
            case 9:
                a(message);
                return;
            default:
                gg2 gg2Var = (gg2) message.obj;
                r74 r74Var = (r74) this.b;
                if (r74Var.Z(gg2Var)) {
                    try {
                        fg2 fg2Var = gg2Var.d;
                        r26.h(fg2Var);
                        fg2Var.e();
                        break;
                    } catch (RemoteException unused) {
                    }
                    r74Var.m0(gg2Var);
                    return;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sh(Object obj, Looper looper, int i) {
        super(looper);
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh(sd2 sd2Var) {
        super(Looper.getMainLooper());
        this.a = 3;
        this.b = sd2Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh(Looper looper, r74 r74Var) {
        super(looper);
        this.a = 10;
        this.b = r74Var;
    }
}
