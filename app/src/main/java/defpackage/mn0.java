package defpackage;

import java.io.IOException;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mn0 extends ys4 {
    public static final wg c = new wg(1);
    public static final ws2 d = new ws2(new mn0(xe4.S), 0);
    public final /* synthetic */ int a = 0;
    public final Serializable b;

    public mn0() {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (zw1.a >= 9) {
            arrayList.add(e26.c(2, 2));
        }
    }

    @Override // defpackage.ys4
    public final Object read(jz1 jz1Var) {
        Date dateB;
        switch (this.a) {
            case 0:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                String strZ = jz1Var.Z();
                synchronized (((ArrayList) this.b)) {
                    try {
                        ArrayList arrayList = (ArrayList) this.b;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            try {
                                dateB = ((DateFormat) obj).parse(strZ);
                            } catch (ParseException unused) {
                            }
                        }
                        try {
                            dateB = cr1.b(strZ, new ParsePosition(0));
                        } catch (ParseException e) {
                            StringBuilder sbS = t00.s("Failed parsing '", strZ, "' as Date; at path ");
                            sbS.append(jz1Var.E());
                            throw new ry1(sbS.toString(), e);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return dateB;
            default:
                kz1 kz1VarB0 = jz1Var.b0();
                int iOrdinal = kz1VarB0.ordinal();
                if (iOrdinal == 5 || iOrdinal == 6) {
                    return ((xe4) this.b).a(jz1Var);
                }
                if (iOrdinal == 8) {
                    jz1Var.X();
                    return null;
                }
                throw new ry1("Expecting number, got: " + kz1VarB0 + "; at path " + jz1Var.v());
        }
    }

    @Override // defpackage.ys4
    public final void write(tz1 tz1Var, Object obj) throws IOException {
        String str;
        switch (this.a) {
            case 0:
                Date date = (Date) obj;
                if (date == null) {
                    tz1Var.z();
                    return;
                }
                DateFormat dateFormat = (DateFormat) ((ArrayList) this.b).get(0);
                synchronized (((ArrayList) this.b)) {
                    str = dateFormat.format(date);
                    break;
                }
                tz1Var.T(str);
                return;
            default:
                tz1Var.Q((Number) obj);
                return;
        }
    }

    public mn0(xe4 xe4Var) {
        this.b = xe4Var;
    }
}
