package defpackage;

import android.animation.ValueAnimator;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import androidx.leanback.widget.GridLayoutManager;
import androidx.media3.ui.DefaultTimeBar;
import androidx.mediarouter.app.d;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.e;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class s4 implements Runnable {
    public final /* synthetic */ int R;
    public final Object S;

    public /* synthetic */ s4(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    public xt3 a() throws IOException {
        fw1 fw1Var = (fw1) this.S;
        xt3 xt3Var = new xt3();
        Cursor cursorM = fw1Var.a.m(new ka6("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
        while (cursorM.moveToNext()) {
            try {
                xt3Var.add(Integer.valueOf(cursorM.getInt(0)));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(cursorM, th);
                    throw th2;
                }
            }
        }
        cursorM.close();
        xt3 xt3VarA = cu3.a(xt3Var);
        if (xt3VarA.R.isEmpty()) {
            return xt3VarA;
        }
        if (((fw1) this.S).g == null) {
            throw new IllegalStateException("Required value was null.");
        }
        we1 we1Var = ((fw1) this.S).g;
        if (we1Var == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        we1Var.a();
        return xt3VarA;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x003a A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if (r1 == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004b, code lost:
    
        r4.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0052, code lost:
    
        defpackage.ej5.c("SequentialExecutor", "Exception while executing runnable " + r4, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.S     // Catch: java.lang.Throwable -> L4f
            ds3 r2 = (defpackage.ds3) r2     // Catch: java.lang.Throwable -> L4f
            java.util.ArrayDeque r2 = r2.R     // Catch: java.lang.Throwable -> L4f
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L4f
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.S     // Catch: java.lang.Throwable -> L20
            ds3 r0 = (defpackage.ds3) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.U     // Catch: java.lang.Throwable -> L20
            r5 = 4
            if (r4 != r5) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L44
        L18:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            goto L44
        L20:
            r0 = move-exception
            goto L69
        L22:
            long r6 = r0.V     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.V = r6     // Catch: java.lang.Throwable -> L20
            r0.U = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.S     // Catch: java.lang.Throwable -> L20
            ds3 r4 = (defpackage.ds3) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.R     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L45
            java.lang.Object r0 = r10.S     // Catch: java.lang.Throwable -> L20
            ds3 r0 = (defpackage.ds3) r0     // Catch: java.lang.Throwable -> L20
            r0.U = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L44
            goto L18
        L44:
            return
        L45:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L4f
            r1 = r1 | r2
            r4.run()     // Catch: java.lang.Throwable -> L4f java.lang.RuntimeException -> L51
            goto L2
        L4f:
            r0 = move-exception
            goto L6b
        L51:
            r2 = move-exception
            java.lang.String r3 = "SequentialExecutor"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4f
            r5.<init>()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r6 = "Exception while executing runnable "
            r5.append(r6)     // Catch: java.lang.Throwable -> L4f
            r5.append(r4)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L4f
            defpackage.ej5.c(r3, r4, r2)     // Catch: java.lang.Throwable -> L4f
            goto L2
        L69:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L4f
        L6b:
            if (r1 == 0) goto L74
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L74:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4.b():void");
    }

    /* JADX INFO: Infinite loop detected, blocks: 8, insns: 0 */
    /* JADX WARN: Code duplicated, block: B:176:0x02fb  */
    @Override // java.lang.Runnable
    public final void run() {
        View viewS;
        Set setA;
        Object obj;
        f94 f94VarC;
        long jNanoTime;
        int i = 3;
        switch (this.R) {
            case 0:
                r74 r74Var = (r74) this.S;
                r74Var.getClass();
                while (true) {
                    try {
                        r74Var.C((t4) ((ReferenceQueue) r74Var.U).remove());
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                break;
            case 1:
                v7 v7Var = (v7) this.S;
                if (v7Var.H) {
                    return;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                long jE = v7Var.L - q46.e(jUptimeMillis - v7Var.M, 0L, 400L);
                v7Var.L = jE;
                v7Var.M = jUptimeMillis;
                if (jE <= 0) {
                    v7Var.d(true);
                    return;
                } else {
                    v7Var.O.postDelayed(this, 250L);
                    return;
                }
            case 2:
                r42 r42Var = (r42) this.S;
                dz0 dz0Var = r42Var.T;
                bl blVar = r42Var.R;
                if (r42Var.f0) {
                    if (r42Var.d0) {
                        r42Var.d0 = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        blVar.e = jCurrentAnimationTimeMillis;
                        blVar.g = -1L;
                        blVar.f = jCurrentAnimationTimeMillis;
                        blVar.h = 0.5f;
                    }
                    if ((blVar.g > 0 && AnimationUtils.currentAnimationTimeMillis() > blVar.g + ((long) blVar.i)) || !r42Var.e()) {
                        r42Var.f0 = false;
                        return;
                    }
                    if (r42Var.e0) {
                        r42Var.e0 = false;
                        long jUptimeMillis2 = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
                        dz0Var.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (blVar.f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = blVar.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - blVar.f;
                    blVar.f = jCurrentAnimationTimeMillis2;
                    r42Var.h0.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * blVar.d));
                    WeakHashMap weakHashMap = zz4.a;
                    dz0Var.postOnAnimation(this);
                    return;
                }
                return;
            case 3:
                cv cvVar = (cv) this.S;
                cvVar.c = false;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) cvVar.e;
                e05 e05Var = bottomSheetBehavior.D0;
                if (e05Var != null && e05Var.g()) {
                    cvVar.b(cvVar.b);
                    return;
                } else {
                    if (bottomSheetBehavior.C0 == 2) {
                        bottomSheetBehavior.L(cvVar.b);
                        return;
                    }
                    return;
                }
            case 4:
                BrowseActivity browseActivity = (BrowseActivity) this.S;
                if (!browseActivity.G0 && !browseActivity.isFinishing() && !browseActivity.isDestroyed()) {
                    x4 x4Var = browseActivity.q0;
                    if (x4Var == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    e layoutManager = x4Var.h.getLayoutManager();
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    if (linearLayoutManager == null) {
                        browseActivity.a0(1, false);
                    } else if (linearLayoutManager.c1() == 0 && (viewS = linearLayoutManager.s(0)) != null && viewS.getHeight() > 0) {
                        Rect rect = new Rect();
                        if (viewS.getGlobalVisibleRect(rect) && rect.height() * 2 >= viewS.getHeight()) {
                            browseActivity.a0(1, false);
                        }
                    }
                }
                browseActivity.F0.postDelayed(this, browseActivity.E0);
                return;
            case 5:
                bs0 bs0Var = (bs0) this.S;
                bs0Var.b.endViewTransition(bs0Var.c);
                bs0Var.d.d();
                return;
            case 6:
                dv0 dv0Var = (dv0) this.S;
                dv0Var.M0.onDismiss(dv0Var.U0);
                return;
            case 7:
                dz0 dz0Var2 = (dz0) this.S;
                dz0Var2.f0 = null;
                dz0Var2.drawableStateChanged();
                return;
            case 8:
                d91 d91Var = (d91) this.S;
                ValueAnimator valueAnimator = d91Var.z;
                int i2 = d91Var.A;
                if (i2 == 1) {
                    valueAnimator.cancel();
                } else if (i2 != 2) {
                    return;
                }
                d91Var.A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                return;
            case 9:
                ((ud1) this.S).y(true);
                return;
            case 10:
                ((s42) this.S).cancel(true);
                return;
            case 11:
                ((GridLayoutManager) this.S).C0();
                return;
            case 12:
                xj1.a((f40) this.S);
                return;
            case 13:
                ah2 ah2Var = (ah2) this.S;
                if (((yj1) ah2Var.T).R.getAndSet(null) != null) {
                    ((Handler) ah2Var.R).removeCallbacks((yj1) ah2Var.T);
                    return;
                }
                return;
            case 14:
                ReentrantReadWriteLock.ReadLock lock = ((fw1) this.S).a.h.readLock();
                xv1.e(lock, "readWriteLock.readLock()");
                lock.lock();
                try {
                    try {
                        if (((fw1) this.S).a() && ((fw1) this.S).e.compareAndSet(true, false) && !((fw1) this.S).a.h().x().r()) {
                            qe1 qe1VarX = ((fw1) this.S).a.h().x();
                            qe1VarX.d();
                            try {
                                setA = a();
                                qe1VarX.G();
                                qe1VarX.k();
                                lock.unlock();
                                if (setA.isEmpty()) {
                                    return;
                                }
                                fw1 fw1Var = (fw1) this.S;
                                synchronized (fw1Var.i) {
                                    Iterator it = fw1Var.i.iterator();
                                    while (true) {
                                        co3 co3Var = (co3) it;
                                        if (co3Var.hasNext()) {
                                            ((ew1) ((Map.Entry) co3Var.next()).getValue()).a(setA);
                                        }
                                    }
                                }
                                return;
                            } catch (Throwable th) {
                                qe1VarX.k();
                                throw th;
                            }
                        }
                        lock.unlock();
                        return;
                    } catch (SQLiteException e) {
                        Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                        setA = n21.R;
                    } catch (IllegalStateException e2) {
                        Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
                        setA = n21.R;
                    }
                } catch (Throwable th2) {
                    lock.unlock();
                    throw th2;
                }
                break;
            case 15:
                c42 c42Var = (c42) this.S;
                c42Var.S = null;
                c42Var.R = null;
                return;
            case 16:
                synchronized (((k52) this.S).a) {
                    obj = ((k52) this.S).f;
                    ((k52) this.S).f = k52.k;
                    break;
                }
                ((k52) this.S).h(obj);
                return;
            case 17:
                ((y52) this.S).b();
                return;
            case 18:
                d dVar = (d) this.S;
                dVar.k(true);
                dVar.v0.requestLayout();
                dVar.v0.getViewTreeObserver().addOnGlobalLayoutListener(new oe(dVar, i));
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                d dVar2 = ((le2) this.S).b;
                if (dVar2.D0 != null) {
                    dVar2.D0 = null;
                    if (dVar2.T0) {
                        dVar2.r(dVar2.U0);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                ((qf2) this.S).l();
                return;
            case 21:
                ((pr0) this.S).e();
                return;
            case 22:
                nk3 nk3Var = (nk3) this.S;
                nk3Var.T.d(nk3Var);
                return;
            case 23:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.S;
                if (searchView$SearchAutoComplete.W) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.W = false;
                    return;
                }
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                try {
                    b();
                    return;
                } catch (Error e3) {
                    synchronized (((ds3) this.S).R) {
                        ((ds3) this.S).U = 1;
                        throw e3;
                    }
                }
            case 25:
                ((StaggeredGridLayoutManager) this.S).S0();
                return;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                b34 b34Var = (b34) this.S;
                if (b34Var.g) {
                    b34Var.g();
                    b34Var.f.postDelayed(this, 80L);
                    return;
                }
                return;
            case 27:
                break;
            case 28:
                CheckableImageButton checkableImageButton = ((TextInputLayout) this.S).T.a0;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                return;
            default:
                ((Toolbar) this.S).v();
                return;
        }
        while (true) {
            m94 m94Var = (m94) this.S;
            synchronized (m94Var) {
                f94VarC = m94Var.c();
            }
            if (f94VarC == null) {
                return;
            }
            l94 l94Var = f94VarC.c;
            xv1.c(l94Var);
            m94 m94Var2 = (m94) this.S;
            boolean zIsLoggable = m94.j.isLoggable(Level.FINE);
            if (zIsLoggable) {
                jNanoTime = System.nanoTime();
                m86.a(f94VarC, l94Var, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                m94.a(m94Var2, f94VarC);
                if (zIsLoggable) {
                    m86.a(f94VarC, l94Var, "finished run in ".concat(m86.c(System.nanoTime() - jNanoTime)));
                }
            } catch (Throwable th3) {
                try {
                    ((ThreadPoolExecutor) m94Var2.a.S).execute(this);
                    throw th3;
                } catch (Throwable th4) {
                    if (zIsLoggable) {
                        m86.a(f94VarC, l94Var, "failed a run in ".concat(m86.c(System.nanoTime() - jNanoTime)));
                    }
                    throw th4;
                }
            }
        }
    }
}
