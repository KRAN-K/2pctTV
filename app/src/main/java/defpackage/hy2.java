package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hy2 implements DialogInterface.OnMultiChoiceClickListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ mo2 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ bf1 d;

    public /* synthetic */ hy2(Context context, mo2 mo2Var, List list, bf1 bf1Var) {
        this.a = context;
        this.b = mo2Var;
        this.c = list;
        this.d = bf1Var;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public final void onClick(DialogInterface dialogInterface, int i, boolean z) {
        String string;
        Context context = this.a;
        xv1.f(context, "$ctx");
        mo2 mo2Var = this.b;
        if (i == 0) {
            oo2 oo2Var = oo2.a;
            String string2 = context.getString(oo2.i(context, mo2Var) ? R.string.added_to_my_list : R.string.removed_from_my_list);
            xv1.e(string2, "getString(...)");
            df6.p(context, string2, false);
        } else {
            int i2 = i - 1;
            ?? r1 = this.c;
            int i3 = ((bw4) r1.get(i2)).a;
            String str = ((bw4) r1.get(i2)).b;
            Boolean boolL = cw4.l(context, i3, mo2Var);
            if (xv1.a(boolL, Boolean.TRUE)) {
                string = context.getString(R.string.lists_added_fmt, str);
            } else if (xv1.a(boolL, Boolean.FALSE)) {
                string = context.getString(R.string.lists_removed_fmt, str);
            } else {
                if (boolL != null) {
                    throw new ke0();
                }
                string = context.getString(R.string.lists_full);
            }
            xv1.c(string);
            df6.p(context, string, false);
        }
        bf1 bf1Var = this.d;
        if (bf1Var != null) {
            bf1Var.invoke();
        }
    }
}
