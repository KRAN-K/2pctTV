package defpackage;

import android.os.SystemClock;
import android.webkit.WebView;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionUriBuilder;
import java.util.Iterator;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class c23 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;

    public /* synthetic */ c23(int i, PlayerActivity playerActivity) {
        this.R = i;
        this.S = playerActivity;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0197  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a7 A[Catch: all -> 0x02e8, TryCatch #5 {all -> 0x02e8, blocks: (B:77:0x00ff, B:79:0x0105, B:84:0x010f, B:85:0x011a, B:87:0x0123, B:89:0x012a, B:130:0x01a7, B:132:0x01b4, B:134:0x01bb, B:136:0x01c3, B:138:0x01cd, B:140:0x01d8, B:141:0x01db, B:142:0x01e1, B:143:0x01e4, B:145:0x01ee, B:147:0x01f4, B:149:0x0200, B:150:0x0205, B:152:0x020b, B:154:0x020f, B:156:0x0216, B:158:0x0222, B:169:0x023e, B:172:0x0243, B:197:0x028c, B:200:0x0291, B:196:0x0288, B:168:0x023a, B:201:0x0293, B:203:0x02a8, B:205:0x02ac, B:207:0x02b2, B:209:0x02b8, B:210:0x02bb, B:211:0x02c0, B:213:0x02c6, B:215:0x02cc, B:217:0x02d4, B:220:0x02df, B:222:0x02e5, B:94:0x0138, B:125:0x019d, B:128:0x01a2, B:124:0x0199, B:173:0x0247, B:175:0x024b, B:177:0x0251, B:179:0x0255, B:181:0x025c, B:183:0x026b, B:189:0x0275, B:191:0x0279, B:193:0x027f, B:95:0x013a, B:97:0x013e, B:99:0x0144, B:101:0x0148, B:103:0x014f, B:105:0x015e, B:111:0x0168, B:113:0x016c, B:114:0x0176, B:116:0x017d, B:159:0x0224, B:161:0x0228, B:163:0x022f, B:218:0x02d9), top: B:326:0x00ff, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x01b4 A[Catch: all -> 0x02e8, TryCatch #5 {all -> 0x02e8, blocks: (B:77:0x00ff, B:79:0x0105, B:84:0x010f, B:85:0x011a, B:87:0x0123, B:89:0x012a, B:130:0x01a7, B:132:0x01b4, B:134:0x01bb, B:136:0x01c3, B:138:0x01cd, B:140:0x01d8, B:141:0x01db, B:142:0x01e1, B:143:0x01e4, B:145:0x01ee, B:147:0x01f4, B:149:0x0200, B:150:0x0205, B:152:0x020b, B:154:0x020f, B:156:0x0216, B:158:0x0222, B:169:0x023e, B:172:0x0243, B:197:0x028c, B:200:0x0291, B:196:0x0288, B:168:0x023a, B:201:0x0293, B:203:0x02a8, B:205:0x02ac, B:207:0x02b2, B:209:0x02b8, B:210:0x02bb, B:211:0x02c0, B:213:0x02c6, B:215:0x02cc, B:217:0x02d4, B:220:0x02df, B:222:0x02e5, B:94:0x0138, B:125:0x019d, B:128:0x01a2, B:124:0x0199, B:173:0x0247, B:175:0x024b, B:177:0x0251, B:179:0x0255, B:181:0x025c, B:183:0x026b, B:189:0x0275, B:191:0x0279, B:193:0x027f, B:95:0x013a, B:97:0x013e, B:99:0x0144, B:101:0x0148, B:103:0x014f, B:105:0x015e, B:111:0x0168, B:113:0x016c, B:114:0x0176, B:116:0x017d, B:159:0x0224, B:161:0x0228, B:163:0x022f, B:218:0x02d9), top: B:326:0x00ff, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x01bb A[Catch: all -> 0x02e8, TryCatch #5 {all -> 0x02e8, blocks: (B:77:0x00ff, B:79:0x0105, B:84:0x010f, B:85:0x011a, B:87:0x0123, B:89:0x012a, B:130:0x01a7, B:132:0x01b4, B:134:0x01bb, B:136:0x01c3, B:138:0x01cd, B:140:0x01d8, B:141:0x01db, B:142:0x01e1, B:143:0x01e4, B:145:0x01ee, B:147:0x01f4, B:149:0x0200, B:150:0x0205, B:152:0x020b, B:154:0x020f, B:156:0x0216, B:158:0x0222, B:169:0x023e, B:172:0x0243, B:197:0x028c, B:200:0x0291, B:196:0x0288, B:168:0x023a, B:201:0x0293, B:203:0x02a8, B:205:0x02ac, B:207:0x02b2, B:209:0x02b8, B:210:0x02bb, B:211:0x02c0, B:213:0x02c6, B:215:0x02cc, B:217:0x02d4, B:220:0x02df, B:222:0x02e5, B:94:0x0138, B:125:0x019d, B:128:0x01a2, B:124:0x0199, B:173:0x0247, B:175:0x024b, B:177:0x0251, B:179:0x0255, B:181:0x025c, B:183:0x026b, B:189:0x0275, B:191:0x0279, B:193:0x027f, B:95:0x013a, B:97:0x013e, B:99:0x0144, B:101:0x0148, B:103:0x014f, B:105:0x015e, B:111:0x0168, B:113:0x016c, B:114:0x0176, B:116:0x017d, B:159:0x0224, B:161:0x0228, B:163:0x022f, B:218:0x02d9), top: B:326:0x00ff, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x01c3 A[Catch: all -> 0x02e8, TryCatch #5 {all -> 0x02e8, blocks: (B:77:0x00ff, B:79:0x0105, B:84:0x010f, B:85:0x011a, B:87:0x0123, B:89:0x012a, B:130:0x01a7, B:132:0x01b4, B:134:0x01bb, B:136:0x01c3, B:138:0x01cd, B:140:0x01d8, B:141:0x01db, B:142:0x01e1, B:143:0x01e4, B:145:0x01ee, B:147:0x01f4, B:149:0x0200, B:150:0x0205, B:152:0x020b, B:154:0x020f, B:156:0x0216, B:158:0x0222, B:169:0x023e, B:172:0x0243, B:197:0x028c, B:200:0x0291, B:196:0x0288, B:168:0x023a, B:201:0x0293, B:203:0x02a8, B:205:0x02ac, B:207:0x02b2, B:209:0x02b8, B:210:0x02bb, B:211:0x02c0, B:213:0x02c6, B:215:0x02cc, B:217:0x02d4, B:220:0x02df, B:222:0x02e5, B:94:0x0138, B:125:0x019d, B:128:0x01a2, B:124:0x0199, B:173:0x0247, B:175:0x024b, B:177:0x0251, B:179:0x0255, B:181:0x025c, B:183:0x026b, B:189:0x0275, B:191:0x0279, B:193:0x027f, B:95:0x013a, B:97:0x013e, B:99:0x0144, B:101:0x0148, B:103:0x014f, B:105:0x015e, B:111:0x0168, B:113:0x016c, B:114:0x0176, B:116:0x017d, B:159:0x0224, B:161:0x0228, B:163:0x022f, B:218:0x02d9), top: B:326:0x00ff, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x01d8 A[Catch: all -> 0x02e8, TryCatch #5 {all -> 0x02e8, blocks: (B:77:0x00ff, B:79:0x0105, B:84:0x010f, B:85:0x011a, B:87:0x0123, B:89:0x012a, B:130:0x01a7, B:132:0x01b4, B:134:0x01bb, B:136:0x01c3, B:138:0x01cd, B:140:0x01d8, B:141:0x01db, B:142:0x01e1, B:143:0x01e4, B:145:0x01ee, B:147:0x01f4, B:149:0x0200, B:150:0x0205, B:152:0x020b, B:154:0x020f, B:156:0x0216, B:158:0x0222, B:169:0x023e, B:172:0x0243, B:197:0x028c, B:200:0x0291, B:196:0x0288, B:168:0x023a, B:201:0x0293, B:203:0x02a8, B:205:0x02ac, B:207:0x02b2, B:209:0x02b8, B:210:0x02bb, B:211:0x02c0, B:213:0x02c6, B:215:0x02cc, B:217:0x02d4, B:220:0x02df, B:222:0x02e5, B:94:0x0138, B:125:0x019d, B:128:0x01a2, B:124:0x0199, B:173:0x0247, B:175:0x024b, B:177:0x0251, B:179:0x0255, B:181:0x025c, B:183:0x026b, B:189:0x0275, B:191:0x0279, B:193:0x027f, B:95:0x013a, B:97:0x013e, B:99:0x0144, B:101:0x0148, B:103:0x014f, B:105:0x015e, B:111:0x0168, B:113:0x016c, B:114:0x0176, B:116:0x017d, B:159:0x0224, B:161:0x0228, B:163:0x022f, B:218:0x02d9), top: B:326:0x00ff, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x01ee A[Catch: all -> 0x02e8, TryCatch #5 {all -> 0x02e8, blocks: (B:77:0x00ff, B:79:0x0105, B:84:0x010f, B:85:0x011a, B:87:0x0123, B:89:0x012a, B:130:0x01a7, B:132:0x01b4, B:134:0x01bb, B:136:0x01c3, B:138:0x01cd, B:140:0x01d8, B:141:0x01db, B:142:0x01e1, B:143:0x01e4, B:145:0x01ee, B:147:0x01f4, B:149:0x0200, B:150:0x0205, B:152:0x020b, B:154:0x020f, B:156:0x0216, B:158:0x0222, B:169:0x023e, B:172:0x0243, B:197:0x028c, B:200:0x0291, B:196:0x0288, B:168:0x023a, B:201:0x0293, B:203:0x02a8, B:205:0x02ac, B:207:0x02b2, B:209:0x02b8, B:210:0x02bb, B:211:0x02c0, B:213:0x02c6, B:215:0x02cc, B:217:0x02d4, B:220:0x02df, B:222:0x02e5, B:94:0x0138, B:125:0x019d, B:128:0x01a2, B:124:0x0199, B:173:0x0247, B:175:0x024b, B:177:0x0251, B:179:0x0255, B:181:0x025c, B:183:0x026b, B:189:0x0275, B:191:0x0279, B:193:0x027f, B:95:0x013a, B:97:0x013e, B:99:0x0144, B:101:0x0148, B:103:0x014f, B:105:0x015e, B:111:0x0168, B:113:0x016c, B:114:0x0176, B:116:0x017d, B:159:0x0224, B:161:0x0228, B:163:0x022f, B:218:0x02d9), top: B:326:0x00ff, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0200 A[Catch: all -> 0x02e8, TryCatch #5 {all -> 0x02e8, blocks: (B:77:0x00ff, B:79:0x0105, B:84:0x010f, B:85:0x011a, B:87:0x0123, B:89:0x012a, B:130:0x01a7, B:132:0x01b4, B:134:0x01bb, B:136:0x01c3, B:138:0x01cd, B:140:0x01d8, B:141:0x01db, B:142:0x01e1, B:143:0x01e4, B:145:0x01ee, B:147:0x01f4, B:149:0x0200, B:150:0x0205, B:152:0x020b, B:154:0x020f, B:156:0x0216, B:158:0x0222, B:169:0x023e, B:172:0x0243, B:197:0x028c, B:200:0x0291, B:196:0x0288, B:168:0x023a, B:201:0x0293, B:203:0x02a8, B:205:0x02ac, B:207:0x02b2, B:209:0x02b8, B:210:0x02bb, B:211:0x02c0, B:213:0x02c6, B:215:0x02cc, B:217:0x02d4, B:220:0x02df, B:222:0x02e5, B:94:0x0138, B:125:0x019d, B:128:0x01a2, B:124:0x0199, B:173:0x0247, B:175:0x024b, B:177:0x0251, B:179:0x0255, B:181:0x025c, B:183:0x026b, B:189:0x0275, B:191:0x0279, B:193:0x027f, B:95:0x013a, B:97:0x013e, B:99:0x0144, B:101:0x0148, B:103:0x014f, B:105:0x015e, B:111:0x0168, B:113:0x016c, B:114:0x0176, B:116:0x017d, B:159:0x0224, B:161:0x0228, B:163:0x022f, B:218:0x02d9), top: B:326:0x00ff, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x020b A[Catch: all -> 0x02e8, TryCatch #5 {all -> 0x02e8, blocks: (B:77:0x00ff, B:79:0x0105, B:84:0x010f, B:85:0x011a, B:87:0x0123, B:89:0x012a, B:130:0x01a7, B:132:0x01b4, B:134:0x01bb, B:136:0x01c3, B:138:0x01cd, B:140:0x01d8, B:141:0x01db, B:142:0x01e1, B:143:0x01e4, B:145:0x01ee, B:147:0x01f4, B:149:0x0200, B:150:0x0205, B:152:0x020b, B:154:0x020f, B:156:0x0216, B:158:0x0222, B:169:0x023e, B:172:0x0243, B:197:0x028c, B:200:0x0291, B:196:0x0288, B:168:0x023a, B:201:0x0293, B:203:0x02a8, B:205:0x02ac, B:207:0x02b2, B:209:0x02b8, B:210:0x02bb, B:211:0x02c0, B:213:0x02c6, B:215:0x02cc, B:217:0x02d4, B:220:0x02df, B:222:0x02e5, B:94:0x0138, B:125:0x019d, B:128:0x01a2, B:124:0x0199, B:173:0x0247, B:175:0x024b, B:177:0x0251, B:179:0x0255, B:181:0x025c, B:183:0x026b, B:189:0x0275, B:191:0x0279, B:193:0x027f, B:95:0x013a, B:97:0x013e, B:99:0x0144, B:101:0x0148, B:103:0x014f, B:105:0x015e, B:111:0x0168, B:113:0x016c, B:114:0x0176, B:116:0x017d, B:159:0x0224, B:161:0x0228, B:163:0x022f, B:218:0x02d9), top: B:326:0x00ff, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0238  */
    /* JADX WARN: Code duplicated, block: B:171:0x0242  */
    /* JADX WARN: Code duplicated, block: B:195:0x0286  */
    /* JADX WARN: Code duplicated, block: B:199:0x0290  */
    /* JADX WARN: Code duplicated, block: B:201:0x0293 A[Catch: all -> 0x02e8, TryCatch #5 {all -> 0x02e8, blocks: (B:77:0x00ff, B:79:0x0105, B:84:0x010f, B:85:0x011a, B:87:0x0123, B:89:0x012a, B:130:0x01a7, B:132:0x01b4, B:134:0x01bb, B:136:0x01c3, B:138:0x01cd, B:140:0x01d8, B:141:0x01db, B:142:0x01e1, B:143:0x01e4, B:145:0x01ee, B:147:0x01f4, B:149:0x0200, B:150:0x0205, B:152:0x020b, B:154:0x020f, B:156:0x0216, B:158:0x0222, B:169:0x023e, B:172:0x0243, B:197:0x028c, B:200:0x0291, B:196:0x0288, B:168:0x023a, B:201:0x0293, B:203:0x02a8, B:205:0x02ac, B:207:0x02b2, B:209:0x02b8, B:210:0x02bb, B:211:0x02c0, B:213:0x02c6, B:215:0x02cc, B:217:0x02d4, B:220:0x02df, B:222:0x02e5, B:94:0x0138, B:125:0x019d, B:128:0x01a2, B:124:0x0199, B:173:0x0247, B:175:0x024b, B:177:0x0251, B:179:0x0255, B:181:0x025c, B:183:0x026b, B:189:0x0275, B:191:0x0279, B:193:0x027f, B:95:0x013a, B:97:0x013e, B:99:0x0144, B:101:0x0148, B:103:0x014f, B:105:0x015e, B:111:0x0168, B:113:0x016c, B:114:0x0176, B:116:0x017d, B:159:0x0224, B:161:0x0228, B:163:0x022f, B:218:0x02d9), top: B:326:0x00ff, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x02a8 A[Catch: all -> 0x02e8, TryCatch #5 {all -> 0x02e8, blocks: (B:77:0x00ff, B:79:0x0105, B:84:0x010f, B:85:0x011a, B:87:0x0123, B:89:0x012a, B:130:0x01a7, B:132:0x01b4, B:134:0x01bb, B:136:0x01c3, B:138:0x01cd, B:140:0x01d8, B:141:0x01db, B:142:0x01e1, B:143:0x01e4, B:145:0x01ee, B:147:0x01f4, B:149:0x0200, B:150:0x0205, B:152:0x020b, B:154:0x020f, B:156:0x0216, B:158:0x0222, B:169:0x023e, B:172:0x0243, B:197:0x028c, B:200:0x0291, B:196:0x0288, B:168:0x023a, B:201:0x0293, B:203:0x02a8, B:205:0x02ac, B:207:0x02b2, B:209:0x02b8, B:210:0x02bb, B:211:0x02c0, B:213:0x02c6, B:215:0x02cc, B:217:0x02d4, B:220:0x02df, B:222:0x02e5, B:94:0x0138, B:125:0x019d, B:128:0x01a2, B:124:0x0199, B:173:0x0247, B:175:0x024b, B:177:0x0251, B:179:0x0255, B:181:0x025c, B:183:0x026b, B:189:0x0275, B:191:0x0279, B:193:0x027f, B:95:0x013a, B:97:0x013e, B:99:0x0144, B:101:0x0148, B:103:0x014f, B:105:0x015e, B:111:0x0168, B:113:0x016c, B:114:0x0176, B:116:0x017d, B:159:0x0224, B:161:0x0228, B:163:0x022f, B:218:0x02d9), top: B:326:0x00ff, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x02b8 A[Catch: all -> 0x02e8, TryCatch #5 {all -> 0x02e8, blocks: (B:77:0x00ff, B:79:0x0105, B:84:0x010f, B:85:0x011a, B:87:0x0123, B:89:0x012a, B:130:0x01a7, B:132:0x01b4, B:134:0x01bb, B:136:0x01c3, B:138:0x01cd, B:140:0x01d8, B:141:0x01db, B:142:0x01e1, B:143:0x01e4, B:145:0x01ee, B:147:0x01f4, B:149:0x0200, B:150:0x0205, B:152:0x020b, B:154:0x020f, B:156:0x0216, B:158:0x0222, B:169:0x023e, B:172:0x0243, B:197:0x028c, B:200:0x0291, B:196:0x0288, B:168:0x023a, B:201:0x0293, B:203:0x02a8, B:205:0x02ac, B:207:0x02b2, B:209:0x02b8, B:210:0x02bb, B:211:0x02c0, B:213:0x02c6, B:215:0x02cc, B:217:0x02d4, B:220:0x02df, B:222:0x02e5, B:94:0x0138, B:125:0x019d, B:128:0x01a2, B:124:0x0199, B:173:0x0247, B:175:0x024b, B:177:0x0251, B:179:0x0255, B:181:0x025c, B:183:0x026b, B:189:0x0275, B:191:0x0279, B:193:0x027f, B:95:0x013a, B:97:0x013e, B:99:0x0144, B:101:0x0148, B:103:0x014f, B:105:0x015e, B:111:0x0168, B:113:0x016c, B:114:0x0176, B:116:0x017d, B:159:0x0224, B:161:0x0228, B:163:0x022f, B:218:0x02d9), top: B:326:0x00ff, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x02c6 A[Catch: all -> 0x02e8, TryCatch #5 {all -> 0x02e8, blocks: (B:77:0x00ff, B:79:0x0105, B:84:0x010f, B:85:0x011a, B:87:0x0123, B:89:0x012a, B:130:0x01a7, B:132:0x01b4, B:134:0x01bb, B:136:0x01c3, B:138:0x01cd, B:140:0x01d8, B:141:0x01db, B:142:0x01e1, B:143:0x01e4, B:145:0x01ee, B:147:0x01f4, B:149:0x0200, B:150:0x0205, B:152:0x020b, B:154:0x020f, B:156:0x0216, B:158:0x0222, B:169:0x023e, B:172:0x0243, B:197:0x028c, B:200:0x0291, B:196:0x0288, B:168:0x023a, B:201:0x0293, B:203:0x02a8, B:205:0x02ac, B:207:0x02b2, B:209:0x02b8, B:210:0x02bb, B:211:0x02c0, B:213:0x02c6, B:215:0x02cc, B:217:0x02d4, B:220:0x02df, B:222:0x02e5, B:94:0x0138, B:125:0x019d, B:128:0x01a2, B:124:0x0199, B:173:0x0247, B:175:0x024b, B:177:0x0251, B:179:0x0255, B:181:0x025c, B:183:0x026b, B:189:0x0275, B:191:0x0279, B:193:0x027f, B:95:0x013a, B:97:0x013e, B:99:0x0144, B:101:0x0148, B:103:0x014f, B:105:0x015e, B:111:0x0168, B:113:0x016c, B:114:0x0176, B:116:0x017d, B:159:0x0224, B:161:0x0228, B:163:0x022f, B:218:0x02d9), top: B:326:0x00ff, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0138 A[Catch: all -> 0x02e8, TRY_LEAVE, TryCatch #5 {all -> 0x02e8, blocks: (B:77:0x00ff, B:79:0x0105, B:84:0x010f, B:85:0x011a, B:87:0x0123, B:89:0x012a, B:130:0x01a7, B:132:0x01b4, B:134:0x01bb, B:136:0x01c3, B:138:0x01cd, B:140:0x01d8, B:141:0x01db, B:142:0x01e1, B:143:0x01e4, B:145:0x01ee, B:147:0x01f4, B:149:0x0200, B:150:0x0205, B:152:0x020b, B:154:0x020f, B:156:0x0216, B:158:0x0222, B:169:0x023e, B:172:0x0243, B:197:0x028c, B:200:0x0291, B:196:0x0288, B:168:0x023a, B:201:0x0293, B:203:0x02a8, B:205:0x02ac, B:207:0x02b2, B:209:0x02b8, B:210:0x02bb, B:211:0x02c0, B:213:0x02c6, B:215:0x02cc, B:217:0x02d4, B:220:0x02df, B:222:0x02e5, B:94:0x0138, B:125:0x019d, B:128:0x01a2, B:124:0x0199, B:173:0x0247, B:175:0x024b, B:177:0x0251, B:179:0x0255, B:181:0x025c, B:183:0x026b, B:189:0x0275, B:191:0x0279, B:193:0x027f, B:95:0x013a, B:97:0x013e, B:99:0x0144, B:101:0x0148, B:103:0x014f, B:105:0x015e, B:111:0x0168, B:113:0x016c, B:114:0x0176, B:116:0x017d, B:159:0x0224, B:161:0x0228, B:163:0x022f, B:218:0x02d9), top: B:326:0x00ff, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x013e A[Catch: all -> 0x0165, TryCatch #3 {all -> 0x0165, blocks: (B:95:0x013a, B:97:0x013e, B:99:0x0144, B:101:0x0148, B:103:0x014f, B:105:0x015e, B:111:0x0168, B:113:0x016c, B:114:0x0176, B:116:0x017d), top: B:322:0x013a, outer: #5 }] */
    @Override // java.lang.Runnable
    public final void run() {
        Object objA;
        Float fValueOf;
        g71 g71Var;
        mj4 mj4VarI0;
        st1 st1Var;
        Object obj;
        long jCurrentTimeMillis;
        g71 g71Var2;
        PlayerActivity playerActivity;
        PlayerActivity playerActivity2;
        PlayerActivity playerActivity3;
        g71 g71Var3;
        g71 g71Var4;
        g71 g71Var5;
        Object objA2;
        Object objA3;
        g71 g71Var6;
        mj4 mj4VarI1;
        st1 st1Var2;
        Object obj2;
        mc1 mc1VarA;
        PlayerActivity playerActivity4;
        PlayerActivity playerActivity5;
        g71 g71Var7;
        mc1 mc1Var;
        Boolean bool;
        g71 g71Var8;
        g71 g71Var9;
        k9 k9Var;
        switch (this.R) {
            case 0:
                PlayerActivity playerActivity6 = this.S;
                if (playerActivity6.isFinishing() || playerActivity6.isDestroyed() || !playerActivity6.q2() || playerActivity6.H5 == null) {
                    return;
                }
                long jUptimeMillis = 0;
                if (playerActivity6.h2 && playerActivity6.I3 > 0) {
                    jUptimeMillis = SystemClock.uptimeMillis() - playerActivity6.I3;
                }
                playerActivity6.v5(playerActivity6.t7 + jUptimeMillis);
                if (playerActivity6.H5 != null) {
                    playerActivity6.W1.postDelayed(this, 1000L);
                    return;
                }
                return;
            case 1:
                PlayerActivity playerActivity7 = this.S;
                if (playerActivity7.S3) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (playerActivity7.r0()) {
                        playerActivity7.U3 = jElapsedRealtime;
                    }
                    if (jElapsedRealtime - playerActivity7.U3 < 48) {
                        playerActivity7.a3.postDelayed(this, 16L);
                        return;
                    }
                    playerActivity7.S3 = false;
                    g71 g71Var10 = playerActivity7.t0;
                    if (g71Var10 == null) {
                        return;
                    }
                    g71Var10.s();
                    g71Var10.e();
                    if (playerActivity7.isFinishing() || playerActivity7.isDestroyed() || playerActivity7.q2() || playerActivity7.D0 != playerActivity7.T3 || g71Var10.s() || g71Var10.e() == 1 || g71Var10.e() == 4 || playerActivity7.C2 || playerActivity7.D2) {
                        return;
                    }
                    k9 k9Var2 = playerActivity7.b7;
                    if (k9Var2 == null || !k9Var2.isShowing()) {
                        g71Var10.f();
                        playerActivity7.N5();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                PlayerActivity playerActivity8 = this.S;
                WebView webView = playerActivity8.v0;
                if (webView == null) {
                    return;
                }
                try {
                    webView.evaluateJavascript(playerActivity8.z0 ? this.S.B0 : this.S.A0, null);
                    break;
                } catch (Throwable unused) {
                }
                this.S.x0.postDelayed(this, 200L);
                return;
            default:
                PlayerActivity playerActivity9 = this.S;
                g71 g71Var11 = playerActivity9.t0;
                boolean z = false;
                if (g71Var11 != null) {
                    long duration = g71Var11.getDuration();
                    Long lValueOf = Long.valueOf(duration);
                    if (duration <= 0) {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        long jLongValue = lValueOf.longValue();
                        if (!playerActivity9.d2) {
                            long jP0 = playerActivity9.B2;
                            if (jP0 < 0) {
                                jP0 = g71Var11.P0();
                            }
                            c5 c5Var = playerActivity9.q0;
                            if (c5Var == null) {
                                xv1.q("binding");
                                throw null;
                            }
                            c5Var.j0.setProgress(q46.d((int) ((((long) ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS) * jP0) / jLongValue), 0, ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS));
                            c5 c5Var2 = playerActivity9.q0;
                            if (c5Var2 == null) {
                                xv1.q("binding");
                                throw null;
                            }
                            c5Var2.D.setText(PlayerActivity.a2(jP0));
                        }
                        c5 c5Var3 = playerActivity9.q0;
                        if (c5Var3 == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        c5Var3.E.setText(PlayerActivity.a2(jLongValue));
                        long jP1 = jLongValue - g71Var11.P0();
                        playerActivity9.G2();
                        playerActivity9.L2();
                        playerActivity9.P5(g71Var11.P0(), false);
                        if (1 <= jP1 && jP1 < 1001) {
                            playerActivity9.o0();
                        }
                    }
                }
                g71 g71Var12 = this.S.t0;
                if (g71Var12 != null) {
                    if (!g71Var12.k0()) {
                        g71Var12 = null;
                    }
                    if (g71Var12 != null) {
                        try {
                            PlayerActivity.R(this.S, g71Var12.P0(), g71Var12.getDuration());
                        } catch (Throwable th) {
                            o56.a(th);
                        }
                    }
                    break;
                }
                PlayerActivity playerActivity10 = this.S;
                if (playerActivity10.X1 && !playerActivity10.d2 && !playerActivity10.a2 && !playerActivity10.q2() && (g71Var9 = playerActivity10.t0) != null && g71Var9.k0() && !playerActivity10.C2 && !playerActivity10.D2 && (((k9Var = playerActivity10.b7) == null || !k9Var.isShowing()) && !playerActivity10.r0() && SystemClock.elapsedRealtime() - playerActivity10.k4 >= 6500)) {
                    playerActivity10.k2();
                }
                try {
                    g71 g71Var13 = this.S.t0;
                    if (g71Var13 != null) {
                        if (!g71Var13.k0()) {
                            g71Var13 = null;
                        }
                        if (g71Var13 != null) {
                            this.S.N7.p(g71Var13.P0());
                        }
                    }
                    g71 g71Var14 = this.S.t0;
                    if (g71Var14 == null) {
                        g71Var = this.S.t0;
                        if (g71Var != null) {
                            objA = null;
                            if (objA instanceof dm3) {
                                objA = null;
                            }
                            fValueOf = (Float) objA;
                            if (fValueOf != null) {
                                playerActivity5 = this.S;
                                playerActivity5.X2 = fValueOf.floatValue();
                                g71Var7 = playerActivity5.t0;
                                if (g71Var7 != null) {
                                    g71Var7.F1();
                                    mc1Var = g71Var7.G0;
                                    if (mc1Var != null) {
                                        boolean zU2 = PlayerActivity.u2(mc1Var);
                                        bool = playerActivity5.Y2;
                                        if (bool != null) {
                                            xv1.a(playerActivity5.Y2, Boolean.TRUE);
                                            g71Var8 = playerActivity5.t0;
                                            if (g71Var8 != null) {
                                                g71Var8.P0();
                                            }
                                        }
                                        playerActivity5.Y2 = Boolean.valueOf(zU2);
                                    }
                                }
                                playerActivity5.M2();
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            g71Var2 = this.S.t0;
                            if (g71Var2 != null) {
                                playerActivity4 = this.S;
                                if (jCurrentTimeMillis - playerActivity4.Q2 > ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                                    playerActivity4.Q2 = jCurrentTimeMillis;
                                    playerActivity4.k4(false);
                                }
                            }
                            playerActivity = this.S;
                            if (playerActivity.Z2) {
                                PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                PlayerActivity.z(this.S, jCurrentTimeMillis);
                                this.S.J3();
                                playerActivity2 = this.S;
                                if (playerActivity2.q7) {
                                    g71Var4 = this.S.t0;
                                    if (g71Var4 != null) {
                                        g71Var4.pause();
                                    }
                                    this.S.N5();
                                }
                                playerActivity3 = this.S;
                                if (playerActivity3.X1) {
                                    this.S.Y1();
                                }
                                PlayerActivity.S(this.S);
                            } else {
                                PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                PlayerActivity.z(this.S, jCurrentTimeMillis);
                                this.S.J3();
                                playerActivity2 = this.S;
                                if (playerActivity2.q7) {
                                    g71Var4 = this.S.t0;
                                    if (g71Var4 != null) {
                                        g71Var4.pause();
                                    }
                                    this.S.N5();
                                }
                                playerActivity3 = this.S;
                                if (playerActivity3.X1) {
                                    this.S.Y1();
                                }
                                PlayerActivity.S(this.S);
                            }
                        } else {
                            objA = null;
                            if (objA instanceof dm3) {
                                objA = null;
                            }
                            fValueOf = (Float) objA;
                            if (fValueOf != null) {
                                playerActivity5 = this.S;
                                playerActivity5.X2 = fValueOf.floatValue();
                                g71Var7 = playerActivity5.t0;
                                if (g71Var7 != null) {
                                    g71Var7.F1();
                                    mc1Var = g71Var7.G0;
                                    if (mc1Var != null) {
                                        boolean zU3 = PlayerActivity.u2(mc1Var);
                                        bool = playerActivity5.Y2;
                                        if (bool != null) {
                                            xv1.a(playerActivity5.Y2, Boolean.TRUE);
                                            g71Var8 = playerActivity5.t0;
                                            if (g71Var8 != null) {
                                                g71Var8.P0();
                                            }
                                        }
                                        playerActivity5.Y2 = Boolean.valueOf(zU3);
                                    }
                                }
                                playerActivity5.M2();
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            g71Var2 = this.S.t0;
                            if (g71Var2 != null) {
                                playerActivity4 = this.S;
                                if (jCurrentTimeMillis - playerActivity4.Q2 > ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                                    playerActivity4.Q2 = jCurrentTimeMillis;
                                    playerActivity4.k4(false);
                                }
                            }
                            playerActivity = this.S;
                            if (playerActivity.Z2) {
                                PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                PlayerActivity.z(this.S, jCurrentTimeMillis);
                                this.S.J3();
                                playerActivity2 = this.S;
                                if (playerActivity2.q7) {
                                    g71Var4 = this.S.t0;
                                    if (g71Var4 != null) {
                                        g71Var4.pause();
                                    }
                                    this.S.N5();
                                }
                                playerActivity3 = this.S;
                                if (playerActivity3.X1) {
                                    this.S.Y1();
                                }
                                PlayerActivity.S(this.S);
                            } else {
                                PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                PlayerActivity.z(this.S, jCurrentTimeMillis);
                                this.S.J3();
                                playerActivity2 = this.S;
                                if (playerActivity2.q7) {
                                    g71Var4 = this.S.t0;
                                    if (g71Var4 != null) {
                                        g71Var4.pause();
                                    }
                                    this.S.N5();
                                }
                                playerActivity3 = this.S;
                                if (playerActivity3.X1) {
                                    this.S.Y1();
                                }
                                PlayerActivity.S(this.S);
                            }
                        }
                    } else {
                        g71Var14.F1();
                        mc1 mc1Var2 = g71Var14.G0;
                        if (mc1Var2 == null) {
                            g71Var = this.S.t0;
                            if (g71Var != null) {
                                objA = null;
                                if (objA instanceof dm3) {
                                    objA = null;
                                }
                                fValueOf = (Float) objA;
                                if (fValueOf != null) {
                                    playerActivity5 = this.S;
                                    playerActivity5.X2 = fValueOf.floatValue();
                                    g71Var7 = playerActivity5.t0;
                                    if (g71Var7 != null) {
                                        g71Var7.F1();
                                        mc1Var = g71Var7.G0;
                                        if (mc1Var != null) {
                                            boolean zU4 = PlayerActivity.u2(mc1Var);
                                            bool = playerActivity5.Y2;
                                            if (bool != null) {
                                                xv1.a(playerActivity5.Y2, Boolean.TRUE);
                                                g71Var8 = playerActivity5.t0;
                                                if (g71Var8 != null) {
                                                    g71Var8.P0();
                                                }
                                            }
                                            playerActivity5.Y2 = Boolean.valueOf(zU4);
                                        }
                                    }
                                    playerActivity5.M2();
                                }
                                jCurrentTimeMillis = System.currentTimeMillis();
                                g71Var2 = this.S.t0;
                                if (g71Var2 != null) {
                                    playerActivity4 = this.S;
                                    if (jCurrentTimeMillis - playerActivity4.Q2 > ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                                        playerActivity4.Q2 = jCurrentTimeMillis;
                                        playerActivity4.k4(false);
                                    }
                                }
                                playerActivity = this.S;
                                if (playerActivity.Z2) {
                                    PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                    PlayerActivity.z(this.S, jCurrentTimeMillis);
                                    this.S.J3();
                                    playerActivity2 = this.S;
                                    if (playerActivity2.q7) {
                                        g71Var4 = this.S.t0;
                                        if (g71Var4 != null) {
                                            g71Var4.pause();
                                        }
                                        this.S.N5();
                                    }
                                    playerActivity3 = this.S;
                                    if (playerActivity3.X1) {
                                        this.S.Y1();
                                    }
                                    PlayerActivity.S(this.S);
                                } else {
                                    PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                    PlayerActivity.z(this.S, jCurrentTimeMillis);
                                    this.S.J3();
                                    playerActivity2 = this.S;
                                    if (playerActivity2.q7) {
                                        g71Var4 = this.S.t0;
                                        if (g71Var4 != null) {
                                            g71Var4.pause();
                                        }
                                        this.S.N5();
                                    }
                                    playerActivity3 = this.S;
                                    if (playerActivity3.X1) {
                                        this.S.Y1();
                                    }
                                    PlayerActivity.S(this.S);
                                }
                            } else {
                                objA = null;
                                if (objA instanceof dm3) {
                                    objA = null;
                                }
                                fValueOf = (Float) objA;
                                if (fValueOf != null) {
                                    playerActivity5 = this.S;
                                    playerActivity5.X2 = fValueOf.floatValue();
                                    g71Var7 = playerActivity5.t0;
                                    if (g71Var7 != null) {
                                        g71Var7.F1();
                                        mc1Var = g71Var7.G0;
                                        if (mc1Var != null) {
                                            boolean zU5 = PlayerActivity.u2(mc1Var);
                                            bool = playerActivity5.Y2;
                                            if (bool != null) {
                                                xv1.a(playerActivity5.Y2, Boolean.TRUE);
                                                g71Var8 = playerActivity5.t0;
                                                if (g71Var8 != null) {
                                                    g71Var8.P0();
                                                }
                                            }
                                            playerActivity5.Y2 = Boolean.valueOf(zU5);
                                        }
                                    }
                                    playerActivity5.M2();
                                }
                                jCurrentTimeMillis = System.currentTimeMillis();
                                g71Var2 = this.S.t0;
                                if (g71Var2 != null) {
                                    playerActivity4 = this.S;
                                    if (jCurrentTimeMillis - playerActivity4.Q2 > ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                                        playerActivity4.Q2 = jCurrentTimeMillis;
                                        playerActivity4.k4(false);
                                    }
                                }
                                playerActivity = this.S;
                                if (playerActivity.Z2) {
                                    PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                    PlayerActivity.z(this.S, jCurrentTimeMillis);
                                    this.S.J3();
                                    playerActivity2 = this.S;
                                    if (playerActivity2.q7) {
                                        g71Var4 = this.S.t0;
                                        if (g71Var4 != null) {
                                            g71Var4.pause();
                                        }
                                        this.S.N5();
                                    }
                                    playerActivity3 = this.S;
                                    if (playerActivity3.X1) {
                                        this.S.Y1();
                                    }
                                    PlayerActivity.S(this.S);
                                } else {
                                    PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                    PlayerActivity.z(this.S, jCurrentTimeMillis);
                                    this.S.J3();
                                    playerActivity2 = this.S;
                                    if (playerActivity2.q7) {
                                        g71Var4 = this.S.t0;
                                        if (g71Var4 != null) {
                                            g71Var4.pause();
                                        }
                                        this.S.N5();
                                    }
                                    playerActivity3 = this.S;
                                    if (playerActivity3.X1) {
                                        this.S.Y1();
                                    }
                                    PlayerActivity.S(this.S);
                                }
                            }
                        } else {
                            float f = mc1Var2.u;
                            fValueOf = Float.valueOf(f);
                            if (f <= 1.0f) {
                                fValueOf = null;
                            }
                            if (fValueOf != null) {
                                if (fValueOf != null) {
                                    playerActivity5 = this.S;
                                    playerActivity5.X2 = fValueOf.floatValue();
                                    g71Var7 = playerActivity5.t0;
                                    if (g71Var7 != null) {
                                        g71Var7.F1();
                                        mc1Var = g71Var7.G0;
                                        if (mc1Var != null) {
                                            boolean zU6 = PlayerActivity.u2(mc1Var);
                                            bool = playerActivity5.Y2;
                                            if (bool != null) {
                                                xv1.a(playerActivity5.Y2, Boolean.TRUE);
                                                g71Var8 = playerActivity5.t0;
                                                if (g71Var8 != null) {
                                                    g71Var8.P0();
                                                }
                                            }
                                            playerActivity5.Y2 = Boolean.valueOf(zU6);
                                        }
                                    }
                                    playerActivity5.M2();
                                }
                                jCurrentTimeMillis = System.currentTimeMillis();
                                g71Var2 = this.S.t0;
                                if (g71Var2 != null) {
                                    playerActivity4 = this.S;
                                    if (jCurrentTimeMillis - playerActivity4.Q2 > ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                                        playerActivity4.Q2 = jCurrentTimeMillis;
                                        playerActivity4.k4(false);
                                    }
                                }
                                playerActivity = this.S;
                                if (playerActivity.Z2) {
                                    PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                    PlayerActivity.z(this.S, jCurrentTimeMillis);
                                    this.S.J3();
                                    playerActivity2 = this.S;
                                    if (playerActivity2.q7) {
                                        g71Var4 = this.S.t0;
                                        if (g71Var4 != null) {
                                            g71Var4.pause();
                                        }
                                        this.S.N5();
                                    }
                                    playerActivity3 = this.S;
                                    if (playerActivity3.X1) {
                                        this.S.Y1();
                                    }
                                    PlayerActivity.S(this.S);
                                } else {
                                    PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                    PlayerActivity.z(this.S, jCurrentTimeMillis);
                                    this.S.J3();
                                    playerActivity2 = this.S;
                                    if (playerActivity2.q7) {
                                        g71Var4 = this.S.t0;
                                        if (g71Var4 != null) {
                                            g71Var4.pause();
                                        }
                                        this.S.N5();
                                    }
                                    playerActivity3 = this.S;
                                    if (playerActivity3.X1) {
                                        this.S.Y1();
                                    }
                                    PlayerActivity.S(this.S);
                                }
                            } else {
                                try {
                                    g71Var = this.S.t0;
                                    if (g71Var != null || (mj4VarI0 = g71Var.i0()) == null || (st1Var = mj4VarI0.a) == null) {
                                        objA = null;
                                        if (objA instanceof dm3) {
                                            objA = null;
                                        }
                                        fValueOf = (Float) objA;
                                        if (fValueOf != null) {
                                            playerActivity5 = this.S;
                                            playerActivity5.X2 = fValueOf.floatValue();
                                            g71Var7 = playerActivity5.t0;
                                            if (g71Var7 != null) {
                                                g71Var7.F1();
                                                mc1Var = g71Var7.G0;
                                                if (mc1Var != null) {
                                                    boolean zU7 = PlayerActivity.u2(mc1Var);
                                                    bool = playerActivity5.Y2;
                                                    if (bool != null && !bool.equals(Boolean.valueOf(zU7))) {
                                                        xv1.a(playerActivity5.Y2, Boolean.TRUE);
                                                        g71Var8 = playerActivity5.t0;
                                                        if (g71Var8 != null) {
                                                            g71Var8.P0();
                                                        }
                                                    }
                                                    playerActivity5.Y2 = Boolean.valueOf(zU7);
                                                }
                                            }
                                            playerActivity5.M2();
                                        }
                                        jCurrentTimeMillis = System.currentTimeMillis();
                                        g71Var2 = this.S.t0;
                                        if (g71Var2 != null && g71Var2.k0()) {
                                            playerActivity4 = this.S;
                                            if (jCurrentTimeMillis - playerActivity4.Q2 > ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                                                playerActivity4.Q2 = jCurrentTimeMillis;
                                                playerActivity4.k4(false);
                                            }
                                        }
                                        playerActivity = this.S;
                                        if (playerActivity.Z2 || (g71Var5 = playerActivity.t0) == null || g71Var5.e() != 3) {
                                            PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                            PlayerActivity.z(this.S, jCurrentTimeMillis);
                                            this.S.J3();
                                            playerActivity2 = this.S;
                                            if (playerActivity2.q7 && (g71Var3 = playerActivity2.t0) != null && g71Var3.s()) {
                                                g71Var4 = this.S.t0;
                                                if (g71Var4 != null) {
                                                    g71Var4.pause();
                                                }
                                                this.S.N5();
                                            }
                                            playerActivity3 = this.S;
                                            if (playerActivity3.X1 && playerActivity3.getCurrentFocus() == null && c96.c(this.S)) {
                                                this.S.Y1();
                                            }
                                            try {
                                                PlayerActivity.S(this.S);
                                            } catch (Throwable unused2) {
                                                PlayerActivity playerActivity11 = this.S;
                                                if (!playerActivity11.U7) {
                                                    playerActivity11.U7 = true;
                                                }
                                            }
                                        } else {
                                            PlayerActivity playerActivity12 = this.S;
                                            playerActivity12.Z2 = true;
                                            if (playerActivity12.X2 > 1.0d) {
                                                PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                                PlayerActivity.z(this.S, jCurrentTimeMillis);
                                                this.S.J3();
                                                playerActivity2 = this.S;
                                                if (playerActivity2.q7) {
                                                    g71Var4 = this.S.t0;
                                                    if (g71Var4 != null) {
                                                        g71Var4.pause();
                                                    }
                                                    this.S.N5();
                                                }
                                                playerActivity3 = this.S;
                                                if (playerActivity3.X1) {
                                                    this.S.Y1();
                                                }
                                                PlayerActivity.S(this.S);
                                            } else {
                                                try {
                                                    g71 g71Var15 = this.S.t0;
                                                    if (g71Var15 != null) {
                                                        g71Var15.F1();
                                                        mc1 mc1Var3 = g71Var15.G0;
                                                        if (mc1Var3 != null) {
                                                            objA2 = Float.valueOf(mc1Var3.u);
                                                        } else {
                                                            objA2 = null;
                                                        }
                                                        if (objA2 instanceof dm3) {
                                                            objA2 = null;
                                                        }
                                                        try {
                                                            g71Var6 = this.S.t0;
                                                            if (g71Var6 == null || (mj4VarI1 = g71Var6.i0()) == null || (st1Var2 = mj4VarI1.a) == null) {
                                                                objA3 = null;
                                                                if (objA3 instanceof dm3) {
                                                                    objA3 = null;
                                                                }
                                                                PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                                                PlayerActivity.z(this.S, jCurrentTimeMillis);
                                                                this.S.J3();
                                                                playerActivity2 = this.S;
                                                                if (playerActivity2.q7) {
                                                                    g71Var4 = this.S.t0;
                                                                    if (g71Var4 != null) {
                                                                        g71Var4.pause();
                                                                    }
                                                                    this.S.N5();
                                                                }
                                                                playerActivity3 = this.S;
                                                                if (playerActivity3.X1) {
                                                                    this.S.Y1();
                                                                }
                                                                PlayerActivity.S(this.S);
                                                            } else {
                                                                int size = st1Var2.size();
                                                                int i = 0;
                                                                while (true) {
                                                                    if (i < size) {
                                                                        obj2 = st1Var2.get(i);
                                                                        i++;
                                                                        lj4 lj4Var = (lj4) obj2;
                                                                        if (lj4Var.b.c != 2 || !lj4Var.b()) {
                                                                        }
                                                                    } else {
                                                                        obj2 = null;
                                                                    }
                                                                }
                                                                lj4 lj4Var2 = (lj4) obj2;
                                                                if (lj4Var2 == null || (mc1VarA = lj4Var2.a(0)) == null) {
                                                                    objA3 = null;
                                                                } else {
                                                                    objA3 = Float.valueOf(mc1VarA.u);
                                                                }
                                                                if (objA3 instanceof dm3) {
                                                                    objA3 = null;
                                                                }
                                                                PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                                                PlayerActivity.z(this.S, jCurrentTimeMillis);
                                                                this.S.J3();
                                                                playerActivity2 = this.S;
                                                                if (playerActivity2.q7) {
                                                                    g71Var4 = this.S.t0;
                                                                    if (g71Var4 != null) {
                                                                        g71Var4.pause();
                                                                    }
                                                                    this.S.N5();
                                                                }
                                                                playerActivity3 = this.S;
                                                                if (playerActivity3.X1) {
                                                                    this.S.Y1();
                                                                }
                                                                PlayerActivity.S(this.S);
                                                            }
                                                        } catch (Throwable th2) {
                                                            objA3 = o56.a(th2);
                                                        }
                                                        break;
                                                    } else {
                                                        objA2 = null;
                                                        if (objA2 instanceof dm3) {
                                                            objA2 = null;
                                                        }
                                                        g71Var6 = this.S.t0;
                                                        if (g71Var6 == null) {
                                                            objA3 = null;
                                                            if (objA3 instanceof dm3) {
                                                                objA3 = null;
                                                            }
                                                            PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                                            PlayerActivity.z(this.S, jCurrentTimeMillis);
                                                            this.S.J3();
                                                            playerActivity2 = this.S;
                                                            if (playerActivity2.q7) {
                                                                g71Var4 = this.S.t0;
                                                                if (g71Var4 != null) {
                                                                    g71Var4.pause();
                                                                }
                                                                this.S.N5();
                                                            }
                                                            playerActivity3 = this.S;
                                                            if (playerActivity3.X1) {
                                                                this.S.Y1();
                                                            }
                                                            PlayerActivity.S(this.S);
                                                        } else {
                                                            objA3 = null;
                                                            if (objA3 instanceof dm3) {
                                                                objA3 = null;
                                                            }
                                                            PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                                            PlayerActivity.z(this.S, jCurrentTimeMillis);
                                                            this.S.J3();
                                                            playerActivity2 = this.S;
                                                            if (playerActivity2.q7) {
                                                                g71Var4 = this.S.t0;
                                                                if (g71Var4 != null) {
                                                                    g71Var4.pause();
                                                                }
                                                                this.S.N5();
                                                            }
                                                            playerActivity3 = this.S;
                                                            if (playerActivity3.X1) {
                                                                this.S.Y1();
                                                            }
                                                            PlayerActivity.S(this.S);
                                                        }
                                                    }
                                                } catch (Throwable th3) {
                                                    objA2 = o56.a(th3);
                                                }
                                            }
                                        }
                                    } else {
                                        int size2 = st1Var.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 < size2) {
                                                obj = st1Var.get(i2);
                                                i2++;
                                                lj4 lj4Var3 = (lj4) obj;
                                                if (lj4Var3.b.c != 2 || !lj4Var3.b()) {
                                                }
                                            } else {
                                                obj = null;
                                            }
                                        }
                                        lj4 lj4Var4 = (lj4) obj;
                                        if (lj4Var4 == null) {
                                            objA = null;
                                            if (objA instanceof dm3) {
                                                objA = null;
                                            }
                                            fValueOf = (Float) objA;
                                            if (fValueOf != null) {
                                                playerActivity5 = this.S;
                                                playerActivity5.X2 = fValueOf.floatValue();
                                                g71Var7 = playerActivity5.t0;
                                                if (g71Var7 != null) {
                                                    g71Var7.F1();
                                                    mc1Var = g71Var7.G0;
                                                    if (mc1Var != null) {
                                                        boolean zU8 = PlayerActivity.u2(mc1Var);
                                                        bool = playerActivity5.Y2;
                                                        if (bool != null) {
                                                            xv1.a(playerActivity5.Y2, Boolean.TRUE);
                                                            g71Var8 = playerActivity5.t0;
                                                            if (g71Var8 != null) {
                                                                g71Var8.P0();
                                                            }
                                                        }
                                                        playerActivity5.Y2 = Boolean.valueOf(zU8);
                                                    }
                                                }
                                                playerActivity5.M2();
                                            }
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                            g71Var2 = this.S.t0;
                                            if (g71Var2 != null) {
                                                playerActivity4 = this.S;
                                                if (jCurrentTimeMillis - playerActivity4.Q2 > ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                                                    playerActivity4.Q2 = jCurrentTimeMillis;
                                                    playerActivity4.k4(false);
                                                }
                                            }
                                            playerActivity = this.S;
                                            if (playerActivity.Z2) {
                                                PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                                PlayerActivity.z(this.S, jCurrentTimeMillis);
                                                this.S.J3();
                                                playerActivity2 = this.S;
                                                if (playerActivity2.q7) {
                                                    g71Var4 = this.S.t0;
                                                    if (g71Var4 != null) {
                                                        g71Var4.pause();
                                                    }
                                                    this.S.N5();
                                                }
                                                playerActivity3 = this.S;
                                                if (playerActivity3.X1) {
                                                    this.S.Y1();
                                                }
                                                PlayerActivity.S(this.S);
                                            } else {
                                                PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                                PlayerActivity.z(this.S, jCurrentTimeMillis);
                                                this.S.J3();
                                                playerActivity2 = this.S;
                                                if (playerActivity2.q7) {
                                                    g71Var4 = this.S.t0;
                                                    if (g71Var4 != null) {
                                                        g71Var4.pause();
                                                    }
                                                    this.S.N5();
                                                }
                                                playerActivity3 = this.S;
                                                if (playerActivity3.X1) {
                                                    this.S.Y1();
                                                }
                                                PlayerActivity.S(this.S);
                                            }
                                        } else {
                                            Iterator it = q46.h(0, lj4Var4.a).iterator();
                                            do {
                                                if (((lv1) it).T) {
                                                    float f2 = lj4Var4.a(((lv1) it).nextInt()).u;
                                                    objA = Float.valueOf(f2);
                                                    if (f2 <= 1.0f) {
                                                        objA = null;
                                                    }
                                                } else {
                                                    objA = null;
                                                }
                                                if (objA instanceof dm3) {
                                                    objA = null;
                                                }
                                                fValueOf = (Float) objA;
                                                if (fValueOf != null) {
                                                    playerActivity5 = this.S;
                                                    playerActivity5.X2 = fValueOf.floatValue();
                                                    g71Var7 = playerActivity5.t0;
                                                    if (g71Var7 != null) {
                                                        g71Var7.F1();
                                                        mc1Var = g71Var7.G0;
                                                        if (mc1Var != null) {
                                                            boolean zU9 = PlayerActivity.u2(mc1Var);
                                                            bool = playerActivity5.Y2;
                                                            if (bool != null) {
                                                                xv1.a(playerActivity5.Y2, Boolean.TRUE);
                                                                g71Var8 = playerActivity5.t0;
                                                                if (g71Var8 != null) {
                                                                    g71Var8.P0();
                                                                }
                                                            }
                                                            playerActivity5.Y2 = Boolean.valueOf(zU9);
                                                        }
                                                    }
                                                    playerActivity5.M2();
                                                }
                                                jCurrentTimeMillis = System.currentTimeMillis();
                                                g71Var2 = this.S.t0;
                                                if (g71Var2 != null) {
                                                    playerActivity4 = this.S;
                                                    if (jCurrentTimeMillis - playerActivity4.Q2 > ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                                                        playerActivity4.Q2 = jCurrentTimeMillis;
                                                        playerActivity4.k4(false);
                                                    }
                                                }
                                                playerActivity = this.S;
                                                if (playerActivity.Z2) {
                                                    PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                                    PlayerActivity.z(this.S, jCurrentTimeMillis);
                                                    this.S.J3();
                                                    playerActivity2 = this.S;
                                                    if (playerActivity2.q7) {
                                                        g71Var4 = this.S.t0;
                                                        if (g71Var4 != null) {
                                                            g71Var4.pause();
                                                        }
                                                        this.S.N5();
                                                    }
                                                    playerActivity3 = this.S;
                                                    if (playerActivity3.X1) {
                                                        this.S.Y1();
                                                    }
                                                    PlayerActivity.S(this.S);
                                                } else {
                                                    PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                                    PlayerActivity.z(this.S, jCurrentTimeMillis);
                                                    this.S.J3();
                                                    playerActivity2 = this.S;
                                                    if (playerActivity2.q7) {
                                                        g71Var4 = this.S.t0;
                                                        if (g71Var4 != null) {
                                                            g71Var4.pause();
                                                        }
                                                        this.S.N5();
                                                    }
                                                    playerActivity3 = this.S;
                                                    if (playerActivity3.X1) {
                                                        this.S.Y1();
                                                    }
                                                    PlayerActivity.S(this.S);
                                                }
                                                break;
                                            } while (objA == null);
                                            if (objA instanceof dm3) {
                                                objA = null;
                                            }
                                            fValueOf = (Float) objA;
                                            if (fValueOf != null) {
                                                playerActivity5 = this.S;
                                                playerActivity5.X2 = fValueOf.floatValue();
                                                g71Var7 = playerActivity5.t0;
                                                if (g71Var7 != null) {
                                                    g71Var7.F1();
                                                    mc1Var = g71Var7.G0;
                                                    if (mc1Var != null) {
                                                        boolean zU10 = PlayerActivity.u2(mc1Var);
                                                        bool = playerActivity5.Y2;
                                                        if (bool != null) {
                                                            xv1.a(playerActivity5.Y2, Boolean.TRUE);
                                                            g71Var8 = playerActivity5.t0;
                                                            if (g71Var8 != null) {
                                                                g71Var8.P0();
                                                            }
                                                        }
                                                        playerActivity5.Y2 = Boolean.valueOf(zU10);
                                                    }
                                                }
                                                playerActivity5.M2();
                                            }
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                            g71Var2 = this.S.t0;
                                            if (g71Var2 != null) {
                                                playerActivity4 = this.S;
                                                if (jCurrentTimeMillis - playerActivity4.Q2 > ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                                                    playerActivity4.Q2 = jCurrentTimeMillis;
                                                    playerActivity4.k4(false);
                                                }
                                            }
                                            playerActivity = this.S;
                                            if (playerActivity.Z2) {
                                                PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                                PlayerActivity.z(this.S, jCurrentTimeMillis);
                                                this.S.J3();
                                                playerActivity2 = this.S;
                                                if (playerActivity2.q7) {
                                                    g71Var4 = this.S.t0;
                                                    if (g71Var4 != null) {
                                                        g71Var4.pause();
                                                    }
                                                    this.S.N5();
                                                }
                                                playerActivity3 = this.S;
                                                if (playerActivity3.X1) {
                                                    this.S.Y1();
                                                }
                                                PlayerActivity.S(this.S);
                                            } else {
                                                PlayerActivity.l0(this.S, jCurrentTimeMillis);
                                                PlayerActivity.z(this.S, jCurrentTimeMillis);
                                                this.S.J3();
                                                playerActivity2 = this.S;
                                                if (playerActivity2.q7) {
                                                    g71Var4 = this.S.t0;
                                                    if (g71Var4 != null) {
                                                        g71Var4.pause();
                                                    }
                                                    this.S.N5();
                                                }
                                                playerActivity3 = this.S;
                                                if (playerActivity3.X1) {
                                                    this.S.Y1();
                                                }
                                                PlayerActivity.S(this.S);
                                            }
                                        }
                                    }
                                } catch (Throwable th4) {
                                    objA = o56.a(th4);
                                }
                            }
                        }
                    }
                    break;
                } catch (Throwable unused3) {
                    PlayerActivity playerActivity13 = this.S;
                    if (!playerActivity13.V7) {
                        playerActivity13.V7 = true;
                    }
                }
                g71 g71Var16 = this.S.t0;
                if ((g71Var16 == null || !g71Var16.k0()) && !this.S.q2()) {
                    c5 c5Var4 = this.S.q0;
                    if (c5Var4 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    if (c5Var4.N.getVisibility() != 0) {
                        z = true;
                    }
                }
                this.S.a3.postDelayed(this, z ? 1000L : 500L);
                return;
        }
    }
}
