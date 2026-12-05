package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s12 implements TextWatcher {
    public final /* synthetic */ int R;
    public final /* synthetic */ ArrayList S;

    public /* synthetic */ s12(int i, ArrayList arrayList) {
        this.R = i;
        this.S = arrayList;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String lowerCase;
        String string;
        String string2;
        String lowerCase2;
        String string3;
        String lowerCase3;
        String string4;
        switch (this.R) {
            case 0:
                if (editable == null || (string = editable.toString()) == null || (string2 = c24.p0(string).toString()) == null) {
                    lowerCase = null;
                } else {
                    lowerCase = string2.toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase, "toLowerCase(...)");
                }
                if (lowerCase == null) {
                    lowerCase = "";
                }
                ArrayList arrayList = this.S;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    qw2 qw2Var = (qw2) obj;
                    ((View) qw2Var.S).setVisibility((lowerCase.length() == 0 || c24.w((String) qw2Var.R, lowerCase, false)) ? 0 : 8);
                }
                break;
            case 1:
                if (editable == null || (string3 = editable.toString()) == null) {
                    lowerCase2 = "";
                } else {
                    lowerCase2 = string3.toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase2, "toLowerCase(...)");
                }
                ArrayList arrayList2 = this.S;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    qw2 qw2Var2 = (qw2) obj2;
                    ((View) qw2Var2.S).setVisibility((lowerCase2.length() == 0 || c24.w((String) qw2Var2.R, lowerCase2, false)) ? 0 : 8);
                }
                break;
            default:
                if (editable == null || (string4 = editable.toString()) == null) {
                    lowerCase3 = "";
                } else {
                    lowerCase3 = string4.toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase3, "toLowerCase(...)");
                }
                ArrayList arrayList3 = this.S;
                int size3 = arrayList3.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj3 = arrayList3.get(i3);
                    i3++;
                    qw2 qw2Var3 = (qw2) obj3;
                    ((View) qw2Var3.S).setVisibility((lowerCase3.length() == 0 || c24.w((String) qw2Var3.R, lowerCase3, false)) ? 0 : 8);
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.R;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.R;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }
}
