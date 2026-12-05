package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.ui.SubtitleView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class b34 {
    public static final mi3 k = new mi3("(\\d{1,2}):(\\d{2}):(\\d{2})[.,](\\d{2,3})");
    public static final mi3 l = new mi3("([\\d:.,]+)\\s*-->\\s*([\\d:.,]+)");
    public static final mi3 m = new mi3("\\{[^}]*\\}");
    public static final mi3 n = new mi3("<[^>]+>");
    public final SubtitleView a;
    public final f23 b;
    public volatile long d;
    public boolean g;
    public long i;
    public volatile Object c = j21.R;
    public volatile double e = 1.0d;
    public final Handler f = new Handler(Looper.getMainLooper());
    public long h = -1;
    public final s4 j = new s4(this, 26);

    public b34(SubtitleView subtitleView, f23 f23Var) {
        this.a = subtitleView;
        this.b = f23Var;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Iterable, java.lang.Object] */
    public final ArrayList a() {
        ?? r0 = this.c;
        ArrayList arrayList = new ArrayList(kc0.B(r0, 10));
        Iterator it = r0.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((a34) it.next()).a));
        }
        return arrayList;
    }

    public final void b() {
        j21 j21Var = j21.R;
        this.c = j21Var;
        this.g = false;
        this.f.removeCallbacks(this.j);
        this.h = -1L;
        this.i = 0L;
        this.a.setCues(j21Var);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Iterable, java.lang.Object] */
    public final ArrayList c() {
        ?? r0 = this.c;
        ArrayList arrayList = new ArrayList(kc0.B(r0, 10));
        for (a34 a34Var : r0) {
            arrayList.add(a34.a(a34Var, (long) ((a34Var.a * this.e) + this.d), (long) ((a34Var.b * this.e) + this.d), null, 4));
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Iterable, java.lang.Object] */
    public final ArrayList d() {
        int i;
        ?? r0 = this.c;
        ArrayList arrayList = new ArrayList();
        Iterator it = r0.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String strE = c34.a.e(((a34) next).c, " ");
            while (i < strE.length()) {
                if (Character.isLetter(strE.charAt(i))) {
                    arrayList.add(next);
                    break;
                }
                i++;
            }
        }
        ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a34 a34Var = (a34) obj;
            arrayList2.add(new qw2(Long.valueOf((long) ((a34Var.a * this.e) + this.d)), Long.valueOf((long) ((a34Var.b * this.e) + this.d))));
        }
        return arrayList2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Iterable, java.lang.Object] */
    public final ArrayList e() {
        ?? r0 = this.c;
        ArrayList arrayList = new ArrayList(kc0.B(r0, 10));
        Iterator it = r0.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf((long) ((((a34) it.next()).a * this.e) + this.d)));
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Collection] */
    public final boolean f() {
        return !this.c.isEmpty();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    public final void g() {
        List<fl0> list;
        ?? r1 = this.c;
        if (r1.isEmpty()) {
            return;
        }
        long jLongValue = (long) ((((Number) this.b.invoke()).longValue() - this.d) / this.e);
        int size = r1.size() - 1;
        int size2 = r1.size();
        int i = 0;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            if (((a34) r1.get(i3)).b >= jLongValue) {
                size = i3 - 1;
                size2 = i3;
            } else {
                i2 = i3 + 1;
            }
        }
        int i4 = -1;
        int i5 = 0;
        long j = 0;
        while (size2 < r1.size() && ((a34) r1.get(size2)).a <= jLongValue) {
            if (((a34) r1.get(size2)).b >= jLongValue && !c24.J(((a34) r1.get(size2)).c)) {
                if (i4 < 0) {
                    i4 = size2;
                }
                i5++;
                j = (j * ((long) 100003)) + ((long) (size2 + 1));
            }
            size2++;
        }
        long j2 = i5 != 0 ? j : 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = j2 != this.h;
        boolean z2 = i5 > 0 && jElapsedRealtime - this.i >= 1000;
        if (z || z2) {
            if (i5 == 0) {
                list = j21.R;
            } else {
                ArrayList arrayList = new ArrayList(i5);
                while (i4 < r1.size() && i < i5) {
                    if (((a34) r1.get(i4)).a <= jLongValue && ((a34) r1.get(i4)).b >= jLongValue && !c24.J(((a34) r1.get(i4)).c)) {
                        arrayList.add(new fl0(((a34) r1.get(i4)).c, null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f));
                        i++;
                    }
                    i4++;
                }
                list = arrayList;
            }
            this.h = j2;
            this.i = jElapsedRealtime;
            this.a.setCues(list);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    public final void h(ArrayList arrayList) {
        ?? r0 = this.c;
        if (arrayList.size() != r0.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(kc0.B(r0, 10));
        int i = 0;
        for (Object obj : r0) {
            int i2 = i + 1;
            if (i < 0) {
                jc0.A();
                throw null;
            }
            arrayList2.add(a34.a((a34) obj, 0L, 0L, (CharSequence) arrayList.get(i), 3));
            i = i2;
        }
        this.c = arrayList2;
        this.h = -1L;
        g();
    }
}
