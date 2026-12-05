package defpackage;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import org.clipbox.player.ui.MyListActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mf0 extends u05 {
    public final /* synthetic */ int a;
    public final Object b;

    public mf0() {
        this.a = 0;
        this.b = new ArrayList(3);
    }

    @Override // defpackage.u05
    public void a(int i) {
        switch (this.a) {
            case 0:
                try {
                    ArrayList arrayList = (ArrayList) this.b;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((u05) obj).a(i);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
            default:
                return;
        }
    }

    @Override // defpackage.u05
    public void b(int i, float f, int i2) {
        switch (this.a) {
            case 0:
                try {
                    ArrayList arrayList = (ArrayList) this.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        ((u05) obj).b(i, f, i2);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
            default:
                return;
        }
    }

    @Override // defpackage.u05
    public final void c(int i) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                try {
                    ArrayList arrayList = (ArrayList) obj;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        ((u05) obj2).c(i);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
            default:
                int i4 = MyListActivity.G0;
                ((MyListActivity) obj).C();
                return;
        }
    }

    public mf0(MyListActivity myListActivity) {
        this.a = 1;
        this.b = myListActivity;
    }
}
