package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ki2 implements ri0, xi2, wi2, nf1, lr1, x71, eb2, t02, ag1, zn3 {
    public final /* synthetic */ int R;

    public /* synthetic */ ki2(int i) {
        this.R = i;
    }

    @Override // defpackage.wi2
    public void a(l73 l73Var, gg2 gg2Var, List list) {
        switch (this.R) {
            case 2:
                l73Var.A0(list);
                break;
            default:
                l73Var.A0(list);
                break;
        }
    }

    @Override // defpackage.ri0
    public void accept(Object obj) {
        switch (this.R) {
            case 0:
                ((l73) obj).J0();
                break;
            case 3:
                ((l73) obj).J();
                break;
            case 6:
                ((l73) obj).stop();
                break;
            case 8:
                ((l73) obj).a();
                break;
            case 9:
                ((l73) obj).F();
                break;
            case 11:
                ((l73) obj).t();
                break;
            default:
                ((ko3) obj).b.release();
                break;
        }
    }

    @Override // defpackage.nf1
    public Object apply(Object obj) {
        switch (this.R) {
            case 15:
                return Long.valueOf(((kl0) obj).b);
            case 16:
                return Long.valueOf(((kl0) obj).c);
            case 17:
                return st1.m(ui5.h(new ca4(4), ((jd2) obj).o().b));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return (xi4) obj;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                return null;
            default:
                Cursor cursorRawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                try {
                    ArrayList arrayList = new ArrayList();
                    while (cursorRawQuery.moveToNext()) {
                        l65 l65VarA = wm.a();
                        l65VarA.H(cursorRawQuery.getString(1));
                        l65VarA.U = ua3.b(cursorRawQuery.getInt(2));
                        String string = cursorRawQuery.getString(3);
                        l65VarA.T = string == null ? null : android.util.Base64.decode(string, 0);
                        arrayList.add(l65VarA.d());
                        break;
                    }
                    return arrayList;
                } finally {
                    cursorRawQuery.close();
                }
        }
    }

    @Override // defpackage.lr1
    public boolean b(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // defpackage.x71
    public u71[] c() {
        switch (this.R) {
            case 20:
                return new u71[]{new gn2(o34.B, 16)};
            case 21:
                return new u71[]{new kt2()};
            default:
                return new u71[]{new ee3()};
        }
    }

    @Override // defpackage.t02
    public String e(float f) {
        mi3 mi3Var = PlayerActivity.b9;
        return String.valueOf((int) f);
    }

    @Override // defpackage.eb2
    public List h(String str, boolean z, boolean z2) {
        xv1.f(str, "mime");
        if (dz2.b.contains(str)) {
            return j21.R;
        }
        List listE = jb2.e(str, z, z2);
        boolean zContains = dz2.c.contains(str);
        xv1.c(listE);
        if (!zContains) {
            return listE;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE) {
            String str2 = ((wa2) obj).a;
            xv1.e(str2, "name");
            if (!c24.w(str2, "awesome", true)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // defpackage.xi2
    public Object m(ih2 ih2Var, gg2 gg2Var, int i) {
        switch (this.R) {
            case 1:
                hl0 hl0Var = ih2Var.e;
                ih2Var.q(gg2Var);
                hl0Var.getClass();
                return dc6.f(new tt3(-6));
            case 5:
                ih2Var.getClass();
                throw new ClassCastException();
            case 7:
                ih2Var.getClass();
                throw new ClassCastException();
            case 10:
                ih2Var.getClass();
                throw new ClassCastException();
            case 12:
                ih2Var.getClass();
                throw new ClassCastException();
            default:
                hl0 hl0Var2 = ih2Var.e;
                ih2Var.q(gg2Var);
                hl0Var2.getClass();
                return dc6.f(new tt3(-6));
        }
    }

    public /* synthetic */ ki2(Object obj, int i) {
        this.R = i;
    }

    public /* synthetic */ ki2(String str, int i, int i2, vc2 vc2Var) {
        this.R = 5;
    }

    public /* synthetic */ ki2(String str, Object obj, int i) {
        this.R = i;
    }
}
