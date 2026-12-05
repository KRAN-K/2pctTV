package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class m41 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public Object j;

    public m41(View view) {
        xv1.f(view, "view");
        this.a = view;
        View viewFindViewById = view.findViewById(R.id.episodeStill);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.c = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.episodeNumber);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.e = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.episodeLabel);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.f = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.episodeMeta);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.g = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.episodeOverview);
        xv1.e(viewFindViewById5, "findViewById(...)");
        this.h = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.episodeProgress);
        xv1.e(viewFindViewById6, "findViewById(...)");
        this.i = (ProgressBar) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.episodeSeen);
        xv1.e(viewFindViewById7, "findViewById(...)");
        this.b = viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R.id.episodeMore);
        xv1.e(viewFindViewById8, "findViewById(...)");
        this.d = (ImageView) viewFindViewById8;
    }

    public void a(Class cls, j31 j31Var) {
        m31 m31Var = (m31) this.b;
        synchronized (m31Var) {
            m31Var.R.add(new l31(cls, j31Var));
        }
    }

    public void b(Class cls, fl3 fl3Var) {
        m31 m31Var = (m31) this.d;
        synchronized (m31Var) {
            m31Var.R.add(new gl3(cls, fl3Var));
        }
    }

    public void c(Class cls, Class cls2, im2 im2Var) {
        sp5 sp5Var = (sp5) this.a;
        synchronized (sp5Var) {
            r74 r74Var = (r74) sp5Var.R;
            synchronized (r74Var) {
                try {
                    rn2 rn2Var = new rn2(cls, cls2, im2Var);
                    ArrayList arrayList = (ArrayList) r74Var.S;
                    arrayList.add(arrayList.size(), rn2Var);
                } catch (Throwable th) {
                    throw th;
                }
            }
            ((lm0) sp5Var.S).a.clear();
        }
    }

    public void d(String str, Class cls, Class cls2, dl3 dl3Var) {
        v06 v06Var = (v06) this.c;
        synchronized (v06Var) {
            v06Var.n(str).add(new el3(cls, cls2, dl3Var));
        }
    }

    public ArrayList e() {
        ArrayList arrayList;
        m31 m31Var = (m31) this.g;
        synchronized (m31Var) {
            arrayList = m31Var.R;
        }
        if (arrayList.isEmpty()) {
            throw new bj3("Failed to find image header parser.");
        }
        return arrayList;
    }

    public List f(Object obj) {
        List listUnmodifiableList;
        sp5 sp5Var = (sp5) this.a;
        sp5Var.getClass();
        Class<?> cls = obj.getClass();
        synchronized (sp5Var) {
            jm2 jm2Var = (jm2) ((lm0) sp5Var.S).a.get(cls);
            listUnmodifiableList = jm2Var == null ? null : jm2Var.a;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(((r74) sp5Var.R).A(cls));
                if (((jm2) ((lm0) sp5Var.S).a.put(cls, new jm2(listUnmodifiableList))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new bj3("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }
        int size = listUnmodifiableList.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z = true;
        for (int i = 0; i < size; i++) {
            hm2 hm2Var = (hm2) listUnmodifiableList.get(i);
            if (hm2Var.a(obj)) {
                if (z) {
                    arrayList = new ArrayList(size - i);
                    z = false;
                }
                arrayList.add(hm2Var);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        throw new bj3("Found ModelLoaders for model class: " + listUnmodifiableList + ", but none that handle this specific model instance: " + obj);
    }

    public void g(vm0 vm0Var) {
        m35 m35Var = (m35) this.e;
        synchronized (m35Var) {
            ((HashMap) m35Var.S).put(vm0Var.a(), vm0Var);
        }
    }

    public void h(Class cls, Class cls2, kl3 kl3Var) {
        m31 m31Var = (m31) this.f;
        synchronized (m31Var) {
            m31Var.R.add(new oj4(cls, cls2, kl3Var));
        }
    }

    public m41() {
        this.h = new v06(11);
        this.i = new t52();
        l65 l65Var = new l65(new n83(20), new im0(8), new gl0(9), 13, false);
        this.j = l65Var;
        this.a = new sp5(l65Var);
        this.b = new m31(0);
        v06 v06Var = new v06(13);
        this.c = v06Var;
        this.d = new m31(3);
        this.e = new m35(1);
        this.f = new m31(4);
        this.g = new m31(1);
        List listAsList = Arrays.asList("Gif", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.addAll(listAsList);
        int i = 0;
        arrayList.add(0, "legacy_prepend_all");
        arrayList.add("legacy_append");
        synchronized (v06Var) {
            try {
                ArrayList arrayList2 = new ArrayList((ArrayList) v06Var.S);
                ((ArrayList) v06Var.S).clear();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((ArrayList) v06Var.S).add((String) obj);
                }
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    String str = (String) obj2;
                    if (!arrayList.contains(str)) {
                        ((ArrayList) v06Var.S).add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
