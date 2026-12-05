package defpackage;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pt2 implements HostnameVerifier {
    public static final pt2 a = new pt2();

    public static List a(X509Certificate x509Certificate, int i) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames != null) {
                ArrayList arrayList = new ArrayList();
                for (List<?> list : subjectAlternativeNames) {
                    if (list != null && list.size() >= 2 && xv1.a(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                        arrayList.add((String) obj);
                    }
                }
                return arrayList;
            }
        } catch (CertificateParsingException unused) {
        }
        return j21.R;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00f1  */
    public static boolean b(String str, X509Certificate x509Certificate) {
        boolean zA;
        int length;
        xv1.f(str, "host");
        byte[] bArr = kw4.a;
        if (kw4.f.d(str)) {
            String strC = ye6.c(str);
            List listA = a(x509Certificate, 7);
            if (!listA.isEmpty()) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    if (xv1.a(strC, ye6.c((String) it.next()))) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (str.length() == ((int) yb6.a(str))) {
            Locale locale = Locale.US;
            str = sc0.j(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
        }
        List<String> listA2 = a(x509Certificate, 2);
        if (!listA2.isEmpty()) {
            for (String strJ : listA2) {
                if (str.length() == 0 || k24.u(str, ".", false) || k24.m(str, "..", false) || strJ == null || strJ.length() == 0 || k24.u(strJ, ".", false) || k24.m(strJ, "..", false)) {
                    zA = false;
                } else {
                    String strConcat = !k24.m(str, ".", false) ? str.concat(".") : str;
                    if (!k24.m(strJ, ".", false)) {
                        strJ = strJ.concat(".");
                    }
                    if (strJ.length() == ((int) yb6.a(strJ))) {
                        Locale locale2 = Locale.US;
                        strJ = sc0.j(locale2, "US", strJ, locale2, "this as java.lang.String).toLowerCase(locale)");
                    }
                    if (!c24.w(strJ, "*", false)) {
                        zA = xv1.a(strConcat, strJ);
                    } else if (!k24.u(strJ, "*.", false) || c24.G(strJ, '*', 1, 4) != -1 || strConcat.length() < strJ.length() || "*.".equals(strJ)) {
                        zA = false;
                    } else {
                        String strSubstring = strJ.substring(1);
                        xv1.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                        if (k24.m(strConcat, strSubstring, false) && ((length = strConcat.length() - strSubstring.length()) <= 0 || c24.L(strConcat, '.', length - 1, 4) == -1)) {
                            zA = true;
                        } else {
                            zA = false;
                        }
                    }
                }
                if (zA) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        xv1.f(str, "host");
        xv1.f(sSLSession, "session");
        if (str.length() == ((int) yb6.a(str))) {
            try {
                Certificate certificate = sSLSession.getPeerCertificates()[0];
                xv1.d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                return b(str, (X509Certificate) certificate);
            } catch (SSLException unused) {
            }
        }
        return false;
    }
}
