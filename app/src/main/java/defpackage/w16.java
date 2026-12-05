package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.text.InputFilter;
import android.widget.EditText;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class w16 {
    public static void a(Context context, String str, String str2, df1 df1Var) {
        int i = (int) (20 * context.getResources().getDisplayMetrics().density);
        EditText editText = new EditText(context);
        editText.setSingleLine();
        editText.setHint(context.getString(R.string.lists_name_hint));
        editText.setText(str2);
        editText.setSelection(str2.length());
        editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(40)});
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(i, i / 2, i, 0);
        frameLayout.addView(editText);
        k9 k9VarCreate = new j9(context).setTitle(str).setView(frameLayout).setPositiveButton(str2.length() == 0 ? R.string.lists_create : R.string.action_save, new j60(editText, df1Var)).setNegativeButton(android.R.string.cancel, null).create();
        xv1.e(k9VarCreate, "create(...)");
        k9VarCreate.setOnShowListener(new s5(editText, k9VarCreate, 1));
        k9VarCreate.show();
    }

    public static final byte b(char c) {
        if (c < '~') {
            return j80.b[c];
        }
        return (byte) 0;
    }

    public static void c(Context context, df1 df1Var) {
        String string = context.getString(R.string.lists_new);
        xv1.e(string, "getString(...)");
        a(context, string, "", new z5(context, df1Var));
    }

    public static void d(final Context context, final int i, final bf1 bf1Var) {
        final bw4 bw4VarE = cw4.e(context, i);
        if (bw4VarE == null) {
            return;
        }
        new j9(context).setTitle(context.getString(R.string.lists_settings_fmt, bw4VarE.b)).b(new String[]{context.getString(bw4VarE.c ? R.string.lists_hide_from_home : R.string.lists_show_on_home), context.getString(R.string.lists_rename), context.getString(R.string.lists_delete)}, new DialogInterface.OnClickListener(context, i, bw4VarE, bf1Var) { // from class: iy2
            public final /* synthetic */ Context R;
            public final /* synthetic */ int S;
            public final /* synthetic */ bw4 T;
            public final /* synthetic */ u02 U;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.U = (u02) bf1Var;
            }

            /* JADX WARN: Type inference failed for: r3v0, types: [bf1, u02] */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                bw4 bw4Var = this.T;
                String str = bw4Var.b;
                final Context context2 = this.R;
                final int i3 = this.S;
                final ?? r3 = this.U;
                if (i2 == 0) {
                    CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
                    cw4.k(context2, i3, !bw4Var.c);
                    r3.invoke();
                } else if (i2 == 1) {
                    String string = context2.getString(R.string.lists_rename);
                    xv1.e(string, "getString(...)");
                    w16.a(context2, string, str, new ky2(context2, i3, (bf1) r3));
                } else {
                    if (i2 != 2) {
                        return;
                    }
                    j9 j9Var = new j9(context2);
                    j9Var.a.f = context2.getString(R.string.lists_delete_confirm_fmt, str);
                    j9Var.setPositiveButton(R.string.lists_delete, new DialogInterface.OnClickListener(context2, i3, r3) { // from class: jy2
                        public final /* synthetic */ Context R;
                        public final /* synthetic */ int S;
                        public final /* synthetic */ u02 T;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.T = (u02) r3;
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [bf1, u02] */
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface2, int i4) {
                            cw4.d(this.R, this.S);
                            this.T.invoke();
                        }
                    }).setNegativeButton(android.R.string.cancel, null).m();
                }
            }
        }).m();
    }

    public static void e(Context context, mo2 mo2Var, ou0 ou0Var) {
        xv1.f(context, "ctx");
        String str = mo2Var.b;
        int i = mo2Var.a;
        List<bw4> listA = cw4.a(context);
        List listP = v66.p(context.getString(R.string.nav_mylist));
        ArrayList arrayList = new ArrayList(kc0.B(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(((bw4) it.next()).b);
        }
        String[] strArr = (String[]) ic0.i0(arrayList, listP).toArray(new String[0]);
        oo2 oo2Var = oo2.a;
        List listP2 = v66.p(Boolean.valueOf(oo2.d(context, i, str)));
        ArrayList arrayList2 = new ArrayList(kc0.B(listA, 10));
        for (bw4 bw4Var : listA) {
            CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
            arrayList2.add(Boolean.valueOf(cw4.b(context, bw4Var.a, i, str)));
        }
        boolean[] zArrR0 = ic0.r0(ic0.i0(arrayList2, listP2));
        j9 j9Var = new j9(context);
        j9Var.l(R.string.lists_add_to);
        j9Var.g(R.string.lists_new, new sx(context, mo2Var, ou0Var, 4));
        k9 k9VarM = j9Var.setPositiveButton(R.string.action_done, null).e(strArr, zArrR0, new hy2(context, mo2Var, listA, ou0Var)).m();
        int i2 = gv0.a;
        gv0.b(k9VarM);
    }

    public static final String f(byte b) {
        if (b == 1) {
            return "quotation mark '\"'";
        }
        if (b == 2) {
            return "string escape sequence '\\'";
        }
        if (b == 4) {
            return "comma ','";
        }
        if (b == 5) {
            return "colon ':'";
        }
        if (b == 6) {
            return "start of the object '{'";
        }
        if (b == 7) {
            return "end of the object '}'";
        }
        if (b == 8) {
            return "start of the array '['";
        }
        if (b == 9) {
            return "end of the array ']'";
        }
        if (b == 10) {
            return "end of the input";
        }
        return b == 127 ? "invalid token" : "valid token";
    }
}
