package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import com.google.ads.interactivemedia.pal.PlatformSignalCollector;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class im0 implements ox2, q52, tv0, f93, z71, z91, kl3, vp1, na2, gv2, mb3, y71, PlatformSignalCollector, im2 {
    public static im0 S;
    public final /* synthetic */ int R;

    public /* synthetic */ im0(int i) {
        this.R = i;
    }

    public static gk3 n(String str, tj2 tj2Var) {
        xv1.f(str, "<this>");
        Charset charset = u80.a;
        if (tj2Var != null) {
            Pattern pattern = tj2.d;
            Charset charsetA = tj2Var.a(null);
            if (charsetA == null) {
                tj2Var = ok5.c(tj2Var + "; charset=utf-8");
            } else {
                charset = charsetA;
            }
        }
        byte[] bytes = str.getBytes(charset);
        xv1.e(bytes, "this as java.lang.String).getBytes(charset)");
        int length = bytes.length;
        kw4.c(bytes.length, 0, length);
        return new gk3(tj2Var, length, bytes);
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        return new u14(r74Var.y(Uri.class, AssetFileDescriptor.class), 0);
    }

    @Override // defpackage.z91
    public Class a() {
        return InputStream.class;
    }

    @Override // defpackage.na2
    public long b() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.vp1
    public void c(String str) {
        xv1.f(str, "message");
        yy2 yy2Var = yy2.a;
        yy2.j(yy2.a, str, 6);
    }

    public Object clone() {
        switch (this.R) {
            case 16:
                return new im0(16);
            default:
                return super.clone();
        }
    }

    @Override // com.google.ads.interactivemedia.pal.PlatformSignalCollector
    public g94 collectSignals(Context context, ExecutorService executorService) {
        i94 i94Var = new i94();
        context.getClass();
        executorService.getClass();
        executorService.execute(new lg1(i94Var, context, 18));
        return i94Var.a;
    }

    @Override // defpackage.z71
    public Object create() {
        switch (this.R) {
            case 8:
                return new ArrayList();
            default:
                return new r62();
        }
    }

    @Override // defpackage.f93
    public CharSequence e(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        if (TextUtils.isEmpty(null)) {
            return editTextPreference.R.getString(R.string.not_set);
        }
        return null;
    }

    @Override // defpackage.na2
    public long g() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.fd3
    public Object get() {
        s14 s14Var = new s14(10);
        HashMap map = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(ra3.R, new km(30000L, 86400000L, set));
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(ra3.T, new km(1000L, 86400000L, set));
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(kp3.S)));
        if (setUnmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(ra3.S, new km(86400000L, 86400000L, setUnmodifiableSet));
        if (map.keySet().size() < ra3.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new jm(s14Var, map);
    }

    @Override // defpackage.z91
    public Object h(File file) {
        return new FileInputStream(file);
    }

    @Override // defpackage.tv0
    public File i(h02 h02Var) {
        return null;
    }

    @Override // defpackage.q52
    public long j(jf4 jf4Var) {
        Throwable cause = (IOException) jf4Var.T;
        if ((cause instanceof nx2) || (cause instanceof FileNotFoundException) || (cause instanceof op1) || (cause instanceof z52)) {
            return -9223372036854775807L;
        }
        int i = fn0.S;
        while (cause != null) {
            if ((cause instanceof fn0) && ((fn0) cause).R == 2008) {
                return -9223372036854775807L;
            }
            cause = cause.getCause();
        }
        return Math.min((jf4Var.S - 1) * 1000, 5000);
    }

    @Override // defpackage.ox2
    public Object k(Uri uri, gn0 gn0Var) {
        return Long.valueOf(lw4.T(new BufferedReader(new InputStreamReader(gn0Var)).readLine()));
    }

    @Override // defpackage.q52
    public int m(int i) {
        return i == 7 ? 6 : 3;
    }

    @Override // defpackage.na2
    public boolean next() {
        return false;
    }

    public p52 o(o52 o52Var, jf4 jf4Var) {
        IOException iOException = (IOException) jf4Var.T;
        if (!(iOException instanceof rp1)) {
            return null;
        }
        int i = ((rp1) iOException).V;
        if (i != 403 && i != 404 && i != 410 && i != 416 && i != 500 && i != 503) {
            return null;
        }
        if (o52Var.a(1)) {
            return new p52(300000L, 1, 0);
        }
        if (o52Var.a(2)) {
            return new p52(60000L, 2, 0);
        }
        return null;
    }

    @Override // defpackage.kl3
    public al3 v(al3 al3Var, lv2 lv2Var) {
        byte[] bArrArray;
        ByteBuffer byteBufferAsReadOnlyBuffer = ((kh1) ((dh1) al3Var.get()).R.b).a.d.asReadOnlyBuffer();
        int i = qy.a;
        uw4 uw4Var = (byteBufferAsReadOnlyBuffer.isReadOnly() || !byteBufferAsReadOnlyBuffer.hasArray()) ? null : new uw4(byteBufferAsReadOnlyBuffer.array(), byteBufferAsReadOnlyBuffer.arrayOffset(), byteBufferAsReadOnlyBuffer.limit());
        if (uw4Var != null && uw4Var.c == 0 && uw4Var.d == uw4Var.b.length) {
            bArrArray = byteBufferAsReadOnlyBuffer.array();
        } else {
            ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr = new byte[byteBufferAsReadOnlyBuffer2.limit()];
            byteBufferAsReadOnlyBuffer2.position(0);
            byteBufferAsReadOnlyBuffer2.get(bArr);
            bArrArray = bArr;
        }
        return new vy(bArrArray);
    }

    @Override // defpackage.z91
    public void w(Object obj) throws IOException {
        ((InputStream) obj).close();
    }

    public im0(ks1 ks1Var) {
        this.R = 15;
    }

    @Override // defpackage.mb3
    public void f(int i, Object obj) {
    }

    @Override // defpackage.tv0
    public void l(h02 h02Var, l65 l65Var) {
    }

    @Override // defpackage.gv2
    public void d(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }
}
