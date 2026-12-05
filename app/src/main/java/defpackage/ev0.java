package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.widget.RadioButton;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Iterator;
import org.clipbox.player.R;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ev0 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ float S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ ev0(Object obj, Object obj2, float f, int i) {
        this.R = i;
        this.T = obj;
        this.U = obj2;
        this.S = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindViewById;
        View viewFindViewById2;
        int i = this.R;
        float f = this.S;
        Object obj = this.U;
        Object obj2 = this.T;
        switch (i) {
            case 0:
                DisplayMetrics displayMetrics = (DisplayMetrics) obj2;
                Window window = (Window) obj;
                xv1.f(window, "$w");
                int i2 = (int) (displayMetrics.heightPixels * 0.78f);
                if (window.getDecorView().getHeight() > i2) {
                    window.setLayout((int) (displayMetrics.widthPixels * f), i2);
                }
                Context context = window.getContext();
                int iA = hj0.a(context, R.color.tv_dialog_surface);
                Iterator it = jc0.v("topPanel", "buttonPanel", "title_template", "alertTitle").iterator();
                while (it.hasNext()) {
                    int identifier = context.getResources().getIdentifier((String) it.next(), TranslateLanguage.INDONESIAN, "android");
                    if (identifier != 0 && (viewFindViewById2 = window.getDecorView().findViewById(identifier)) != null) {
                        viewFindViewById2.setBackground(new ColorDrawable(iA));
                    }
                }
                Iterator it2 = jc0.v("topPanel", "buttonPanel").iterator();
                while (it2.hasNext()) {
                    int identifier2 = context.getResources().getIdentifier((String) it2.next(), TranslateLanguage.INDONESIAN, context.getPackageName());
                    if (identifier2 != 0 && (viewFindViewById = window.getDecorView().findViewById(identifier2)) != null) {
                        viewFindViewById.setBackground(new ColorDrawable(iA));
                    }
                }
                break;
            case 1:
                ScrollView scrollView = (ScrollView) obj2;
                int top = ((RadioButton) obj).getTop() - ((int) (96 * f));
                if (top < 0) {
                    top = 0;
                }
                scrollView.scrollTo(0, top);
                break;
            default:
                View view = (View) obj2;
                NestedScrollView nestedScrollView = (NestedScrollView) obj;
                mi3 mi3Var = PlayerActivity.b9;
                if (view == null) {
                    nestedScrollView.scrollTo(0, 0);
                } else {
                    int top2 = (int) (view.getTop() - (120 * f));
                    if (top2 < 0) {
                        top2 = 0;
                    }
                    nestedScrollView.scrollTo(0, top2);
                }
                break;
        }
    }
}
