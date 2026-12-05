package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.ui.DefaultTimeBar;
import androidx.work.CoroutineWorker;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.ClipBoxApplication;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.AccountActivity;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.DevicesActivity;
import org.clipbox.player.ui.HistoryActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.PremiumActivity;
import org.clipbox.player.ui.ProfileEditActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class j3 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public Object T;
    public Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j3(int i, qj0 qj0Var, Object obj, String str) {
        super(2, qj0Var);
        this.R = i;
        this.T = str;
        this.V = obj;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x013a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0175 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:125:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:45:0x008a  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    private final Object d(Object obj) throws IOException {
        qj0 qj0Var;
        boolean z;
        Object objA;
        ?? r4;
        String str;
        Object objA2;
        byte[] bArr;
        vj1 vj1Var;
        z13 z13Var;
        Object objA3;
        String str2;
        InputStream inputStreamOpenInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr2;
        int i;
        PlayerActivity playerActivity = (PlayerActivity) this.U;
        tk0 tk0Var = tk0.R;
        int i2 = this.S;
        int i3 = 3;
        pu4 pu4Var = pu4.a;
        if (i2 == 0) {
            o56.d(obj);
            Object obj2 = this.V;
            Uri uri = (Uri) obj2;
            mi3 mi3Var = PlayerActivity.b9;
            try {
                qj0Var = null;
                z = false;
                try {
                    try {
                        Cursor cursorQuery = playerActivity.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                        if (cursorQuery != null) {
                            try {
                                objA = cursorQuery.moveToFirst() ? cursorQuery.getString(0) : null;
                                cursorQuery.close();
                                r4 = z;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    s66.a(cursorQuery, th);
                                    throw th2;
                                }
                            }
                        } else {
                            objA = null;
                            r4 = z;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        objA = o56.a(th);
                        r4 = z;
                        if (objA instanceof dm3) {
                            objA = qj0Var;
                        }
                        str = (String) objA;
                        if (str == null) {
                            str = "imported";
                        }
                        inputStreamOpenInputStream = playerActivity.getContentResolver().openInputStream((Uri) obj2);
                        if (inputStreamOpenInputStream != 0) {
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                bArr2 = new byte[65536];
                                while (byteArrayOutputStream.size() < 20971521) {
                                    byteArrayOutputStream.write(bArr2, r4, i);
                                }
                                objA2 = byteArrayOutputStream.toByteArray();
                                xv1.e(objA2, "toByteArray(...)");
                                inputStreamOpenInputStream.close();
                            } catch (Throwable th4) {
                                try {
                                    throw th4;
                                } catch (Throwable th5) {
                                    s66.a(inputStreamOpenInputStream, th4);
                                    throw th5;
                                }
                            }
                        } else {
                            objA2 = qj0Var;
                        }
                        if (objA2 instanceof dm3) {
                            objA2 = qj0Var;
                        }
                        bArr = (byte[]) objA2;
                        if (bArr == null) {
                        }
                        if (bArr != null) {
                        }
                        int i4 = 4;
                        yr0 yr0Var = jw0.a;
                        vj1Var = r72.a;
                        z13Var = new z13(i4, qj0Var, playerActivity);
                        this.S = 2;
                        if (l46.g(vj1Var, z13Var, this) == tk0Var) {
                            return tk0Var;
                        }
                        return pu4Var;
                    }
                    inputStreamOpenInputStream = playerActivity.getContentResolver().openInputStream((Uri) obj2);
                    if (inputStreamOpenInputStream != 0) {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        bArr2 = new byte[65536];
                        while (byteArrayOutputStream.size() < 20971521 && (i = inputStreamOpenInputStream.read(bArr2, r4, Math.min(65536, 20971521 - byteArrayOutputStream.size()))) >= 0) {
                            byteArrayOutputStream.write(bArr2, r4, i);
                        }
                        objA2 = byteArrayOutputStream.toByteArray();
                        xv1.e(objA2, "toByteArray(...)");
                        inputStreamOpenInputStream.close();
                    } else {
                        objA2 = qj0Var;
                    }
                } catch (Throwable th6) {
                    objA2 = o56.a(th6);
                }
            } catch (Throwable th7) {
                th = th7;
                qj0Var = null;
                z = false;
            }
            if (objA instanceof dm3) {
                objA = qj0Var;
            }
            str = (String) objA;
            if (str == null) {
                str = "imported";
            }
            if (objA2 instanceof dm3) {
                objA2 = qj0Var;
            }
            bArr = (byte[]) objA2;
            if (bArr == null && bArr.length > 20971520) {
                yr0 yr0Var2 = jw0.a;
                vj1 vj1Var2 = r72.a;
                z13 z13Var2 = new z13(i3, qj0Var, playerActivity);
                this.S = 1;
                if (l46.g(vj1Var2, z13Var2, this) == tk0Var) {
                    return tk0Var;
                }
            } else if (bArr != null || bArr.length == 0) {
                int i5 = 4;
                yr0 yr0Var3 = jw0.a;
                vj1Var = r72.a;
                z13Var = new z13(i5, qj0Var, playerActivity);
                this.S = 2;
                if (l46.g(vj1Var, z13Var, this) == tk0Var) {
                    return tk0Var;
                }
            } else {
                try {
                    objA3 = playerActivity.w3(str, bArr);
                } catch (Throwable th8) {
                    objA3 = o56.a(th8);
                }
                Object obj3 = objA3;
                if (obj3 instanceof dm3) {
                    obj3 = qj0Var;
                }
                File file = (File) obj3;
                if (file != null) {
                    boolean zExists = file.exists();
                    File file2 = file;
                    if (!zExists) {
                        file2 = qj0Var;
                    }
                    if (file2 != 0) {
                        String strF = ka1.f(file2, u80.a);
                        boolean zW = c24.w(strF, "-->", r4);
                        str2 = strF;
                        if (!zW) {
                            boolean zW2 = c24.w(strF, "Dialogue:", r4);
                            str2 = strF;
                            if (!zW2) {
                                str2 = qj0Var;
                            }
                        }
                    } else {
                        str2 = qj0Var;
                    }
                } else {
                    str2 = qj0Var;
                }
                if (str2 != 0) {
                    yr0 yr0Var4 = jw0.a;
                    vj1 vj1Var3 = r72.a;
                    g33 g33Var = new g33(r4, playerActivity, str2, qj0Var);
                    this.S = 3;
                    if (l46.g(vj1Var3, g33Var, this) == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    yr0 yr0Var5 = jw0.a;
                    vj1 vj1Var4 = r72.a;
                    z13 z13Var3 = new z13(5, qj0Var, playerActivity);
                    this.S = 4;
                    if (l46.g(vj1Var4, z13Var3, this) == tk0Var) {
                        return tk0Var;
                    }
                }
            }
        } else {
            if (i2 == 1) {
                o56.d(obj);
                return pu4Var;
            }
            if (i2 == 2) {
                o56.d(obj);
                return pu4Var;
            }
            if (i2 != 3 && i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        return pu4Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:34|150|35|36|(1:38)|151|39|40|41|(8:43|44|45|46|47|48|49|(3:51|52|(7:54|(1:56)|57|58|(1:60)|61|(2:63|(1:67))(2:68|69))(2:71|72)))(2:73|74)) */
    /* JADX WARN: Can't wrap try/catch for region: R(12:11|153|12|13|14|161|125|(2:127|(2:129|(3:131|157|132)))|136|140|(1:143)|142) */
    /* JADX WARN: Can't wrap try/catch for region: R(3:131|157|132) */
    /* JADX WARN: Can't wrap try/catch for region: R(3:155|84|(8:86|87|164|88|(6:90|91|(1:93)|94|(4:96|(1:98)(1:99)|100|(4:102|103|104|(1:108))(1:110))(2:111|112)|146)|113|(5:115|(1:117)(1:118)|(4:120|121|159|122)|140|(1:143))|142)(4:110|113|(5:115|(1:117)(1:118)|(4:120|121|159|122)|140|(1:143))|142)) */
    /* JADX WARN: Can't wrap try/catch for region: R(4:120|121|159|122) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:86|87|164|88|(6:90|91|(1:93)|94|(4:96|(1:98)(1:99)|100|(4:102|103|104|(1:108))(1:110))(2:111|112)|146)|113|(5:115|(1:117)(1:118)|(4:120|121|159|122)|140|(1:143))|142) */
    /* JADX WARN: Code duplicated, block: B:102:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b6 A[Catch: all -> 0x022f, TryCatch #8 {all -> 0x022f, blocks: (B:88:0x0174, B:90:0x017a, B:104:0x01b0, B:106:0x01b6, B:108:0x01be, B:111:0x01cc, B:112:0x01d0, B:113:0x01d1, B:115:0x01d9, B:120:0x01ed), top: B:164:0x0174 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x01be A[Catch: all -> 0x022f, TryCatch #8 {all -> 0x022f, blocks: (B:88:0x0174, B:90:0x017a, B:104:0x01b0, B:106:0x01b6, B:108:0x01be, B:111:0x01cc, B:112:0x01d0, B:113:0x01d1, B:115:0x01d9, B:120:0x01ed), top: B:164:0x0174 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:111:0x01cc A[Catch: all -> 0x022f, TryCatch #8 {all -> 0x022f, blocks: (B:88:0x0174, B:90:0x017a, B:104:0x01b0, B:106:0x01b6, B:108:0x01be, B:111:0x01cc, B:112:0x01d0, B:113:0x01d1, B:115:0x01d9, B:120:0x01ed), top: B:164:0x0174 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x01d9 A[Catch: all -> 0x022f, TryCatch #8 {all -> 0x022f, blocks: (B:88:0x0174, B:90:0x017a, B:104:0x01b0, B:106:0x01b6, B:108:0x01be, B:111:0x01cc, B:112:0x01d0, B:113:0x01d1, B:115:0x01d9, B:120:0x01ed), top: B:164:0x0174 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ed A[Catch: all -> 0x022f, TRY_LEAVE, TryCatch #8 {all -> 0x022f, blocks: (B:88:0x0174, B:90:0x017a, B:104:0x01b0, B:106:0x01b6, B:108:0x01be, B:111:0x01cc, B:112:0x01d0, B:113:0x01d1, B:115:0x01d9, B:120:0x01ed), top: B:164:0x0174 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0249  */
    /* JADX WARN: Code duplicated, block: B:155:0x0169 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:34:0x0095 A[Catch: all -> 0x0234, TRY_LEAVE, TryCatch #2 {all -> 0x0234, blocks: (B:27:0x0076, B:29:0x007a, B:32:0x0091, B:34:0x0095, B:36:0x00a9, B:38:0x00b1, B:12:0x0032), top: B:153:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1 A[Catch: all -> 0x0234, TRY_LEAVE, TryCatch #2 {all -> 0x0234, blocks: (B:27:0x0076, B:29:0x007a, B:32:0x0091, B:34:0x0095, B:36:0x00a9, B:38:0x00b1, B:12:0x0032), top: B:153:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1 A[Catch: all -> 0x0134, TRY_LEAVE, TryCatch #1 {all -> 0x0134, blocks: (B:39:0x00b3, B:41:0x00bd, B:43:0x00c1, B:45:0x00ce, B:47:0x00d5, B:49:0x00dc, B:52:0x00e5, B:54:0x00e9, B:57:0x00f3), top: B:151:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e1 A[Catch: all -> 0x0231, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0231, blocks: (B:35:0x00a5, B:40:0x00b9, B:44:0x00ca, B:46:0x00d1, B:48:0x00d8, B:51:0x00e1, B:60:0x00fc, B:61:0x00ff, B:63:0x0112, B:67:0x0128, B:68:0x0130, B:69:0x0133, B:71:0x0137, B:72:0x013a, B:73:0x013b, B:74:0x013e, B:75:0x013f, B:78:0x0156, B:80:0x015a, B:93:0x0188), top: B:150:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e9 A[Catch: all -> 0x0134, TryCatch #1 {all -> 0x0134, blocks: (B:39:0x00b3, B:41:0x00bd, B:43:0x00c1, B:45:0x00ce, B:47:0x00d5, B:49:0x00dc, B:52:0x00e5, B:54:0x00e9, B:57:0x00f3), top: B:151:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fc A[Catch: all -> 0x0231, TRY_ENTER, TryCatch #0 {all -> 0x0231, blocks: (B:35:0x00a5, B:40:0x00b9, B:44:0x00ca, B:46:0x00d1, B:48:0x00d8, B:51:0x00e1, B:60:0x00fc, B:61:0x00ff, B:63:0x0112, B:67:0x0128, B:68:0x0130, B:69:0x0133, B:71:0x0137, B:72:0x013a, B:73:0x013b, B:74:0x013e, B:75:0x013f, B:78:0x0156, B:80:0x015a, B:93:0x0188), top: B:150:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0112 A[Catch: all -> 0x0231, TryCatch #0 {all -> 0x0231, blocks: (B:35:0x00a5, B:40:0x00b9, B:44:0x00ca, B:46:0x00d1, B:48:0x00d8, B:51:0x00e1, B:60:0x00fc, B:61:0x00ff, B:63:0x0112, B:67:0x0128, B:68:0x0130, B:69:0x0133, B:71:0x0137, B:72:0x013a, B:73:0x013b, B:74:0x013e, B:75:0x013f, B:78:0x0156, B:80:0x015a, B:93:0x0188), top: B:150:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0130 A[Catch: all -> 0x0231, TryCatch #0 {all -> 0x0231, blocks: (B:35:0x00a5, B:40:0x00b9, B:44:0x00ca, B:46:0x00d1, B:48:0x00d8, B:51:0x00e1, B:60:0x00fc, B:61:0x00ff, B:63:0x0112, B:67:0x0128, B:68:0x0130, B:69:0x0133, B:71:0x0137, B:72:0x013a, B:73:0x013b, B:74:0x013e, B:75:0x013f, B:78:0x0156, B:80:0x015a, B:93:0x0188), top: B:150:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0137 A[Catch: all -> 0x0231, TryCatch #0 {all -> 0x0231, blocks: (B:35:0x00a5, B:40:0x00b9, B:44:0x00ca, B:46:0x00d1, B:48:0x00d8, B:51:0x00e1, B:60:0x00fc, B:61:0x00ff, B:63:0x0112, B:67:0x0128, B:68:0x0130, B:69:0x0133, B:71:0x0137, B:72:0x013a, B:73:0x013b, B:74:0x013e, B:75:0x013f, B:78:0x0156, B:80:0x015a, B:93:0x0188), top: B:150:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x013b A[Catch: all -> 0x0231, TryCatch #0 {all -> 0x0231, blocks: (B:35:0x00a5, B:40:0x00b9, B:44:0x00ca, B:46:0x00d1, B:48:0x00d8, B:51:0x00e1, B:60:0x00fc, B:61:0x00ff, B:63:0x0112, B:67:0x0128, B:68:0x0130, B:69:0x0133, B:71:0x0137, B:72:0x013a, B:73:0x013b, B:74:0x013e, B:75:0x013f, B:78:0x0156, B:80:0x015a, B:93:0x0188), top: B:150:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0154  */
    /* JADX WARN: Code duplicated, block: B:78:0x0156 A[Catch: all -> 0x0231, PHI: r0 r3 r11
  0x0156: PHI (r0v21 sk0) = (r0v7 sk0), (r0v24 sk0) binds: [B:17:0x0048, B:76:0x0152] A[DONT_GENERATE, DONT_INLINE]
  0x0156: PHI (r3v11 java.lang.Object) = (r3v2 java.lang.Object), (r3v36 java.lang.Object) binds: [B:17:0x0048, B:76:0x0152] A[DONT_GENERATE, DONT_INLINE]
  0x0156: PHI (r11v4 vw0) = (r11v1 vw0), (r11v5 vw0) binds: [B:17:0x0048, B:76:0x0152] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0231, blocks: (B:35:0x00a5, B:40:0x00b9, B:44:0x00ca, B:46:0x00d1, B:48:0x00d8, B:51:0x00e1, B:60:0x00fc, B:61:0x00ff, B:63:0x0112, B:67:0x0128, B:68:0x0130, B:69:0x0133, B:71:0x0137, B:72:0x013a, B:73:0x013b, B:74:0x013e, B:75:0x013f, B:78:0x0156, B:80:0x015a, B:93:0x0188), top: B:150:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x015a A[Catch: all -> 0x0231, TRY_LEAVE, TryCatch #0 {all -> 0x0231, blocks: (B:35:0x00a5, B:40:0x00b9, B:44:0x00ca, B:46:0x00d1, B:48:0x00d8, B:51:0x00e1, B:60:0x00fc, B:61:0x00ff, B:63:0x0112, B:67:0x0128, B:68:0x0130, B:69:0x0133, B:71:0x0137, B:72:0x013a, B:73:0x013b, B:74:0x013e, B:75:0x013f, B:78:0x0156, B:80:0x015a, B:93:0x0188), top: B:150:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0166  */
    /* JADX WARN: Code duplicated, block: B:86:0x0171  */
    /* JADX WARN: Code duplicated, block: B:90:0x017a A[Catch: all -> 0x022f, TRY_LEAVE, TryCatch #8 {all -> 0x022f, blocks: (B:88:0x0174, B:90:0x017a, B:104:0x01b0, B:106:0x01b6, B:108:0x01be, B:111:0x01cc, B:112:0x01d0, B:113:0x01d1, B:115:0x01d9, B:120:0x01ed), top: B:164:0x0174 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0188 A[Catch: all -> 0x0231, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0231, blocks: (B:35:0x00a5, B:40:0x00b9, B:44:0x00ca, B:46:0x00d1, B:48:0x00d8, B:51:0x00e1, B:60:0x00fc, B:61:0x00ff, B:63:0x0112, B:67:0x0128, B:68:0x0130, B:69:0x0133, B:71:0x0137, B:72:0x013a, B:73:0x013b, B:74:0x013e, B:75:0x013f, B:78:0x0156, B:80:0x015a, B:93:0x0188), top: B:150:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x019d A[Catch: all -> 0x01c8, TryCatch #3 {all -> 0x01c8, blocks: (B:84:0x0169, B:91:0x0180, B:94:0x0195, B:96:0x019d, B:100:0x01a8), top: B:155:0x0169 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a5  */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01c8, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01ff, code lost:
    
        if (r4 == r2) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0229, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x022a, code lost:
    
        defpackage.o56.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0231, code lost:
    
        r3 = 3;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0134, code lost:
    
        r5 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object f(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 595
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j3.f(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00b4 A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:8:0x001f, B:53:0x00ae, B:55:0x00b4, B:56:0x00b8, B:59:0x00e5, B:14:0x0033, B:15:0x0037, B:31:0x006d, B:33:0x0073, B:35:0x0079, B:37:0x007d, B:38:0x0081, B:43:0x008d, B:45:0x0091, B:49:0x009c, B:62:0x00eb, B:18:0x0042, B:21:0x004a, B:23:0x0052, B:24:0x0059, B:28:0x0062, B:27:0x0060), top: B:67:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00e5 A[Catch: all -> 0x0028, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0028, blocks: (B:8:0x001f, B:53:0x00ae, B:55:0x00b4, B:56:0x00b8, B:59:0x00e5, B:14:0x0033, B:15:0x0037, B:31:0x006d, B:33:0x0073, B:35:0x0079, B:37:0x007d, B:38:0x0081, B:43:0x008d, B:45:0x0091, B:49:0x009c, B:62:0x00eb, B:18:0x0042, B:21:0x004a, B:23:0x0052, B:24:0x0059, B:28:0x0062, B:27:0x0060), top: B:67:0x0013 }] */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0087, code lost:
    
        if (org.clipbox.player.ui.PremiumActivity.z(r1, r11) == r2) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009a, code lost:
    
        if (r9 == null) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object g(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j3.g(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [rf1, v54] */
    private final Object h(Object obj) {
        tk0 tk0Var = tk0.R;
        int i = this.S;
        if (i == 0) {
            o56.d(obj);
            sk0 sk0Var = (sk0) this.T;
            yr0 yr0Var = jw0.a;
            vj1 vj1Var = r72.a.V;
            f32 f32Var = (f32) this.U;
            r22 r22Var = r22.R;
            n3 n3Var = new n3(f32Var, sk0Var, (v54) this.V, null);
            this.S = 1;
            if (l46.g(vj1Var, n3Var, this) == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        return pu4.a;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0058  */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:? A[LOOP:0: B:32:0x00a3->B:42:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:? A[LOOP:1: B:16:0x0052->B:46:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x009e -> B:32:0x00a3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:44:0x0063
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object j(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.V
            rn3 r0 = (defpackage.rn3) r0
            tk0 r1 = defpackage.tk0.R
            int r2 = r7.S
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L38
            if (r2 == r5) goto L34
            if (r2 == r4) goto L28
            if (r2 != r3) goto L20
            java.lang.Object r2 = r7.U
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r5 = r7.T
            java.util.Iterator r5 = (java.util.Iterator) r5
            defpackage.o56.d(r8)
            goto La3
        L20:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L28:
            java.lang.Object r2 = r7.U
            pn3 r2 = (defpackage.pn3) r2
            java.lang.Object r5 = r7.T
            java.util.Iterator r5 = (java.util.Iterator) r5
            defpackage.o56.d(r8)
            goto L78
        L34:
            defpackage.o56.d(r8)
            goto L47
        L38:
            defpackage.o56.d(r8)
            r7.S = r5
            r5 = 1200(0x4b0, double:5.93E-321)
            java.lang.Object r8 = defpackage.x86.a(r5, r7)
            if (r8 != r1) goto L47
            goto Lbd
        L47:
            java.util.List r8 = r0.a
            java.util.List r8 = defpackage.ic0.w0(r8)
            java.util.Iterator r8 = r8.iterator()
            r5 = r8
        L52:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto Lbe
            java.lang.Object r8 = r5.next()
            r2 = r8
            pn3 r2 = (defpackage.pn3) r2
            android.widget.HorizontalScrollView r8 = r2.j
            if (r8 != 0) goto L52
            dx1 r8 = r0.b(r2)
            if (r8 == 0) goto L78
            r7.T = r5
            r7.U = r2
            r7.S = r4
            nx1 r8 = (defpackage.nx1) r8
            java.lang.Object r8 = r8.Q(r7)
            if (r8 != r1) goto L78
            goto Lbd
        L78:
            java.util.ArrayList r8 = r2.g
            r2 = 4
            java.util.List r8 = defpackage.ic0.p0(r8, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r8 = r8.iterator()
        L88:
            boolean r6 = r8.hasNext()
            if (r6 == 0) goto L9e
            java.lang.Object r6 = r8.next()
            org.clipbox.player.api.TmdbMovie r6 = (org.clipbox.player.api.TmdbMovie) r6
            java.lang.String r6 = r6.getPosterUrl()
            if (r6 == 0) goto L88
            r2.add(r6)
            goto L88
        L9e:
            java.util.Iterator r8 = r2.iterator()
            r2 = r8
        La3:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L52
            java.lang.Object r8 = r2.next()
            java.lang.String r8 = (java.lang.String) r8
            x83 r6 = defpackage.x83.a
            r7.T = r5
            r7.U = r2
            r7.S = r3
            java.lang.Object r8 = r6.e(r8, r7)
            if (r8 != r1) goto La3
        Lbd:
            return r1
        Lbe:
            pu4 r8 = defpackage.pu4.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j3.j(java.lang.Object):java.lang.Object");
    }

    private final Object k(Object obj) {
        String str = (String) this.T;
        y83 y83Var = (y83) this.U;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        try {
            if (i == 0) {
                o56.d(obj);
                a61 a61Var = x83.c;
                xb xbVar = new xb(str, null, 10);
                this.S = 1;
                obj = l46.g(a61Var, xbVar, this);
                if (obj == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
            }
            Bitmap bitmap = (Bitmap) obj;
            ImageView imageView = y83Var.b;
            ImageView imageView2 = y83Var.b;
            if (xv1.a(imageView.getTag(), str)) {
                if (bitmap != null) {
                    x83 x83Var = x83.a;
                    x83.d(str, bitmap);
                    imageView2.setImageBitmap(bitmap);
                    imageView2.animate().cancel();
                    imageView2.setAlpha(0.0f);
                    ViewPropertyAnimator viewPropertyAnimatorAlpha = imageView2.animate().alpha(1.0f);
                    xv1.e(viewPropertyAnimatorAlpha, "alpha(...)");
                    e26.a(viewPropertyAnimatorAlpha, 250L).setInterpolator(new DecelerateInterpolator()).start();
                } else {
                    imageView2.setAlpha(1.0f);
                }
            }
            if (imageView2.getAlpha() == 0.0f) {
                imageView2.setAlpha(1.0f);
            }
            return pu4.a;
        } catch (Throwable th) {
            if (y83Var.b.getAlpha() == 0.0f) {
                y83Var.b.setAlpha(1.0f);
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bd, code lost:
    
        if (defpackage.l46.g(r13, r2, r12) == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f1, code lost:
    
        if (defpackage.l46.g(r13, r2, r12) == r1) goto L45;
     */
    /* JADX WARN: Type inference failed for: r6v1, types: [bf1, u02] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object l(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j3.l(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0063  */
    /* JADX WARN: Code duplicated, block: B:17:0x0075 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0073 -> B:18:0x0076). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    private final java.lang.Object n(java.lang.Object r9) {
        /*
            r8 = this;
            tk0 r0 = defpackage.tk0.R
            int r1 = r8.S
            r2 = 1
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r1 = r8.T
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r3 = r8.U
            java.util.Collection r3 = (java.util.Collection) r3
            defpackage.o56.d(r9)
            goto L76
        L15:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1d:
            defpackage.o56.d(r9)
            java.lang.Object r9 = r8.U
            sk0 r9 = (defpackage.sk0) r9
            java.lang.Object r1 = r8.V
            java.util.List r1 = (java.util.List) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = defpackage.kc0.B(r1, r4)
            r3.<init>(r4)
            java.util.Iterator r1 = r1.iterator()
        L37:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L53
            java.lang.Object r4 = r1.next()
            java.lang.String r4 = (java.lang.String) r4
            eu0 r5 = new eu0
            r6 = 4
            r7 = 0
            r5.<init>(r4, r7, r6)
            r4 = 3
            bt0 r4 = defpackage.l46.a(r9, r7, r5, r4)
            r3.add(r4)
            goto L37
        L53:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r1 = r3.iterator()
            r3 = r9
        L5d:
            boolean r9 = r1.hasNext()
            if (r9 == 0) goto L7c
            java.lang.Object r9 = r1.next()
            at0 r9 = (defpackage.at0) r9
            r8.U = r3
            r8.T = r1
            r8.S = r2
            java.lang.Object r9 = r9.L(r8)
            if (r9 != r0) goto L76
            return r0
        L76:
            java.util.List r9 = (java.util.List) r9
            defpackage.oc0.F(r9, r3)
            goto L5d
        L7c:
            java.util.List r3 = (java.util.List) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j3.n(java.lang.Object):java.lang.Object");
    }

    private final Object o(Object obj) {
        Object objA;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        try {
            if (i == 0) {
                o56.d(obj);
                String str = (String) this.T;
                sk0 sk0Var = (sk0) this.V;
                this.S = 1;
                obj = ae4.d(sk0Var, str, this);
                if (obj == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
            }
            objA = (List) obj;
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        return objA instanceof dm3 ? j21.R : objA;
    }

    public static final String p(long j) {
        if (j < 0) {
            j = 0;
        }
        long j2 = 3600000;
        long j3 = 60000;
        long j4 = 1000;
        return String.format(Locale.US, "%02d:%02d:%02d,%03d", Arrays.copyOf(new Object[]{Long.valueOf(j / j2), Long.valueOf((j % j2) / j3), Long.valueOf((j % j3) / j4), Long.valueOf(j % j4)}, 4));
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [rf1, v54] */
    /* JADX WARN: Type inference failed for: r1v18, types: [bf1, u02] */
    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        int i = this.R;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                return new j3((AccountActivity) this.U, (Uri) obj2, qj0Var, 0);
            case 1:
                return new j3((String) this.T, (th3) this.U, (ImageView) obj2, qj0Var, 1);
            case 2:
                return new j3((String) this.T, (String) this.U, (String) obj2, this.S, qj0Var, 2);
            case 3:
                int i2 = 3;
                j3 j3Var = new j3(i2, qj0Var, (BrowseActivity) obj2, (String) this.T);
                j3Var.U = obj;
                return j3Var;
            case 4:
                j3 j3Var2 = new j3((BrowseActivity) this.U, (ArrayList) obj2, qj0Var, 4);
                j3Var2.T = obj;
                return j3Var2;
            case 5:
                j3 j3Var3 = new j3((lb1) this.U, (vz) obj2, qj0Var, 5);
                j3Var3.T = obj;
                return j3Var3;
            case 6:
                return new j3((Context) this.T, (l50) this.U, (m90) obj2, qj0Var, 6);
            case 7:
                j3 j3Var4 = new j3((ClipBoxApplication) obj2, qj0Var, 7);
                j3Var4.U = obj;
                return j3Var4;
            case 8:
                return new j3((hx1) this.U, (CoroutineWorker) obj2, qj0Var, 8);
            case 9:
                return new j3((String) this.T, (xn) this.U, (DevicesActivity) obj2, qj0Var, 9);
            case 10:
                j3 j3Var5 = new j3((HistoryActivity) this.U, (ArrayList) obj2, qj0Var, 10);
                j3Var5.T = obj;
                return j3Var5;
            case 11:
                j3 j3Var6 = new j3((ConcurrentHashMap) this.U, (b35) obj2, qj0Var, 11);
                j3Var6.T = obj;
                return j3Var6;
            case 12:
                return new j3((xm1) this.U, (Map) obj2, qj0Var, 12);
            case 13:
                return new j3((String) this.T, (String) this.U, (Context) obj2, qj0Var, 13);
            case 14:
                return new j3((Integer) this.T, (MovieInfo) this.U, (PlayerActivity) obj2, qj0Var, 14);
            case 15:
                return new j3((PlayerActivity) this.T, (Context) this.U, (StreamSource) obj2, qj0Var, 15);
            case 16:
                j3 j3Var7 = new j3((PlayerActivity) this.U, (Uri) obj2, qj0Var, 16);
                j3Var7.T = obj;
                return j3Var7;
            case 17:
                return new j3((bf1) this.T, (TextView) this.U, (PlayerActivity) obj2, this.S, qj0Var, 17);
            case 18:
                j3 j3Var8 = new j3((PlayerActivity) obj2, qj0Var, 18);
                j3Var8.U = obj;
                return j3Var8;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new j3((String) this.T, (String) this.U, (PremiumActivity) obj2, qj0Var, 19);
            case 20:
                return new j3((PremiumActivity) obj2, (String) this.T, qj0Var);
            case 21:
                j3 j3Var9 = new j3((ProfileEditActivity) this.U, (Uri) obj2, qj0Var, 21);
                j3Var9.T = obj;
                return j3Var9;
            case 22:
                return new j3((df1) this.U, (Context) obj2, qj0Var, 22);
            case 23:
                f32 f32Var = (f32) this.U;
                r22 r22Var = r22.R;
                j3 j3Var10 = new j3(f32Var, (rf1) obj2, qj0Var);
                j3Var10.T = obj;
                return j3Var10;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new j3((rn3) obj2, qj0Var, 24);
            case 25:
                return new j3((y83) this.U, (String) this.T, (sn3) obj2, qj0Var);
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                return new j3(qj0Var, (bf1) obj2, (Context) this.U, (String) this.T);
            case 27:
                j3 j3Var11 = new j3((List) obj2, qj0Var, 27);
                j3Var11.U = obj;
                return j3Var11;
            case 28:
                int i3 = 28;
                j3 j3Var12 = new j3(i3, qj0Var, (sk0) obj2, (String) this.T);
                j3Var12.U = obj;
                return j3Var12;
            default:
                j3 j3Var13 = new j3((ArrayList) obj2, qj0Var, 29);
                j3Var13.U = obj;
                return j3Var13;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 1:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 2:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 3:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 4:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 5:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 6:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 7:
                ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
                return tk0.R;
            case 8:
                j3 j3Var = (j3) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                j3Var.invokeSuspend(pu4Var);
                return pu4Var;
            case 9:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 10:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 11:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 12:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 13:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 14:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 15:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 16:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 17:
                j3 j3Var2 = (j3) create(sk0Var, qj0Var);
                pu4 pu4Var2 = pu4.a;
                j3Var2.invokeSuspend(pu4Var2);
                return pu4Var2;
            case 18:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 20:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 21:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 22:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 23:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 25:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 27:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 28:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            default:
                return ((j3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:345:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:346:0x07ac A[Catch: all -> 0x080c, TryCatch #5 {all -> 0x080c, blocks: (B:343:0x0777, B:356:0x07d7, B:346:0x07ac, B:349:0x07b5, B:352:0x07c4), top: B:554:0x0777 }] */
    /* JADX WARN: Code duplicated, block: B:348:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:349:0x07b5 A[Catch: all -> 0x080c, TryCatch #5 {all -> 0x080c, blocks: (B:343:0x0777, B:356:0x07d7, B:346:0x07ac, B:349:0x07b5, B:352:0x07c4), top: B:554:0x0777 }] */
    /* JADX WARN: Code duplicated, block: B:351:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:352:0x07c4 A[Catch: all -> 0x080c, TryCatch #5 {all -> 0x080c, blocks: (B:343:0x0777, B:356:0x07d7, B:346:0x07ac, B:349:0x07b5, B:352:0x07c4), top: B:554:0x0777 }] */
    /* JADX WARN: Code duplicated, block: B:354:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:355:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:362:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:365:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:368:0x07fa A[Catch: all -> 0x076c, TRY_LEAVE, TryCatch #4 {all -> 0x076c, blocks: (B:363:0x07f0, B:366:0x07f6, B:368:0x07fa, B:338:0x0763), top: B:552:0x0763 }] */
    /* JADX WARN: Code duplicated, block: B:378:0x0831  */
    /* JADX WARN: Code duplicated, block: B:379:0x0832 A[Catch: all -> 0x0758, TRY_LEAVE, TryCatch #2 {all -> 0x0758, blocks: (B:376:0x0812, B:379:0x0832, B:333:0x0753), top: B:548:0x0753 }] */
    /* JADX WARN: Code duplicated, block: B:383:0x083a A[PHI: r1 r6
  0x083a: PHI (r1v22 sk0) = (r1v21 sk0), (r1v23 sk0), (r1v45 sk0) binds: [B:382:0x0837, B:380:0x0834, B:333:0x0753] A[DONT_GENERATE, DONT_INLINE]
  0x083a: PHI (r6v4 j3) = (r6v3 j3), (r6v5 j3), (r6v0 j3) binds: [B:382:0x0837, B:380:0x0834, B:333:0x0753] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:532:0x0ade  */
    /* JADX WARN: Code duplicated, block: B:534:0x0aee  */
    /* JADX WARN: Code duplicated, block: B:535:0x0afc  */
    /* JADX WARN: Code duplicated, block: B:537:0x0b04  */
    /* JADX WARN: Code duplicated, block: B:539:0x0b0a  */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x02a5, code lost:
    
        if (r0 == r13) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0847, code lost:
    
        if (defpackage.x86.a(r2, r6) == r12) goto L385;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v7, types: [b0, hb3] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [int] */
    /* JADX WARN: Type inference failed for: r6v20, types: [int] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v23, types: [int] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:384:0x0847 -> B:329:0x0746). Please report as a decompilation issue!!! */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 2922
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j3(qj0 qj0Var, bf1 bf1Var, Context context, String str) {
        super(2, qj0Var);
        this.R = 26;
        this.T = str;
        this.U = context;
        this.V = (u02) bf1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j3(f32 f32Var, rf1 rf1Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 23;
        r22 r22Var = r22.R;
        this.U = f32Var;
        this.V = (v54) rf1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(y83 y83Var, String str, sn3 sn3Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 25;
        this.U = y83Var;
        this.T = str;
        this.V = sn3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j3(Object obj, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.V = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j3(Object obj, Object obj2, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.U = obj;
        this.V = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j3(Object obj, Object obj2, Object obj3, int i, qj0 qj0Var, int i2) {
        super(2, qj0Var);
        this.R = i2;
        this.T = obj;
        this.U = obj2;
        this.V = obj3;
        this.S = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j3(Object obj, Object obj2, Object obj3, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = obj;
        this.U = obj2;
        this.V = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(PremiumActivity premiumActivity, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 20;
        this.V = premiumActivity;
        this.T = str;
    }
}
