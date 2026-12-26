/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.EntityType;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.BlockStringsData;
import org.rusherhack.client.impl.EntityTypeStringData;
import org.rusherhack.client.impl.JsonArrayUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class EntityTypeUtil2
extends JsonArrayUtil2<EntityTypeStringData> {
    private static final long longValue = VectorUtil.calcUtil3_2(-4530231502809557445L, 582382121620754367L, MethodHandles.lookup().lookupClass()).calcLong_10(208788289234630L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public EntityTypeUtil2(String string, String jsonArrayUtil2) {
        EntityTypeUtil2 entityTypeUtil2 = jsonArrayUtil22;
        JsonArrayUtil2 jsonArrayUtil22 = jsonArrayUtil2;
        jsonArrayUtil2 = entityTypeUtil2;
        jsonArrayUtil2(string, (String)((Object)jsonArrayUtil22));
    }

    public void setclass_1299(EntityType<?> class_12992) {
        long l = longValue ^ 0xA7D7DC53780L;
        EntityType<?> class_12993 = class_12994;
        EntityType<?> class_12994 = class_12992;
        class_12992 = class_12993;
        EntityType<?> class_12995 = class_12994;
        EntityType<?> class_12996 = class_12992;
        ((EntityTypeUtil2)class_12996).calcBool_114(class_12995);
        class_12992.getList().add(new EntityTypeStringData(class_12994));
    }

    public EntityTypeUtil2(String string, File jsonArrayUtil2) {
        EntityTypeUtil2 entityTypeUtil2 = jsonArrayUtil22;
        JsonArrayUtil2 jsonArrayUtil22 = jsonArrayUtil2;
        jsonArrayUtil2 = entityTypeUtil2;
        jsonArrayUtil2(string, (File)((Object)jsonArrayUtil22));
    }

    public EntityTypeStringData calcEntityTypeStringData(JsonElement object) {
        long l = longValue ^ 0x372BD0A0973DL;
        EntityTypeUtil2 entityTypeUtil2 = entityTypeUtil22;
        EntityTypeUtil2 entityTypeUtil22 = object;
        object = entityTypeUtil2;
        String string = entityTypeUtil22.getAsJsonObject().get(PlayerMessage.calcString_112(EntityTypeUtil2.string)).getAsString();
        entityTypeUtil22 = (EntityType)EntityType.method_5898((String)string).get();
        return new EntityTypeStringData((EntityType<?>)entityTypeUtil22);
    }

    public boolean calcBool_113(EntityType<?> class_12992) {
        Iterator iterator;
        long l = longValue ^ 0x763EF33538BEL;
        EntityTypeUtil2 entityTypeUtil2 = iterator;
        iterator = entityTypeUtil2.getList().iterator();
        String[] stringArray = BlockStringsData.getStringArray_19();
        while (iterator.hasNext()) {
            EntityTypeStringData entityTypeStringData = (EntityTypeStringData)iterator.next();
            boolean bl = entityTypeStringData.EntityType.equals(class_12992);
            while (bl) {
                bl = 2 ^ 3;
                if (stringArray == null) continue;
                return bl;
            }
        }
        return false;
    }

    public boolean calcBool_114(EntityType<?> class_12992) {
        long l = longValue ^ 0x2F75ABF07ABL;
        EntityType<?> class_12993 = class_12994;
        EntityType<?> class_12994 = class_12992;
        class_12992 = class_12993;
        return class_12992.getList().removeIf(entityTypeStringData -> {
            long l = longValue ^ 0x6C7F27102A8FL;
            EntityType class_12992 = class_12994;
            class_12994 = entityTypeStringData;
            entityTypeStringData = class_12992;
            Object object2 = class_12994;
            return ((EntityTypeStringData)object2).EntityType.equals(entityTypeStringData);
        });
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[32];
        listOfString = new String[32];
        EntityTypeUtil2.doVoid_829();
        long l = longValue ^ 0x74C918A41F0L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("k\u0082Q\u00b6Y\u00b4\u0001\u00ff\u00be@\u00f7\u00c3\u0004\u00e6g\u00d0".getBytes("ISO-8859-1"));
                string = EntityTypeUtil2.calcString_801(byArray3).intern();
                EntityTypeUtil2.listOfString[8] = "java/lang/Boolean";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String calcString_801(byte[] byArray) {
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

    private static int calcInt_1013(long l, long l2) {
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
            case 0 -> 7;
            case 1 -> 63;
            case 2 -> 18;
            case 3 -> 62;
            case 4 -> 59;
            case 5 -> 41;
            case 6 -> 51;
            case 7 -> 22;
            case 8 -> 26;
            case 9 -> 5;
            case 10 -> 10;
            case 11 -> 45;
            case 12 -> 49;
            case 13 -> 23;
            case 14 -> 60;
            case 15 -> 44;
            case 16 -> 31;
            case 17 -> 30;
            case 18 -> 1;
            case 19 -> 42;
            case 20 -> 29;
            case 21 -> 43;
            case 22 -> 34;
            case 23 -> 52;
            case 24 -> 17;
            case 25 -> 13;
            case 26 -> 39;
            case 27 -> 50;
            case 28 -> 56;
            case 29 -> 12;
            case 30 -> 58;
            case 31 -> 55;
            case 32 -> 3;
            case 33 -> 16;
            case 34 -> 53;
            case 35 -> 28;
            case 36 -> 35;
            case 37 -> 24;
            case 38 -> 47;
            case 39 -> 61;
            case 40 -> 40;
            case 41 -> 4;
            case 42 -> 48;
            case 43 -> 8;
            case 44 -> 33;
            case 45 -> 57;
            case 46 -> 0;
            case 47 -> 19;
            case 48 -> 46;
            case 49 -> 9;
            case 50 -> 21;
            case 51 -> 38;
            case 52 -> 36;
            case 53 -> 27;
            case 54 -> 20;
            case 55 -> 54;
            case 56 -> 37;
            case 57 -> 14;
            case 58 -> 15;
            case 59 -> 6;
            case 60 -> 25;
            case 61 -> 11;
            case 62 -> 32;
            default -> 2;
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
        EntityTypeUtil2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_829() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "tn$/,/tn3s  n%3m 5iTa3x\u007f";
        objectArray[1] = "o\u0006\u001a9\u001aJd\t\u000bvgRw\u000e\u0002?";
        objectArray[2] = "t-\"@aWj%8\u000f\u0000Rj%;O.N";
        objectArray[3] = "G&\u0007uf8K.\u0006>/0W&\u0004uK$K'/7d:A'\u001e";
        objectArray[4] = "px\\?.dlb^c4p|a\u0015r0xzdO?=av$Ne5}l$Ts6t|~H?\f}~s^c\u0011tlyZv9";
        objectArray[5] = "{O_[?KwG^\u0010vCkO\\[\u0012WwN}\u00172A{T";
        objectArray[6] = "b\u000f[7x&i\u0000Jx\u0019(b\u000bN\"";
        objectArray[7] = "\u001ee/9p\\\u0002\u007f-ejH\u0012|ftn@\u0014y<9kD\u0001{f\u03e2";
        objectArray[8] = Boolean.TYPE;
        EntityTypeUtil2.listOfString[8] = "java/lang/Boolean";
        objectArray[9] = "+\u0007W#q\u001e5\u000fMl\u0013\u00022\u0012";
        objectArray[10] = "h9dE\u0000rt#f\u0019\u001afd -\b\u001enb%wE\u001bjw'-\u02eb";
        objectArray[11] = "i\t\u000fhJvu\u0013\r4Pbe\u0010F%Tjc\u0015\u001chQnv\u0017F\u0138";
        objectArray[12] = "\u0019&\u001c\u00027/\u0007.\u0006MP.\u00165\u000b\u0017v(";
        objectArray[13] = ":N\\%g\u0007&T^y}\u00136W\u0015hy\u001b0RO%|\u001f%P\u0015\u03c1";
        objectArray[14] = ")Ox+,@\\os$=\u000f!w`#4FI";
        objectArray[15] = "X#m*/PF+wegP\\!o\"nK\u001c\u0012i.eLQ#o.";
        objectArray[16] = " \u0014;ZNmv\u0013|$D16\u0015dHvazD3$\\crD=\u001bB!-u9\u001c\u001af8\u00168FQ1J";
        objectArray[17] = "^\u0010a`T\u0017\r\u0007a6/\u0314cCe \u001e\u0014\u0002\u0001.3WkSG#'D\u0007\u0007\u001ba,/";
        objectArray[18] = ">*BmR^|aQ$-Pimv'vC~pY3-B;)\u000eb\u0012\\yv?";
        objectArray[19] = "xi\u0000\f\t\u001c,5B\u0007b\u04b6H=\u001cN\u001c\u001fyk\u001b\t";
        objectArray[20] = "\u0016M\u0003-V\u0011DP\u001a fPEV\u00182\u000bkF3\u0016\"\r\u0013J\b\u0001s\u001eT(\u000e\u0007'\u000fD\u0017S\u0013,\u0007*";
        objectArray[21] = "\u0018/\u0014n{RK8\u00148\u0000\u048a%,Jk~A\u0014zM,\u0000\u0013]-B=?NI&JS";
        objectArray[22] = "YU\rguY\u000bH\u0014jE\u000b\u000bGq:)\u001f\u0007W\u001e8.R]+L~.\u000b\t\u0014\u0011j%\u0003g";
        objectArray[23] = "E&RM\u0014{\u0005sWFem~4W\u000eT\u007fA*\u0015Qe<AqY\bZ\"\u0003.h";
        objectArray[24] = "\fi\u001c1t,[mS>\u0005&Q}]^9,Am]1;+\f7!";
        objectArray[25] = "hF\u0002h9\n(\u001e\u001b(\u0000\u0232WB\u001eoa\\l\u0010\u0003vll";
        objectArray[26] = "}x\u0007@\u0016H}jDE,\u057aL#FB\u0010L}|\\R]0";
        objectArray[27] = " 6V\u001bszyqH\u000e\fsv15\f3$*s\n\u0012q{\u001bw\u000e\f=cz5E\u001ft\u001c";
        objectArray[28] = "L4\u0002`UG\u000e\u007f\u0011)*I\u001bs6*h]\u0011i8;HK\u001ds\u007fjQE\u001cp\u00193\u0016[\t\u000f";
        objectArray[29] = "\u0017w1r+;\u0016-z%Y7@3\nt5%M3ev2h\u0017O";
        objectArray[30] = "B(F\u0000\t\u0002\u00105_\r9X\u0000;@\bE^\u0006V\n\u0005\u0004V\r:]\u0001KY|";
        Object[] objectArray2 = objectArray;
        objectArray[31] = "\u0011PrD\u0011/FT=K`#HO\tF\u0010?!\t7@\t-\u001eT#K\u0001C";
    }

    private static Class calcClass_737(long l, long l2) {
        Class<?> clazz = null;
        int n = EntityTypeUtil2.calcInt_1013(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EntityTypeUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2211(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2212(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2213(long l, long l2) {
        int n = EntityTypeUtil2.calcInt_1013(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityTypeUtil2.calcClass_737(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityTypeUtil2.calcClass_737(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityTypeUtil2.calcField_2211(clazz3, string2, clazz2)) != null) {
                    EntityTypeUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityTypeUtil2.calcField_2212(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityTypeUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityTypeUtil2.calcClass_737(445303966381922L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2211(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2212(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2213(long l, long l2) {
        int n = EntityTypeUtil2.calcInt_1013(l, l2);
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
                clazz3 = EntityTypeUtil2.calcClass_737(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityTypeUtil2.calcClass_737(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityTypeUtil2.calcMethod_2211(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityTypeUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityTypeUtil2.calcClass_737(445303966381922L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityTypeUtil2.calcMethod_2212(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityTypeUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityTypeUtil2.calcClass_737(445303966381922L, 0L);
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

    private static MethodHandle calcMethodHandle_737(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cd' || c == 'T' || c == '\u00ca' || c == 'w') {
                field = EntityTypeUtil2.calcField_2213(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ca' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EntityTypeUtil2.calcMethod_2213(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'S' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1018(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntityTypeUtil2.calcMethodHandle_737(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1156(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityTypeUtil2.class, "calcObject_1018", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

