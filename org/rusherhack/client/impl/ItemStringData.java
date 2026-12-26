/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.item.Item;
import net.minecraft.core.registries.BuiltInRegistries;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.Vec3class_2350sData;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class ItemStringData
extends Record
implements JsonSerializable {
    private final Item Item;
    private static final long longValue = VectorUtil.calcUtil3_2(414847585765608069L, -4995910586320517042L, MethodHandles.lookup().lookupClass()).calcLong_10(128548765304070L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public JsonElement getJsonElement() {
        long l = longValue ^ 0x7F4AEFE9796BL;
        JsonObject jsonObject = new JsonObject();
        ItemStringData itemStringData = this;
        jsonObject.addProperty(Vec3class_2350sData.calcString_188(string), BuiltInRegistries.ITEM.method_10221((Object)itemStringData.Item).toString());
        return jsonObject;
    }

    public boolean calcBool_62(JsonElement object) {
        ItemStringData itemStringData = itemStringData2;
        ItemStringData itemStringData2 = object;
        object = itemStringData;
        return 5 >> 3;
    }

    public Item getclass_1792() {
        long l = longValue ^ 0x7F0634A90B0AL;
        ItemStringData itemStringData = this;
        return itemStringData.Item;
    }

    @Override
    public final boolean equals(Object object) {
        ItemStringData itemStringData = object2;
        Object object2 = object;
        object = itemStringData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ItemStringData.class, "\u0578", "Item"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ItemStringData.class, "\u0578", "Item"}, this);
    }

    public ItemStringData(Item object) {
        ItemStringData itemStringData = itemStringData2;
        ItemStringData itemStringData2 = object;
        object = itemStringData;
        object.Item = itemStringData2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ItemStringData.class, "\u0578", "Item"}, this);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[20];
        listOfString = new String[20];
        ItemStringData.doVoid_533();
        long l = longValue ^ 0x30DD585EE275L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("oJ\"\u00df\u00e0Px\u00ad".getBytes("ISO-8859-1"));
                string = ItemStringData.calcString_417(byArray3).intern();
                ItemStringData.listOfString[8] = "java/lang/Void";
                ItemStringData.listOfString[11] = "java/lang/Boolean";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String calcString_417(byte[] byArray) {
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

    private static int calcInt_620(long l, long l2) {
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
            case 0 -> 40;
            case 1 -> 20;
            case 2 -> 35;
            case 3 -> 51;
            case 4 -> 24;
            case 5 -> 25;
            case 6 -> 4;
            case 7 -> 49;
            case 8 -> 48;
            case 9 -> 2;
            case 10 -> 59;
            case 11 -> 0;
            case 12 -> 8;
            case 13 -> 43;
            case 14 -> 42;
            case 15 -> 12;
            case 16 -> 53;
            case 17 -> 36;
            case 18 -> 63;
            case 19 -> 50;
            case 20 -> 3;
            case 21 -> 57;
            case 22 -> 11;
            case 23 -> 26;
            case 24 -> 1;
            case 25 -> 47;
            case 26 -> 10;
            case 27 -> 27;
            case 28 -> 9;
            case 29 -> 30;
            case 30 -> 45;
            case 31 -> 16;
            case 32 -> 55;
            case 33 -> 7;
            case 34 -> 31;
            case 35 -> 61;
            case 36 -> 15;
            case 37 -> 56;
            case 38 -> 21;
            case 39 -> 22;
            case 40 -> 60;
            case 41 -> 33;
            case 42 -> 38;
            case 43 -> 29;
            case 44 -> 58;
            case 45 -> 19;
            case 46 -> 17;
            case 47 -> 37;
            case 48 -> 28;
            case 49 -> 14;
            case 50 -> 5;
            case 51 -> 6;
            case 52 -> 39;
            case 53 -> 41;
            case 54 -> 62;
            case 55 -> 32;
            case 56 -> 46;
            case 57 -> 44;
            case 58 -> 54;
            case 59 -> 34;
            case 60 -> 18;
            case 61 -> 23;
            case 62 -> 52;
            default -> 13;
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
        ItemStringData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_533() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Dq1X\u0006jDq&\u0004\ne^:&\u001a\npYKrOY1";
        objectArray[1] = "!)*|)(*&;3H&!-?i";
        objectArray[2] = "4|'Qu\f4|0\ry\u0003.70\u0013y\u0016)FaF.U";
        objectArray[3] = "unZ,\\\u0000itXpF\u0014yw\u0013aB\u001c\u007frI,G\u0018jp\u0013pK\u001b~yO,\u0137";
        objectArray[4] = "Z\"\u0004G\u000f;Q-\u0015\br#B*\u001cA";
        objectArray[5] = "\u0004K>\u001ap>\u0018Q<Fj*\bRwWn\"\u000eW-\u001ak&\u001bUw\u01aa";
        objectArray[6] = ":p84\u0015H:p/h\u0019G ;/v\u0019R'J}-A\u0013";
        objectArray[7] = "sg!H[\r\u007fo \u0003\u0012\u0005cg\"Hv\u0011\u007ff\u0003\u0004V\u0007s|";
        objectArray[8] = Void.TYPE;
        ItemStringData.listOfString[8] = "java/lang/Void";
        objectArray[9] = "eOu\u0013V?eObOZ0\u007f\u0004bQZ%xu6\u0004\te";
        objectArray[10] = "\u007fHLW\u0013is@M\u001cZaoHOW>usId\u0015\u0011kyIU";
        objectArray[11] = Boolean.TYPE;
        ItemStringData.listOfString[11] = "java/lang/Boolean";
        objectArray[12] = "M|\u0017E6$G/Uuk2UvK\u0019Yf\u0011,\u0016L\u000ef\u0010-C\u001a7-EpMu7 Tv\u0016\u0018w4St,";
        objectArray[13] = "?*hUj ?\"a\u000bU\u04ab\u0005s;Zh*<*f\nlN>vk\t1wg+;\rU";
        objectArray[14] = "MHh?\u0011\u0010N^k\"x\u0477v\u0007ze\u0004\u001f\u0015E|c\n.F\u0003\u007f;EH\fXn8x";
        objectArray[15] = "MKJ^\u00047HK^Jy0\u0012AEY.bJ\u0015\u001e\u0005y:\u0019\u0017\u0011\r\u00020JU";
        objectArray[16] = "\u0007YR@x\u0015\u0004OQ]\u0011\u0531<\u0016@\u001am\u001a_TF\u001cc+";
        objectArray[17] = "V%mMJ\u001bU3nP#\u0555mix\u0013^B\u00041-\u0019X";
        objectArray[18] = "4qtQ!FfdaX_NeqU\u001a8_dgq\u0011_\u001c7s0\u0004fEj#4`d\u0019g iY=D7$\r]'\\e}h\u001f;Lc\u001d";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "S(\bDbu\u0013<\u000fFXd\r\f\t^9~\u0005WN\u001a6%\u000en\u0017Gf!j";
    }

    private static Class calcClass_468(long l, long l2) {
        Class<?> clazz = null;
        int n = ItemStringData.calcInt_620(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ItemStringData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1404(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1405(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1406(long l, long l2) {
        int n = ItemStringData.calcInt_620(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemStringData.calcClass_468(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemStringData.calcClass_468(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemStringData.calcField_1404(clazz3, string2, clazz2)) != null) {
                    ItemStringData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemStringData.calcField_1405(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemStringData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemStringData.calcClass_468(104651958374622L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1404(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1405(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1406(long l, long l2) {
        int n = ItemStringData.calcInt_620(l, l2);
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
                clazz3 = ItemStringData.calcClass_468(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemStringData.calcClass_468(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemStringData.calcMethod_1404(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemStringData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemStringData.calcClass_468(104651958374622L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemStringData.calcMethod_1405(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemStringData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemStringData.calcClass_468(104651958374622L, 0L);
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

    private static MethodHandle calcMethodHandle_468(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'a' || c == 'f' || c == '\u00e4' || c == 'L') {
                field = ItemStringData.calcField_1406(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'a' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'f' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ItemStringData.calcMethod_1406(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'K' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_615(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ItemStringData.calcMethodHandle_468(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_688(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemStringData.class, "calcObject_615", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

