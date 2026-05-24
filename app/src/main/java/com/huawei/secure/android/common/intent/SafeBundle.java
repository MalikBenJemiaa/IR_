package com.huawei.secure.android.common.intent;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.camera.video.AudioStats;
import com.huawei.secure.android.common.activity.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class SafeBundle {
    private static final String b = "SafeBundle";
    private static final String c = "";
    private final Bundle a;

    public SafeBundle() {
        this(new Bundle());
    }

    public void clear() {
        try {
            this.a.clear();
        } catch (Exception unused) {
            a.a(b, "clear exception.");
        }
    }

    public boolean containsKey(String str) {
        try {
            return this.a.containsKey(str);
        } catch (Exception unused) {
            a.a(b, "containsKey exception. key:");
            return false;
        }
    }

    public Object get(String str) {
        try {
            return this.a.get(str);
        } catch (Exception e) {
            a.a(b, "get exception: " + e.getMessage(), true);
            return null;
        }
    }

    public IBinder getBinder(String str) {
        try {
            return this.a.getBinder(str);
        } catch (Exception e) {
            a.a(b, "getBinder exception: " + e.getMessage(), true);
            return null;
        }
    }

    public boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public boolean[] getBooleanArray(String str) {
        try {
            return this.a.getBooleanArray(str);
        } catch (Exception e) {
            a.a(b, "getBooleanArray exception: " + e.getMessage(), true);
            return new boolean[0];
        }
    }

    public boolean[] getBooleanArrayReturnNotNull(String str) {
        try {
            boolean[] booleanArray = this.a.getBooleanArray(str);
            return booleanArray == null ? new boolean[0] : booleanArray;
        } catch (Exception e) {
            a.a(b, "getBooleanArray exception: " + e.getMessage(), true);
            return new boolean[0];
        }
    }

    public Bundle getBundle() {
        return this.a;
    }

    public Bundle getBundleReturnNotNull(String str) {
        try {
            Bundle bundle = this.a.getBundle(str);
            return bundle == null ? new Bundle() : bundle;
        } catch (Exception e) {
            a.a(b, "getBundle exception: " + e.getMessage(), true);
            return new Bundle();
        }
    }

    public byte getByte(String str) {
        try {
            return this.a.getByte(str);
        } catch (Exception unused) {
            return (byte) 0;
        }
    }

    public byte[] getByteArray(String str) {
        try {
            return this.a.getByteArray(str);
        } catch (Exception e) {
            a.a(b, "getByteArray exception: " + e.getMessage(), true);
            return new byte[0];
        }
    }

    public byte[] getByteArrayReturnNotNull(String str) {
        try {
            byte[] byteArray = this.a.getByteArray(str);
            return byteArray == null ? new byte[0] : byteArray;
        } catch (Exception e) {
            a.a(b, "getByteArray exception: " + e.getMessage(), true);
            return new byte[0];
        }
    }

    public char getChar(String str) {
        try {
            return this.a.getChar(str);
        } catch (Exception unused) {
            return (char) 0;
        }
    }

    public char[] getCharArray(String str) {
        try {
            return this.a.getCharArray(str);
        } catch (Exception e) {
            a.a(b, "getCharArray exception: " + e.getMessage(), true);
            return new char[0];
        }
    }

    public char[] getCharArrayReturnNotNull(String str) {
        try {
            char[] charArray = this.a.getCharArray(str);
            return charArray == null ? new char[0] : charArray;
        } catch (Exception e) {
            a.a(b, "getCharArray exception: " + e.getMessage(), true);
            return new char[0];
        }
    }

    public CharSequence getCharSequence(String str) {
        try {
            return this.a.getCharSequence(str);
        } catch (Exception unused) {
            return "";
        }
    }

    public CharSequence[] getCharSequenceArray(String str) {
        try {
            return this.a.getCharSequenceArray(str);
        } catch (Exception e) {
            a.a(b, "getCharSequenceArray exception: " + e.getMessage(), true);
            return new CharSequence[0];
        }
    }

    public ArrayList<CharSequence> getCharSequenceArrayList(String str) {
        try {
            return this.a.getCharSequenceArrayList(str);
        } catch (Exception e) {
            a.a(b, "getCharSequenceArrayList exception: " + e.getMessage(), true);
            return new ArrayList<>();
        }
    }

    public ArrayList<CharSequence> getCharSequenceArrayListReturnNotNull(String str) {
        try {
            ArrayList<CharSequence> charSequenceArrayList = this.a.getCharSequenceArrayList(str);
            return charSequenceArrayList == null ? new ArrayList<>() : charSequenceArrayList;
        } catch (Exception e) {
            a.a(b, "getCharSequenceArrayList exception: " + e.getMessage(), true);
            return new ArrayList<>();
        }
    }

    public CharSequence[] getCharSequenceArrayReturnNotNull(String str) {
        try {
            CharSequence[] charSequenceArray = this.a.getCharSequenceArray(str);
            return charSequenceArray == null ? new CharSequence[0] : charSequenceArray;
        } catch (Exception e) {
            a.a(b, "getCharSequenceArrayReturnNotNull exception: " + e.getMessage(), true);
            return new CharSequence[0];
        }
    }

    public CharSequence getCharSequenceReturnNotNull(String str) {
        CharSequence charSequence;
        try {
            charSequence = this.a.getCharSequence(str);
        } catch (Exception e) {
            a.a(b, "getCharSequenceReturnNotNull exception: " + e.getMessage(), true);
            charSequence = "";
        }
        return TextUtils.isEmpty(charSequence) ? "" : charSequence;
    }

    public double getDouble(String str) {
        return getDouble(str, AudioStats.AUDIO_AMPLITUDE_NONE);
    }

    public double[] getDoubleArray(String str) {
        try {
            return this.a.getDoubleArray(str);
        } catch (Exception e) {
            a.a(b, "getDoubleArray exception: " + e.getMessage(), true);
            return new double[0];
        }
    }

    public double[] getDoubleArrayReturnNotNull(String str) {
        try {
            double[] doubleArray = this.a.getDoubleArray(str);
            return doubleArray == null ? new double[0] : doubleArray;
        } catch (Exception e) {
            a.a(b, "getDoubleArray exception: " + e.getMessage(), true);
            return new double[0];
        }
    }

    public float getFloat(String str) {
        return getFloat(str, 0.0f);
    }

    public float[] getFloatArray(String str) {
        try {
            return this.a.getFloatArray(str);
        } catch (Exception e) {
            a.a(b, "getFloatArray exception: " + e.getMessage(), true);
            return new float[0];
        }
    }

    public float[] getFloatArrayReturnNotNull(String str) {
        try {
            float[] floatArray = this.a.getFloatArray(str);
            return floatArray == null ? new float[0] : floatArray;
        } catch (Exception e) {
            a.a(b, "getFloatArray exception: " + e.getMessage(), true);
            return new float[0];
        }
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public int[] getIntArray(String str) {
        try {
            return this.a.getIntArray(str);
        } catch (Exception e) {
            a.a(b, "getIntArray exception: " + e.getMessage(), true);
            return new int[0];
        }
    }

    public int[] getIntArrayReturnNotNull(String str) {
        try {
            int[] intArray = this.a.getIntArray(str);
            return intArray == null ? new int[0] : intArray;
        } catch (Exception e) {
            a.a(b, "getIntArray exception: " + e.getMessage(), true);
            return new int[0];
        }
    }

    public ArrayList<Integer> getIntegerArrayList(String str) {
        try {
            return this.a.getIntegerArrayList(str);
        } catch (Exception e) {
            a.a(b, "getIntegerArrayList exception: " + e.getMessage(), true);
            return new ArrayList<>();
        }
    }

    public ArrayList<Integer> getIntegerArrayListReturnNotNull(String str) {
        try {
            ArrayList<Integer> integerArrayList = this.a.getIntegerArrayList(str);
            return integerArrayList == null ? new ArrayList<>() : integerArrayList;
        } catch (Exception e) {
            a.a(b, "getIntegerArrayList exception: " + e.getMessage(), true);
            return new ArrayList<>();
        }
    }

    public long getLong(String str) {
        return getLong(str, 0L);
    }

    public long[] getLongArray(String str) {
        try {
            return this.a.getLongArray(str);
        } catch (Exception e) {
            a.a(b, "getLongArray exception: " + e.getMessage(), true);
            return new long[0];
        }
    }

    public long[] getLongArrayReturnNotNull(String str) {
        try {
            long[] longArray = this.a.getLongArray(str);
            return longArray == null ? new long[0] : longArray;
        } catch (Exception e) {
            a.a(b, "getLongArray exception: " + e.getMessage(), true);
            return new long[0];
        }
    }

    public <T extends Parcelable> T getParcelable(String str) {
        try {
            return (T) this.a.getParcelable(str);
        } catch (Exception e) {
            a.a(b, "getParcelable exception: " + e.getMessage(), true);
            return null;
        }
    }

    public Parcelable[] getParcelableArray(String str) {
        try {
            return this.a.getParcelableArray(str);
        } catch (Exception e) {
            a.a(b, "getParcelableArray exception: " + e.getMessage(), true);
            return new Parcelable[0];
        }
    }

    public <T extends Parcelable> ArrayList<T> getParcelableArrayList(String str) {
        try {
            return this.a.getParcelableArrayList(str);
        } catch (Exception e) {
            a.a(b, "getParcelableArrayList exception: " + e.getMessage(), true);
            return null;
        }
    }

    public Parcelable[] getParcelableArrayReturnNotNull(String str) {
        try {
            Parcelable[] parcelableArray = this.a.getParcelableArray(str);
            return parcelableArray == null ? new Parcelable[0] : parcelableArray;
        } catch (Exception e) {
            a.a(b, "getParcelableArray exception: " + e.getMessage(), true);
            return new Parcelable[0];
        }
    }

    public Object getReturnNotNull(String str) {
        try {
            Object obj = this.a.get(str);
            return obj == null ? new Object() : obj;
        } catch (Exception e) {
            a.a(b, "get exception: " + e.getMessage(), true);
            return new Object();
        }
    }

    public Serializable getSerializable(String str) {
        try {
            return this.a.getSerializable(str);
        } catch (Exception e) {
            a.a(b, "getSerializable exception: " + e.getMessage(), true);
            return null;
        }
    }

    public short getShort(String str) {
        try {
            return this.a.getShort(str);
        } catch (Exception unused) {
            return (short) 0;
        }
    }

    public short[] getShortArray(String str) {
        try {
            return this.a.getShortArray(str);
        } catch (Exception e) {
            a.a(b, "getShortArray exception: " + e.getMessage(), true);
            return new short[0];
        }
    }

    public short[] getShortArrayReturnNotNull(String str) {
        try {
            short[] shortArray = this.a.getShortArray(str);
            return shortArray == null ? new short[0] : shortArray;
        } catch (Exception e) {
            a.a(b, "getShortArray exception: " + e.getMessage(), true);
            return new short[0];
        }
    }

    public <T extends Parcelable> SparseArray<T> getSparseParcelableArray(String str) {
        try {
            return this.a.getSparseParcelableArray(str);
        } catch (Exception e) {
            a.a(b, "getSparseParcelableArray exception: " + e.getMessage(), true);
            return null;
        }
    }

    public String getString(String str) {
        try {
            return this.a.getString(str);
        } catch (Exception e) {
            a.a(b, "getString exception: " + e.getMessage(), true);
            return "";
        }
    }

    public String[] getStringArray(String str) {
        try {
            return this.a.getStringArray(str);
        } catch (Exception e) {
            a.a(b, "getStringArray exception: " + e.getMessage(), true);
            return new String[0];
        }
    }

    public ArrayList<String> getStringArrayList(String str) {
        try {
            return this.a.getStringArrayList(str);
        } catch (Exception e) {
            a.a(b, "getStringArrayList exception: " + e.getMessage(), true);
            return new ArrayList<>();
        }
    }

    public ArrayList<String> getStringArrayListReturnNotNull(String str) {
        try {
            ArrayList<String> stringArrayList = this.a.getStringArrayList(str);
            return stringArrayList == null ? new ArrayList<>() : stringArrayList;
        } catch (Exception e) {
            a.a(b, "getStringArrayList exception: " + e.getMessage(), true);
            return new ArrayList<>();
        }
    }

    public String[] getStringArrayReturnNotNull(String str) {
        try {
            String[] stringArray = this.a.getStringArray(str);
            return stringArray == null ? new String[0] : stringArray;
        } catch (Exception e) {
            a.a(b, "getStringArray exception: " + e.getMessage(), true);
            return new String[0];
        }
    }

    public String getStringReturnNotNull(String str) {
        String string;
        try {
            string = this.a.getString(str);
        } catch (Exception e) {
            a.a(b, "getString exception: " + e.getMessage(), true);
            string = "";
        }
        return TextUtils.isEmpty(string) ? "" : string;
    }

    public boolean isEmpty() {
        try {
            return this.a.isEmpty();
        } catch (Exception unused) {
            a.a(b, "isEmpty exception");
            return true;
        }
    }

    public Set<String> keySet() {
        try {
            return this.a.keySet();
        } catch (Exception unused) {
            a.a(b, "keySet exception.");
            return null;
        }
    }

    public SafeBundle putAll(Bundle bundle) {
        if (bundle != null) {
            try {
                this.a.putAll(bundle);
                return this;
            } catch (Exception unused) {
                a.a(b, "putAll exception");
            }
        }
        return this;
    }

    public SafeBundle putBinder(String str, IBinder iBinder) {
        try {
            this.a.putBinder(str, iBinder);
            return this;
        } catch (Exception e) {
            a.a(b, "putBundle exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putBoolean(String str, boolean z) {
        try {
            this.a.putBoolean(str, z);
            return this;
        } catch (Exception e) {
            a.a(b, "putBoolean exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putBooleanArray(String str, boolean[] zArr) {
        try {
            this.a.putBooleanArray(str, zArr);
            return this;
        } catch (Exception e) {
            a.a(b, "putBooleanArray exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putBundle(String str, Bundle bundle) {
        try {
            this.a.putBundle(str, bundle);
            return this;
        } catch (Exception e) {
            a.a(b, "putBundle exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putByte(String str, byte b2) {
        try {
            this.a.putByte(str, b2);
            return this;
        } catch (Exception e) {
            a.a(b, "putByte exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putByteArray(String str, byte[] bArr) {
        try {
            this.a.putByteArray(str, bArr);
            return this;
        } catch (Exception e) {
            a.a(b, "putByteArray exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putChar(String str, char c2) {
        try {
            this.a.putChar(str, c2);
            return this;
        } catch (Exception e) {
            a.a(b, "putChar exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putCharArray(String str, char[] cArr) {
        try {
            this.a.putCharArray(str, cArr);
            return this;
        } catch (Exception e) {
            a.a(b, "putCharArray exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putCharSequence(String str, CharSequence charSequence) {
        try {
            this.a.putCharSequence(str, charSequence);
            return this;
        } catch (Exception e) {
            a.a(b, "putCharSequence exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putCharSequenceArray(String str, CharSequence[] charSequenceArr) {
        try {
            this.a.putCharSequenceArray(str, charSequenceArr);
            return this;
        } catch (Exception e) {
            a.a(b, "putCharSequenceArray exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putCharSequenceArrayList(String str, ArrayList<CharSequence> arrayList) {
        try {
            this.a.putCharSequenceArrayList(str, arrayList);
            return this;
        } catch (Exception e) {
            a.a(b, "putCharSequenceArrayList exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putDouble(String str, double d) {
        try {
            this.a.putDouble(str, d);
            return this;
        } catch (Exception e) {
            a.a(b, "putDouble exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putDoubleArray(String str, double[] dArr) {
        try {
            this.a.putDoubleArray(str, dArr);
            return this;
        } catch (Exception e) {
            a.a(b, "putDoubleArray exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putFloat(String str, float f) {
        try {
            this.a.putFloat(str, f);
            return this;
        } catch (Exception e) {
            a.a(b, "putFloat exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putFloatArray(String str, float[] fArr) {
        try {
            this.a.putFloatArray(str, fArr);
            return this;
        } catch (Exception e) {
            a.a(b, "putFloatArray exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putInt(String str, int i) {
        try {
            this.a.putInt(str, i);
            return this;
        } catch (Exception e) {
            a.a(b, "putInt exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putIntArray(String str, int[] iArr) {
        try {
            this.a.putIntArray(str, iArr);
            return this;
        } catch (Exception e) {
            a.a(b, "putIntArray exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putIntegerArrayList(String str, ArrayList<Integer> arrayList) {
        try {
            this.a.putIntegerArrayList(str, arrayList);
            return this;
        } catch (Exception e) {
            a.a(b, "putIntegerArrayList exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putLong(String str, long j) {
        try {
            this.a.putLong(str, j);
            return this;
        } catch (Exception e) {
            a.a(b, "putLong exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putLongArray(String str, long[] jArr) {
        try {
            this.a.putLongArray(str, jArr);
            return this;
        } catch (Exception e) {
            a.a(b, "putLongArray exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putParcelable(String str, Parcelable parcelable) {
        try {
            this.a.putParcelable(str, parcelable);
            return this;
        } catch (Exception e) {
            a.a(b, "putParcelable exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putParcelableArray(String str, Parcelable[] parcelableArr) {
        try {
            this.a.putParcelableArray(str, parcelableArr);
            return this;
        } catch (Exception e) {
            a.a(b, "putParcelableArray exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putParcelableArrayList(String str, ArrayList<? extends Parcelable> arrayList) {
        try {
            this.a.putParcelableArrayList(str, arrayList);
            return this;
        } catch (Exception e) {
            a.a(b, "putParcelableArrayList exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putSerializable(String str, Serializable serializable) {
        try {
            this.a.putSerializable(str, serializable);
            return this;
        } catch (Exception e) {
            a.a(b, "putSerializable exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putShort(String str, short s) {
        try {
            this.a.putShort(str, s);
            return this;
        } catch (Exception e) {
            a.a(b, "putShort exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putShortArray(String str, short[] sArr) {
        try {
            this.a.putShortArray(str, sArr);
            return this;
        } catch (Exception e) {
            a.a(b, "putShortArray exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putSize(String str, Size size) {
        try {
            this.a.putSize(str, size);
            return this;
        } catch (Exception e) {
            a.a(b, "putSize exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putSizeF(String str, SizeF sizeF) {
        try {
            this.a.putSizeF(str, sizeF);
            return this;
        } catch (Exception e) {
            a.a(b, "putSizeF exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putSparseParcelableArray(String str, SparseArray<? extends Parcelable> sparseArray) {
        try {
            this.a.putSparseParcelableArray(str, sparseArray);
            return this;
        } catch (Exception e) {
            a.a(b, "putSparseParcelableArray exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putString(String str, String str2) {
        try {
            this.a.putString(str, str2);
            return this;
        } catch (Exception e) {
            a.a(b, "putString exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putStringArray(String str, String[] strArr) {
        try {
            this.a.putStringArray(str, strArr);
            return this;
        } catch (Exception e) {
            a.a(b, "putStringArray exception: " + e.getMessage(), true);
            return this;
        }
    }

    public SafeBundle putStringArrayList(String str, ArrayList<String> arrayList) {
        try {
            this.a.putStringArrayList(str, arrayList);
            return this;
        } catch (Exception e) {
            a.a(b, "putStringArrayList exception: " + e.getMessage(), true);
            return this;
        }
    }

    public void remove(String str) {
        try {
            this.a.remove(str);
        } catch (Exception unused) {
            a.a(b, "remove exception. key:");
        }
    }

    public int size() {
        try {
            return this.a.size();
        } catch (Exception unused) {
            a.a(b, "size exception");
            return 0;
        }
    }

    public String toString() {
        return this.a.toString();
    }

    public SafeBundle(Bundle bundle) {
        this.a = bundle == null ? new Bundle() : bundle;
    }

    public boolean getBoolean(String str, boolean z) {
        try {
            return this.a.getBoolean(str, z);
        } catch (Exception e) {
            a.a(b, "getBoolean exception : " + e.getMessage(), true);
            return z;
        }
    }

    public Bundle getBundle(String str) {
        try {
            return this.a.getBundle(str);
        } catch (Exception e) {
            a.a(b, "getBundle exception: " + e.getMessage(), true);
            return null;
        }
    }

    public byte getByte(String str, byte b2) {
        try {
            return this.a.getByte(str, b2).byteValue();
        } catch (Exception e) {
            a.a(b, "getByte exception: " + e.getMessage(), true);
            return b2;
        }
    }

    public char getChar(String str, char c2) {
        try {
            return this.a.getChar(str, c2);
        } catch (Exception e) {
            a.a(b, "getChar exception: " + e.getMessage(), true);
            return c2;
        }
    }

    public CharSequence getCharSequence(String str, CharSequence charSequence) {
        try {
            return this.a.getCharSequence(str, charSequence);
        } catch (Exception e) {
            a.a(b, "getCharSequence exception: " + e.getMessage(), true);
            return charSequence;
        }
    }

    public double getDouble(String str, double d) {
        try {
            return this.a.getDouble(str, d);
        } catch (Exception e) {
            a.a(b, "getDouble exception: " + e.getMessage(), true);
            return d;
        }
    }

    public float getFloat(String str, float f) {
        try {
            return this.a.getFloat(str, f);
        } catch (Exception e) {
            a.a(b, "getFloat exception: " + e.getMessage(), true);
            return f;
        }
    }

    public int getInt(String str, int i) {
        try {
            return this.a.getInt(str, i);
        } catch (Exception e) {
            a.a(b, "getInt exception: " + e.getMessage(), true);
            return i;
        }
    }

    public long getLong(String str, long j) {
        try {
            return this.a.getLong(str, j);
        } catch (Exception e) {
            a.a(b, "getLong exception: " + e.getMessage(), true);
            return j;
        }
    }

    public short getShort(String str, short s) {
        try {
            return this.a.getShort(str, s);
        } catch (Exception e) {
            a.a(b, "getShort exception: " + e.getMessage(), true);
            return s;
        }
    }

    public Size getSize(String str) {
        try {
            return this.a.getSize(str);
        } catch (Exception e) {
            a.a(b, "getSize exception: " + e.getMessage(), true);
            return null;
        }
    }

    public SizeF getSizeF(String str) {
        try {
            return this.a.getSizeF(str);
        } catch (Exception e) {
            a.a(b, "getSizeF exception: " + e.getMessage(), true);
            return null;
        }
    }

    public <T extends Parcelable> T getParcelable(String str, Class<T> cls) {
        try {
            Parcelable parcelable = this.a.getParcelable(str);
            if (cls.isInstance(parcelable)) {
                return cls.cast(parcelable);
            }
            return null;
        } catch (Exception e) {
            a.a(b, "getParcelable exception: " + e.getMessage(), true);
            return null;
        }
    }

    public <T extends Serializable> T getSerializable(String str, Class<T> cls) {
        try {
            Serializable serializable = this.a.getSerializable(str);
            if (cls.isInstance(serializable)) {
                return cls.cast(serializable);
            }
            return null;
        } catch (Exception e) {
            a.a(b, "getSerializable exception: " + e.getMessage(), true);
            return null;
        }
    }

    public String getString(String str, String str2) {
        try {
            return this.a.getString(str, str2);
        } catch (Exception e) {
            a.a(b, "getString exception: " + e.getMessage(), true);
            return str2;
        }
    }

    public CharSequence getCharSequenceReturnNotNull(String str, CharSequence charSequence) {
        try {
            CharSequence charSequence2 = this.a.getCharSequence(str, charSequence);
            return charSequence2 == null ? "" : charSequence2;
        } catch (Exception e) {
            a.a(b, "getCharSequence exception: " + e.getMessage(), true);
            return charSequence;
        }
    }

    public String getStringReturnNotNull(String str, String str2) {
        try {
            String string = this.a.getString(str, str2);
            return string == null ? str2 : string;
        } catch (Exception e) {
            a.a(b, "getString exception: " + e.getMessage(), true);
            return str2;
        }
    }
}
