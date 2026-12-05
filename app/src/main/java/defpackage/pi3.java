package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.clipbox.player.R;
import org.clipbox.player.ui.RegisterActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pi3 extends ClickableSpan {
    public final /* synthetic */ RegisterActivity R;

    public pi3(RegisterActivity registerActivity) {
        this.R = registerActivity;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        xv1.f(view, "widget");
        int i = RegisterActivity.u0;
        this.R.z();
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        xv1.f(textPaint, "ds");
        super.updateDrawState(textPaint);
        RegisterActivity registerActivity = this.R;
        textPaint.setColor(registerActivity.getResources().getColor(R.color.text_secondary, registerActivity.getTheme()));
        textPaint.setUnderlineText(true);
    }
}
