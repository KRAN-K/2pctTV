package defpackage;

import java.io.IOException;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class az3 extends ys4 {
    public static final wg c = new wg(2);
    public static final wg d = new wg(3);
    public final /* synthetic */ int a;
    public final SimpleDateFormat b;

    public az3(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new SimpleDateFormat("hh:mm:ss a");
                break;
            default:
                this.b = new SimpleDateFormat("MMM d, yyyy");
                break;
        }
    }

    @Override // defpackage.ys4
    public final Object read(jz1 jz1Var) {
        Date date;
        Time time;
        switch (this.a) {
            case 0:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                String strZ = jz1Var.Z();
                try {
                    synchronized (this) {
                        date = this.b.parse(strZ);
                        break;
                    }
                    return new java.sql.Date(date.getTime());
                } catch (ParseException e) {
                    StringBuilder sbS = t00.s("Failed parsing '", strZ, "' as SQL Date; at path ");
                    sbS.append(jz1Var.E());
                    throw new ry1(sbS.toString(), e);
                }
            default:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                String strZ2 = jz1Var.Z();
                try {
                    synchronized (this) {
                        try {
                            time = new Time(this.b.parse(strZ2).getTime());
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return time;
                } catch (ParseException e2) {
                    StringBuilder sbS2 = t00.s("Failed parsing '", strZ2, "' as SQL Time; at path ");
                    sbS2.append(jz1Var.E());
                    throw new ry1(sbS2.toString(), e2);
                }
        }
    }

    @Override // defpackage.ys4
    public final void write(tz1 tz1Var, Object obj) throws IOException {
        String str;
        String str2;
        switch (this.a) {
            case 0:
                java.sql.Date date = (java.sql.Date) obj;
                if (date == null) {
                    tz1Var.z();
                    return;
                }
                synchronized (this) {
                    str = this.b.format((Date) date);
                    break;
                }
                tz1Var.T(str);
                return;
            default:
                Time time = (Time) obj;
                if (time == null) {
                    tz1Var.z();
                    return;
                }
                synchronized (this) {
                    str2 = this.b.format((Date) time);
                    break;
                }
                tz1Var.T(str2);
                return;
        }
    }
}
