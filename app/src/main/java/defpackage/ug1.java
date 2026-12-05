package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ug1 {
    public static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    public final boolean a(String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            int i = lw4.a;
            int i2 = Integer.parseInt(strGroup, 16);
            int i3 = Integer.parseInt(matcher.group(2), 16);
            if (i2 <= 0 && i3 <= 0) {
                return false;
            }
            this.a = i2;
            this.b = i3;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final void b(zk2 zk2Var) {
        int i = 0;
        while (true) {
            yk2[] yk2VarArr = zk2Var.R;
            if (i >= yk2VarArr.length) {
                return;
            }
            yk2 yk2Var = yk2VarArr[i];
            if (yk2Var instanceof rd0) {
                rd0 rd0Var = (rd0) yk2Var;
                if ("iTunSMPB".equals(rd0Var.T) && a(rd0Var.U)) {
                    return;
                }
            } else if (yk2Var instanceof tv1) {
                tv1 tv1Var = (tv1) yk2Var;
                if ("com.apple.iTunes".equals(tv1Var.S) && "iTunSMPB".equals(tv1Var.T) && a(tv1Var.U)) {
                    return;
                }
            } else {
                continue;
            }
            i++;
        }
    }
}
