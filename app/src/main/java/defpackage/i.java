package defpackage;

import android.content.Intent;
import android.os.SystemClock;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.ScrollView;
import androidx.media3.ui.PlayerControlView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvSettingsActivity;
import org.clipbox.player.tv.TvVpnActivity;
import org.clipbox.player.ui.AboutActivity;
import org.clipbox.player.ui.AdPageActivity;
import org.clipbox.player.ui.CaptureBlockedActivity;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.DevicesActivity;
import org.clipbox.player.ui.HistoryActivity;
import org.clipbox.player.ui.LockActivity;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.ServerGateActivity;
import org.clipbox.player.ui.VpnActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ i(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    /* JADX WARN: Type inference failed for: r15v34, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r15v35, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r15v37, types: [bf1, u02] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NoSuchAlgorithmException {
        int i = this.R;
        Object obj = this.S;
        switch (i) {
            case 0:
                ScrollView scrollView = (ScrollView) obj;
                int i2 = AboutActivity.q0;
                scrollView.smoothScrollBy(0, scrollView.getHeight());
                return;
            case 1:
                q6 q6Var = (q6) obj;
                WebView webView = q6Var.e;
                if (!q6Var.j || q6Var.g) {
                    return;
                }
                q6Var.l = false;
                q6Var.k = SystemClock.uptimeMillis() + 5000;
                float width = webView.getWidth() / 2.0f;
                float height = webView.getHeight() / 2.0f;
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, width, height, 0);
                motionEventObtain.setSource(4098);
                webView.dispatchTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                webView.postDelayed(new g6(jUptimeMillis, width, height, q6Var, 0), 60L);
                webView.postDelayed(new d6(q6Var, 1), 1500L);
                return;
            case 2:
                int i3 = AdPageActivity.D0;
                ((AdPageActivity) obj).finish();
                return;
            case 3:
                CaptureBlockedActivity captureBlockedActivity = (CaptureBlockedActivity) obj;
                int i4 = CaptureBlockedActivity.q0;
                xv1.f(captureBlockedActivity, "this$0");
                captureBlockedActivity.finishAffinity();
                return;
            case 4:
                ArrayList arrayList = CategoryActivity.Z0;
                ((z5) obj).invoke(view);
                return;
            case 5:
                gb0 gb0Var = (gb0) obj;
                EditText editText = gb0Var.i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                gb0Var.p();
                return;
            case 6:
                int i5 = DevicesActivity.s0;
                pa.d((DevicesActivity) obj);
                return;
            case 7:
                ((jz0) obj).t();
                return;
            case 8:
                ((n41) obj).invoke();
                return;
            case 9:
                int i6 = HistoryActivity.C0;
                RecyclerView recyclerView = ((HistoryActivity) obj).q0;
                if (recyclerView != null) {
                    recyclerView.k0(0, (int) (recyclerView.getHeight() * 0.8f));
                    return;
                } else {
                    xv1.q("rv");
                    throw null;
                }
            case 10:
                LockActivity lockActivity = (LockActivity) obj;
                int i7 = LockActivity.s0;
                if (t46.a(lockActivity, "app_lock") > 0) {
                    lockActivity.w();
                    return;
                }
                qc0 qc0Var = lockActivity.q0;
                if (qc0Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                String strValueOf = String.valueOf(((TextInputEditText) qc0Var.U).getText());
                List list = mj3.d(lockActivity).c;
                if (!list.isEmpty()) {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    byte[] bytes = strValueOf.getBytes(u80.a);
                    xv1.e(bytes, "getBytes(...)");
                    byte[] bArrDigest = messageDigest.digest(bytes);
                    xv1.c(bArrDigest);
                    if (list.contains(yg.x(bArrDigest, jn1.V))) {
                        lockActivity.getSharedPreferences("rate_limiter", 0).edit().remove("app_lock".concat("_n")).remove("app_lock".concat("_t")).apply();
                        lockActivity.getSharedPreferences("app_lock", 0).edit().putInt("unlocked_generation", mj3.d(lockActivity).b).apply();
                        lockActivity.startActivity(new Intent(lockActivity, (Class<?>) wa6.c(lockActivity)));
                        lockActivity.finish();
                        return;
                    }
                }
                t46.c(lockActivity, "app_lock");
                if (t46.a(lockActivity, "app_lock") > 0) {
                    lockActivity.w();
                    return;
                }
                qc0 qc0Var2 = lockActivity.q0;
                if (qc0Var2 != null) {
                    ((TextInputLayout) qc0Var2.V).setError(lockActivity.getString(R.string.lock_error_invalid));
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            case 11:
                ((aa2) obj).K();
                throw null;
            case 12:
                ((ce2) obj).dismiss();
                return;
            case 13:
                MyListActivity myListActivity = (MyListActivity) obj;
                int i8 = MyListActivity.G0;
                if (myListActivity.z0) {
                    myListActivity.z();
                    return;
                } else {
                    pa.d(myListActivity);
                    return;
                }
            case 14:
                vo2 vo2Var = (vo2) obj;
                xv1.f(vo2Var, "$holder");
                RecyclerView recyclerView2 = vo2Var.b;
                recyclerView2.k0(0, (int) (recyclerView2.getHeight() * 0.8f));
                return;
            case 15:
                sx2 sx2Var = (sx2) obj;
                EditText editText2 = sx2Var.f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = sx2Var.f;
                if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    sx2Var.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    sx2Var.f.setTransformationMethod(null);
                }
                if (selectionEnd >= 0) {
                    sx2Var.f.setSelection(selectionEnd);
                }
                sx2Var.p();
                return;
            case 16:
                ((bf1) ((qw2) obj).S).invoke();
                return;
            case 17:
                y50 y50Var = (y50) obj;
                mi3 mi3Var = PlayerActivity.b9;
                xv1.f(y50Var, "$session");
                k26.c();
                sj3 sj3Var = y50Var.j;
                if (sj3Var == null) {
                    return;
                }
                if (sj3Var.m()) {
                    sj3Var.p();
                    return;
                } else {
                    sj3Var.q();
                    return;
                }
            case 18:
                ((PlayerControlView) obj).onFullScreenButtonClicked(view);
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ServerGateActivity serverGateActivity = (ServerGateActivity) obj;
                int i9 = ServerGateActivity.t0;
                xv1.f(serverGateActivity, "this$0");
                serverGateActivity.w();
                return;
            case 20:
                ((il4) obj).c.invoke();
                return;
            case 21:
                ((cq4) obj).invoke();
                return;
            case 22:
                ((iq4) obj).d.invoke();
                return;
            case 23:
                rq4 rq4Var = (rq4) obj;
                xv1.f(rq4Var, "this$0");
                bf1 bf1Var = rq4Var.d;
                if (bf1Var != null) {
                    bf1Var.invoke();
                    return;
                }
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                ((ur4) obj).d.invoke();
                return;
            case 25:
                TvSettingsActivity tvSettingsActivity = (TvSettingsActivity) obj;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                if (jUptimeMillis2 - tvSettingsActivity.v0 > 2000) {
                    tvSettingsActivity.u0 = 0;
                }
                tvSettingsActivity.v0 = jUptimeMillis2;
                int i10 = tvSettingsActivity.u0 + 1;
                tvSettingsActivity.u0 = i10;
                if (i10 >= 3) {
                    tvSettingsActivity.u0 = 0;
                    aa6.b(tvSettingsActivity);
                    return;
                }
                return;
            default:
                TvVpnActivity tvVpnActivity = (TvVpnActivity) obj;
                int i11 = TvVpnActivity.x0;
                try {
                    f74 f74Var = VpnActivity.u0;
                    Intent intentK = zc6.k(tvVpnActivity);
                    if (intentK == null) {
                        return;
                    }
                    tvVpnActivity.startActivity(intentK);
                    return;
                } catch (Throwable th) {
                    o56.a(th);
                    return;
                }
        }
    }
}
