package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class as2 {
    public final CharSequence a;
    public final long b;
    public final dy2 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public as2(CharSequence charSequence, long j, dy2 dy2Var) {
        this.a = charSequence;
        this.b = j;
        this.c = dy2Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            as2 as2Var = (as2) arrayList.get(i);
            dy2 dy2Var = as2Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = as2Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", as2Var.b);
            if (dy2Var != null) {
                bundle.putCharSequence("sender", dy2Var.a);
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("sender_person", zr2.a(cy2.b(dy2Var)));
                } else {
                    bundle.putBundle("person", dy2Var.b());
                }
            }
            String str = as2Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = as2Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            Bundle bundle2 = as2Var.d;
            if (bundle2 != null) {
                bundle.putBundle("extras", bundle2);
            }
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public static ArrayList b(Parcelable[] parcelableArr) {
        dy2 dy2VarA;
        ArrayList arrayList = new ArrayList(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable instanceof Bundle) {
                Bundle bundle = (Bundle) parcelable;
                as2 as2Var = null;
                try {
                    if (bundle.containsKey("text") && bundle.containsKey("time")) {
                        if (bundle.containsKey("person")) {
                            dy2VarA = dy2.a(bundle.getBundle("person"));
                        } else if (bundle.containsKey("sender_person") && Build.VERSION.SDK_INT >= 28) {
                            dy2VarA = cy2.a(q2.c(bundle.getParcelable("sender_person")));
                        } else if (bundle.containsKey("sender")) {
                            CharSequence charSequence = bundle.getCharSequence("sender");
                            dy2 dy2Var = new dy2();
                            dy2Var.a = charSequence;
                            dy2Var.b = null;
                            dy2Var.c = null;
                            dy2Var.d = null;
                            dy2Var.e = false;
                            dy2Var.f = false;
                            dy2VarA = dy2Var;
                        } else {
                            dy2VarA = null;
                        }
                        as2 as2Var2 = new as2(bundle.getCharSequence("text"), bundle.getLong("time"), dy2VarA);
                        if (bundle.containsKey("type") && bundle.containsKey("uri")) {
                            String string = bundle.getString("type");
                            Uri uri = (Uri) bundle.getParcelable("uri");
                            as2Var2.e = string;
                            as2Var2.f = uri;
                        }
                        if (bundle.containsKey("extras")) {
                            as2Var2.d.putAll(bundle.getBundle("extras"));
                        }
                        as2Var = as2Var2;
                    }
                } catch (ClassCastException unused) {
                }
                if (as2Var != null) {
                    arrayList.add(as2Var);
                }
            }
        }
        return arrayList;
    }

    public final Notification.MessagingStyle.Message c() {
        Notification.MessagingStyle.Message messageA;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        CharSequence charSequence = this.a;
        dy2 dy2Var = this.c;
        if (i >= 28) {
            messageA = zr2.b(charSequence, j, dy2Var != null ? cy2.b(dy2Var) : null);
        } else {
            messageA = yr2.a(charSequence, j, dy2Var != null ? dy2Var.a : null);
        }
        String str = this.e;
        if (str != null) {
            yr2.b(messageA, str, this.f);
        }
        return messageA;
    }
}
