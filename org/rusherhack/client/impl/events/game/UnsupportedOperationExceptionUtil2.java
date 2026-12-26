/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.BlockState;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventDirectionBlockPos;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class UnsupportedOperationExceptionUtil2
extends EventDirectionBlockPos {
    private final BlockState BlockState;
    private final BlockPlaceContext BlockPlaceContext;
    private static final long longValue = VectorUtil.calcUtil3_2(-8807842652946016530L, 9031068355772248840L, MethodHandles.lookup().lookupClass()).calcLong_10(116611841763438L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public BlockPlaceContext getclass_1750() {
        long l = longValue ^ 0x3B7B4BD4805L;
        return this.BlockPlaceContext;
    }

    @Override
    public void setCancelled(boolean bl) {
        long l = longValue ^ 0x6BAB13E96BF9L;
        boolean bl2 = bl;
        UnsupportedOperationExceptionUtil2 unsupportedOperationExceptionUtil2 = this;
        throw new UnsupportedOperationException(StringCapture.calcString_1186(string));
    }

    public UnsupportedOperationExceptionUtil2(BlockPlaceContext object, BlockState class_26802) {
        block0: {
            long l = longValue ^ 0x2774FEC8ED54L;
            UnsupportedOperationExceptionUtil2 unsupportedOperationExceptionUtil2 = unsupportedOperationExceptionUtil22;
            UnsupportedOperationExceptionUtil2 unsupportedOperationExceptionUtil22 = object;
            object = unsupportedOperationExceptionUtil2;
            Setting[] settingArray = EventDirectionBlockPos.getSettingArray_13();
            Object object2 = object;
            UnsupportedOperationExceptionUtil2 unsupportedOperationExceptionUtil23 = unsupportedOperationExceptionUtil22;
            super(unsupportedOperationExceptionUtil22.method_8037(), unsupportedOperationExceptionUtil23.method_8038());
            object2.BlockPlaceContext = unsupportedOperationExceptionUtil23;
            object2.BlockState = class_26802;
            Setting[] settingArray2 = settingArray;
            if (Setting.isEnabled_2550()) break block0;
            EventDirectionBlockPos.setSettingArray_13(new Setting[1]);
        }
    }

    public BlockState getclass_2680() {
        long l = longValue ^ 0x5DABA263FB95L;
        UnsupportedOperationExceptionUtil2 unsupportedOperationExceptionUtil2 = this;
        return unsupportedOperationExceptionUtil2.BlockState;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[20];
        listOfString = new String[20];
        UnsupportedOperationExceptionUtil2.doVoid_269();
        long l = longValue ^ 0x329D4ADD9675L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("L\u00c4\u00ee\u00feb\u00c0\u00c0\u00e8u\u00fb-\u00c7\u001e\u0011\u00cff\u00a9\u00cf\u00c5&\u00f4\u00f3\u0002\u00c2".getBytes("ISO-8859-1"));
                string = UnsupportedOperationExceptionUtil2.calcString_172(byArray3).intern();
                UnsupportedOperationExceptionUtil2.listOfString[6] = "java/lang/Boolean";
                UnsupportedOperationExceptionUtil2.listOfString[9] = "java/lang/Void";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static UnsupportedOperationException calcUnsupportedOperationException(UnsupportedOperationException unsupportedOperationException) {
        return unsupportedOperationException;
    }

    private static String calcString_172(byte[] byArray) {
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

    private static int calcInt_290(long l, long l2) {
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
            case 0 -> 23;
            case 1 -> 30;
            case 2 -> 55;
            case 3 -> 1;
            case 4 -> 62;
            case 5 -> 33;
            case 6 -> 36;
            case 7 -> 4;
            case 8 -> 59;
            case 9 -> 13;
            case 10 -> 5;
            case 11 -> 35;
            case 12 -> 43;
            case 13 -> 60;
            case 14 -> 31;
            case 15 -> 50;
            case 16 -> 29;
            case 17 -> 37;
            case 18 -> 20;
            case 19 -> 9;
            case 20 -> 46;
            case 21 -> 21;
            case 22 -> 54;
            case 23 -> 10;
            case 24 -> 28;
            case 25 -> 57;
            case 26 -> 44;
            case 27 -> 56;
            case 28 -> 12;
            case 29 -> 14;
            case 30 -> 22;
            case 31 -> 39;
            case 32 -> 52;
            case 33 -> 6;
            case 34 -> 24;
            case 35 -> 42;
            case 36 -> 8;
            case 37 -> 3;
            case 38 -> 0;
            case 39 -> 25;
            case 40 -> 15;
            case 41 -> 18;
            case 42 -> 38;
            case 43 -> 49;
            case 44 -> 17;
            case 45 -> 51;
            case 46 -> 47;
            case 47 -> 58;
            case 48 -> 45;
            case 49 -> 41;
            case 50 -> 32;
            case 51 -> 63;
            case 52 -> 26;
            case 53 -> 40;
            case 54 -> 48;
            case 55 -> 53;
            case 56 -> 7;
            case 57 -> 16;
            case 58 -> 34;
            case 59 -> 19;
            case 60 -> 11;
            case 61 -> 2;
            case 62 -> 61;
            default -> 27;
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
        UnsupportedOperationExceptionUtil2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_269() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "#/Qy.c?5S%4w/6\u001840\u007f)3By5{<1\u00182*s\")Ey;w!8\u0018\u0548";
        objectArray[1] = "s\u00115\u001b4qs\u0011\"G8~iZ\"Y8kn+p\u0002l(";
        objectArray[2] = "\u0018ATZu\u0012\u0018AC\u0006y\u001d\u0002\nC\u0018y\b\u0005{\u0012B K";
        objectArray[3] = ">\u0018w5X3\"\u0002uiB'2\u0001>xE44DstG+0\u0004t5K46\u001f}~D2\u007f9diC(6)qk^3#\u000f";
        objectArray[4] = "$*\u0014HV{/%\u0005\u0007+c<\"\fN";
        objectArray[5] = "\u0013o=hNs\u000fu?4Tg\u001fvt%St\u00193)#Hr\u0015s=hoc\bi3([";
        objectArray[6] = Boolean.TYPE;
        UnsupportedOperationExceptionUtil2.listOfString[6] = "java/lang/Boolean";
        objectArray[7] = "n~\u001f1!\u0019rd\u001dm;\rbgV|?\u0005db\f1:\u0001q`Vz%\tox\u000b14\rliV\u00f3";
        objectArray[8] = "v=\u001fhQF_\u0004\u0003rS\u001aE\u0010\u0013q\u0018\u000bB\u0003\u00154E\rY\u0005\u0019tQF~\u0014\u0004n_\u0006JJ";
        objectArray[9] = Void.TYPE;
        UnsupportedOperationExceptionUtil2.listOfString[9] = "java/lang/Void";
        objectArray[10] = "\u0003\u0012}ul\u0019*+aonE0?ql%T7,w)xR,*{il\u0019\u000b;fsbY?e";
        objectArray[11] = "AE\u0004\u000e7\u0018JJ\u0015AL\u001aXQ\u0002\u001fv\u0006_A\u0016 i\u0011YE\u0006\u0006v\u001an\\\u0011\ni\u0000BK\u001c";
        objectArray[12] = "\"x*V=/)w;\u0019\\!\"|?C";
        objectArray[13] = "cU41384R9\t\u02d3ZdA!n}j#U+j";
        objectArray[14] = "m?\u0017V\two\u007f\u0012\b4sP>\u0010E[ni>O\tZ\u0011";
        objectArray[15] = "B\u0013g-b\u007fBC85\u00134xI0b.b\u0006K'fc\u0018C\u001c`aifA\u000bd,\u0013";
        objectArray[16] = "\rt\u000b\u001b\u0017L]6\u000f\u001dh\u03fe66\u001a\u0005YGD0[\u0011R%";
        objectArray[17] = "+@/c.3|G\"[6Q%\u0014bfn<p\u0013=:_a*\u0014`j24-K<[";
        objectArray[18] = "\u00039f/}\u000b\u0001ycq@\u0207>8a</\u0012\u00078>p.m\u0000`5 \"\tUv) @";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "\u0001UIFt%VRD~\u0392GB\u0005U\u001d5{QBG";
    }

    private static Class calcClass_259(long l, long l2) {
        Class<?> clazz = null;
        int n = UnsupportedOperationExceptionUtil2.calcInt_290(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            UnsupportedOperationExceptionUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_777(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_778(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_779(long l, long l2) {
        int n = UnsupportedOperationExceptionUtil2.calcInt_290(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = UnsupportedOperationExceptionUtil2.calcClass_259(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = UnsupportedOperationExceptionUtil2.calcClass_259(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = UnsupportedOperationExceptionUtil2.calcField_777(clazz3, string2, clazz2)) != null) {
                    UnsupportedOperationExceptionUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = UnsupportedOperationExceptionUtil2.calcField_778(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        UnsupportedOperationExceptionUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = UnsupportedOperationExceptionUtil2.calcClass_259(877830582750151L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_777(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_778(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_779(long l, long l2) {
        int n = UnsupportedOperationExceptionUtil2.calcInt_290(l, l2);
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
                clazz3 = UnsupportedOperationExceptionUtil2.calcClass_259(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = UnsupportedOperationExceptionUtil2.calcClass_259(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = UnsupportedOperationExceptionUtil2.calcMethod_777(clazz, string, clazz2, n2, classArray2)) != null) {
                        UnsupportedOperationExceptionUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = UnsupportedOperationExceptionUtil2.calcClass_259(877830582750151L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = UnsupportedOperationExceptionUtil2.calcMethod_778(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        UnsupportedOperationExceptionUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = UnsupportedOperationExceptionUtil2.calcClass_259(877830582750151L, 0L);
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

    private static MethodHandle calcMethodHandle_259(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'V' || c == 'O' || c == '\u00d6' || c == 'x') {
                field = UnsupportedOperationExceptionUtil2.calcField_779(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'V' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'O' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = UnsupportedOperationExceptionUtil2.calcMethod_779(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'o' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_314(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = UnsupportedOperationExceptionUtil2.calcMethodHandle_259(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_330(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(UnsupportedOperationExceptionUtil2.class, "calcObject_314", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

