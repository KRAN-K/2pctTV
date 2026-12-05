package defpackage;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b95 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Intent S;
    public final /* synthetic */ Object T;

    public /* synthetic */ b95(Intent intent, Object obj, int i) {
        this.R = i;
        this.S = intent;
        this.T = obj;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [a32, java.lang.Object] */
    public final void a() {
        switch (this.R) {
            case 0:
                Intent intent = this.S;
                if (intent != null) {
                    ((GoogleApiActivity) this.T).startActivityForResult(intent, 2);
                }
                break;
            default:
                Intent intent2 = this.S;
                if (intent2 != null) {
                    this.T.b(intent2, 2);
                }
                break;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        try {
            try {
                a();
            } catch (ActivityNotFoundException e) {
                Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
