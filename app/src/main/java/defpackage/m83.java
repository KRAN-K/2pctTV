package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class m83 implements l83 {
    public final Object[] R;
    public int S;

    public m83(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.R = new Object[i];
    }

    @Override // defpackage.l83
    public boolean a(Object obj) {
        Object[] objArr;
        boolean z;
        xv1.f(obj, "instance");
        int i = this.S;
        int i2 = 0;
        while (true) {
            objArr = this.R;
            if (i2 >= i) {
                z = false;
                break;
            }
            if (objArr[i2] == obj) {
                z = true;
                break;
            }
            i2++;
        }
        if (z) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i3 = this.S;
        if (i3 >= objArr.length) {
            return false;
        }
        objArr[i3] = obj;
        this.S = i3 + 1;
        return true;
    }

    public void b(ug ugVar) {
        int i = this.S;
        Object[] objArr = this.R;
        if (i < objArr.length) {
            objArr[i] = ugVar;
            this.S = i + 1;
        }
    }

    @Override // defpackage.l83
    public Object c() {
        int i = this.S;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.R;
        Object obj = objArr[i2];
        xv1.d(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i2] = null;
        this.S--;
        return obj;
    }

    public m83() {
        this.R = new Object[256];
    }
}
