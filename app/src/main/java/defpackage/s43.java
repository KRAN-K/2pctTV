package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import org.clipbox.player.R;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s43 extends v54 implements rf1 {
    public final /* synthetic */ int R = 1;
    public Object S;
    public long T;
    public int U;
    public int V;
    public Object W;
    public Object X;
    public Object Y;
    public Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s43(Context context, String str, String str2, qj0 qj0Var) {
        super(2, qj0Var);
        this.a0 = context;
        this.b0 = str;
        this.c0 = str2;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x02cb A[Catch: all -> 0x0056, TryCatch #12 {all -> 0x0056, blocks: (B:7:0x0042, B:203:0x0412, B:185:0x03a7, B:187:0x03ab, B:189:0x03af, B:191:0x03b5, B:193:0x03bd, B:196:0x03da, B:199:0x03e5, B:204:0x0417, B:206:0x041b, B:213:0x042c, B:216:0x0431, B:218:0x0436, B:222:0x0456, B:226:0x0485, B:228:0x04b2, B:229:0x04bb, B:231:0x04c4, B:239:0x0505, B:240:0x0509, B:244:0x0554, B:212:0x0429, B:12:0x006b, B:16:0x008e, B:183:0x03a3, B:19:0x009f, B:169:0x0347, B:173:0x034f, B:22:0x00ad, B:158:0x031a, B:143:0x02cb, B:145:0x02cf, B:147:0x02d5, B:149:0x02d9, B:151:0x02e0, B:153:0x02ff, B:155:0x0307, B:152:0x02f9, B:159:0x0321, B:161:0x0325, B:166:0x0332, B:174:0x0354, B:176:0x035b, B:179:0x0364, B:25:0x00bc, B:97:0x0213, B:103:0x0222, B:106:0x022a, B:107:0x0251, B:109:0x0255, B:112:0x025a, B:115:0x025f, B:117:0x0263, B:118:0x0277, B:120:0x027b, B:123:0x0282, B:141:0x02b5, B:129:0x0291, B:132:0x0296, B:137:0x02a5, B:128:0x028e, B:102:0x021f, B:28:0x00ce, B:80:0x01bd, B:84:0x01c4, B:31:0x00d8, B:51:0x013a, B:55:0x0141, B:34:0x00e5, B:36:0x00e9, B:43:0x00fe, B:46:0x0103, B:48:0x010a, B:72:0x0173, B:75:0x0178, B:89:0x01d3, B:94:0x020b, B:71:0x016f, B:42:0x00fa, B:52:0x013c, B:232:0x04da, B:234:0x04e8, B:81:0x01bf, B:209:0x0424, B:125:0x0289, B:170:0x0349, B:39:0x00f0, B:99:0x021a), top: B:280:0x0025, inners: #0, #1, #2, #5, #10, #11, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x02d9 A[Catch: all -> 0x0056, TryCatch #12 {all -> 0x0056, blocks: (B:7:0x0042, B:203:0x0412, B:185:0x03a7, B:187:0x03ab, B:189:0x03af, B:191:0x03b5, B:193:0x03bd, B:196:0x03da, B:199:0x03e5, B:204:0x0417, B:206:0x041b, B:213:0x042c, B:216:0x0431, B:218:0x0436, B:222:0x0456, B:226:0x0485, B:228:0x04b2, B:229:0x04bb, B:231:0x04c4, B:239:0x0505, B:240:0x0509, B:244:0x0554, B:212:0x0429, B:12:0x006b, B:16:0x008e, B:183:0x03a3, B:19:0x009f, B:169:0x0347, B:173:0x034f, B:22:0x00ad, B:158:0x031a, B:143:0x02cb, B:145:0x02cf, B:147:0x02d5, B:149:0x02d9, B:151:0x02e0, B:153:0x02ff, B:155:0x0307, B:152:0x02f9, B:159:0x0321, B:161:0x0325, B:166:0x0332, B:174:0x0354, B:176:0x035b, B:179:0x0364, B:25:0x00bc, B:97:0x0213, B:103:0x0222, B:106:0x022a, B:107:0x0251, B:109:0x0255, B:112:0x025a, B:115:0x025f, B:117:0x0263, B:118:0x0277, B:120:0x027b, B:123:0x0282, B:141:0x02b5, B:129:0x0291, B:132:0x0296, B:137:0x02a5, B:128:0x028e, B:102:0x021f, B:28:0x00ce, B:80:0x01bd, B:84:0x01c4, B:31:0x00d8, B:51:0x013a, B:55:0x0141, B:34:0x00e5, B:36:0x00e9, B:43:0x00fe, B:46:0x0103, B:48:0x010a, B:72:0x0173, B:75:0x0178, B:89:0x01d3, B:94:0x020b, B:71:0x016f, B:42:0x00fa, B:52:0x013c, B:232:0x04da, B:234:0x04e8, B:81:0x01bf, B:209:0x0424, B:125:0x0289, B:170:0x0349, B:39:0x00f0, B:99:0x021a), top: B:280:0x0025, inners: #0, #1, #2, #5, #10, #11, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x02f9 A[Catch: all -> 0x0056, TryCatch #12 {all -> 0x0056, blocks: (B:7:0x0042, B:203:0x0412, B:185:0x03a7, B:187:0x03ab, B:189:0x03af, B:191:0x03b5, B:193:0x03bd, B:196:0x03da, B:199:0x03e5, B:204:0x0417, B:206:0x041b, B:213:0x042c, B:216:0x0431, B:218:0x0436, B:222:0x0456, B:226:0x0485, B:228:0x04b2, B:229:0x04bb, B:231:0x04c4, B:239:0x0505, B:240:0x0509, B:244:0x0554, B:212:0x0429, B:12:0x006b, B:16:0x008e, B:183:0x03a3, B:19:0x009f, B:169:0x0347, B:173:0x034f, B:22:0x00ad, B:158:0x031a, B:143:0x02cb, B:145:0x02cf, B:147:0x02d5, B:149:0x02d9, B:151:0x02e0, B:153:0x02ff, B:155:0x0307, B:152:0x02f9, B:159:0x0321, B:161:0x0325, B:166:0x0332, B:174:0x0354, B:176:0x035b, B:179:0x0364, B:25:0x00bc, B:97:0x0213, B:103:0x0222, B:106:0x022a, B:107:0x0251, B:109:0x0255, B:112:0x025a, B:115:0x025f, B:117:0x0263, B:118:0x0277, B:120:0x027b, B:123:0x0282, B:141:0x02b5, B:129:0x0291, B:132:0x0296, B:137:0x02a5, B:128:0x028e, B:102:0x021f, B:28:0x00ce, B:80:0x01bd, B:84:0x01c4, B:31:0x00d8, B:51:0x013a, B:55:0x0141, B:34:0x00e5, B:36:0x00e9, B:43:0x00fe, B:46:0x0103, B:48:0x010a, B:72:0x0173, B:75:0x0178, B:89:0x01d3, B:94:0x020b, B:71:0x016f, B:42:0x00fa, B:52:0x013c, B:232:0x04da, B:234:0x04e8, B:81:0x01bf, B:209:0x0424, B:125:0x0289, B:170:0x0349, B:39:0x00f0, B:99:0x021a), top: B:280:0x0025, inners: #0, #1, #2, #5, #10, #11, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0307 A[Catch: all -> 0x0056, TryCatch #12 {all -> 0x0056, blocks: (B:7:0x0042, B:203:0x0412, B:185:0x03a7, B:187:0x03ab, B:189:0x03af, B:191:0x03b5, B:193:0x03bd, B:196:0x03da, B:199:0x03e5, B:204:0x0417, B:206:0x041b, B:213:0x042c, B:216:0x0431, B:218:0x0436, B:222:0x0456, B:226:0x0485, B:228:0x04b2, B:229:0x04bb, B:231:0x04c4, B:239:0x0505, B:240:0x0509, B:244:0x0554, B:212:0x0429, B:12:0x006b, B:16:0x008e, B:183:0x03a3, B:19:0x009f, B:169:0x0347, B:173:0x034f, B:22:0x00ad, B:158:0x031a, B:143:0x02cb, B:145:0x02cf, B:147:0x02d5, B:149:0x02d9, B:151:0x02e0, B:153:0x02ff, B:155:0x0307, B:152:0x02f9, B:159:0x0321, B:161:0x0325, B:166:0x0332, B:174:0x0354, B:176:0x035b, B:179:0x0364, B:25:0x00bc, B:97:0x0213, B:103:0x0222, B:106:0x022a, B:107:0x0251, B:109:0x0255, B:112:0x025a, B:115:0x025f, B:117:0x0263, B:118:0x0277, B:120:0x027b, B:123:0x0282, B:141:0x02b5, B:129:0x0291, B:132:0x0296, B:137:0x02a5, B:128:0x028e, B:102:0x021f, B:28:0x00ce, B:80:0x01bd, B:84:0x01c4, B:31:0x00d8, B:51:0x013a, B:55:0x0141, B:34:0x00e5, B:36:0x00e9, B:43:0x00fe, B:46:0x0103, B:48:0x010a, B:72:0x0173, B:75:0x0178, B:89:0x01d3, B:94:0x020b, B:71:0x016f, B:42:0x00fa, B:52:0x013c, B:232:0x04da, B:234:0x04e8, B:81:0x01bf, B:209:0x0424, B:125:0x0289, B:170:0x0349, B:39:0x00f0, B:99:0x021a), top: B:280:0x0025, inners: #0, #1, #2, #5, #10, #11, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0318  */
    /* JADX WARN: Code duplicated, block: B:158:0x031a A[Catch: all -> 0x0056, PHI: r0 r5 r8 r14 r15 r18 r24
  0x031a: PHI (r0v97 int) = (r0v86 int), (r0v98 int) binds: [B:156:0x0316, B:23:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x031a: PHI (r5v15 long) = (r5v13 long), (r5v16 long) binds: [B:156:0x0316, B:23:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x031a: PHI (r8v11 boolean) = (r8v8 boolean), (r8v12 boolean) binds: [B:156:0x0316, B:23:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x031a: PHI (r14v6 sk0) = (r14v5 sk0), (r14v8 sk0) binds: [B:156:0x0316, B:23:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x031a: PHI (r15v7 java.lang.String) = (r15v6 java.lang.String), (r15v8 java.lang.String) binds: [B:156:0x0316, B:23:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x031a: PHI (r18v6 b34) = (r18v5 b34), (r18v7 b34) binds: [B:156:0x0316, B:23:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x031a: PHI (r24v6 java.lang.String) = (r24v5 java.lang.String), (r24v7 java.lang.String) binds: [B:156:0x0316, B:23:0x00b0] A[DONT_GENERATE, DONT_INLINE], TryCatch #12 {all -> 0x0056, blocks: (B:7:0x0042, B:203:0x0412, B:185:0x03a7, B:187:0x03ab, B:189:0x03af, B:191:0x03b5, B:193:0x03bd, B:196:0x03da, B:199:0x03e5, B:204:0x0417, B:206:0x041b, B:213:0x042c, B:216:0x0431, B:218:0x0436, B:222:0x0456, B:226:0x0485, B:228:0x04b2, B:229:0x04bb, B:231:0x04c4, B:239:0x0505, B:240:0x0509, B:244:0x0554, B:212:0x0429, B:12:0x006b, B:16:0x008e, B:183:0x03a3, B:19:0x009f, B:169:0x0347, B:173:0x034f, B:22:0x00ad, B:158:0x031a, B:143:0x02cb, B:145:0x02cf, B:147:0x02d5, B:149:0x02d9, B:151:0x02e0, B:153:0x02ff, B:155:0x0307, B:152:0x02f9, B:159:0x0321, B:161:0x0325, B:166:0x0332, B:174:0x0354, B:176:0x035b, B:179:0x0364, B:25:0x00bc, B:97:0x0213, B:103:0x0222, B:106:0x022a, B:107:0x0251, B:109:0x0255, B:112:0x025a, B:115:0x025f, B:117:0x0263, B:118:0x0277, B:120:0x027b, B:123:0x0282, B:141:0x02b5, B:129:0x0291, B:132:0x0296, B:137:0x02a5, B:128:0x028e, B:102:0x021f, B:28:0x00ce, B:80:0x01bd, B:84:0x01c4, B:31:0x00d8, B:51:0x013a, B:55:0x0141, B:34:0x00e5, B:36:0x00e9, B:43:0x00fe, B:46:0x0103, B:48:0x010a, B:72:0x0173, B:75:0x0178, B:89:0x01d3, B:94:0x020b, B:71:0x016f, B:42:0x00fa, B:52:0x013c, B:232:0x04da, B:234:0x04e8, B:81:0x01bf, B:209:0x0424, B:125:0x0289, B:170:0x0349, B:39:0x00f0, B:99:0x021a), top: B:280:0x0025, inners: #0, #1, #2, #5, #10, #11, #13, #15 }] */
    /* JADX WARN: Path cross not found for [B:143:0x02cb, B:159:0x0321], limit reached: 271 */
    /* JADX WARN: Path cross not found for [B:159:0x0321, B:143:0x02cb], limit reached: 271 */
    /* JADX WARN: Path cross not found for [B:159:0x0321, B:147:0x02d5], limit reached: 271 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:156:0x0316 -> B:158:0x031a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:202:0x040e -> B:203:0x0412). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object d(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 1440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s43.d(java.lang.Object):java.lang.Object");
    }

    public static final int f(lj ljVar) {
        long jAbs = Math.abs(ljVar.a) + 5000;
        if (jAbs < 20000) {
            jAbs = 20000;
        }
        return (int) jAbs;
    }

    public static Object g(nj njVar, List list, int i, int i2, q43 q43Var) {
        return l46.g(jw0.a, new c70(njVar, list, i, i2, mj.R, (qj0) null), q43Var);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:106:0x03e1 A[DONT_INVERT, PHI: r0 r1 r4 r10 r11 r12 r13 r14
  0x03e1: PHI (r0v39 android.widget.TextView) = (r0v11 android.widget.TextView), (r0v42 android.widget.TextView) binds: [B:57:0x02c5, B:105:0x03df] A[DONT_GENERATE, DONT_INLINE]
  0x03e1: PHI (r1v48 lj) = (r1v19 lj), (r1v50 lj) binds: [B:57:0x02c5, B:105:0x03df] A[DONT_GENERATE, DONT_INLINE]
  0x03e1: PHI (r4v40 lj) = (r4v13 lj), (r4v44 lj) binds: [B:57:0x02c5, B:105:0x03df] A[DONT_GENERATE, DONT_INLINE]
  0x03e1: PHI (r10v40 java.util.List) = (r10v15 java.util.List), (r10v42 java.util.List) binds: [B:57:0x02c5, B:105:0x03df] A[DONT_GENERATE, DONT_INLINE]
  0x03e1: PHI (r11v40 th3) = (r11v12 th3), (r11v41 th3) binds: [B:57:0x02c5, B:105:0x03df] A[DONT_GENERATE, DONT_INLINE]
  0x03e1: PHI (r12v30 k9) = (r12v10 k9), (r12v31 k9) binds: [B:57:0x02c5, B:105:0x03df] A[DONT_GENERATE, DONT_INLINE]
  0x03e1: PHI (r13v25 org.clipbox.player.ui.PlayerActivity) = (r13v13 org.clipbox.player.ui.PlayerActivity), (r13v26 org.clipbox.player.ui.PlayerActivity) binds: [B:57:0x02c5, B:105:0x03df] A[DONT_GENERATE, DONT_INLINE]
  0x03e1: PHI (r14v17 nj) = (r14v12 nj), (r14v18 nj) binds: [B:57:0x02c5, B:105:0x03df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:107:0x03e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:115:0x040f  */
    /* JADX WARN: Code duplicated, block: B:118:0x042e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0437  */
    /* JADX WARN: Code duplicated, block: B:126:0x0443 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x044c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0450 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:34:0x022b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0235  */
    /* JADX WARN: Code duplicated, block: B:38:0x023c  */
    /* JADX WARN: Code duplicated, block: B:41:0x027a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0288  */
    /* JADX WARN: Code duplicated, block: B:45:0x0291  */
    /* JADX WARN: Code duplicated, block: B:47:0x029a  */
    /* JADX WARN: Code duplicated, block: B:50:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:54:0x02af A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:58:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:61:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:64:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:67:0x030c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0316 A[PHI: r1 r4 r7 r9 r10 r11 r13
  0x0316: PHI (r1v31 lj) = (r1v28 lj), (r1v34 lj) binds: [B:63:0x02f0, B:68:0x0310] A[DONT_GENERATE, DONT_INLINE]
  0x0316: PHI (r4v25 android.widget.TextView) = (r4v21 android.widget.TextView), (r4v27 android.widget.TextView) binds: [B:63:0x02f0, B:68:0x0310] A[DONT_GENERATE, DONT_INLINE]
  0x0316: PHI (r7v15 th3) = (r7v13 th3), (r7v17 th3) binds: [B:63:0x02f0, B:68:0x0310] A[DONT_GENERATE, DONT_INLINE]
  0x0316: PHI (r9v22 java.util.List) = (r9v19 java.util.List), (r9v25 java.util.List) binds: [B:63:0x02f0, B:68:0x0310] A[DONT_GENERATE, DONT_INLINE]
  0x0316: PHI (r10v24 org.clipbox.player.ui.PlayerActivity) = (r10v20 org.clipbox.player.ui.PlayerActivity), (r10v26 org.clipbox.player.ui.PlayerActivity) binds: [B:63:0x02f0, B:68:0x0310] A[DONT_GENERATE, DONT_INLINE]
  0x0316: PHI (r11v22 k9) = (r11v18 k9), (r11v25 k9) binds: [B:63:0x02f0, B:68:0x0310] A[DONT_GENERATE, DONT_INLINE]
  0x0316: PHI (r13v22 nj) = (r13v19 nj), (r13v23 nj) binds: [B:63:0x02f0, B:68:0x0310] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x031a  */
    /* JADX WARN: Code duplicated, block: B:77:0x033b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x034f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0351  */
    /* JADX WARN: Code duplicated, block: B:89:0x037f A[PHI: r0 r4 r7 r9 r10 r11 r12
  0x037f: PHI (r0v31 lj) = (r0v28 lj), (r0v32 lj) binds: [B:81:0x034f, B:86:0x0374] A[DONT_GENERATE, DONT_INLINE]
  0x037f: PHI (r4v32 android.widget.TextView) = (r4v29 android.widget.TextView), (r4v33 android.widget.TextView) binds: [B:81:0x034f, B:86:0x0374] A[DONT_GENERATE, DONT_INLINE]
  0x037f: PHI (r7v22 java.util.List) = (r7v20 java.util.List), (r7v24 java.util.List) binds: [B:81:0x034f, B:86:0x0374] A[DONT_GENERATE, DONT_INLINE]
  0x037f: PHI (r9v31 th3) = (r9v28 th3), (r9v33 th3) binds: [B:81:0x034f, B:86:0x0374] A[DONT_GENERATE, DONT_INLINE]
  0x037f: PHI (r10v32 k9) = (r10v29 k9), (r10v34 k9) binds: [B:81:0x034f, B:86:0x0374] A[DONT_GENERATE, DONT_INLINE]
  0x037f: PHI (r11v31 org.clipbox.player.ui.PlayerActivity) = (r11v28 org.clipbox.player.ui.PlayerActivity), (r11v33 org.clipbox.player.ui.PlayerActivity) binds: [B:81:0x034f, B:86:0x0374] A[DONT_GENERATE, DONT_INLINE]
  0x037f: PHI (r12v24 nj) = (r12v21 nj), (r12v25 nj) binds: [B:81:0x034f, B:86:0x0374] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x039f  */
    /* JADX WARN: Code duplicated, block: B:95:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:99:0x03ca A[PHI: r0 r1 r4 r5 r7 r9 r10 r11
  0x03ca: PHI (r0v43 lj) = (r0v36 lj), (r0v45 lj) binds: [B:94:0x03a6, B:98:0x03c8] A[DONT_GENERATE, DONT_INLINE]
  0x03ca: PHI (r1v51 lj) = (r1v45 lj), (r1v53 lj) binds: [B:94:0x03a6, B:98:0x03c8] A[DONT_GENERATE, DONT_INLINE]
  0x03ca: PHI (r4v45 android.widget.TextView) = (r4v37 android.widget.TextView), (r4v47 android.widget.TextView) binds: [B:94:0x03a6, B:98:0x03c8] A[DONT_GENERATE, DONT_INLINE]
  0x03ca: PHI (r5v23 java.util.List) = (r5v20 java.util.List), (r5v25 java.util.List) binds: [B:94:0x03a6, B:98:0x03c8] A[DONT_GENERATE, DONT_INLINE]
  0x03ca: PHI (r7v30 th3) = (r7v26 th3), (r7v32 th3) binds: [B:94:0x03a6, B:98:0x03c8] A[DONT_GENERATE, DONT_INLINE]
  0x03ca: PHI (r9v40 k9) = (r9v36 k9), (r9v41 k9) binds: [B:94:0x03a6, B:98:0x03c8] A[DONT_GENERATE, DONT_INLINE]
  0x03ca: PHI (r10v43 org.clipbox.player.ui.PlayerActivity) = (r10v37 org.clipbox.player.ui.PlayerActivity), (r10v44 org.clipbox.player.ui.PlayerActivity) binds: [B:94:0x03a6, B:98:0x03c8] A[DONT_GENERATE, DONT_INLINE]
  0x03ca: PHI (r11v42 nj) = (r11v37 nj), (r11v44 nj) binds: [B:94:0x03a6, B:98:0x03c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x036e, code lost:
    
        if (r1 == r3) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x03c4, code lost:
    
        if (r1 == r3) goto L117;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object h(defpackage.nj r20, org.clipbox.player.ui.PlayerActivity r21, defpackage.k9 r22, int r23, defpackage.th3 r24, java.util.List r25, android.widget.TextView r26, defpackage.sj0 r27) {
        /*
            Method dump skipped, instruction units count: 1134
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s43.h(nj, org.clipbox.player.ui.PlayerActivity, k9, int, th3, java.util.List, android.widget.TextView, sj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object j(nj njVar, PlayerActivity playerActivity, k9 k9Var, TextView textView, sj0 sj0Var) {
        r43 r43Var;
        int iA;
        if (sj0Var instanceof r43) {
            r43Var = (r43) sj0Var;
            int i = r43Var.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                r43Var.X = i - Integer.MIN_VALUE;
            } else {
                r43Var = new r43(sj0Var);
            }
        } else {
            r43Var = new r43(sj0Var);
        }
        Object obj = r43Var.W;
        tk0 tk0Var = tk0.R;
        int i2 = r43Var.X;
        if (i2 == 0) {
            o56.d(obj);
            iA = njVar.a() + 35;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = r43Var.V;
            TextView textView2 = r43Var.U;
            k9Var = r43Var.T;
            PlayerActivity playerActivity2 = r43Var.S;
            nj njVar2 = r43Var.R;
            o56.d(obj);
            textView = textView2;
            playerActivity = playerActivity2;
            iA = i3;
            njVar = njVar2;
        }
        while (njVar.a() < iA && playerActivity.Q8 && k9Var.isShowing()) {
            textView.setText(playerActivity.getString(R.string.subtitle_tapsync_progress_fmt, new Integer(njVar.a()), new Integer(iA)));
            r43Var.R = njVar;
            r43Var.S = playerActivity;
            r43Var.T = k9Var;
            r43Var.U = textView;
            r43Var.V = iA;
            r43Var.X = 1;
            if (x86.a(1000L, r43Var) == tk0Var) {
                return tk0Var;
            }
        }
        return Boolean.valueOf(playerActivity.Q8 && k9Var.isShowing());
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                s43 s43Var = new s43((PlayerActivity) this.Z, (TextView) this.a0, (b34) this.b0, (k9) this.c0, qj0Var);
                s43Var.S = obj;
                return s43Var;
            default:
                return new s43((Context) this.a0, (String) this.b0, (String) this.c0, qj0Var);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((s43) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:53:0x013c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0193 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0195 A[Catch: all -> 0x005a, TryCatch #1 {all -> 0x005a, blocks: (B:76:0x01ec, B:78:0x01f4, B:17:0x004f, B:63:0x0171, B:66:0x0195, B:68:0x01a5, B:71:0x01b9, B:72:0x01be, B:73:0x01c1), top: B:88:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01a5 A[Catch: all -> 0x005a, TryCatch #1 {all -> 0x005a, blocks: (B:76:0x01ec, B:78:0x01f4, B:17:0x004f, B:63:0x0171, B:66:0x0195, B:68:0x01a5, B:71:0x01b9, B:72:0x01be, B:73:0x01c1), top: B:88:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:75:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f4 A[Catch: all -> 0x005a, TRY_LEAVE, TryCatch #1 {all -> 0x005a, blocks: (B:76:0x01ec, B:78:0x01f4, B:17:0x004f, B:63:0x0171, B:66:0x0195, B:68:0x01a5, B:71:0x01b9, B:72:0x01be, B:73:0x01c1), top: B:88:0x004f }] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) throws Throwable {
        Context context;
        String str;
        go2 go2Var;
        String str2;
        go2 go2Var2;
        int i;
        Set set;
        Object objV;
        int i2;
        String str3;
        Context context2;
        go2 go2Var3;
        String str4;
        long j;
        boolean z;
        tw1 tw1VarH;
        Object objU;
        qw2 qw2VarN;
        long jLongValue;
        switch (this.R) {
            case 0:
                return d(obj);
            default:
                tk0 tk0Var = tk0.R;
                int i3 = this.V;
                qj0 qj0Var = null;
                try {
                    if (i3 == 0) {
                        o56.d(obj);
                        jo2 jo2Var = x64.i;
                        Context context3 = (Context) this.a0;
                        String str5 = (String) this.b0;
                        String str6 = (String) this.c0;
                        this.W = jo2Var;
                        this.S = context3;
                        this.X = str5;
                        this.Y = str6;
                        this.V = 1;
                        if (jo2Var.d(this) == tk0Var) {
                            return tk0Var;
                        }
                        context = context3;
                        str = str6;
                        go2Var = jo2Var;
                        str2 = str5;
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                tw1 tw1Var = (tw1) this.S;
                                go2Var2 = (go2) this.W;
                                try {
                                    o56.d(obj);
                                    go2Var3 = go2Var2;
                                    tw1VarH = tw1Var;
                                    objU = obj;
                                    if (((Boolean) objU).booleanValue()) {
                                        x64.e(tw1VarH);
                                        break;
                                    }
                                    go2Var = go2Var3;
                                    ((jo2) go2Var).e(null);
                                    return pu4.a;
                                } catch (Throwable th) {
                                    th = th;
                                    ((jo2) go2Var2).e(null);
                                    throw th;
                                }
                            }
                            i2 = this.U;
                            j = this.T;
                            set = (Set) this.Z;
                            str3 = (String) this.Y;
                            str4 = (String) this.X;
                            context2 = (Context) this.S;
                            go2Var3 = (go2) this.W;
                            try {
                                o56.d(obj);
                                objV = ((em3) obj).R;
                                z = objV instanceof dm3;
                                long j2 = j / ((long) 1000);
                                set.size();
                                j93 j93Var = j93.a;
                                xv1.c(context2);
                                j93.v(context2).edit().putBoolean("sync_positions_pending", z).apply();
                                if (!z) {
                                    if (i2 != 0) {
                                        x64.k.put(str3, new Long(j));
                                        qw2VarN = j93.N(context2, str3);
                                        if (qw2VarN != null) {
                                            jLongValue = ((Number) qw2VarN.R).longValue();
                                        } else {
                                            jLongValue = 0;
                                        }
                                        Context context4 = context2;
                                        j93.Z(context4, str3, jLongValue, j);
                                        context2 = context4;
                                    }
                                    j93.o(context2, set);
                                }
                                x64 x64Var = x64.a;
                                tw1VarH = x64.h(context2);
                                String string = tw1VarH.toString();
                                xv1.e(string, "toString(...)");
                                o64 o64Var = new o64(str4, tw1VarH, qj0Var, 1);
                                this.W = go2Var3;
                                this.S = tw1VarH;
                                this.X = null;
                                this.Y = null;
                                this.Z = null;
                                this.V = 3;
                                objU = x64Var.u("settings", string, o64Var, this);
                                if (objU == tk0Var) {
                                    return tk0Var;
                                }
                                if (((Boolean) objU).booleanValue()) {
                                    x64.e(tw1VarH);
                                    break;
                                }
                                go2Var = go2Var3;
                                ((jo2) go2Var).e(null);
                                return pu4.a;
                            } catch (Throwable th2) {
                                th = th2;
                                go2Var2 = go2Var3;
                                ((jo2) go2Var2).e(null);
                                throw th;
                            }
                        }
                        String str7 = (String) this.Y;
                        String str8 = (String) this.X;
                        Context context5 = (Context) this.S;
                        go2Var = (go2) this.W;
                        o56.d(obj);
                        str = str7;
                        str2 = str8;
                        context = context5;
                    }
                    if (!x64.j) {
                        j93 j93Var2 = j93.a;
                        xv1.c(context);
                        if (xv1.a(j93Var2.d(context), str2)) {
                            long jW = j93.w(context, str);
                            Set setM0 = j93.m0(context);
                            if (jW <= 0) {
                                i = 0;
                            } else {
                                Long l = (Long) x64.k.get(str);
                                if (l == null) {
                                    l = new Long(0L);
                                }
                                if (Math.abs(jW - l.longValue()) >= 30000) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                            }
                            if (i != 0 || !setM0.isEmpty()) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                if (i != 0) {
                                    linkedHashMap.put(str, new Long(jW));
                                    Integer numK = j24.k(c24.j0(str, ':'));
                                    if (numK != null) {
                                        int iIntValue = numK.intValue();
                                        float fU0 = j93.u0(context, iIntValue);
                                        if (fU0 > 0.0f) {
                                            linkedHashMap.put("wprog:" + iIntValue, new Long(q46.e((long) (1000.0f * fU0), 1L, 1000L)));
                                        }
                                    }
                                }
                                cr crVar = cr.a;
                                Set setH = i != 0 ? cu3.h(str) : n21.R;
                                this.W = go2Var;
                                this.S = context;
                                this.X = str2;
                                this.Y = str;
                                this.Z = setM0;
                                this.T = jW;
                                this.U = i;
                                this.V = 2;
                                set = setM0;
                                objV = crVar.V(str2, linkedHashMap, set, setH, this);
                                if (objV == tk0Var) {
                                    return tk0Var;
                                }
                                i2 = i;
                                str3 = str;
                                context2 = context;
                                go2Var3 = go2Var;
                                str4 = str2;
                                j = jW;
                                z = objV instanceof dm3;
                                long j3 = j / ((long) 1000);
                                set.size();
                                j93 j93Var3 = j93.a;
                                xv1.c(context2);
                                j93.v(context2).edit().putBoolean("sync_positions_pending", z).apply();
                                if (!z) {
                                    if (i2 != 0) {
                                        x64.k.put(str3, new Long(j));
                                        qw2VarN = j93.N(context2, str3);
                                        if (qw2VarN != null) {
                                            jLongValue = ((Number) qw2VarN.R).longValue();
                                        } else {
                                            jLongValue = 0;
                                        }
                                        Context context6 = context2;
                                        j93.Z(context6, str3, jLongValue, j);
                                        context2 = context6;
                                    }
                                    j93.o(context2, set);
                                }
                                x64 x64Var2 = x64.a;
                                tw1VarH = x64.h(context2);
                                String string2 = tw1VarH.toString();
                                xv1.e(string2, "toString(...)");
                                o64 o64Var2 = new o64(str4, tw1VarH, qj0Var, 1);
                                this.W = go2Var3;
                                this.S = tw1VarH;
                                this.X = null;
                                this.Y = null;
                                this.Z = null;
                                this.V = 3;
                                objU = x64Var2.u("settings", string2, o64Var2, this);
                                if (objU == tk0Var) {
                                    return tk0Var;
                                }
                                if (((Boolean) objU).booleanValue()) {
                                    x64.e(tw1VarH);
                                }
                                go2Var = go2Var3;
                            }
                            break;
                        }
                    }
                    ((jo2) go2Var).e(null);
                    return pu4.a;
                } catch (Throwable th3) {
                    th = th3;
                    go2Var2 = go2Var;
                    ((jo2) go2Var2).e(null);
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s43(PlayerActivity playerActivity, TextView textView, b34 b34Var, k9 k9Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.Z = playerActivity;
        this.a0 = textView;
        this.b0 = b34Var;
        this.c0 = k9Var;
    }
}
