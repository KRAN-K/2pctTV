package defpackage;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mk4 {
    public static volatile boolean b;
    public static final ut2 d;
    public static final mk4 a = new mk4();
    public static final ConcurrentHashMap c = new ConcurrentHashMap();

    static {
        tt2 tt2Var = new tt2();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2Var.b(3L, timeUnit);
        tt2Var.e(3L, timeUnit);
        d = new ut2(tt2Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a5, code lost:
    
        if (r10 == r2) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.google.mlkit.nl.translate.Translator] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [com.google.mlkit.nl.translate.Translator, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [com.google.mlkit.nl.translate.Translator] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(java.lang.String r8, java.lang.String r9, defpackage.sj0 r10) {
        /*
            mk4 r0 = defpackage.mk4.a
            boolean r1 = r10 instanceof defpackage.kk4
            if (r1 == 0) goto L15
            r1 = r10
            kk4 r1 = (defpackage.kk4) r1
            int r2 = r1.V
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.V = r2
            goto L1a
        L15:
            kk4 r1 = new kk4
            r1.<init>(r10)
        L1a:
            java.lang.Object r10 = r1.U
            tk0 r2 = defpackage.tk0.R
            int r3 = r1.V
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L46
            if (r3 == r5) goto L3a
            if (r3 != r4) goto L32
            java.lang.Object r8 = r1.S
            com.google.mlkit.nl.translate.Translator r8 = (com.google.mlkit.nl.translate.Translator) r8
            defpackage.o56.d(r10)     // Catch: java.lang.Throwable -> Lbe
            goto La8
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            com.google.mlkit.nl.translate.Translator r8 = r1.T
            java.lang.Object r9 = r1.S
            java.lang.String r9 = (java.lang.String) r9
            mk4 r0 = r1.R
            defpackage.o56.d(r10)     // Catch: java.lang.Throwable -> Lbe
            goto L90
        L46:
            defpackage.o56.d(r10)
            java.lang.String r9 = com.google.mlkit.nl.translate.TranslateLanguage.fromLanguageTag(r9)
            if (r9 != 0) goto L50
            return r6
        L50:
            com.google.mlkit.nl.translate.TranslatorOptions$Builder r10 = new com.google.mlkit.nl.translate.TranslatorOptions$Builder
            r10.<init>()
            java.lang.String r3 = "en"
            com.google.mlkit.nl.translate.TranslatorOptions$Builder r10 = r10.setSourceLanguage(r3)
            com.google.mlkit.nl.translate.TranslatorOptions$Builder r9 = r10.setTargetLanguage(r9)
            com.google.mlkit.nl.translate.TranslatorOptions r9 = r9.build()
            com.google.mlkit.nl.translate.Translator r9 = com.google.mlkit.nl.translate.Translation.getClient(r9)
            java.lang.String r10 = "getClient(...)"
            defpackage.xv1.e(r9, r10)
            com.google.mlkit.common.model.DownloadConditions$Builder r10 = new com.google.mlkit.common.model.DownloadConditions$Builder     // Catch: java.lang.Throwable -> Lbd
            r10.<init>()     // Catch: java.lang.Throwable -> Lbd
            com.google.mlkit.common.model.DownloadConditions r10 = r10.build()     // Catch: java.lang.Throwable -> Lbd
            g94 r10 = r9.downloadModelIfNeeded(r10)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r3 = "downloadModelIfNeeded(...)"
            defpackage.xv1.e(r10, r3)     // Catch: java.lang.Throwable -> Lbd
            r1.R = r0     // Catch: java.lang.Throwable -> Lbd
            r1.S = r8     // Catch: java.lang.Throwable -> Lbd
            r1.T = r9     // Catch: java.lang.Throwable -> Lbd
            r1.V = r5     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r10 = defpackage.r86.a(r10, r1)     // Catch: java.lang.Throwable -> Lbd
            if (r10 != r2) goto L8d
            goto La7
        L8d:
            r7 = r9
            r9 = r8
            r8 = r7
        L90:
            g94 r9 = r8.translate(r9)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r10 = "translate(...)"
            defpackage.xv1.e(r9, r10)     // Catch: java.lang.Throwable -> Lbe
            r1.R = r0     // Catch: java.lang.Throwable -> Lbe
            r1.S = r8     // Catch: java.lang.Throwable -> Lbe
            r1.T = r6     // Catch: java.lang.Throwable -> Lbe
            r1.V = r4     // Catch: java.lang.Throwable -> Lbe
            java.lang.Object r10 = defpackage.r86.a(r9, r1)     // Catch: java.lang.Throwable -> Lbe
            if (r10 != r2) goto La8
        La7:
            return r2
        La8:
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10     // Catch: java.lang.Throwable -> Lbe
            boolean r9 = defpackage.c24.J(r10)     // Catch: java.lang.Throwable -> Lbe
            if (r9 == 0) goto Lb1
            r10 = r6
        Lb1:
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Throwable -> Lbe
            r8.close()     // Catch: java.lang.Throwable -> Lb7
            goto Lbb
        Lb7:
            r8 = move-exception
            defpackage.o56.a(r8)
        Lbb:
            r6 = r10
            goto Lc6
        Lbd:
            r8 = r9
        Lbe:
            r8.close()     // Catch: java.lang.Throwable -> Lc2
            goto Lc6
        Lc2:
            r8 = move-exception
            defpackage.o56.a(r8)
        Lc6:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk4.a(java.lang.String, java.lang.String, sj0):java.lang.Object");
    }

    public static Object b(Context context, String str, sj0 sj0Var) {
        return l46.g(jw0.b, new f33(context, str, null), sj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00df  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:48:0x011a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0124  */
    /* JADX WARN: Code duplicated, block: B:54:0x012e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0136  */
    /* JADX WARN: Code duplicated, block: B:57:0x013a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0144  */
    /* JADX WARN: Code duplicated, block: B:62:0x0148  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a2 -> B:42:0x00d7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00c7 -> B:41:0x00cd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object c(android.content.Context r13, java.lang.String r14, defpackage.sj0 r15) {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk4.c(android.content.Context, java.lang.String, sj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Context context, String str, boolean z, sj0 sj0Var) {
        lk4 lk4Var;
        String strSubstring;
        String strSubstring2;
        String str2;
        String str3;
        if (sj0Var instanceof lk4) {
            lk4Var = (lk4) sj0Var;
            int i = lk4Var.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                lk4Var.V = i - Integer.MIN_VALUE;
            } else {
                lk4Var = new lk4(this, sj0Var);
            }
        } else {
            lk4Var = new lk4(this, sj0Var);
        }
        Object obj = lk4Var.T;
        tk0 tk0Var = tk0.R;
        int i2 = lk4Var.V;
        if (i2 == 0) {
            o56.d(obj);
            if (z || c24.J(str)) {
                return str;
            }
            int length = str.length();
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    strSubstring = str;
                    break;
                }
                if (!p66.d(str.charAt(i3))) {
                    strSubstring = str.substring(0, i3);
                    xv1.e(strSubstring, "substring(...)");
                    break;
                }
                i3++;
            }
            int iD = c24.D(str);
            while (true) {
                if (-1 >= iD) {
                    strSubstring2 = str;
                    break;
                }
                if (!p66.d(str.charAt(iD))) {
                    strSubstring2 = str.substring(iD + 1);
                    xv1.e(strSubstring2, "substring(...)");
                    break;
                }
                iD--;
            }
            String strSubstring3 = str.substring(strSubstring.length(), str.length() - strSubstring2.length());
            xv1.e(strSubstring3, "substring(...)");
            if (c24.J(strSubstring3)) {
                return str;
            }
            lk4Var.R = strSubstring2;
            lk4Var.S = strSubstring;
            lk4Var.V = 1;
            Object objB = b(context, strSubstring3, lk4Var);
            if (objB == tk0Var) {
                return tk0Var;
            }
            str2 = strSubstring2;
            obj = objB;
            str3 = strSubstring;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = lk4Var.S;
            str2 = lk4Var.R;
            o56.d(obj);
        }
        return str3 + obj + str2;
    }
}
