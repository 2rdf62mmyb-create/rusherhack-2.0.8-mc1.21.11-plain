/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.impl.ResizeableWindowUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class TextFieldComponentUtil
extends TextFieldComponent {
    public final /* synthetic */ ResizeableWindowUtil2 resizeableWindowUtil2;
    private static final long longValue = VectorUtil.calcUtil3_2(669066194102016482L, -3274772331239520225L, MethodHandles.lookup().lookupClass()).calcLong_10(166136452407382L);
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public TextFieldComponentUtil(ResizeableWindowUtil2 resizeableWindowUtil2, Window window, String object, double d) {
        TextFieldComponentUtil textFieldComponentUtil = object2;
        Object object2 = object;
        object = textFieldComponentUtil;
        ((TextFieldComponentUtil)object).resizeableWindowUtil2 = resizeableWindowUtil2;
        ((TextFieldComponent)object)(window, (String)object2, d);
    }

    private void doVoid_944() {
        long l = longValue ^ 0x1B560F2D8991L;
        boolean bl = ResizeableWindowUtil2.isEnabled_1681();
        ResizeableWindowUtil2 resizeableWindowUtil2 = this.resizeableWindowUtil2;
        if (!bl) {
            if (resizeableWindowUtil2.intValue < this.resizeableWindowUtil2.list.size()) {
                this.resizeableWindowUtil2.textFieldComponentUtil.setValue(this.resizeableWindowUtil2.list.get(this.resizeableWindowUtil2.intValue));
                return;
            }
            resizeableWindowUtil2 = this.resizeableWindowUtil2;
        }
        resizeableWindowUtil2.textFieldComponentUtil.setValue("");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public boolean keyTyped(int var1_2, int var2_3, int var3_5) {
        block12: {
            block13: {
                block11: {
                    var4_6 = TextFieldComponentUtil.longValue ^ 97569101114896L;
                    var6_7 = ResizeableWindowUtil2.isEnabled_1681();
                    var0_1 = var2_3;
                    v0 = var2_4 = this;
                    var0_1 = super.keyTyped(var1_2, (int)var0_1, var3_5);
                    v1 = v0.resizeableWindowUtil2.list.isEmpty();
                    if (!var6_7) {
                        if (v1 != 0) {
                            return var0_1;
                        }
                        v1 = var1_2;
                    }
                    6603648991641337981L ^ var4_6;
                    v2 = 265;
                    if (var6_7) break block11;
                    if (v1 == v2) {
                        v1 = var2_4.resizeableWindowUtil2.intValue;
                        if (!var6_7) {
                            if (v1 > 0) {
                                v3 = var2_4;
                                v3.resizeableWindowUtil2.intValue -= 2 ^ 3;
                                v3.doVoid_944();
                                return var0_1;
                            } else {
                                ** GOTO lbl-1000
                            }
                        }
                    } else lbl-1000:
                    // 3 sources

                    {
                        v1 = var1_2;
                    }
                    if (var6_7) break block12;
                    2345378841355486951L ^ var4_6;
                    v2 = 264;
                }
                if (v1 != v2) break block13;
                v1 = var2_4.resizeableWindowUtil2.intValue;
                if (var6_7) break block12;
                if (v1 < var2_4.resizeableWindowUtil2.list.size()) {
                    v4 = var2_4;
                    v4.resizeableWindowUtil2.intValue += 2 ^ 3;
                    v4.doVoid_944();
                }
            }
            v1 = var0_1;
        }
        return (boolean)v1;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[21];
        listOfString = new String[21];
        TextFieldComponentUtil.doVoid_945();
        map = new HashMap(13);
        long l = longValue ^ 0x7A05D5615C1BL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "\u00f6~\u00de\u0013D\b]*\u008fF\u0018\u00cf\u00eb\u00ea\b\n";
        int n2 = "\u00f6~\u00de\u0013D\b]*\u008fF\u0018\u00cf\u00eb\u00ea\b\n".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        listOfLong = lArray;
        listOfInteger = new Integer[2];
        TextFieldComponentUtil.listOfString[1] = "java/lang/Integer";
        TextFieldComponentUtil.listOfString[7] = "java/lang/Void";
        TextFieldComponentUtil.listOfString[9] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_449(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1171(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2599;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            TextFieldComponentUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1172(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = TextFieldComponentUtil.calcInt_1171(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1345(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1173(long l, long l2) {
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
            case 0 -> 6;
            case 1 -> 32;
            case 2 -> 3;
            case 3 -> 14;
            case 4 -> 24;
            case 5 -> 46;
            case 6 -> 11;
            case 7 -> 9;
            case 8 -> 26;
            case 9 -> 38;
            case 10 -> 13;
            case 11 -> 33;
            case 12 -> 16;
            case 13 -> 57;
            case 14 -> 54;
            case 15 -> 4;
            case 16 -> 53;
            case 17 -> 2;
            case 18 -> 52;
            case 19 -> 28;
            case 20 -> 49;
            case 21 -> 15;
            case 22 -> 51;
            case 23 -> 17;
            case 24 -> 55;
            case 25 -> 10;
            case 26 -> 29;
            case 27 -> 36;
            case 28 -> 42;
            case 29 -> 35;
            case 30 -> 20;
            case 31 -> 56;
            case 32 -> 44;
            case 33 -> 61;
            case 34 -> 30;
            case 35 -> 50;
            case 36 -> 1;
            case 37 -> 34;
            case 38 -> 23;
            case 39 -> 43;
            case 40 -> 39;
            case 41 -> 5;
            case 42 -> 62;
            case 43 -> 31;
            case 44 -> 19;
            case 45 -> 40;
            case 46 -> 37;
            case 47 -> 58;
            case 48 -> 63;
            case 49 -> 47;
            case 50 -> 27;
            case 51 -> 45;
            case 52 -> 18;
            case 53 -> 0;
            case 54 -> 25;
            case 55 -> 21;
            case 56 -> 8;
            case 57 -> 12;
            case 58 -> 41;
            case 59 -> 48;
            case 60 -> 59;
            case 61 -> 22;
            case 62 -> 7;
            default -> 60;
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
        TextFieldComponentUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_945() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Rw5=NlNm7aTx^n|pPpXk&=UtMi|\u03c0";
        objectArray[1] = Integer.TYPE;
        TextFieldComponentUtil.listOfString[1] = "java/lang/Integer";
        objectArray[2] = ",F\u001dh_=2N\u0007'=!5S";
        objectArray[3] = "e?f$3cn0wkRme;s1";
        objectArray[4] = "\u0012 Q\u0001cN\u000e:S]yZ\u001e9\u0018L}R\u0018<B\u0001xV\r>\u0018\u04b1";
        objectArray[5] = "yv\u001bn_\fel\u00192E\u0018uoR#A\u0010sj\bnL\t\u007f*\t)\u0003\u000e\u007fj\u0018/ZWuk\u00124H\u0017b*\u001f/@\tyj\u0019.YWBa\u00044k\u0010sh\u0018\u0003B\u0014fk\u0012%C\r";
        objectArray[6] = "\u0014\u001ePN]'\u001f\u0011A\u0001 ?\f\u0016HH";
        objectArray[7] = Void.TYPE;
        TextFieldComponentUtil.listOfString[7] = "java/lang/Void";
        objectArray[8] = "z@3H`uz@$\u0014lz`\u000b$\nlogzvS<";
        objectArray[9] = Boolean.TYPE;
        TextFieldComponentUtil.listOfString[9] = "java/lang/Boolean";
        objectArray[10] = "\u00117(2\\TI%l8c^S\u00010q\u001fN(r>3]^\u0016+hyZ?";
        objectArray[11] = "Y\u001cU\r,\u0002_YH\u000eW\u03ccbLU\b/\u0012\u0018\u001bD\f";
        objectArray[12] = "\u000ek\u0007w{aQx\fqKqXh)}/wX\u0014Ku/7Ge\u0010)s{5)\u0017ove\fdOr1\n";
        objectArray[13] = "}iH.P\u0002{,U-+\nFh\u0014(D\t<9IbO`xjR=B\u001a)7\u00186+";
        objectArray[14] = "KRQ|\u0004e\u001cCU\u0004\u0483\u001f\u001d\bRtI$GO\u00158";
        objectArray[15] = "qxV\u0002,<w=K\u0001W\u0562JzV\u0005j1s7\u000e\u0018-^";
        objectArray[16] = "\u00074R_\n\\P%V'\u022c&Q/V\u001cGM\t=\u0012\u0016";
        objectArray[17] = ",jHEmAtx\fORQtcX~k\u0010oa\nE1W(-5";
        objectArray[18] = "\u0004\u001a2z`\u000eS\u000b6\u0002\u0103tU\u0011q<sJ\fG;;\u0012";
        objectArray[19] = "4epAHuctt9\u00f8\u000f`:iEAmf\u007ftF";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "HW\u0018?\rl\u0010E\\52h\u001cPe=\b}\u0001\u0013^gO:M,_gKw\u000f\u001cT~Yyq";
    }

    private static Class calcClass_845(long l, long l2) {
        Class<?> clazz = null;
        int n = TextFieldComponentUtil.calcInt_1173(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            TextFieldComponentUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2535(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2536(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2537(long l, long l2) {
        int n = TextFieldComponentUtil.calcInt_1173(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = TextFieldComponentUtil.calcClass_845(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextFieldComponentUtil.calcClass_845(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextFieldComponentUtil.calcField_2535(clazz3, string2, clazz2)) != null) {
                    TextFieldComponentUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextFieldComponentUtil.calcField_2536(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextFieldComponentUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextFieldComponentUtil.calcClass_845(261653301913279L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2535(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2536(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2537(long l, long l2) {
        int n = TextFieldComponentUtil.calcInt_1173(l, l2);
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
                clazz3 = TextFieldComponentUtil.calcClass_845(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextFieldComponentUtil.calcClass_845(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextFieldComponentUtil.calcMethod_2535(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextFieldComponentUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextFieldComponentUtil.calcClass_845(261653301913279L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextFieldComponentUtil.calcMethod_2536(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextFieldComponentUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextFieldComponentUtil.calcClass_845(261653301913279L, 0L);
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

    private static MethodHandle calcMethodHandle_845(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00eb' || c == 'v' || c == '\u00f8' || c == 'F') {
                field = TextFieldComponentUtil.calcField_2537(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00eb' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'v' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f8' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = TextFieldComponentUtil.calcMethod_2537(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1180(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TextFieldComponentUtil.calcMethodHandle_845(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1346(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TextFieldComponentUtil.class, "calcInt_1172", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(TextFieldComponentUtil.class, "calcObject_1180", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

