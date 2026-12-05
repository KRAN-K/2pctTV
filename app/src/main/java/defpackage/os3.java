package defpackage;

import android.content.Context;
import java.util.Locale;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class os3 {
    public static final y72 a;

    static {
        y72 y72Var = new y72();
        Integer numValueOf = Integer.valueOf(R.string.err_invalid_credentials);
        y72Var.put("invalid credentials", numValueOf);
        y72Var.put("username and password required", Integer.valueOf(R.string.msg_username_password_required));
        y72Var.put("username must be 3-30 characters (letters, numbers, underscore)", Integer.valueOf(R.string.msg_username_rules));
        Integer numValueOf2 = Integer.valueOf(R.string.msg_password_min);
        y72Var.put("password must be at least 8 characters", numValueOf2);
        y72Var.put("new password must be at least 8 characters", numValueOf2);
        y72Var.put("you must agree to the terms & conditions", Integer.valueOf(R.string.account_terms_required));
        y72Var.put("username already taken", Integer.valueOf(R.string.account_username_taken));
        y72Var.put("user not found", Integer.valueOf(R.string.err_account_not_found));
        Integer numValueOf3 = Integer.valueOf(R.string.msg_all_fields_required);
        y72Var.put("current and new password required", numValueOf3);
        y72Var.put("current password is incorrect", Integer.valueOf(R.string.err_current_password_incorrect));
        y72Var.put("username, recovery code and new password are required", numValueOf3);
        y72Var.put("username, recovery code and new password are required.", numValueOf3);
        y72Var.put("invalid username or recovery code", Integer.valueOf(R.string.err_invalid_recovery));
        y72Var.put("password required to delete account", Integer.valueOf(R.string.err_password_required_delete));
        y72Var.put("incorrect password", Integer.valueOf(R.string.err_incorrect_password));
        y72Var.put("avatar image too large. max size is 100kb", Integer.valueOf(R.string.err_avatar_too_large));
        Integer numValueOf4 = Integer.valueOf(R.string.err_update_for_recovery);
        y72Var.put("update clipbox to the latest version to create a new recovery code", numValueOf4);
        y72Var.put("update clipbox to the latest version to create a new recovery code.", numValueOf4);
        y72Var.put("code not found or expired", Integer.valueOf(R.string.pair_phone_not_found));
        Integer numValueOf5 = Integer.valueOf(R.string.err_service_unavailable);
        y72Var.put("try again in a minute", numValueOf5);
        Integer numValueOf6 = Integer.valueOf(R.string.err_access_denied);
        y72Var.put("forbidden", numValueOf6);
        Integer numValueOf7 = Integer.valueOf(R.string.err_signed_out_sign_in);
        y72Var.put("missing token", numValueOf7);
        y72Var.put("invalid token", numValueOf7);
        y72Var.put("this device was signed out", numValueOf7);
        y72Var.put("the password was changed. sign in again.", numValueOf7);
        Integer numValueOf8 = Integer.valueOf(R.string.err_too_many_requests);
        y72Var.put("too many requests. please slow down and try again shortly.", numValueOf8);
        y72Var.put("payments are unavailable right now. please try again later.", Integer.valueOf(R.string.premium_unavailable));
        y72Var.put("buying vip is not open yet.", Integer.valueOf(R.string.premium_not_open));
        Integer numValueOf9 = Integer.valueOf(R.string.err_generic);
        y72Var.put("unknown payment", numValueOf9);
        y72Var.put("vouchers are temporarily unavailable. please pay another way for now. a voucher you already have keeps its full value, so you can use it later.", Integer.valueOf(R.string.premium_vouchers_paused));
        Integer numValueOf10 = Integer.valueOf(R.string.err_server);
        y72Var.put("internal server error", numValueOf10);
        y72Var.put("incorrect username or password", numValueOf);
        y72Var.put("access denied", numValueOf6);
        y72Var.put("service temporarily unavailable. please try again.", numValueOf5);
        y72Var.put("too many requests. please wait a moment.", numValueOf8);
        y72Var.put("server error. please try again later.", numValueOf10);
        y72Var.put("something went wrong. please try again.", numValueOf9);
        a = y72Var.b();
    }

    public static String a(Context context, String str) {
        String string;
        xv1.f(context, "ctx");
        if (str == null || (string = c24.p0(str).toString()) == null) {
            return null;
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        Integer num = (Integer) a.get(lowerCase);
        if (num != null) {
            return context.getString(num.intValue());
        }
        return null;
    }
}
