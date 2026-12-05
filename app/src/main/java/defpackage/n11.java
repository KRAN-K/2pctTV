package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class n11 {
    public static final Object j = new Object();
    public static volatile n11 k;
    public final ReentrantReadWriteLock a;
    public final vg b;
    public volatile int c;
    public final Handler d;
    public final i11 e;
    public final m11 f;
    public final gl0 g;
    public final int h;
    public final oq0 i;

    public n11(tb1 tb1Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = 3;
        m11 m11Var = (m11) tb1Var.b;
        this.f = m11Var;
        int i = tb1Var.a;
        this.h = i;
        this.i = (oq0) tb1Var.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new vg(0);
        this.g = new gl0(5);
        i11 i11Var = new i11(this);
        this.e = i11Var;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.c = 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                m11Var.a(new h11(i11Var));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static n11 a() {
        n11 n11Var;
        synchronized (j) {
            n11Var = k;
            n26.f("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", n11Var != null);
        }
        return n11Var;
    }

    public final int b() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void c() {
        n26.f("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", this.h == 1);
        if (b() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.a.writeLock().unlock();
                return;
            }
            this.c = 0;
            this.a.writeLock().unlock();
            i11 i11Var = this.e;
            n11 n11Var = i11Var.a;
            try {
                n11Var.f.a(new h11(i11Var));
            } catch (Throwable th) {
                n11Var.d(th);
            }
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new ps(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:32:0x005d, B:35:0x0062, B:37:0x0066, B:39:0x0073, B:46:0x0092, B:48:0x009c, B:50:0x009f, B:52:0x00a2, B:54:0x00b2, B:55:0x00b5), top: B:92:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:32:0x005d, B:35:0x0062, B:37:0x0066, B:39:0x0073, B:46:0x0092, B:48:0x009c, B:50:0x009f, B:52:0x00a2, B:54:0x00b2, B:55:0x00b5), top: B:92:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:85:0x0108  */
    public final CharSequence e(CharSequence charSequence, int i, int i2) throws Throwable {
        Throwable th;
        CharSequence charSequence2;
        int i3;
        int i4;
        ot4[] ot4VarArr;
        int spanStart;
        n26.f("Not initialized yet", b() == 1);
        if (i < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        n26.a("start should be <= than end", i <= i2);
        wu4 wu4Var = null;
        if (charSequence == null) {
            return null;
        }
        n26.a("start should be < than charSequence length", i <= charSequence.length());
        n26.a("end should be < than charSequence length", i2 <= charSequence.length());
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        l65 l65Var = this.e.b;
        l65Var.getClass();
        boolean z = charSequence instanceof wx3;
        if (z) {
            ((wx3) charSequence).a();
        }
        if (z) {
            wu4Var = new wu4((Spannable) charSequence);
            if (wu4Var != null) {
                for (ot4 ot4Var : ot4VarArr) {
                    spanStart = wu4Var.S.getSpanStart(ot4Var);
                    int spanEnd = wu4Var.S.getSpanEnd(ot4Var);
                    if (spanStart != i2) {
                        wu4Var.removeSpan(ot4Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd, i2);
                }
            }
            i3 = i;
            i4 = i2;
            if (i3 != i4) {
                charSequence2 = charSequence;
                if (!z) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                if (!z) {
                    return charSequence2;
                }
            }
            ((wx3) charSequence2).b();
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    wu4Var = new wu4((Spannable) charSequence);
                } catch (Throwable th2) {
                    th = th2;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z) {
                        throw th;
                    }
                    ((wx3) charSequence2).b();
                    throw th;
                }
            } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i - 1, i2 + 1, ot4.class) <= i2) {
                wu4Var = new wu4();
                wu4Var.R = false;
                wu4Var.S = new SpannableString(charSequence);
            }
            if (wu4Var != null && (ot4VarArr = (ot4[]) wu4Var.S.getSpans(i, i2, ot4.class)) != null && ot4VarArr.length > 0) {
                while (i < r5) {
                    spanStart = wu4Var.S.getSpanStart(ot4Var);
                    int spanEnd2 = wu4Var.S.getSpanEnd(ot4Var);
                    if (spanStart != i2) {
                        wu4Var.removeSpan(ot4Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd2, i2);
                }
            }
            i3 = i;
            i4 = i2;
            if (i3 != i4 || i3 >= charSequence.length()) {
                charSequence2 = charSequence;
                if (!z) {
                    return charSequence2;
                }
            } else {
                try {
                    charSequence2 = charSequence;
                    try {
                        wu4 wu4Var2 = (wu4) l65Var.F(charSequence2, i3, i4, Integer.MAX_VALUE, false, new v06(7, wu4Var, (gl0) l65Var.S, false));
                        if (wu4Var2 != null) {
                            Spannable spannable = wu4Var2.S;
                            if (z) {
                                ((wx3) charSequence2).b();
                            }
                            return spannable;
                        }
                        if (!z) {
                            return charSequence2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        if (!z) {
                            throw th;
                        }
                        ((wx3) charSequence2).b();
                        throw th;
                    }
                } catch (Throwable th4) {
                    charSequence2 = charSequence;
                    th = th4;
                }
            }
            ((wx3) charSequence2).b();
            return charSequence2;
        } catch (Throwable th5) {
            th = th5;
            charSequence2 = charSequence;
        }
        if (!z) {
            throw th;
        }
        ((wx3) charSequence2).b();
        throw th;
    }

    public final void f(l11 l11Var) {
        n26.e(l11Var, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new ps(Arrays.asList(l11Var), this.c, (Throwable) null));
            } else {
                this.b.add(l11Var);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }
}
