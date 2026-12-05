package defpackage;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class a21 extends ha6 {
    public final TextView a;
    public final v11 b;
    public boolean c = true;

    public a21(TextView textView) {
        this.a = textView;
        this.b = new v11(textView);
    }

    @Override // defpackage.ha6
    public final InputFilter[] b(InputFilter[] inputFilterArr) {
        if (!this.c) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof v11) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            v11 v11Var = this.b;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = v11Var;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == v11Var) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    @Override // defpackage.ha6
    public final boolean c() {
        return this.c;
    }

    @Override // defpackage.ha6
    public final void f(boolean z) {
        if (z) {
            TextView textView = this.a;
            textView.setTransformationMethod(j(textView.getTransformationMethod()));
        }
    }

    @Override // defpackage.ha6
    public final void g(boolean z) {
        this.c = z;
        TextView textView = this.a;
        textView.setTransformationMethod(j(textView.getTransformationMethod()));
        textView.setFilters(b(textView.getFilters()));
    }

    @Override // defpackage.ha6
    public final TransformationMethod j(TransformationMethod transformationMethod) {
        if (this.c) {
            return ((transformationMethod instanceof e21) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new e21(transformationMethod);
        }
        return transformationMethod instanceof e21 ? ((e21) transformationMethod).R : transformationMethod;
    }
}
