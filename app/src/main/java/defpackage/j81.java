package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.clipbox.player.scraper.StreamSource;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class j81 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ StreamSource T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j81(int i, qj0 qj0Var, StreamSource streamSource) {
        super(2, qj0Var);
        this.R = i;
        this.T = streamSource;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                j81 j81Var = new j81(0, qj0Var, this.T);
                j81Var.S = obj;
                return j81Var;
            default:
                j81 j81Var2 = new j81(1, qj0Var, this.T);
                j81Var2.S = obj;
                return j81Var2;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((j81) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objA2;
        int i = this.R;
        Integer num = null;
        StreamSource streamSource = this.T;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                try {
                    ck3 ck3Var = new ck3();
                    ck3Var.h(streamSource.getUrl());
                    for (Map.Entry<String, String> entry : streamSource.getHeaders().entrySet()) {
                        ck3Var.d(entry.getKey(), entry.getValue());
                    }
                    dk3 dk3VarB = ck3Var.b();
                    ConcurrentHashMap concurrentHashMap = v04.a;
                    gg3 gg3VarB = v04.c().b(dk3VarB);
                    gg3VarB.U.g(4L, TimeUnit.SECONDS);
                    ul3 ul3VarG = gg3VarB.g();
                    try {
                        objA = ul3VarG.f() ? v04.f(ul3VarG.X) : null;
                        ul3VarG.close();
                        break;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            s66.a(ul3VarG, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    objA = o56.a(th3);
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                String str = (String) objA;
                if (str != null) {
                    int i2 = 0;
                    if (c24.w(str, "#EXT-X-STREAM-INF", false)) {
                        z81 z81Var = z81.a;
                        ArrayList arrayListY = z81.y(str, streamSource.getUrl());
                        if (!arrayListY.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            int size = arrayListY.size();
                            while (i2 < size) {
                                Object obj2 = arrayListY.get(i2);
                                i2++;
                                z81 z81Var2 = z81.a;
                                if (z81.z((i81) obj2)) {
                                    arrayList.add(obj2);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                arrayListY = arrayList;
                            }
                            Iterator it = arrayListY.iterator();
                            if (!it.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            i81 i81Var = (i81) it.next();
                            z81 z81Var3 = z81.a;
                            num = new Integer(z81.F(i81Var.b));
                            while (it.hasNext()) {
                                i81 i81Var2 = (i81) it.next();
                                z81 z81Var4 = z81.a;
                                Integer num2 = new Integer(z81.F(i81Var2.b));
                                if (num.compareTo(num2) < 0) {
                                    num = num2;
                                }
                            }
                        }
                    }
                }
                return num;
            default:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                try {
                    objA2 = d14.a(streamSource);
                    break;
                } catch (Throwable th4) {
                    objA2 = o56.a(th4);
                }
                if (objA2 instanceof dm3) {
                    return null;
                }
                return objA2;
        }
    }
}
