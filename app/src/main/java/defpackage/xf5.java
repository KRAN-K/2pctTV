package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xf5 extends bh5 {
    public final Context e;

    public xf5(Handler handler, ExecutorService executorService, Context context) {
        super(handler, executorService, od5.b(2L));
        this.e = context;
    }

    @Override // defpackage.bh5
    public final ew5 a() throws mi1 {
        ew5 lw5Var;
        Context context = this.e;
        boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv");
        wv5 wv5Var = wv5.R;
        if (zHasSystemFeature) {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                String string = Settings.Secure.getString(contentResolver, "advertising_id");
                boolean z = true;
                if (Settings.Secure.getInt(contentResolver, "limit_ad_tracking") != 1) {
                    z = false;
                }
                lw5Var = new lw5(new ag5(string, "afai", z));
            } catch (Settings.SettingNotFoundException e) {
                Log.e("NonceGenerator", "Failed to retrieve advertising info from amazon fire tv.", e);
                lw5Var = wv5Var;
            }
        } else {
            lw5Var = wv5Var;
        }
        if (lw5Var.d()) {
            return lw5Var;
        }
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            String id = advertisingIdInfo.getId();
            if (id == null) {
                id = "";
            }
            return new lw5(new ag5(id, "adid", advertisingIdInfo.isLimitAdTrackingEnabled()));
        } catch (IOException e2) {
            Log.e("NonceGenerator", "Unrecoverable error connecting to Google Play services.", e2);
            return wv5Var;
        } catch (IllegalStateException e3) {
            Log.e("NonceGenerator", "IllegalStateException, can't access android advertising info.", e3);
            return wv5Var;
        } catch (li1 e4) {
            Log.e("NonceGenerator", "Google Play services is not available entirely.", e4);
            return wv5Var;
        }
    }
}
