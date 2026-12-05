package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import org.clipbox.player.tv.widget.TvNavBar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class da4 implements TextWatcher {
    public final /* synthetic */ int R = 1;
    public int S;
    public final /* synthetic */ TextView T;
    public final /* synthetic */ ViewGroup U;

    public da4(int i, TextView textView, TvNavBar tvNavBar) {
        this.T = textView;
        this.U = tvNavBar;
        this.S = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i = this.R;
        ViewGroup viewGroup = this.U;
        TextView textView = this.T;
        switch (i) {
            case 0:
                EditText editText = (EditText) textView;
                TextInputLayout textInputLayout = (TextInputLayout) viewGroup;
                textInputLayout.u(!textInputLayout.r1, false);
                if (textInputLayout.e0) {
                    textInputLayout.n(editable);
                }
                if (textInputLayout.m0) {
                    textInputLayout.v(editable);
                }
                int lineCount = editText.getLineCount();
                int i2 = this.S;
                if (lineCount != i2) {
                    if (lineCount < i2) {
                        WeakHashMap weakHashMap = zz4.a;
                        int minimumHeight = editText.getMinimumHeight();
                        int i3 = textInputLayout.k1;
                        if (minimumHeight != i3) {
                            editText.setMinimumHeight(i3);
                        }
                    }
                    this.S = lineCount;
                }
                break;
            default:
                textView.post(new kp4((TvNavBar) viewGroup, textView, this.S, 1));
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

    public da4(TextInputLayout textInputLayout, EditText editText) {
        this.U = textInputLayout;
        this.T = editText;
        this.S = editText.getLineCount();
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
