package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class r60 extends v54 implements rf1 {
    public final /* synthetic */ int R = 1;
    public int S;
    public int T;
    public final /* synthetic */ int U;
    public Object V;
    public /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r60(int i, int i2, qj0 qj0Var, StreamSource streamSource, PlayerActivity playerActivity) {
        super(2, qj0Var);
        this.W = playerActivity;
        this.X = streamSource;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new r60((CategoryActivity) this.V, (String) this.W, this.T, this.U, (String) this.X, qj0Var);
            case 1:
                PlayerActivity playerActivity = (PlayerActivity) this.W;
                return new r60(this.T, this.U, qj0Var, (StreamSource) this.X, playerActivity);
            default:
                r60 r60Var = new r60(this.U, qj0Var, (StreamSource) this.X);
                r60Var.W = obj;
                return r60Var;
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
        }
        return ((r60) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:105:0x01df  */
    /* JADX WARN: Code duplicated, block: B:109:0x0219  */
    /* JADX WARN: Code duplicated, block: B:112:0x0223  */
    /* JADX WARN: Code duplicated, block: B:115:0x022a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0236  */
    /* JADX WARN: Code duplicated, block: B:118:0x023b  */
    /* JADX WARN: Code duplicated, block: B:139:0x01cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:? A[LOOP:0: B:93:0x01b1->B:141:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:65:0x0141  */
    /* JADX WARN: Code duplicated, block: B:70:0x0158  */
    /* JADX WARN: Code duplicated, block: B:72:0x0164  */
    /* JADX WARN: Code duplicated, block: B:76:0x017a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0186  */
    /* JADX WARN: Code duplicated, block: B:85:0x0191  */
    /* JADX WARN: Code duplicated, block: B:87:0x019a  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d3  */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) throws UnsupportedEncodingException {
        Object objP;
        Object objU0;
        Object objG;
        Integer num;
        Object objG2;
        Object objG3;
        StreamSource streamSource;
        boolean z;
        int iF;
        int size;
        Object obj2;
        int i;
        a63 a63Var;
        Integer num2;
        String quality;
        Object objG4;
        at0 at0Var;
        Object objL;
        int iMin;
        at0 at0Var2;
        Object obj3;
        StreamSource streamSource2;
        Integer num3;
        Integer num4;
        String string;
        int i2 = this.R;
        int i3 = this.U;
        int i4 = 0;
        boolean z2 = false;
        boolean z3 = false;
        int i5 = 3;
        Object obj4 = this.X;
        int i6 = 2;
        switch (i2) {
            case 0:
                CategoryActivity categoryActivity = (CategoryActivity) this.V;
                tk0 tk0Var = tk0.R;
                int i7 = this.S;
                if (i7 != 0) {
                    if (i7 == 1) {
                        o56.d(obj);
                        objU0 = obj;
                        return (List) objU0;
                    }
                    if (i7 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objP = obj;
                    return (List) objP;
                }
                o56.d(obj);
                if (!c24.J(categoryActivity.u0)) {
                    this.S = 1;
                    objU0 = me4.a.u0((String) this.W, this.T, categoryActivity.u0, this.U, (String) obj4, this);
                    if (objU0 == tk0Var) {
                        return tk0Var;
                    }
                    return (List) objU0;
                }
                ax axVar = categoryActivity.G0;
                cx cxVar = categoryActivity.H0;
                String str = categoryActivity.I0;
                this.S = 2;
                objP = me4.a.p((String) this.W, this.T, (String) obj4, axVar, cxVar, this.U, str, this);
                if (objP == tk0Var) {
                    return tk0Var;
                }
                return (List) objP;
            case 1:
                int i8 = this.T;
                StreamSource streamSource3 = (StreamSource) obj4;
                PlayerActivity playerActivity = (PlayerActivity) this.W;
                ArrayList arrayList = playerActivity.a1;
                tk0 tk0Var2 = tk0.R;
                int i9 = this.S;
                if (i9 == 0) {
                    o56.d(obj);
                    if (playerActivity.Z8.a(streamSource3.getUrl()) && playerActivity.o1 >= 2160) {
                        zq0 zq0Var = jw0.b;
                        pp ppVar = new pp((Context) playerActivity, (Object) streamSource3, (qj0) (z2 ? 1 : 0), i6);
                        this.S = 1;
                        objG = l46.g(zq0Var, ppVar, this);
                        if (objG == tk0Var2) {
                            return tk0Var2;
                        }
                    } else if (k24.n(streamSource3.getType(), "Hls")) {
                        zq0 zq0Var2 = jw0.b;
                        y81 y81Var = new y81(1, null, streamSource3);
                        this.V = streamSource3;
                        this.S = 2;
                        objG3 = l46.g(zq0Var2, y81Var, this);
                        if (objG3 == tk0Var2) {
                            return tk0Var2;
                        }
                        num = (Integer) objG3;
                    } else if (k24.n(streamSource3.getType(), "Dash")) {
                        zq0 zq0Var3 = jw0.b;
                        y81 y81Var2 = new y81(2, null, streamSource3);
                        this.V = streamSource3;
                        this.S = 3;
                        objG2 = l46.g(zq0Var3, y81Var2, this);
                        if (objG2 == tk0Var2) {
                            return tk0Var2;
                        }
                        num = (Integer) objG2;
                    } else {
                        num = new Integer(0);
                    }
                    streamSource = streamSource3;
                    z = playerActivity.a5;
                    pu4 pu4Var = pu4.a;
                    if (z) {
                        if (num == null) {
                            streamSource.getProvider();
                            playerActivity.t5();
                        } else {
                            z81 z81Var = z81.a;
                            iF = z81.F(num.intValue());
                            if (arrayList == null) {
                                size = arrayList.size();
                                while (true) {
                                    if (i4 < size) {
                                        obj2 = arrayList.get(i4);
                                        i4++;
                                        if (xv1.a(((h81) obj2).a.getUrl(), streamSource.getUrl())) {
                                            i = iF;
                                        }
                                    } else {
                                        if (num.intValue() > 0) {
                                        }
                                        if (num2 != null) {
                                            quality = streamSource.getQuality();
                                        } else {
                                            quality = streamSource.getQuality();
                                        }
                                        i = iF;
                                        h81 h81Var = new h81(StreamSource.copy$default(streamSource, null, null, quality, null, null, null, 0, 123, null), i, SystemClock.elapsedRealtime() - playerActivity.k1, -1);
                                        arrayList.add(h81Var);
                                        playerActivity.Q2(h81Var, i8, l3.l0);
                                        streamSource.getProvider();
                                    }
                                }
                            } else {
                                size = arrayList.size();
                                while (true) {
                                    if (i4 < size) {
                                        obj2 = arrayList.get(i4);
                                        i4++;
                                        if (xv1.a(((h81) obj2).a.getUrl(), streamSource.getUrl())) {
                                            i = iF;
                                        }
                                    } else {
                                        if (num.intValue() > 0) {
                                        }
                                        if (num2 != null) {
                                            quality = streamSource.getQuality();
                                        } else {
                                            quality = streamSource.getQuality();
                                        }
                                        i = iF;
                                        h81 h81Var2 = new h81(StreamSource.copy$default(streamSource, null, null, quality, null, null, null, 0, 123, null), i, SystemClock.elapsedRealtime() - playerActivity.k1, -1);
                                        arrayList.add(h81Var2);
                                        playerActivity.Q2(h81Var2, i8, l3.l0);
                                        streamSource.getProvider();
                                    }
                                }
                            }
                            if (playerActivity.f5 == 0) {
                                playerActivity.f5 = SystemClock.elapsedRealtime();
                            }
                            a63Var = playerActivity.G0;
                            if (a63Var != null) {
                                a63Var.invoke();
                            }
                            if (i >= playerActivity.o1) {
                                z81 z81Var2 = z81.a;
                                if (z81.m(streamSource.getProvider())) {
                                    playerActivity.t5();
                                } else {
                                    playerActivity.x1();
                                }
                            } else {
                                playerActivity.t5();
                            }
                        }
                    }
                    return pu4Var;
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        StreamSource streamSource4 = (StreamSource) this.V;
                        o56.d(obj);
                        streamSource3 = streamSource4;
                        objG2 = obj;
                        num = (Integer) objG2;
                        streamSource = streamSource3;
                        z = playerActivity.a5;
                        pu4 pu4Var2 = pu4.a;
                        if (z && i8 == playerActivity.Z0 && i3 == playerActivity.c5) {
                            if (num == null) {
                                streamSource.getProvider();
                                playerActivity.t5();
                            } else {
                                z81 z81Var3 = z81.a;
                                iF = z81.F(num.intValue());
                                if (arrayList == null && arrayList.isEmpty()) {
                                    if (num.intValue() > 0) {
                                    }
                                    if (num2 != null) {
                                        quality = streamSource.getQuality();
                                    } else {
                                        quality = streamSource.getQuality();
                                    }
                                    i = iF;
                                    h81 h81Var3 = new h81(StreamSource.copy$default(streamSource, null, null, quality, null, null, null, 0, 123, null), i, SystemClock.elapsedRealtime() - playerActivity.k1, -1);
                                    arrayList.add(h81Var3);
                                    playerActivity.Q2(h81Var3, i8, l3.l0);
                                    streamSource.getProvider();
                                } else {
                                    size = arrayList.size();
                                    while (true) {
                                        if (i4 < size) {
                                            obj2 = arrayList.get(i4);
                                            i4++;
                                            if (xv1.a(((h81) obj2).a.getUrl(), streamSource.getUrl())) {
                                                i = iF;
                                            }
                                        } else {
                                            num2 = num.intValue() > 0 ? num : null;
                                            if (num2 != null || (quality = num2.toString()) == null) {
                                                quality = streamSource.getQuality();
                                            }
                                            i = iF;
                                            h81 h81Var4 = new h81(StreamSource.copy$default(streamSource, null, null, quality, null, null, null, 0, 123, null), i, SystemClock.elapsedRealtime() - playerActivity.k1, -1);
                                            arrayList.add(h81Var4);
                                            playerActivity.Q2(h81Var4, i8, l3.l0);
                                            streamSource.getProvider();
                                        }
                                    }
                                }
                                if (playerActivity.f5 == 0) {
                                    playerActivity.f5 = SystemClock.elapsedRealtime();
                                }
                                a63Var = playerActivity.G0;
                                if (a63Var != null) {
                                    a63Var.invoke();
                                }
                                if (i >= playerActivity.o1) {
                                    z81 z81Var4 = z81.a;
                                    if (z81.m(streamSource.getProvider())) {
                                        playerActivity.x1();
                                    } else {
                                        playerActivity.t5();
                                    }
                                } else {
                                    playerActivity.t5();
                                }
                            }
                        }
                        return pu4Var2;
                    }
                    StreamSource streamSource5 = (StreamSource) this.V;
                    o56.d(obj);
                    streamSource3 = streamSource5;
                    objG3 = obj;
                    num = (Integer) objG3;
                    streamSource = streamSource3;
                    z = playerActivity.a5;
                    pu4 pu4Var3 = pu4.a;
                    if (z) {
                        if (num == null) {
                            streamSource.getProvider();
                            playerActivity.t5();
                        } else {
                            z81 z81Var5 = z81.a;
                            iF = z81.F(num.intValue());
                            if (arrayList == null) {
                                size = arrayList.size();
                                while (true) {
                                    if (i4 < size) {
                                        obj2 = arrayList.get(i4);
                                        i4++;
                                        if (xv1.a(((h81) obj2).a.getUrl(), streamSource.getUrl())) {
                                            i = iF;
                                        }
                                    } else {
                                        if (num.intValue() > 0) {
                                        }
                                        if (num2 != null) {
                                            quality = streamSource.getQuality();
                                        } else {
                                            quality = streamSource.getQuality();
                                        }
                                        i = iF;
                                        h81 h81Var5 = new h81(StreamSource.copy$default(streamSource, null, null, quality, null, null, null, 0, 123, null), i, SystemClock.elapsedRealtime() - playerActivity.k1, -1);
                                        arrayList.add(h81Var5);
                                        playerActivity.Q2(h81Var5, i8, l3.l0);
                                        streamSource.getProvider();
                                    }
                                }
                            } else {
                                size = arrayList.size();
                                while (true) {
                                    if (i4 < size) {
                                        obj2 = arrayList.get(i4);
                                        i4++;
                                        if (xv1.a(((h81) obj2).a.getUrl(), streamSource.getUrl())) {
                                            i = iF;
                                        }
                                    } else {
                                        if (num.intValue() > 0) {
                                        }
                                        if (num2 != null) {
                                            quality = streamSource.getQuality();
                                        } else {
                                            quality = streamSource.getQuality();
                                        }
                                        i = iF;
                                        h81 h81Var6 = new h81(StreamSource.copy$default(streamSource, null, null, quality, null, null, null, 0, 123, null), i, SystemClock.elapsedRealtime() - playerActivity.k1, -1);
                                        arrayList.add(h81Var6);
                                        playerActivity.Q2(h81Var6, i8, l3.l0);
                                        streamSource.getProvider();
                                    }
                                }
                            }
                            if (playerActivity.f5 == 0) {
                                playerActivity.f5 = SystemClock.elapsedRealtime();
                            }
                            a63Var = playerActivity.G0;
                            if (a63Var != null) {
                                a63Var.invoke();
                            }
                            if (i >= playerActivity.o1) {
                                z81 z81Var6 = z81.a;
                                if (z81.m(streamSource.getProvider())) {
                                    playerActivity.x1();
                                } else {
                                    playerActivity.t5();
                                }
                            } else {
                                playerActivity.t5();
                            }
                        }
                    }
                    return pu4Var3;
                }
                o56.d(obj);
                objG = obj;
                StreamSource streamSource6 = (StreamSource) objG;
                if (streamSource6 != null) {
                    streamSource3 = streamSource6;
                }
                if (k24.n(streamSource3.getType(), "Hls")) {
                    zq0 zq0Var4 = jw0.b;
                    y81 y81Var3 = new y81(1, null, streamSource3);
                    this.V = streamSource3;
                    this.S = 2;
                    objG3 = l46.g(zq0Var4, y81Var3, this);
                    if (objG3 == tk0Var2) {
                        return tk0Var2;
                    }
                    num = (Integer) objG3;
                } else if (k24.n(streamSource3.getType(), "Dash")) {
                    zq0 zq0Var5 = jw0.b;
                    y81 y81Var4 = new y81(2, null, streamSource3);
                    this.V = streamSource3;
                    this.S = 3;
                    objG2 = l46.g(zq0Var5, y81Var4, this);
                    if (objG2 == tk0Var2) {
                        return tk0Var2;
                    }
                    num = (Integer) objG2;
                } else {
                    num = new Integer(0);
                }
                streamSource = streamSource3;
                z = playerActivity.a5;
                pu4 pu4Var4 = pu4.a;
                if (z) {
                    if (num == null) {
                        streamSource.getProvider();
                        playerActivity.t5();
                    } else {
                        z81 z81Var7 = z81.a;
                        iF = z81.F(num.intValue());
                        if (arrayList == null) {
                            size = arrayList.size();
                            while (true) {
                                if (i4 < size) {
                                    obj2 = arrayList.get(i4);
                                    i4++;
                                    if (xv1.a(((h81) obj2).a.getUrl(), streamSource.getUrl())) {
                                        i = iF;
                                    }
                                } else {
                                    if (num.intValue() > 0) {
                                    }
                                    if (num2 != null) {
                                        quality = streamSource.getQuality();
                                    } else {
                                        quality = streamSource.getQuality();
                                    }
                                    i = iF;
                                    h81 h81Var7 = new h81(StreamSource.copy$default(streamSource, null, null, quality, null, null, null, 0, 123, null), i, SystemClock.elapsedRealtime() - playerActivity.k1, -1);
                                    arrayList.add(h81Var7);
                                    playerActivity.Q2(h81Var7, i8, l3.l0);
                                    streamSource.getProvider();
                                }
                            }
                        } else {
                            size = arrayList.size();
                            while (true) {
                                if (i4 < size) {
                                    obj2 = arrayList.get(i4);
                                    i4++;
                                    if (xv1.a(((h81) obj2).a.getUrl(), streamSource.getUrl())) {
                                        i = iF;
                                    }
                                } else {
                                    if (num.intValue() > 0) {
                                    }
                                    if (num2 != null) {
                                        quality = streamSource.getQuality();
                                    } else {
                                        quality = streamSource.getQuality();
                                    }
                                    i = iF;
                                    h81 h81Var8 = new h81(StreamSource.copy$default(streamSource, null, null, quality, null, null, null, 0, 123, null), i, SystemClock.elapsedRealtime() - playerActivity.k1, -1);
                                    arrayList.add(h81Var8);
                                    playerActivity.Q2(h81Var8, i8, l3.l0);
                                    streamSource.getProvider();
                                }
                            }
                        }
                        if (playerActivity.f5 == 0) {
                            playerActivity.f5 = SystemClock.elapsedRealtime();
                        }
                        a63Var = playerActivity.G0;
                        if (a63Var != null) {
                            a63Var.invoke();
                        }
                        if (i >= playerActivity.o1) {
                            z81 z81Var8 = z81.a;
                            if (z81.m(streamSource.getProvider())) {
                                playerActivity.x1();
                            } else {
                                playerActivity.t5();
                            }
                        } else {
                            playerActivity.t5();
                        }
                    }
                }
                return pu4Var4;
            default:
                StreamSource streamSource7 = (StreamSource) obj4;
                Object objCopy$default = tk0.R;
                int i10 = this.T;
                if (i10 == 0) {
                    o56.d(obj);
                    bt0 bt0VarA = l46.a((sk0) this.W, null, new p3(streamSource7, z3 ? 1 : 0, i5), 3);
                    z81 z81Var9 = z81.a;
                    this.W = bt0VarA;
                    this.T = 1;
                    objG4 = l46.g(jw0.b, new y81(0, null, streamSource7), this);
                    at0Var = bt0VarA;
                    if (objG4 != objCopy$default) {
                    }
                    return objCopy$default;
                }
                if (i10 == 1) {
                    at0 at0Var3 = (at0) this.W;
                    o56.d(obj);
                    at0Var = at0Var3;
                    objG4 = obj;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iMin = this.S;
                    streamSource7 = (StreamSource) this.V;
                    at0 at0Var4 = (at0) this.W;
                    o56.d(obj);
                    objL = obj;
                    at0Var2 = at0Var4;
                }
                streamSource2 = streamSource7;
                num3 = (Integer) objL;
                if (num3 != null) {
                    iMin = Math.min(iMin, num3.intValue());
                }
                if (xv1.a(streamSource2.getProvider(), "CineX") && iMin > 1080) {
                    iMin = 1080;
                }
                num4 = new Integer(iMin);
                if (num4.intValue() <= 0) {
                    num4 = null;
                }
                if (num4 != null) {
                    string = num4.toString();
                } else {
                    string = null;
                }
                objCopy$default = StreamSource.copy$default(streamSource2, null, null, string, null, null, null, 0, 123, null);
                obj3 = at0Var2;
                if (objCopy$default == null) {
                    ((nx1) obj3).d(null);
                }
                return objCopy$default;
                Integer num5 = (Integer) objG4;
                if (num5 != null) {
                    int iMax = Math.max(num5.intValue(), i3);
                    this.W = at0Var;
                    this.V = streamSource7;
                    this.S = iMax;
                    this.T = 2;
                    objL = at0Var.L(this);
                    if (objL != objCopy$default) {
                        iMin = iMax;
                        at0Var2 = at0Var;
                        streamSource2 = streamSource7;
                        num3 = (Integer) objL;
                        if (num3 != null) {
                            iMin = Math.min(iMin, num3.intValue());
                        }
                        if (xv1.a(streamSource2.getProvider(), "CineX")) {
                            iMin = 1080;
                        }
                        num4 = new Integer(iMin);
                        if (num4.intValue() <= 0) {
                            num4 = null;
                        }
                        if (num4 != null) {
                            string = num4.toString();
                        } else {
                            string = null;
                        }
                        objCopy$default = StreamSource.copy$default(streamSource2, null, null, string, null, null, null, 0, 123, null);
                        obj3 = at0Var2;
                        if (objCopy$default == null) {
                            ((nx1) obj3).d(null);
                        }
                    }
                } else {
                    objCopy$default = null;
                    obj3 = at0Var;
                    if (objCopy$default == null) {
                        ((nx1) obj3).d(null);
                    }
                }
                return objCopy$default;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r60(int i, qj0 qj0Var, StreamSource streamSource) {
        super(2, qj0Var);
        this.X = streamSource;
        this.U = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r60(CategoryActivity categoryActivity, String str, int i, int i2, String str2, qj0 qj0Var) {
        super(2, qj0Var);
        this.V = categoryActivity;
        this.W = str;
        this.T = i;
        this.U = i2;
        this.X = str2;
    }
}
