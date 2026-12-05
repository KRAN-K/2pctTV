package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.media.MediaCodec;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.work.impl.WorkDatabase_Impl;
import java.lang.reflect.Type;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import org.clipbox.player.R;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class k65 implements qa2, oz, lm1, y71, fg1, cf5 {
    public final /* synthetic */ int R;
    public Object S;
    public Object T;

    public /* synthetic */ k65(int i, char c) {
        this.R = i;
    }

    public void A(int i) {
        int[] iArr = (int[]) this.S;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i, 10) + 1];
            this.S = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i >= iArr.length) {
            int length = iArr.length;
            while (length <= i) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.S = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.S;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public View B(int i, int i2, int i3, int i4) {
        fz3 fz3Var = (fz3) this.T;
        hz4 hz4Var = (hz4) this.S;
        int iQ = hz4Var.q();
        int iW = hz4Var.w();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewJ = hz4Var.J(i);
            int iM = hz4Var.m(viewJ);
            int iN = hz4Var.N(viewJ);
            fz3Var.b = iQ;
            fz3Var.c = iW;
            fz3Var.d = iM;
            fz3Var.e = iN;
            if (i3 != 0) {
                fz3Var.a = i3;
                if (fz3Var.a()) {
                    return viewJ;
                }
            }
            if (i4 != 0) {
                fz3Var.a = i4;
                if (fz3Var.a()) {
                    view = viewJ;
                }
            }
            i += i5;
        }
        return view;
    }

    public String C(h02 h02Var) {
        String str;
        synchronized (((u00) this.S)) {
            str = (String) ((u00) this.S).a(h02Var);
        }
        if (str == null) {
            ho3 ho3Var = (ho3) ((l65) this.T).c();
            try {
                h02Var.b(ho3Var.R);
                byte[] bArrDigest = ho3Var.R.digest();
                char[] cArr = jw4.b;
                synchronized (cArr) {
                    for (int i = 0; i < bArrDigest.length; i++) {
                        byte b = bArrDigest[i];
                        int i2 = i * 2;
                        char[] cArr2 = jw4.a;
                        cArr[i2] = cArr2[(b & 255) >>> 4];
                        cArr[i2 + 1] = cArr2[b & 15];
                    }
                    str = new String(cArr);
                }
                ((l65) this.T).a(ho3Var);
            } catch (Throwable th) {
                ((l65) this.T).a(ho3Var);
                throw th;
            }
        }
        synchronized (((u00) this.S)) {
            ((u00) this.S).f(h02Var, str);
        }
        return str;
    }

    public boolean D(View view) {
        fz3 fz3Var = (fz3) this.T;
        hz4 hz4Var = (hz4) this.S;
        int iQ = hz4Var.q();
        int iW = hz4Var.w();
        int iM = hz4Var.m(view);
        int iN = hz4Var.N(view);
        fz3Var.b = iQ;
        fz3Var.c = iW;
        fz3Var.d = iM;
        fz3Var.e = iN;
        fz3Var.a = 24579;
        return fz3Var.a();
    }

    public void E(int i, int i2) {
        int[] iArr = (int[]) this.S;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        A(i3);
        int[] iArr2 = (int[]) this.S;
        System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
        Arrays.fill((int[]) this.S, i, i3, -1);
        ArrayList arrayList = (ArrayList) this.T;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            pz3 pz3Var = (pz3) ((ArrayList) this.T).get(size);
            int i4 = pz3Var.R;
            if (i4 >= i) {
                pz3Var.R = i4 + i2;
            }
        }
    }

    public void F(int i, int i2) {
        int[] iArr = (int[]) this.S;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        A(i3);
        int[] iArr2 = (int[]) this.S;
        System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
        int[] iArr3 = (int[]) this.S;
        Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.T;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            pz3 pz3Var = (pz3) ((ArrayList) this.T).get(size);
            int i4 = pz3Var.R;
            if (i4 >= i) {
                if (i4 < i3) {
                    ((ArrayList) this.T).remove(size);
                } else {
                    pz3Var.R = i4 - i2;
                }
            }
        }
    }

    public void G(String str) {
        vv0 vv0Var;
        synchronized (this) {
            try {
                Object obj = ((HashMap) this.S).get(str);
                j26.c(obj, "Argument must not be null");
                vv0Var = (vv0) obj;
                int i = vv0Var.b;
                if (i < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + vv0Var.b);
                }
                int i2 = i - 1;
                vv0Var.b = i2;
                if (i2 == 0) {
                    vv0 vv0Var2 = (vv0) ((HashMap) this.S).remove(str);
                    if (!vv0Var2.equals(vv0Var)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + vv0Var + ", but actually removed: " + vv0Var2 + ", safeKey: " + str);
                    }
                    m35 m35Var = (m35) this.T;
                    synchronized (((ArrayDeque) m35Var.S)) {
                        try {
                            if (((ArrayDeque) m35Var.S).size() < 10) {
                                ((ArrayDeque) m35Var.S).offer(vv0Var2);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        vv0Var.a.unlock();
    }

    public gi6 H(va5 va5Var) throws GeneralSecurityException {
        iv3 iv3Var = (iv3) this.S;
        try {
            cs csVarE = iv3Var.e();
            qa5 qa5VarB1 = csVarE.b1(va5Var);
            csVarE.d1(qa5VarB1);
            qa5 qa5VarA1 = csVarE.a1(qa5VarB1);
            fi6 fi6VarM = gi6.m();
            String strH = iv3Var.h();
            if (fi6VarM.T) {
                fi6VarM.h();
                fi6VarM.T = false;
            }
            gi6.r((gi6) fi6VarM.S, strH);
            ua5 ua5VarA = qa5VarA1.a();
            if (fi6VarM.T) {
                fi6VarM.h();
                fi6VarM.T = false;
            }
            ((gi6) fi6VarM.S).zzf = ua5VarA;
            int iF = iv3Var.f();
            if (fi6VarM.T) {
                fi6VarM.h();
                fi6VarM.T = false;
            }
            gi6.t((gi6) fi6VarM.S, iF);
            return (gi6) fi6VarM.e();
        } catch (tb5 e) {
            throw new GeneralSecurityException("Unexpected proto", e);
        }
    }

    @Override // defpackage.cf5
    public void a(String str, long j, long j2, long j3) {
        cf5 cf5Var = (cf5) this.S;
        if (cf5Var != null) {
            cf5Var.a(str, j, j2, j3);
        }
    }

    @Override // defpackage.fg1
    public void b(Throwable th) {
        n26.f("Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th, th instanceof p54);
        ((si0) this.S).accept(new sm(1, (Surface) this.T));
    }

    public void c(Object obj, String str) {
        ((ArrayList) this.S).add(sc0.f(str, "=", String.valueOf(obj)));
    }

    public void d() {
        ah2 ah2Var = (ah2) this.S;
        if (ah2Var != null) {
            ((AtomicBoolean) ah2Var.S).set(true);
            ((ScheduledFuture) ah2Var.R).cancel(true);
        }
        this.S = null;
    }

    @Override // defpackage.oz
    public Type e() {
        return (Type) this.S;
    }

    @Override // defpackage.oz
    public Object f(st2 st2Var) {
        Executor executor = (Executor) this.T;
        return executor == null ? st2Var : new qp0(executor, st2Var);
    }

    @Override // defpackage.lm1
    public ox2 g(hm1 hm1Var, dm1 dm1Var) {
        return new t65(8, ((lm1) this.S).g(hm1Var, dm1Var), (List) this.T, false);
    }

    @Override // defpackage.fd3
    public Object get() {
        return new al2((Context) ((le0) this.S).R, (ah2) ((m35) this.T).get());
    }

    @Override // defpackage.cf5
    public void h(String str, long j, int i, Object obj, long j2, long j3) {
        int i2;
        xe5 xe5Var = (xe5) this.T;
        if (((cf5) this.S) != null) {
            if (i == 2001) {
                xe5Var.a.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", Integer.valueOf(xe5Var.i));
                Iterator it = ((sj3) xe5Var.h.S).i.iterator();
                while (it.hasNext()) {
                    ((rj3) it.next()).n();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((cf5) this.S).h(str, j, i2, obj, j2, j3);
        }
    }

    public void i() {
        int[] iArr = (int[]) this.S;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.T = null;
    }

    @Override // defpackage.qa2
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public rh k(pa2 pa2Var) throws Exception {
        MediaCodec mediaCodecCreateByCodecName;
        ua2 qd1Var;
        int i;
        String str = pa2Var.a.a;
        rh rhVar = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                mc1 mc1Var = pa2Var.c;
                int i2 = lw4.a;
                if (i2 >= 34 && (i2 >= 35 || nl2.m(mc1Var.m))) {
                    qd1Var = new qd1(mediaCodecCreateByCodecName, 29);
                    i = 4;
                } else {
                    qd1Var = new uh(mediaCodecCreateByCodecName, (HandlerThread) ((qh) this.T).get());
                    i = 0;
                }
                rh rhVar2 = new rh(mediaCodecCreateByCodecName, (HandlerThread) ((qh) this.S).get(), qd1Var);
                try {
                    Trace.endSection();
                    rh.b(rhVar2, pa2Var.b, pa2Var.d, pa2Var.e, i);
                    return rhVar2;
                } catch (Exception e) {
                    e = e;
                    rhVar = rhVar2;
                    if (rhVar != null) {
                        rhVar.release();
                    } else if (mediaCodecCreateByCodecName != null) {
                        mediaCodecCreateByCodecName.release();
                    }
                    throw e;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            mediaCodecCreateByCodecName = null;
        }
    }

    public void l(boolean z) {
        ed1 ed1Var = ((ud1) this.T).w;
        if (ed1Var != null) {
            ed1Var.j().m.l(true);
        }
        for (kd1 kd1Var : (CopyOnWriteArrayList) this.S) {
            if (z) {
                kd1Var.getClass();
            } else {
                b11 b11Var = kd1Var.a;
            }
        }
    }

    public void m(boolean z) {
        ud1 ud1Var = (ud1) this.T;
        zc zcVar = ud1Var.u.S;
        ed1 ed1Var = ud1Var.w;
        if (ed1Var != null) {
            ed1Var.j().m.m(true);
        }
        for (kd1 kd1Var : (CopyOnWriteArrayList) this.S) {
            if (z) {
                kd1Var.getClass();
            } else {
                b11 b11Var = kd1Var.a;
            }
        }
    }

    public void n(boolean z) {
        ed1 ed1Var = ((ud1) this.T).w;
        if (ed1Var != null) {
            ed1Var.j().m.n(true);
        }
        for (kd1 kd1Var : (CopyOnWriteArrayList) this.S) {
            if (z) {
                kd1Var.getClass();
            } else {
                b11 b11Var = kd1Var.a;
            }
        }
    }

    public void o(boolean z) {
        ed1 ed1Var = ((ud1) this.T).w;
        if (ed1Var != null) {
            ed1Var.j().m.o(true);
        }
        for (kd1 kd1Var : (CopyOnWriteArrayList) this.S) {
            if (z) {
                kd1Var.getClass();
            } else {
                b11 b11Var = kd1Var.a;
            }
        }
    }

    @Override // defpackage.fg1
    public void onSuccess(Object obj) {
        ((si0) this.S).accept(new sm(0, (Surface) this.T));
    }

    public void p(boolean z) {
        ed1 ed1Var = ((ud1) this.T).w;
        if (ed1Var != null) {
            ed1Var.j().m.p(true);
        }
        for (kd1 kd1Var : (CopyOnWriteArrayList) this.S) {
            if (z) {
                kd1Var.getClass();
            } else {
                b11 b11Var = kd1Var.a;
            }
        }
    }

    public void q(boolean z) {
        ed1 ed1Var = ((ud1) this.T).w;
        if (ed1Var != null) {
            ed1Var.j().m.q(true);
        }
        for (kd1 kd1Var : (CopyOnWriteArrayList) this.S) {
            if (z) {
                kd1Var.getClass();
            } else {
                b11 b11Var = kd1Var.a;
            }
        }
    }

    public void r(boolean z) {
        ud1 ud1Var = (ud1) this.T;
        zc zcVar = ud1Var.u.S;
        ed1 ed1Var = ud1Var.w;
        if (ed1Var != null) {
            ed1Var.j().m.r(true);
        }
        for (kd1 kd1Var : (CopyOnWriteArrayList) this.S) {
            if (z) {
                kd1Var.getClass();
            } else {
                b11 b11Var = kd1Var.a;
            }
        }
    }

    public void s(boolean z) {
        ed1 ed1Var = ((ud1) this.T).w;
        if (ed1Var != null) {
            ed1Var.j().m.s(true);
        }
        for (kd1 kd1Var : (CopyOnWriteArrayList) this.S) {
            if (z) {
                kd1Var.getClass();
            } else {
                b11 b11Var = kd1Var.a;
            }
        }
    }

    @Override // defpackage.lm1
    public ox2 t() {
        return new t65(8, ((lm1) this.S).t(), (List) this.T, false);
    }

    public String toString() {
        switch (this.R) {
            case 12:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.T.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.S;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(ed1 ed1Var, boolean z) {
        ed1 ed1Var2 = ((ud1) this.T).w;
        if (ed1Var2 != null) {
            ed1Var2.j().m.u(ed1Var, true);
        }
        for (kd1 kd1Var : (CopyOnWriteArrayList) this.S) {
            if (z) {
                kd1Var.getClass();
            } else {
                PlayerActivity playerActivity = (PlayerActivity) kd1Var.a.S;
                xv1.f(ed1Var, "f");
                if (ed1Var instanceof de2) {
                    try {
                        Dialog dialog = ((de2) ed1Var).U0;
                        if (dialog != null) {
                            View viewFindViewById = dialog.findViewById(R.id.mr_chooser_list);
                            ViewParent parent = viewFindViewById != null ? viewFindViewById.getParent() : null;
                            LinearLayout linearLayout = parent instanceof LinearLayout ? (LinearLayout) parent : null;
                            if (linearLayout != null && linearLayout.findViewWithTag("castVpnWarn") == null) {
                                float f = playerActivity.getResources().getDisplayMetrics().density;
                                TextView textView = new TextView(dialog.getContext());
                                textView.setTag("castVpnWarn");
                                textView.setText(playerActivity.getString(R.string.cast_vpn_warning));
                                textView.setTextSize(12.0f);
                                textView.setTextColor(-6381922);
                                int i = (int) (16 * f);
                                textView.setPadding(i, (int) (10 * f), i, (int) (14 * f));
                                linearLayout.addView(textView);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public void v(boolean z) {
        ed1 ed1Var = ((ud1) this.T).w;
        if (ed1Var != null) {
            ed1Var.j().m.v(true);
        }
        for (kd1 kd1Var : (CopyOnWriteArrayList) this.S) {
            if (z) {
                kd1Var.getClass();
            } else {
                b11 b11Var = kd1Var.a;
            }
        }
    }

    public void w(boolean z) {
        ed1 ed1Var = ((ud1) this.T).w;
        if (ed1Var != null) {
            ed1Var.j().m.w(true);
        }
        for (kd1 kd1Var : (CopyOnWriteArrayList) this.S) {
            if (z) {
                kd1Var.getClass();
            } else {
                b11 b11Var = kd1Var.a;
            }
        }
    }

    public void x(boolean z) {
        ed1 ed1Var = ((ud1) this.T).w;
        if (ed1Var != null) {
            ed1Var.j().m.x(true);
        }
        for (kd1 kd1Var : (CopyOnWriteArrayList) this.S) {
            if (z) {
                kd1Var.getClass();
            } else {
                b11 b11Var = kd1Var.a;
            }
        }
    }

    public void y(boolean z) {
        ed1 ed1Var = ((ud1) this.T).w;
        if (ed1Var != null) {
            ed1Var.j().m.y(true);
        }
        for (kd1 kd1Var : (CopyOnWriteArrayList) this.S) {
            if (z) {
                kd1Var.getClass();
            } else {
                b11 b11Var = kd1Var.a;
            }
        }
    }

    public void z(boolean z) {
        ed1 ed1Var = ((ud1) this.T).w;
        if (ed1Var != null) {
            ed1Var.j().m.z(true);
        }
        for (kd1 kd1Var : (CopyOnWriteArrayList) this.S) {
            if (z) {
                kd1Var.getClass();
            } else {
                b11 b11Var = kd1Var.a;
            }
        }
    }

    public /* synthetic */ k65(int i, Object obj, Object obj2, boolean z) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    public /* synthetic */ k65(Object obj, Object obj2, int i) {
        this.R = i;
        this.T = obj;
        this.S = obj2;
    }

    public k65(iv3 iv3Var, Class cls) {
        this.R = 20;
        if (!((Map) iv3Var.b).keySet().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException(sc0.g("Given internalKeyMananger ", iv3Var.toString(), " does not support primitive class ", cls.getName()));
        }
        this.S = iv3Var;
        this.T = cls;
    }

    public /* synthetic */ k65(Object obj) {
        this.R = 12;
        this.T = obj;
        this.S = new ArrayList();
    }

    public k65(int i, byte b) {
        this.R = i;
        switch (i) {
            case 14:
                this.S = new u00(1000L);
                this.T = uh5.b(10, new hl0(26));
                break;
            case 18:
                List list = Collections.EMPTY_LIST;
                this.S = list;
                this.T = list;
                break;
            default:
                this.S = new HashMap();
                this.T = new m35(25);
                break;
        }
    }

    public k65(WorkDatabase_Impl workDatabase_Impl) {
        this.R = 0;
        this.S = workDatabase_Impl;
        this.T = new qt0(workDatabase_Impl, 3);
    }

    public k65(LinearLayout linearLayout, TextView textView, ImageView imageView, TextView textView2, TextView textView3, TextView textView4) {
        this.R = 10;
        this.S = linearLayout;
        this.T = textView;
    }

    public k65(ud1 ud1Var) {
        this.R = 9;
        this.S = new CopyOnWriteArrayList();
        this.T = ud1Var;
    }

    public k65(int i) {
        this.R = 2;
        qh qhVar = new qh(i, 0);
        qh qhVar2 = new qh(i, 1);
        this.S = qhVar;
        this.T = qhVar2;
    }

    public k65(hz4 hz4Var) {
        this.R = 17;
        this.S = hz4Var;
        fz3 fz3Var = new fz3();
        fz3Var.a = 0;
        this.T = fz3Var;
    }

    public k65(x00 x00Var) {
        this.R = 4;
        this.T = x00Var;
        this.S = null;
    }
}
