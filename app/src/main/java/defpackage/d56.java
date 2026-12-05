package defpackage;

import com.google.mlkit.common.MlKitException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class d56 {
    public static int a(int i, int i2) {
        for (int i3 = 1; i3 <= 2; i3++) {
            int i4 = (i + i3) % 3;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2 || (i2 & 2) == 0) {
                    }
                } else if ((i2 & 1) == 0) {
                }
            }
            return i4;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0033  */
    /* JADX WARN: Code duplicated, block: B:26:0x003d  */
    public static boolean b(ul3 ul3Var, dk3 dk3Var) {
        String strD;
        xv1.f(dk3Var, "request");
        int i = ul3Var.U;
        if (i != 200 && i != 410 && i != 414 && i != 501 && i != 203 && i != 204) {
            if (i == 307) {
                strD = ul3Var.W.d("Expires");
                if (strD == null) {
                    strD = null;
                }
                if (strD == null && ul3Var.a().c == -1 && !ul3Var.a().f && !ul3Var.a().e) {
                    return false;
                }
            } else if (i != 308 && i != 404 && i != 405) {
                switch (i) {
                    case MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE /* 300 */:
                    case MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE /* 301 */:
                        break;
                    case 302:
                        strD = ul3Var.W.d("Expires");
                        if (strD == null) {
                            strD = null;
                        }
                        if (strD == null) {
                            return false;
                        }
                        break;
                    default:
                        return false;
                }
            }
        }
        if (ul3Var.a().b) {
            return false;
        }
        ez ezVarB = dk3Var.f;
        if (ezVarB == null) {
            int i2 = ez.n;
            ezVarB = b56.b(dk3Var.c);
            dk3Var.f = ezVarB;
        }
        return !ezVarB.b;
    }
}
