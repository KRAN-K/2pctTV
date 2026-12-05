package defpackage;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class j9 {
    public final f9 a;
    public final int b;

    public j9(Context context) {
        this(context, k9.h(context, 0));
    }

    public j9 a(boolean z) {
        this.a.m = z;
        return this;
    }

    public j9 b(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        f9 f9Var = this.a;
        f9Var.q = charSequenceArr;
        f9Var.s = onClickListener;
        return this;
    }

    public j9 c(int i) {
        f9 f9Var = this.a;
        f9Var.f = f9Var.a.getText(i);
        return this;
    }

    public k9 create() {
        ListAdapter c9Var;
        f9 f9Var = this.a;
        ContextThemeWrapper contextThemeWrapper = f9Var.a;
        ContextThemeWrapper contextThemeWrapper2 = f9Var.a;
        k9 k9Var = new k9(contextThemeWrapper, this.b);
        View view = f9Var.e;
        i9 i9Var = k9Var.W;
        if (view != null) {
            i9Var.w = view;
        } else {
            CharSequence charSequence = f9Var.d;
            if (charSequence != null) {
                i9Var.d = charSequence;
                TextView textView = i9Var.u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = f9Var.c;
            if (drawable != null) {
                i9Var.s = drawable;
                ImageView imageView = i9Var.t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    i9Var.t.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = f9Var.f;
        if (charSequence2 != null) {
            i9Var.e = charSequence2;
            TextView textView2 = i9Var.v;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = f9Var.g;
        if (charSequence3 != null) {
            i9Var.c(-1, charSequence3, f9Var.h);
        }
        CharSequence charSequence4 = f9Var.i;
        if (charSequence4 != null) {
            i9Var.c(-2, charSequence4, f9Var.j);
        }
        CharSequence charSequence5 = f9Var.k;
        if (charSequence5 != null) {
            i9Var.c(-3, charSequence5, f9Var.l);
        }
        if (f9Var.q != null || f9Var.r != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) f9Var.b.inflate(i9Var.A, (ViewGroup) null);
            if (f9Var.v) {
                c9Var = new c9(f9Var, contextThemeWrapper2, i9Var.B, f9Var.q, alertController$RecycleListView);
            } else {
                int i = f9Var.w ? i9Var.C : i9Var.D;
                ListAdapter h9Var = f9Var.r;
                if (h9Var == null) {
                    h9Var = new h9(contextThemeWrapper2, i, R.id.text1, f9Var.q);
                }
                c9Var = h9Var;
            }
            i9Var.x = c9Var;
            i9Var.y = f9Var.x;
            if (f9Var.s != null) {
                alertController$RecycleListView.setOnItemClickListener(new d9(f9Var, i9Var));
            } else if (f9Var.y != null) {
                alertController$RecycleListView.setOnItemClickListener(new e9(f9Var, alertController$RecycleListView, i9Var));
            }
            if (f9Var.w) {
                alertController$RecycleListView.setChoiceMode(1);
            } else if (f9Var.v) {
                alertController$RecycleListView.setChoiceMode(2);
            }
            i9Var.f = alertController$RecycleListView;
        }
        View view2 = f9Var.t;
        if (view2 != null) {
            i9Var.g = view2;
            i9Var.h = false;
        }
        k9Var.setCancelable(f9Var.m);
        if (f9Var.m) {
            k9Var.setCanceledOnTouchOutside(true);
        }
        k9Var.setOnCancelListener(f9Var.n);
        k9Var.setOnDismissListener(f9Var.o);
        ak2 ak2Var = f9Var.p;
        if (ak2Var != null) {
            k9Var.setOnKeyListener(ak2Var);
        }
        return k9Var;
    }

    public j9 d(CharSequence charSequence) {
        this.a.f = charSequence;
        return this;
    }

    public j9 e(CharSequence[] charSequenceArr, boolean[] zArr, hy2 hy2Var) {
        f9 f9Var = this.a;
        f9Var.q = charSequenceArr;
        f9Var.y = hy2Var;
        f9Var.u = zArr;
        f9Var.v = true;
        return this;
    }

    public j9 f(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        f9 f9Var = this.a;
        f9Var.i = charSequence;
        f9Var.j = onClickListener;
        return this;
    }

    public j9 g(int i, DialogInterface.OnClickListener onClickListener) {
        f9 f9Var = this.a;
        f9Var.k = f9Var.a.getText(i);
        f9Var.l = onClickListener;
        return this;
    }

    public Context getContext() {
        return this.a.a;
    }

    public j9 h(DialogInterface.OnCancelListener onCancelListener) {
        this.a.n = onCancelListener;
        return this;
    }

    public j9 i(DialogInterface.OnDismissListener onDismissListener) {
        this.a.o = onDismissListener;
        return this;
    }

    public j9 j(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        f9 f9Var = this.a;
        f9Var.g = charSequence;
        f9Var.h = onClickListener;
        return this;
    }

    public j9 k(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
        f9 f9Var = this.a;
        f9Var.q = charSequenceArr;
        f9Var.s = onClickListener;
        f9Var.x = i;
        f9Var.w = true;
        return this;
    }

    public j9 l(int i) {
        f9 f9Var = this.a;
        f9Var.d = f9Var.a.getText(i);
        return this;
    }

    public final k9 m() {
        k9 k9VarCreate = create();
        k9VarCreate.show();
        return k9VarCreate;
    }

    public j9 setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        f9 f9Var = this.a;
        f9Var.i = f9Var.a.getText(i);
        f9Var.j = onClickListener;
        return this;
    }

    public j9 setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        f9 f9Var = this.a;
        f9Var.g = f9Var.a.getText(i);
        f9Var.h = onClickListener;
        return this;
    }

    public j9 setTitle(CharSequence charSequence) {
        this.a.d = charSequence;
        return this;
    }

    public j9 setView(View view) {
        this.a.t = view;
        return this;
    }

    public j9(Context context, int i) {
        this.a = new f9(new ContextThemeWrapper(context, k9.h(context, i)));
        this.b = i;
    }
}
