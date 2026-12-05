package defpackage;

import android.content.SharedPreferences;
import android.os.Looper;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u56 {
    public static final a72 i = new a72("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static u56 k;
    public final gs5 a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final ui3 e = new ui3(Looper.getMainLooper(), 4);
    public final ii4 d = new ii4(this, 17);

    public u56(SharedPreferences sharedPreferences, gs5 gs5Var, String str) {
        this.b = sharedPreferences;
        this.a = gs5Var;
        this.c = str;
    }

    public static void a(t26 t26Var) {
        u56 u56Var;
        if (!gs5.j || (u56Var = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = u56Var.b;
        String string = Integer.toString(t26Var.R);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String strZ = t00.z("feature_usage_timestamp_reported_feature_", string);
        if (!sharedPreferences.contains(strZ)) {
            strZ = t00.z("feature_usage_timestamp_detected_feature_", string);
        }
        editorEdit.putLong(strZ, System.currentTimeMillis()).apply();
        u56Var.f.add(t26Var);
        u56Var.e.post(u56Var.d);
    }

    public static t26 b(String str) {
        t26 t26Var = t26.DEVELOPER_FEATURE_FLAG_UNKNOWN;
        try {
            switch (Integer.parseInt(str)) {
                case 0:
                    return t26Var;
                case 1:
                    return t26.CAF_CAST_BUTTON;
                case 2:
                    return t26.CAF_EXPANDED_CONTROLLER;
                case 3:
                    return t26.CAF_MINI_CONTROLLER;
                case 4:
                    return t26.CAF_CONTAINER_CONTROLLER;
                case 5:
                    return t26.CAST_CONTEXT;
                case 6:
                    return t26.IMAGE_CACHE;
                case 7:
                    return t26.IMAGE_PICKER;
                case 8:
                    return t26.AD_BREAK_PARSER;
                case 9:
                    return t26.UI_STYLE;
                case 10:
                    return t26.HARDWARE_VOLUME_BUTTON;
                case 11:
                    return t26.NON_CAST_DEVICE_PROVIDER;
                case 12:
                    return t26.PAUSE_CONTROLLER;
                case 13:
                    return t26.SEEK_CONTROLLER;
                case 14:
                    return t26.STREAM_VOLUME;
                case 15:
                    return t26.UI_MEDIA_CONTROLLER;
                case 16:
                    return t26.PLAYBACK_RATE_CONTROLLER;
                case 17:
                    return t26.PRECACHE;
                case 18:
                    return t26.INSTRUCTIONS_VIEW;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    return t26.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
                case 20:
                    return t26.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
                case 21:
                    return t26.OPTION_DISABLE_DISCOVERY_AUTOSTART;
                case 22:
                    return t26.OPTION_DISABLE_ANALYTICS_LOGGING;
                case 23:
                    return t26.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    return t26.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
                case 25:
                    return t26.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                    return t26.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
                case 27:
                    return t26.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
                case 28:
                    return t26.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
                case 29:
                    return t26.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
                case 30:
                    return t26.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
                case 31:
                    return t26.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
                case 32:
                    return t26.CAST_UNAVAILABLE_BUTTON_VISIBLE;
                case 33:
                    return t26.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
                case 34:
                    return t26.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
                case 35:
                    return t26.CAST_OUTPUT_SWITCHER_ENABLED;
                case 36:
                    return t26.CAST_TRANSFER_TO_LOCAL_ENABLED;
                case 37:
                    return t26.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
                case 38:
                    return t26.CAST_BUTTON_DELEGATE;
                case 39:
                    return t26.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
                case 40:
                    return t26.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
                case 41:
                    return t26.CAST_TRANSFER_TO_LOCAL_USED;
                case 42:
                    return t26.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 43:
                    return t26.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 44:
                    return t26.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 45:
                    return t26.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 46:
                    return t26.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
                case 47:
                    return t26.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 48:
                    return t26.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
                case 49:
                    return t26.CAF_NOTIFICATION_SERVICE;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    return t26.HARDWARE_VOLUME_BUTTON_PRESS;
                case 51:
                    return t26.CAST_SDK_DEFAULT_DEVICE_DIALOG;
                case 52:
                    return t26.CAST_SDK_CUSTOM_DEVICE_DIALOG;
                case 53:
                    return t26.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
                case 54:
                    return t26.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
                case 55:
                    return t26.CAF_MEDIA_NOTIFICATION_PROXY;
                default:
                    return null;
            }
        } catch (NumberFormatException unused) {
        }
    }

    public final void c(HashSet hashSet) {
        if (hashSet.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.b.edit();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            editorEdit.remove((String) it.next());
        }
        editorEdit.apply();
    }
}
