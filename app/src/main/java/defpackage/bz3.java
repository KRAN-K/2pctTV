package defpackage;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bz3 extends ys4 {
    public static final wg c = new wg(4);
    public final /* synthetic */ int a;
    public final ys4 b;

    public /* synthetic */ bz3(ys4 ys4Var, int i) {
        this.a = i;
        this.b = ys4Var;
    }

    @Override // defpackage.ys4
    public final Object read(jz1 jz1Var) {
        switch (this.a) {
            case 0:
                Date date = (Date) this.b.read(jz1Var);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            case 1:
                return new AtomicLong(((Number) this.b.read(jz1Var)).longValue());
            case 2:
                ArrayList arrayList = new ArrayList();
                jz1Var.a();
                while (jz1Var.G()) {
                    arrayList.add(Long.valueOf(((Number) this.b.read(jz1Var)).longValue()));
                }
                jz1Var.n();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i = 0; i < size; i++) {
                    atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
                }
                return atomicLongArray;
            default:
                if (jz1Var.b0() != kz1.Z) {
                    return this.b.read(jz1Var);
                }
                jz1Var.X();
                return null;
        }
    }

    @Override // defpackage.ys4
    public final void write(tz1 tz1Var, Object obj) throws IOException {
        switch (this.a) {
            case 0:
                this.b.write(tz1Var, (Timestamp) obj);
                break;
            case 1:
                this.b.write(tz1Var, Long.valueOf(((AtomicLong) obj).get()));
                break;
            case 2:
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                tz1Var.d();
                int length = atomicLongArray.length();
                for (int i = 0; i < length; i++) {
                    this.b.write(tz1Var, Long.valueOf(atomicLongArray.get(i)));
                }
                tz1Var.n();
                break;
            default:
                if (obj == null) {
                    tz1Var.z();
                } else {
                    this.b.write(tz1Var, obj);
                }
                break;
        }
    }
}
