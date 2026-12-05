package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class u43 extends u02 implements df1 {
    public final /* synthetic */ th3 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ PlayerActivity T;
    public final /* synthetic */ Set U;
    public final /* synthetic */ String V;
    public final /* synthetic */ StreamSource W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ AtomicReference Z;
    public final /* synthetic */ AtomicBoolean a0;
    public final /* synthetic */ AtomicInteger b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u43(int i, th3 th3Var, String str, String str2, String str3, Set set, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, AtomicReference atomicReference, StreamSource streamSource, PlayerActivity playerActivity) {
        super(1);
        this.R = th3Var;
        this.S = i;
        this.T = playerActivity;
        this.U = set;
        this.V = str;
        this.W = streamSource;
        this.X = str2;
        this.Y = str3;
        this.Z = atomicReference;
        this.a0 = atomicBoolean;
        this.b0 = atomicInteger;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009f  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:38:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        Pattern patternCompile;
        Object objA;
        boolean z;
        Object obj2;
        File file;
        Object obj3;
        String str = (String) obj;
        xv1.f(str, "text");
        th3 th3Var = this.R;
        int i = this.S;
        PlayerActivity playerActivity = this.T;
        Set set = this.U;
        String str2 = this.V;
        StreamSource streamSource = this.W;
        String str3 = this.X;
        String str4 = this.Y;
        AtomicReference atomicReference = this.Z;
        AtomicBoolean atomicBoolean = this.a0;
        AtomicInteger atomicInteger = this.b0;
        mi3 mi3Var = PlayerActivity.b9;
        if (!th3Var.R && i == playerActivity.o4) {
            List listO = as3.o(as3.e(as3.k(c24.M(str), jn1.m0), jn1.n0));
            if (!listO.isEmpty()) {
                if (listO.isEmpty()) {
                    patternCompile = Pattern.compile("URI=\"(?!https?://)");
                    xv1.e(patternCompile, "compile(...)");
                    if (!patternCompile.matcher(str).find()) {
                        try {
                            File file2 = new File(playerActivity.getCacheDir(), "sniffed_master.m3u8");
                            ka1.h(file2, str, u80.a);
                            objA = file2;
                        } catch (Throwable th) {
                            objA = o56.a(th);
                        }
                        z = objA instanceof dm3;
                        obj2 = objA;
                        if (z) {
                            obj2 = null;
                        }
                        file = (File) obj2;
                        if (file != null) {
                            obj3 = (Integer) as3.m(as3.l(t00.c("RESOLUTION=\\d+x(\\d+)", str), jn1.l0));
                            listO.size();
                            if (obj3 == null) {
                                obj3 = "?";
                            }
                            obj3.toString();
                            String string = Uri.fromFile(file).toString();
                            xv1.e(string, "toString(...)");
                            PlayerActivity.q4(i, th3Var, str2, str3, str4, string, null, set, atomicBoolean, atomicInteger, atomicReference, streamSource, playerActivity, (8192 & 4096) == 0);
                        }
                    }
                } else {
                    Iterator it = listO.iterator();
                    while (it.hasNext()) {
                        Iterator it2 = it;
                        if (k24.u((String) it.next(), "http", false)) {
                            it = it2;
                        }
                    }
                    patternCompile = Pattern.compile("URI=\"(?!https?://)");
                    xv1.e(patternCompile, "compile(...)");
                    if (!patternCompile.matcher(str).find()) {
                        File file3 = new File(playerActivity.getCacheDir(), "sniffed_master.m3u8");
                        ka1.h(file3, str, u80.a);
                        objA = file3;
                        z = objA instanceof dm3;
                        obj2 = objA;
                        if (z) {
                            obj2 = null;
                        }
                        file = (File) obj2;
                        if (file != null) {
                            obj3 = (Integer) as3.m(as3.l(t00.c("RESOLUTION=\\d+x(\\d+)", str), jn1.l0));
                            listO.size();
                            if (obj3 == null) {
                                obj3 = "?";
                            }
                            obj3.toString();
                            String string2 = Uri.fromFile(file).toString();
                            xv1.e(string2, "toString(...)");
                            PlayerActivity.q4(i, th3Var, str2, str3, str4, string2, null, set, atomicBoolean, atomicInteger, atomicReference, streamSource, playerActivity, (8192 & 4096) == 0);
                        }
                    }
                }
            }
        }
        return pu4.a;
    }
}
