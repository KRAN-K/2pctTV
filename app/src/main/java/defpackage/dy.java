package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.io.IOException;
import org.clipbox.player.R;
import org.clipbox.player.ui.MyListActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dy {
    public static final za1 f = new za1();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public dy(gg3 gg3Var, v51 v51Var, u51 u51Var) {
        xv1.f(v51Var, "finder");
        this.b = gg3Var;
        this.c = v51Var;
        this.d = u51Var;
        this.e = u51Var.g();
    }

    public void a() {
        synchronized (((dz) this.e)) {
            if (this.a) {
                return;
            }
            this.a = true;
            kw4.d((kw3) this.c);
            try {
                ((qa1) this.b).a();
            } catch (IOException unused) {
            }
        }
    }

    public IOException b(boolean z, boolean z2, IOException iOException) {
        gg3 gg3Var = (gg3) this.b;
        if (iOException != null) {
            e(iOException);
        }
        return gg3Var.j(this, z2, z, iOException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c() {
        String string;
        TabLayout tabLayout = (TabLayout) this.b;
        tabLayout.j();
        c cVar = (c) this.e;
        if (cVar != null) {
            int itemCount = cVar.getItemCount();
            int i = 0;
            while (i < itemCount) {
                k84 k84VarI = tabLayout.i();
                p00 p00Var = (p00) this.d;
                MyListActivity myListActivity = (MyListActivity) p00Var.S;
                TabLayout tabLayout2 = (TabLayout) p00Var.T;
                int i2 = MyListActivity.G0;
                if (i == 0) {
                    string = myListActivity.getString(R.string.tab_all);
                } else if (i == 1) {
                    string = myListActivity.getString(R.string.tab_favourites);
                } else if (i != 2) {
                    string = i != 3 ? myListActivity.getString(R.string.tab_personal_lists) : myListActivity.getString(R.string.tab_tv);
                } else {
                    string = myListActivity.getString(R.string.tab_movies);
                }
                k84VarI.a(string);
                xv1.c(tabLayout2);
                ViewPager2 viewPager2 = myListActivity.q0;
                if (viewPager2 == null) {
                    xv1.q("viewPager");
                    throw null;
                }
                boolean z = i == viewPager2.getCurrentItem();
                int i3 = i == 4 ? 2 : 1;
                int iA = hj0.a(myListActivity, R.color.text_primary);
                int iA2 = hj0.a(myListActivity, R.color.text_secondary);
                TextView textView = new TextView(myListActivity);
                textView.setText(k84VarI.c);
                textView.setMaxLines(i3);
                textView.setGravity(17);
                textView.setIncludeFontPadding(false);
                if (i3 > 1) {
                    textView.setLineSpacing(0.0f, 0.92f);
                }
                textView.setTypeface(Typeface.create("sans-serif-medium", 0));
                if (!z) {
                    iA = iA2;
                }
                textView.setTextColor(iA);
                int i4 = (int) (4 * textView.getResources().getDisplayMetrics().density);
                textView.setPadding(i4, 0, i4, 0);
                if (Build.VERSION.SDK_INT >= 27) {
                    ma4.f(textView, 8, 14, 1, 2);
                } else if (textView instanceof cl) {
                    ((cl) textView).setAutoSizeTextTypeUniformWithConfiguration(8, 14, 1, 2);
                }
                textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                k84VarI.f = textView;
                k84VarI.b();
                tabLayout.b(k84VarI, tabLayout.S.size(), false);
                i++;
            }
            if (itemCount > 0) {
                int iMin = Math.min(((ViewPager2) this.c).getCurrentItem(), tabLayout.getTabCount() - 1);
                if (iMin != tabLayout.getSelectedTabPosition()) {
                    tabLayout.k(tabLayout.h(iMin), true);
                }
            }
        }
    }

    public sl3 d(boolean z) throws IOException {
        try {
            sl3 sl3VarF = ((u51) this.d).f(z);
            if (sl3VarF == null) {
                return sl3VarF;
            }
            sl3VarF.m = this;
            return sl3VarF;
        } catch (IOException e) {
            e(e);
            throw e;
        }
    }

    public void e(IOException iOException) {
        this.a = true;
        ((v51) this.c).c(iOException);
        ig3 ig3VarG = ((u51) this.d).g();
        gg3 gg3Var = (gg3) this.b;
        synchronized (ig3VarG) {
            try {
                if (!(iOException instanceof i14)) {
                    if (!(ig3VarG.g != null) || (iOException instanceof zg0)) {
                        ig3VarG.j = true;
                        if (ig3VarG.m == 0) {
                            ig3.d(gg3Var.R, ig3VarG.b, iOException);
                            ig3VarG.l++;
                        }
                    }
                } else if (((i14) iOException).R == 8) {
                    int i = ig3VarG.n + 1;
                    ig3VarG.n = i;
                    if (i > 1) {
                        ig3VarG.j = true;
                        ig3VarG.l++;
                    }
                } else if (((i14) iOException).R != 9 || !gg3Var.d0) {
                    ig3VarG.j = true;
                    ig3VarG.l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public dy(u71 u71Var, mc1 mc1Var, xb4 xb4Var, gl0 gl0Var, boolean z) {
        this.b = u71Var;
        this.c = mc1Var;
        this.d = xb4Var;
        this.e = gl0Var;
        this.a = z;
    }

    public dy(TabLayout tabLayout, ViewPager2 viewPager2, p00 p00Var) {
        this.b = tabLayout;
        this.c = viewPager2;
        this.d = p00Var;
    }

    public dy(dz dzVar, qa1 qa1Var) {
        this.e = dzVar;
        this.b = qa1Var;
        kw3 kw3VarU = qa1Var.u(1);
        this.c = kw3VarU;
        this.d = new cz(dzVar, this, kw3VarU);
    }
}
