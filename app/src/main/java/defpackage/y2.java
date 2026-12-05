package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.leanback.widget.VerticalGridView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvSearchActivity;
import org.clipbox.player.ui.AccountActivity;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.LockActivity;
import org.clipbox.player.ui.ProfileEditActivity;
import org.clipbox.player.ui.RegisterActivity;
import org.clipbox.player.ui.SearchActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y2 implements TextView.OnEditorActionListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        InputMethodManager inputMethodManager;
        String string;
        View viewFindViewById;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                AccountActivity accountActivity = (AccountActivity) obj;
                int i3 = AccountActivity.x0;
                boolean z = i == 6 || i == 2;
                boolean z2 = keyEvent != null && keyEvent.getKeyCode() == 66 && keyEvent.getAction() == 0;
                if (!z && !z2) {
                    return false;
                }
                accountActivity.z(null);
                return true;
            case 1:
                jl2 jl2Var = (jl2) obj;
                int i4 = AccountActivity.x0;
                xv1.f(jl2Var, "$db");
                if (i != 6) {
                    return false;
                }
                ((LinearLayout) jl2Var.e).performClick();
                return true;
            case 2:
                CategoryActivity categoryActivity = (CategoryActivity) obj;
                ArrayList arrayList = CategoryActivity.Z0;
                tz3 tz3Var = categoryActivity.w0;
                if (tz3Var != null) {
                    tz3Var.d(null);
                }
                CharSequence text = textView.getText();
                String string2 = (text == null || (string = text.toString()) == null) ? null : c24.p0(string).toString();
                if (string2 == null) {
                    string2 = "";
                }
                categoryActivity.w(string2);
                Object systemService = categoryActivity.getSystemService("input_method");
                inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(textView.getWindowToken(), 0);
                }
                return true;
            case 3:
                int i5 = LockActivity.s0;
                qc0 qc0Var = ((LockActivity) obj).q0;
                if (qc0Var != null) {
                    ((MaterialButton) qc0Var.W).performClick();
                    return true;
                }
                xv1.q("binding");
                throw null;
            case 4:
                ProfileEditActivity profileEditActivity = (ProfileEditActivity) obj;
                int i6 = ProfileEditActivity.G0;
                xv1.f(profileEditActivity, "this$0");
                if (i != 6) {
                    return false;
                }
                Object systemService2 = profileEditActivity.getSystemService("input_method");
                xv1.d(systemService2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService2).hideSoftInputFromWindow(textView.getWindowToken(), 0);
                textView.clearFocus();
                return true;
            case 5:
                RegisterActivity registerActivity = (RegisterActivity) obj;
                int i7 = RegisterActivity.u0;
                xv1.f(registerActivity, "this$0");
                if (i != 6) {
                    return false;
                }
                registerActivity.w();
                return true;
            case 6:
                SearchActivity searchActivity = (SearchActivity) obj;
                int i8 = SearchActivity.S0;
                EditText editText = searchActivity.y0;
                if (editText == null) {
                    xv1.q("input");
                    throw null;
                }
                String string3 = c24.p0(editText.getText().toString()).toString();
                if (!c24.J(string3)) {
                    h66.a(searchActivity, string3);
                    Object systemService3 = searchActivity.getSystemService("input_method");
                    xv1.d(systemService3, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                    InputMethodManager inputMethodManager2 = (InputMethodManager) systemService3;
                    EditText editText2 = searchActivity.y0;
                    if (editText2 == null) {
                        xv1.q("input");
                        throw null;
                    }
                    inputMethodManager2.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
                    EditText editText3 = searchActivity.y0;
                    if (editText3 == null) {
                        xv1.q("input");
                        throw null;
                    }
                    editText3.clearFocus();
                    searchActivity.C(string3);
                }
                return true;
            case 7:
                VerticalGridView verticalGridView = (VerticalGridView) obj;
                if (keyEvent == null || keyEvent.getAction() == 0) {
                    xv1.c(textView);
                    Object systemService4 = textView.getContext().getSystemService("input_method");
                    inputMethodManager = systemService4 instanceof InputMethodManager ? (InputMethodManager) systemService4 : null;
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(textView.getWindowToken(), 0);
                    }
                    View childAt = verticalGridView.getChildAt(0);
                    if (childAt != null && (viewFindViewById = childAt.findViewById(R.id.tvCell)) != null) {
                        viewFindViewById.requestFocus();
                    }
                }
                return true;
            case 8:
                lo4 lo4Var = (lo4) obj;
                if (keyEvent == null || keyEvent.getAction() == 0) {
                    xv1.c(textView);
                    Object systemService5 = textView.getContext().getSystemService("input_method");
                    inputMethodManager = systemService5 instanceof InputMethodManager ? (InputMethodManager) systemService5 : null;
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(textView.getWindowToken(), 0);
                    }
                    lo4Var.N(0);
                }
                return true;
            default:
                TvSearchActivity tvSearchActivity = (TvSearchActivity) obj;
                int i9 = TvSearchActivity.z1;
                xv1.f(tvSearchActivity, "this$0");
                if (keyEvent == null || keyEvent.getAction() == 0) {
                    EditText editText4 = tvSearchActivity.k1;
                    if (editText4 == null) {
                        xv1.q("field");
                        throw null;
                    }
                    String string4 = c24.p0(editText4.getText().toString()).toString();
                    if (c24.J(string4)) {
                        xv1.c(textView);
                        Object systemService6 = textView.getContext().getSystemService("input_method");
                        inputMethodManager = systemService6 instanceof InputMethodManager ? (InputMethodManager) systemService6 : null;
                        if (inputMethodManager != null) {
                            inputMethodManager.hideSoftInputFromWindow(textView.getWindowToken(), 0);
                        }
                    } else {
                        tvSearchActivity.M0(string4);
                    }
                }
                return true;
        }
    }
}
