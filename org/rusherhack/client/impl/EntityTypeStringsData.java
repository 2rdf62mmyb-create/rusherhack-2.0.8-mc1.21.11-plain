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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.EntityType;
import net.minecraft.core.registries.BuiltInRegistries;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

@Deprecated
public final class EntityTypeStringsData
extends Record
implements JsonSerializable {
    private final int intValue;
    private final EntityType<?> EntityType;
    private static final long longValue = VectorUtil.calcUtil3_2(2644120570583453252L, 103681004024113241L, MethodHandles.lookup().lookupClass()).calcLong_10(11843287481927L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public boolean calcBool_127(JsonElement object) {
        EntityTypeStringsData entityTypeStringsData = entityTypeStringsData2;
        EntityTypeStringsData entityTypeStringsData2 = object;
        object = entityTypeStringsData;
        return (3 ^ 3) != 0;
    }

    public JsonElement getJsonElement() {
        long l = longValue ^ 0x8F186711B0DL;
        EntityTypeStringsData entityTypeStringsData = entityTypeStringsData2;
        EntityTypeStringsData entityTypeStringsData2 = new JsonObject();
        long cfr_ignored_0 = 0x784F455B9044A9A9L ^ l;
        EntityTypeStringsData entityTypeStringsData3 = entityTypeStringsData2;
        long cfr_ignored_1 = 0x63B8DFCE62F1EF80L ^ l;
        EntityTypeStringsData entityTypeStringsData4 = entityTypeStringsData;
        entityTypeStringsData3.addProperty("entityType", BuiltInRegistries.ENTITY_TYPE.method_10221(entityTypeStringsData4.EntityType).toString());
        entityTypeStringsData3.addProperty(RenderContext.calcString_51("i*f*x"), entityTypeStringsData.intValue);
        return entityTypeStringsData3;
    }

    public EntityType<?> getclass_1299() {
        long l = longValue ^ 0x3CD1F7F5AF8L;
        EntityTypeStringsData entityTypeStringsData = this;
        return entityTypeStringsData.EntityType;
    }

    public int getInt_89() {
        long l = longValue ^ 0x781F540F7089L;
        return this.intValue;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{EntityTypeStringsData.class, "\u051c;\u04e1", "EntityType", "intValue"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        EntityTypeStringsData entityTypeStringsData = object2;
        Object object2 = object;
        object = entityTypeStringsData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{EntityTypeStringsData.class, "\u051c;\u04e1", "EntityType", "intValue"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{EntityTypeStringsData.class, "\u051c;\u04e1", "EntityType", "intValue"}, this);
    }

    public EntityTypeStringsData(EntityType<?> class_12992, int n) {
        EntityTypeStringsData entityTypeStringsData;
        int n2 = n;
        EntityTypeStringsData entityTypeStringsData2 = entityTypeStringsData = this;
        entityTypeStringsData2.EntityType = class_12992;
        entityTypeStringsData2.intValue = n2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[28];
        listOfString_2 = new String[28];
        EntityTypeStringsData.doVoid_917();
        map = new HashMap(13);
        long l = longValue ^ 0x6CB81BE407D4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u008c\u00b6e6\u00c8\u00cb\u0099\u00c6FDDNT\u009d\u00fc\u00ff \u00ad\u00b2r\u00e3\u0019Yx\u00f6\"\u00be\u00c4\u00d9d\u00cbe\u0016b\u00a7\u0001u\u00d0{\u00d9yG\u00feT\u0000\u00e1)>0";
        int n2 = "\u008c\u00b6e6\u00c8\u00cb\u0099\u00c6FDDNT\u009d\u00fc\u00ff \u00ad\u00b2r\u00e3\u0019Yx\u00f6\"\u00be\u00c4\u00d9d\u00cbe\u0016b\u00a7\u0001u\u00d0{\u00d9yG\u00feT\u0000\u00e1)>0".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = EntityTypeStringsData.calcString_913(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                EntityTypeStringsData.listOfString_2[2] = "java/lang/Boolean";
                EntityTypeStringsData.listOfString_2[3] = "java/lang/Integer";
                EntityTypeStringsData.listOfString_2[11] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_913(byte[] byArray) {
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

    private static String calcString_914(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4F46;
        if (listOfString_1[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l2, objectArray);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = listOfString[n2].getBytes("ISO-8859-1");
            EntityTypeStringsData.listOfString_1[n2] = EntityTypeStringsData.calcString_913(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1139(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityTypeStringsData.calcString_914(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1298(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1133(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_2[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 11;
            case 1 -> 27;
            case 2 -> 16;
            case 3 -> 57;
            case 4 -> 22;
            case 5 -> 17;
            case 6 -> 24;
            case 7 -> 4;
            case 8 -> 10;
            case 9 -> 48;
            case 10 -> 31;
            case 11 -> 19;
            case 12 -> 43;
            case 13 -> 63;
            case 14 -> 6;
            case 15 -> 23;
            case 16 -> 38;
            case 17 -> 7;
            case 18 -> 53;
            case 19 -> 54;
            case 20 -> 13;
            case 21 -> 37;
            case 22 -> 25;
            case 23 -> 46;
            case 24 -> 8;
            case 25 -> 39;
            case 26 -> 51;
            case 27 -> 5;
            case 28 -> 0;
            case 29 -> 29;
            case 30 -> 1;
            case 31 -> 21;
            case 32 -> 45;
            case 33 -> 3;
            case 34 -> 12;
            case 35 -> 62;
            case 36 -> 26;
            case 37 -> 15;
            case 38 -> 56;
            case 39 -> 18;
            case 40 -> 33;
            case 41 -> 9;
            case 42 -> 47;
            case 43 -> 55;
            case 44 -> 58;
            case 45 -> 28;
            case 46 -> 60;
            case 47 -> 40;
            case 48 -> 61;
            case 49 -> 34;
            case 50 -> 49;
            case 51 -> 32;
            case 52 -> 2;
            case 53 -> 35;
            case 54 -> 30;
            case 55 -> 52;
            case 56 -> 41;
            case 57 -> 59;
            case 58 -> 36;
            case 59 -> 50;
            case 60 -> 44;
            case 61 -> 20;
            case 62 -> 14;
            default -> 42;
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
        EntityTypeStringsData.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_917() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "[X4=\btGB6a\u0012`WA}p\u0016hQD'=\u0013lDF}\u047f";
        objectArray[1] = "#\u0010U\u001dSs/\u0018TV\u001a{3\u0010V\u001d~o/\u0011}_Qq%\u0011L";
        objectArray[2] = Boolean.TYPE;
        EntityTypeStringsData.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = Integer.TYPE;
        EntityTypeStringsData.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "8WA\u0010{\u00108WVLw\u001f\"\u001cVRw\n%m\u0004\f/@";
        objectArray[5] = "?v]ee\u0011?vJ9i\u001e%=J'i\u000b\"L\u001er:J";
        objectArray[6] = "HA6G\u0018\\CN'\byRHE#R";
        objectArray[7] = "\bEY\u001aSl\bENF_c\u0012\u000eNX_v\u0015\u007f\u001f\r\b5";
        objectArray[8] = "0\u0016A)zh<\u001e@b3` \u0016B)Wt<\u0017cewb0\r";
        objectArray[9] = "\u0006Sr\u0019\u0001}\r\\cV|e\u001e[j\u001f";
        objectArray[10] = "R\u00167cQtY\u0019&,1mU\u0015$p";
        objectArray[11] = Void.TYPE;
        EntityTypeStringsData.listOfString_2[11] = "java/lang/Void";
        objectArray[12] = "QJ}lOWMP\u007f0UC]S4!QK[Vnl\\RW\u0016h'SF[J4\u0010XLZ]h\u0001RLJ]b6";
        objectArray[13] = "0\r;E\t@;\u0002*\nnB.\t*AU";
        objectArray[14] = "M^p0 5M^gl,:W\u0015gr,/Pd3'\u007fo";
        objectArray[15] = ">l>Vh\u0000\"v<\nr\u00142uw\u001bv\u001c4p-V{\u000580,\fs\u0019\"06\u001ap\u00102j*VI\u0016#q5\u0014x\u0014#";
        objectArray[16] = " \"s@/na%.\r\u001e0v?-\u0017r\u0002\"{wJ'U'?<\u001cw4e?p\u0013\u001eh!\")At9* }p";
        objectArray[17] = ".!CS*|14L.\u0134\u0017s/DAp-*,^\u0017L.%9\u0016Pp*:yC.";
        objectArray[18] = "6\u001e\u001ansY)\u000b\u0015\u0013\u04fc2hI\nz+])\u0000\u001fz";
        objectArray[19] = "^ps?}\b\\+r`\u0012\u001d\f$I\u007fu\f\r2mt\u0012J\u001apmyb\b\u001b%l\u0005-M\f3.yo\u0011\u000b+\u00115+\u001f\u0002(mz#\u001f\u0019H";
        objectArray[20] = "-k\u0006\u0007k>xqSAR#\u001d>C@.sm|B\u0015/\u000f#z\u0001\u0004.\u007fa{T\u0005R";
        objectArray[21] = "\u001b2\n\u000e}oNb\u0014T\u000f.Ci\r\u0004H>*7@\u0015fnEv\t\u0000fP\u001b2\n\u000e}oNb\u0014T\u000f";
        objectArray[22] = "-\u0000IS\nZd\u0002\fEpQ}\u0013\u0017@'\u0003%GL\u0013p\u0004}@C\u001dKEz\u001d\u000e";
        objectArray[23] = "\u0001\u0011K&?&\u001e\u0004D[\u054dM_\rV>8,\u0002\u000eK$";
        objectArray[24] = "\u001aHc=L\u007f\u0018\u0013bb#jH\u001cY}D{I\n}v#=^H}{S\u007f_\u001d|\u0007\u001dy\u001c\f}w_xI\r\u00017\u001ahF\u0010}x\u0012h]p";
        objectArray[25] = "|FzF\u0016rcSu;\u014f\u0019!H}TL#xKg\u0002p";
        objectArray[26] = "\u0002t9\u001d\u0012hS\u007f;I#~X\u0015$\u0003BdPNf\u0003\u001b~C>$\u0002N\u007f?";
        Object[] objectArray2 = objectArray;
        objectArray[27] = ")\u0012\u0007<do.\u0010\u0017>\u0006?@A\u0016<zo0\u0003\u0017i{\u0013~\u0005Txzc<\u0004\u0001y\u0006";
    }

    private static Class calcClass_819(long l, long l2) {
        Class<?> clazz = null;
        int n = EntityTypeStringsData.calcInt_1133(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EntityTypeStringsData.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2457(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2458(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2459(long l, long l2) {
        int n = EntityTypeStringsData.calcInt_1133(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityTypeStringsData.calcClass_819(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityTypeStringsData.calcClass_819(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityTypeStringsData.calcField_2457(clazz3, string2, clazz2)) != null) {
                    EntityTypeStringsData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityTypeStringsData.calcField_2458(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityTypeStringsData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityTypeStringsData.calcClass_819(490745330118488L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2457(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2458(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2459(long l, long l2) {
        int n = EntityTypeStringsData.calcInt_1133(l, l2);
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
                String string2 = listOfString_2[n];
                int n3 = string2.indexOf(8);
                clazz3 = EntityTypeStringsData.calcClass_819(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityTypeStringsData.calcClass_819(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityTypeStringsData.calcMethod_2457(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityTypeStringsData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityTypeStringsData.calcClass_819(490745330118488L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityTypeStringsData.calcMethod_2458(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityTypeStringsData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityTypeStringsData.calcClass_819(490745330118488L, 0L);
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

    private static MethodHandle calcMethodHandle_819(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c9' || c == 'o' || c == '\u00e9' || c == 'V') {
                field = EntityTypeStringsData.calcField_2459(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'o' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EntityTypeStringsData.calcMethod_2459(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ba' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ee' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1140(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntityTypeStringsData.calcMethodHandle_819(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1299(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityTypeStringsData.class, "calcObject_1139", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityTypeStringsData.class, "calcObject_1140", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

