/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.text.DecimalFormat;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public class NumberSetting<T extends Number>
extends Setting<T> {
    private boolean boolValue;
    private final T number;
    private boolean boolValue_1;
    private final T number_1;
    private boolean boolValue_2;
    private double doubleValue;
    public static final DecimalFormat DISPLAY_FORMAT;
    private static int intValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public NumberSetting<T> setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        NumberSetting numberSetting = this;
        return (NumberSetting)super.setShouldSerialize(bl2);
    }

    @Override
    public String getDisplayValue() {
        long l = longValue ^ 0x77488113BB55L;
        return DISPLAY_FORMAT.format(this.getValue());
    }

    public NumberSetting(String string, T t, T t2, T object) {
        NumberSetting numberSetting = numberSetting2;
        NumberSetting<T> numberSetting2 = object;
        object = numberSetting;
        super(string, "", t, t2, (NumberSetting)numberSetting2);
    }

    public NumberSetting<T> clampMax() {
        long l = longValue ^ 0x489275159669L;
        this.boolValue_1 = 3 & 5;
        return this;
    }

    @Override
    public boolean deserializeValue(JsonElement object) {
        JsonPrimitive jsonPrimitive;
        Object object2;
        boolean bl;
        block7: {
            block8: {
                boolean bl2;
                block5: {
                    block6: {
                        long l = longValue ^ 0x74F94610C69FL;
                        bl = BooleanSetting.getBool_12();
                        NumberSetting numberSetting = object2;
                        object2 = object;
                        object = numberSetting;
                        bl2 = object2.isJsonPrimitive();
                        if (!bl) break block5;
                        if (!bl2) break block6;
                        jsonPrimitive = object2.getAsJsonPrimitive();
                        if (!bl) break block7;
                        if (jsonPrimitive.isNumber()) break block8;
                    }
                    bl2 = false;
                }
                return bl2;
            }
            jsonPrimitive = object2.getAsJsonPrimitive();
        }
        object2 = jsonPrimitive.getAsNumber();
        Object object3 = object;
        Object object4 = object2;
        if (bl) {
            object2 = super.calcNumber(((Number)object4).doubleValue());
            if (object2 == null) {
                return 3 >> 2;
            }
            object3 = object;
            object4 = object2;
        }
        ((Setting)object3).setValue(object4);
        return (3 & 5) != 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(4726137344553349344L, -4731180817995855934L, MethodHandles.lookup().lookupClass()).calcLong_10(63362759752499L);
        long l = longValue ^ 0x67DE7996EE32L;
        listOfObject = new Object[67];
        listOfString = new String[67];
        NumberSetting.doVoid_1200();
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("!/:~\u00b4\u00ee\u00af\u00c5".getBytes("ISO-8859-1"));
                String string = NumberSetting.calcString_1240(byArray3).intern();
                DISPLAY_FORMAT = new DecimalFormat(PlayerInput.calcString_111(string));
                NumberSetting.listOfString[1] = "java/lang/Boolean";
                NumberSetting.listOfString[2] = "java/lang/Double";
                NumberSetting.listOfString[6] = "java/lang/Void";
                NumberSetting.listOfString[18] = "java/lang/Float";
                NumberSetting.listOfString[20] = "java/lang/Integer";
                NumberSetting.listOfString[22] = "java/lang/Byte";
                NumberSetting.listOfString[24] = "java/lang/Long";
                NumberSetting.listOfString[26] = "java/lang/Short";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    public NumberSetting<T> incremental(double d) {
        long l = longValue ^ 0x6F7CE55EB450L;
        this.boolValue_2 = 3 & 5;
        this.doubleValue = d;
        return this;
    }

    public NumberSetting<T> clampMin() {
        long l = longValue ^ 0x310E3FA2D1CBL;
        this.boolValue = 4 ^ 5;
        return this;
    }

    public void setValue(double d, boolean n, boolean bl) {
        T t;
        NumberSetting numberSetting;
        NumberSetting numberSetting2;
        block16: {
            block15: {
                boolean bl2;
                boolean bl3;
                block12: {
                    block9: {
                        double d2;
                        block14: {
                            int n2;
                            block13: {
                                block10: {
                                    block11: {
                                        block8: {
                                            long l = longValue ^ 0x663B37ABFC4CL;
                                            bl3 = BooleanSetting.getBool_12();
                                            int n3 = n;
                                            numberSetting2 = this;
                                            n2 = n3;
                                            if (!bl3) break block8;
                                            if (n2 == 0) break block9;
                                            n2 = numberSetting2.boolValue_1 ? 1 : 0;
                                        }
                                        if (!bl3) break block10;
                                        if (n2 == 0) break block11;
                                        double d3 = d - ((Number)numberSetting2.number).doubleValue();
                                        n2 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                                        if (!bl3) break block10;
                                        if (n2 <= 0) break block11;
                                        d = ((Number)numberSetting2.number).doubleValue();
                                        bl2 = bl;
                                        break block12;
                                    }
                                    n2 = numberSetting2.boolValue ? 1 : 0;
                                }
                                if (!bl3) break block13;
                                if (n2 == 0) break block9;
                                d2 = d;
                                if (!bl3) break block14;
                                double d4 = d2 - ((Number)numberSetting2.number_1).doubleValue();
                                n2 = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                            }
                            if (n2 >= 0) break block9;
                            d2 = ((Number)numberSetting2.number_1).doubleValue();
                        }
                        d = d2;
                    }
                    bl2 = bl;
                }
                if (!bl2) break block15;
                numberSetting = numberSetting2;
                if (!bl3) break block16;
                if (numberSetting.boolValue_2) {
                    d = MathUtils.round(d, numberSetting2.doubleValue);
                }
            }
            numberSetting = numberSetting2;
        }
        if ((t = numberSetting.calcNumber(d)) == null) {
            return;
        }
        numberSetting2.setValue(t);
    }

    @Override
    public void setValueObj(Object object) {
        block3: {
            Object object2;
            Object object3;
            block2: {
                long l = longValue ^ 0x59D9CD396F10L;
                boolean bl = BooleanSetting.getBool_12();
                NumberSetting numberSetting = object3;
                object3 = object;
                object = numberSetting;
                object2 = object3;
                if (!bl) break block2;
                if (!(object2 instanceof Number)) break block3;
                object2 = object3;
            }
            object3 = (Number)object2;
            ((NumberSetting)object).setValue(((Number)object3).doubleValue());
        }
    }

    @Override
    public JsonElement serializeValue() {
        long l = longValue ^ 0x57B8BA5AE8E0L;
        return new JsonPrimitive((Number)this.getValue());
    }

    public T getMaximum() {
        long l = longValue ^ 0x2E0A4D3126F8L;
        return this.number;
    }

    @Override
    public NumberSetting<T> onChange(Consumer<T> object) {
        NumberSetting numberSetting = object2;
        Object object2 = object;
        object = numberSetting;
        return (NumberSetting)super.onChange(object2);
    }

    public T getMinimum() {
        long l = longValue ^ 0x507F5CFB4EB9L;
        return this.number_1;
    }

    @Override
    public NumberSetting<T> setDescription(String object) {
        NumberSetting numberSetting = object2;
        Object object2 = object;
        object = numberSetting;
        return (NumberSetting)super.setDescription((String)object2);
    }

    @Override
    public void setValue(double d) {
        long l = longValue ^ 0x488C1A7A8B5CL;
        this.setValue(d, (2 & 5) != 0, (2 & 5) != 0);
    }

    @Override
    public NumberSetting<T> setHidden(boolean bl) {
        boolean bl2 = bl;
        NumberSetting numberSetting = this;
        return (NumberSetting)super.setHidden(bl2);
    }

    @Override
    public NumberSetting<T> setVisibility(BooleanSupplier object) {
        NumberSetting numberSetting = object2;
        Object object2 = object;
        object = numberSetting;
        return (NumberSetting)super.setVisibility((BooleanSupplier)object2);
    }

    private T calcNumber(double d) {
        block14: {
            byte by;
            block13: {
                long l = longValue ^ 0x454B0A09FB4DL;
                boolean bl = BooleanSetting.getBool_12();
                by = this.getValue() instanceof Double;
                if (bl) {
                    if (by != 0) {
                        return (T)Double.valueOf(d);
                    }
                    by = this.getValue() instanceof Float;
                }
                if (bl) {
                    if (by != 0) {
                        return (T)Float.valueOf((float)d);
                    }
                    by = this.getValue() instanceof Long;
                }
                if (bl) {
                    if (by != 0) {
                        return (T)Long.valueOf((long)d);
                    }
                    by = this.getValue() instanceof Integer;
                }
                if (bl) {
                    if (by != 0) {
                        return (T)Integer.valueOf((int)d);
                    }
                    by = this.getValue() instanceof Short;
                }
                if (bl) {
                    if (by != 0) {
                        return (T)Short.valueOf((short)d);
                    }
                    by = this.getValue() instanceof Byte;
                }
                if (!bl) break block13;
                if (by == 0) break block14;
                by = (byte)d;
            }
            return (T)Byte.valueOf(by);
        }
        return null;
    }

    @Override
    public NumberSetting<T> onChange(Runnable object) {
        NumberSetting numberSetting = object2;
        Object object2 = object;
        object = numberSetting;
        return (NumberSetting)super.onChange((Runnable)object2);
    }

    @Override
    public T parseValue(String object, boolean bl) {
        block3: {
            long l = longValue ^ 0x53BD0AEC68B4L;
            NumberSetting numberSetting = object2;
            Object object2 = object;
            object = numberSetting;
            try {
                object2 = super.calcNumber(Double.parseDouble((String)object2));
                if (!bl) break block3;
                ((Setting)object).setValue(object2);
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return (T)object2;
    }

    public NumberSetting(String string, String string2, T t, T t2, T object) {
        long l = longValue ^ 0x382C5B72EA20L;
        NumberSetting numberSetting = numberSetting2;
        NumberSetting<T> numberSetting2 = object;
        Object object2 = object = numberSetting;
        Object object3 = object;
        super(string, string2, t);
        ((NumberSetting)object).boolValue_2 = 2 & 5;
        ((NumberSetting)object3).doubleValue = 1.0;
        ((NumberSetting)object3).number_1 = t2;
        ((NumberSetting)object2).number = numberSetting2;
        ((NumberSetting)object2).boolValue = ((NumberSetting)object2).boolValue_1 = 5 >> 3;
    }

    public static void setInt_40(int n) {
        intValue = n;
    }

    public static int getInt_107() {
        return intValue;
    }

    public static int getInt_108() {
        boolean bl = false;
        return 81;
    }

    private static Throwable calcThrowable_49(Throwable throwable) {
        return throwable;
    }

    private static String calcString_1240(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static int calcInt_1491(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 55;
            case 1 -> 23;
            case 2 -> 30;
            case 3 -> 51;
            case 4 -> 39;
            case 5 -> 27;
            case 6 -> 50;
            case 7 -> 53;
            case 8 -> 43;
            case 9 -> 31;
            case 10 -> 59;
            case 11 -> 11;
            case 12 -> 62;
            case 13 -> 24;
            case 14 -> 20;
            case 15 -> 4;
            case 16 -> 2;
            case 17 -> 57;
            case 18 -> 1;
            case 19 -> 35;
            case 20 -> 22;
            case 21 -> 61;
            case 22 -> 41;
            case 23 -> 48;
            case 24 -> 63;
            case 25 -> 36;
            case 26 -> 18;
            case 27 -> 8;
            case 28 -> 9;
            case 29 -> 19;
            case 30 -> 56;
            case 31 -> 47;
            case 32 -> 6;
            case 33 -> 0;
            case 34 -> 3;
            case 35 -> 46;
            case 36 -> 42;
            case 37 -> 52;
            case 38 -> 40;
            case 39 -> 38;
            case 40 -> 10;
            case 41 -> 32;
            case 42 -> 54;
            case 43 -> 58;
            case 44 -> 14;
            case 45 -> 12;
            case 46 -> 60;
            case 47 -> 25;
            case 48 -> 15;
            case 49 -> 34;
            case 50 -> 16;
            case 51 -> 26;
            case 52 -> 44;
            case 53 -> 13;
            case 54 -> 29;
            case 55 -> 7;
            case 56 -> 33;
            case 57 -> 17;
            case 58 -> 49;
            case 59 -> 28;
            case 60 -> 21;
            case 61 -> 5;
            case 62 -> 37;
            default -> 45;
        };
        int[] nArray = new int[6];
        int n5 = 0;
        while (n5 < 6) {
            n2 = 7 * (5 - n5);
            n = (int)(l >>> n2 & 0x7FL);
            if ((n -= n4) < 0) {
                n += 128;
            }
            nArray[n5] = n;
            ++n5;
        }
        char[] cArray = ((String)object).toCharArray();
        n2 = 0;
        while (n2 < cArray.length) {
            n = nArray[n2 % nArray.length];
            if (n == 0) break;
            cArray[n2] = (char)(cArray[n2] ^ n);
            ++n2;
        }
        NumberSetting.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1200() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "[f\u00071`/G|\u0005mz;W\u007fN|}(Q:\u0013zf.]z\u00071\\/Yv\u0005mA?@`\tqu";
        objectArray[1] = Boolean.TYPE;
        NumberSetting.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = Double.TYPE;
        NumberSetting.listOfString[2] = "java/lang/Double";
        objectArray[3] = "\u0001t>;A\f\n{/t;\b\u0019z?;\r\f\u000e";
        objectArray[4] = ".\u000b\u0014'{K2\u0011\u0016{a_\"\u0012]jfL$W\u0000l}J(\u0017\u0014'Z[5\r\u001agn";
        objectArray[5] = ")HGA#>\"GV\u000eB0)LRT";
        objectArray[6] = Void.TYPE;
        NumberSetting.listOfString[6] = "java/lang/Void";
        objectArray[7] = "\u007fPf`>UsXg+w]oPe`\u0013IsQ[<0WuKb8<";
        objectArray[8] = "$#o)Lb/,~f,{# |:";
        objectArray[9] = "\u0006LCB)$\nDB\t`,\u0016L@B\u00048\nMk\u0000+&\u0000MZ";
        objectArray[10] = "\u0010J1\\\u000f\u001e\fP3\u0000\u0015\n\u001cSx\u0011\u0012\u0019\u001a\u0016%\u0017\t\u001f\u0016V1\\?\u0004\u0010T3\u0013\u00138\u001aL\"\u001b\u0013\f";
        objectArray[11] = ",$\u0015s\f\u0012#=\u0017<f\u0003%,\u000esN )7\u000esV";
        objectArray[12] = "'zTJ3,,uE\u0005N4?rLL";
        objectArray[13] = "=l>S\u000b0!v<\u000f\u0011$1uw\u001e\u0016770,\t\u0010)!0\u0014\u001c\r-\u0007j0\u0011\n";
        objectArray[14] = "LzWNeqGuF\u0001\u0019hHu@M'x";
        objectArray[15] = "_Le\u0004u&TCtK\u001f%@O\u007f\u0000";
        objectArray[16] = "\fM\u0013bqt\u0012E\t-9t\bO\u0011j0oHn\nl3d\u0007B6v/q\nE\u0000q";
        objectArray[17] = "D8\u0001j{>O7\u0010%\u0013>A8\u0003";
        objectArray[18] = Float.TYPE;
        NumberSetting.listOfString[18] = "java/lang/Float";
        objectArray[19] = "Xc\u0005\u0010\u0011!Sl\u0014_v#Fg\u0014\u0014M";
        objectArray[20] = Integer.TYPE;
        NumberSetting.listOfString[20] = "java/lang/Integer";
        objectArray[21] = "z\u001fB7\u0006\u001cq\u0010Sxj\td\u001b";
        objectArray[22] = Byte.TYPE;
        NumberSetting.listOfString[22] = "java/lang/Byte";
        objectArray[23] = "Xd\u001b\u000f\u0004\u0002Sk\n@f\u0001\\b";
        objectArray[24] = Long.TYPE;
        NumberSetting.listOfString[24] = "java/lang/Long";
        objectArray[25] = "i{|\u0005\"<btmJ_8lh~";
        objectArray[26] = Short.TYPE;
        NumberSetting.listOfString[26] = "java/lang/Short";
        objectArray[27] = "-,0+>)3$*dv)).2#\u007f2i\u000e)$c)*(4";
        objectArray[28] = ",_EV\u0007Q0EG\n\u001dE F\f\u001b\u0019M&CVV\u0014T*\u0003W\f\u001cH0\u0003M\u001a\u001fA YQV%H\"TG\n<J3XV";
        objectArray[29] = "{K\u0007>uhhWX$Jy{K\u0019,\ri\u0012\u0016\u0016?$?,_\u0002 u\u0007{K\u0007>uhhWX$J";
        objectArray[30] = "MIJ?4NE[\u0005lD\\HTIl\u0003L!][f(SSMQdz\"MIJ?4NE[\u0005lD";
        objectArray[31] = "zXdf\rT\u007fLc\u0003\u021d-!\u001eiy\\Kn\u001deb";
        objectArray[32] = "G\u0013]fz\u001e\u0002\u0010K \u0017\u0011\u0001iF~}\u001d\u0000/E y\u001eD\u0013@zkp";
        objectArray[33] = "g\"t=UF`x$14J15\u0013dPX1Iq7\rI0 /pMY\\";
        objectArray[34] = ";-\u0015~\u0003)#.\u000bpd=Yb\ri\u000e{#(\u0005n\u001e\u0011i+\u0013d\u000ek##\u0014td";
        objectArray[35] = "~UkN*6{Al+-)PMlM%\"\u001bLtB8vzS9H2O~UkN*6{Al+";
        objectArray[36] = "5:g~(vj<3\u007fN+p\u0019$g(\u0012q::a2+u6_~u$eec{/6\u000b";
        objectArray[37] = "w_\u0007Tm\fyQ_YT\u0010sJ\u001aW\u0013\u0000\u001a@\u0004B$\u0015'@\u0000\\nnw_\u0007Tm\fyQ_YT";
        objectArray[38] = ".\u0015U8u8q\u0013\u00019\u0013k}\b$=Q\u007fw\u00125<raq\b\f8~\u0004-H\u000b;~jhK\u001d}\u0013";
        objectArray[39] = "\u0007W\u0017~+wBT\u00018FvW\u00178x\u0000d_\u0001\u001cyF'\u0004\b\u000b2 h\u0007\u0004\u0010\u0003";
        objectArray[40] = "?F\u0006\u0011w,1D\u0015\u0018\u001c(i\u0002\t\u001e\u001ck|\u0001\u0001J\"\"h\u001ePr% p\u0011WLl4o@oKn,`GQ\u0002z31\u007f";
        objectArray[41] = "\u0004\bN\u001f \u0006\u0001\u001cIz;\u0012\u001d<M\u0001+\u0005\u0000\b\\\u001b'\u0019a@Y\u001d*\u0015\u001b\nQ\u001a:\u007f\u0004\bN\u001f \u0006\u0001\u001cIz";
        objectArray[42] = "&bX\u0007\u0000a#v_b\u0007~\bz_\u0004\u000fuCs\u000fXX$'tO\r\u0012\u0018&bX\u0007\u0000a#v_b";
        objectArray[43] = "u\u0018)\u0019Zwp\f.|Acl>.\u0018Gc\u0010Y5\u0002T6.\u0010!\u001d\u0005\u000e,^;\u001c@h \\>A:";
        objectArray[44] = "\u000bI\u0013y\u0013f\u000e]\u0014\u001c\u04eb\u001f\u0010\n\u0013rM#\u0015P\u0001";
        objectArray[45] = "\u0004\be-F%\u0014A'>|>\r\u0015#8;.d\u00109%F%\u0000L!j\u0017@\u0004\be-F%\u0014A'>|";
        objectArray[46] = "$EY[6\\!Q^>.L;FZ`?A<P7\u000e/B+WMD'E;=I\u00058K\u007f\u0001L_*%\u007f\u0003TDgC0\u0000X_V";
        objectArray[47] = "\\Nd~\u0005\u0000YZc\u001b\u001e\u0014Ehc\u007f\u0018\u00149\u000fxe\u000bA\u0007FlzZyG\rdu[EBWv\u001b\u001bBWX4'\u001e\u0018E66%\u0019\u0019CP:'\u001cD9";
        objectArray[48] = "|\u001d{D^uu\u0007~\u0006$2\u007f\u0004{Tc\"\u0016\f:ZBqx\u0005lVCL|\u001d{D^uu\u0007~\u0006$";
        objectArray[49] = "oO\u0007i\u0006k+OFh6z7M]zJ\u0014l\r\u0001\u007fZ}2JAo6$)PRyLn!WB\u0013";
        objectArray[50] = "`~y\u000bR0ej~n[I?aj\u0013H&4yn\u00122sb{j\u0014]xz\u007fkn";
        objectArray[51] = "_\u001euf\u0013$Z\nr\u0003\b0F={d\u000e9V=vy\u00124^\u0007ins#\u0001\bu=O&[\u001a\u001bf\u000b3_\u0006bc\u001f4:";
        objectArray[52] = "o;\rM\\iha]A=q9,j\u0014Yw9P\bG\u0004f89V\u0000DvTl\n\u0001]p2`\b\u0004\u0000\n";
        objectArray[53] = "\u000e`\u001du4\u0017Ac\u0011n\u0005\u001dW#\u0014kh/Y:\u0003b\u0005HB \u00107;\u0001V?A\u000f";
        objectArray[54] = "G.(3qwB:/V\u015d\u000e\\m(8/2Y7:";
        objectArray[55] = "WM\u0017+.TRY\u0010N\u0002lim=\u0007\u001fz|r#\u000b\u0007q2\n\u0001q4\u001dMN\u000105";
        objectArray[56] = "Q+qy\u001e{T?v\u001c\u0498\u0002\r!arF<D5~#";
        objectArray[57] = ";k\u0016H\u001fk>\u007f\u0011-\u015e\u00123|\u001fA\u000e`#v\u001d\u0013\u007f.`o\u0018W\u0019\"bjE-";
        objectArray[58] = "\u001bX\u00124kLU\f\\8\u0019Q$B\u00151w\u000e\u0018GO#\u0019";
        objectArray[59] = "\u000e.%aBn\u000b:\"\u0004\u056e\u0017\u0015m%j\u001c+\u001077";
        objectArray[60] = "2\nbG\u0014g7\u001ee\"\u000fs+2mN\u0018s1rr\u0019\u001apiNwC\b\u001e2\nbG\u0014g7\u001ee\"";
        objectArray[61] = "WM.HPiRY)-\u03ac\u0010\f\u000b#W\u0001vC\b/L";
        objectArray[62] = "\u0003\u0014\u0006X)7\u0010\bYB\u0016 \u0003\n\u001eJZ?\u0017\u001a\u0001J\u0016h\u0013\u0017\u000fMl\"\u001b\u0010\u001f'/*\u0014\u001e]\u0019f>\u000bOe";
        objectArray[63] = "6\u000e\u0016\\143\u001a\u00119\u0204Mj\u0004\u0006Wis#\u0010\u0019\u0006Qsm\u0015\u0002\b7<n\u0019\u00199";
        objectArray[64] = "y{a<=\u001a|ofY&\u000e`]n\"<\t}gn%,cv2na2\u0004!>n6]\u0006dmj9$\u0003pj\u000f";
        objectArray[65] = "wR\u0006\u0007~^}\u001b\u0004\u0018\u001cZpG\u001b\u0015[J\u0019CW\u001drMcJX\bs$wR\u0006\u0007~^}\u001b\u0004\u0018\u001c";
        Object[] objectArray2 = objectArray;
        objectArray[66] = "![KJ\u000e\f$OL/\u010du)LBC\u001f\u00079F@\u0011n";
    }

    private static Class calcClass_1081(long l, long l2) {
        Class<?> clazz = null;
        int n = NumberSetting.calcInt_1491(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            NumberSetting.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3243(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3244(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3245(long l, long l2) {
        int n = NumberSetting.calcInt_1491(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = NumberSetting.calcClass_1081(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NumberSetting.calcClass_1081(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NumberSetting.calcField_3243(clazz3, string2, clazz2)) != null) {
                    NumberSetting.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NumberSetting.calcField_3244(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NumberSetting.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NumberSetting.calcClass_1081(411989512605797L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3243(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3244(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3245(long l, long l2) {
        int n = NumberSetting.calcInt_1491(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = listOfString[n];
                int n3 = string2.indexOf(8);
                clazz3 = NumberSetting.calcClass_1081(Long.parseLong(string2.substring(0, n3), 36), 0L);
                int n4 = string2.indexOf(8, ++n3);
                string = string2.substring(n3, n4);
                int n5 = -1;
                int n6 = n4;
                do {
                    ++n5;
                    ++n6;
                } while ((n6 = string2.indexOf(8, n6)) > -1);
                n2 = n5 - 1;
                classArray2 = new Class[n2];
                clazz2 = null;
                n6 = n4 + 1;
                for (int i = 0; i < n5; ++i) {
                    int n7 = string2.indexOf(8, n6);
                    clazz2 = NumberSetting.calcClass_1081(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NumberSetting.calcMethod_3243(clazz, string, clazz2, n2, classArray2)) != null) {
                        NumberSetting.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NumberSetting.calcClass_1081(411989512605797L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NumberSetting.calcMethod_3244(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NumberSetting.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NumberSetting.calcClass_1081(411989512605797L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchMethodException in ").append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append(", ");
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle calcMethodHandle_1081(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d1' || c == '\u00e5' || c == '\u00ca' || c == 'V') {
                field = NumberSetting.calcField_3245(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ca' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = NumberSetting.calcMethod_3245(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'T' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1510(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NumberSetting.calcMethodHandle_1081(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1716(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NumberSetting.class, "calcObject_1510", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

