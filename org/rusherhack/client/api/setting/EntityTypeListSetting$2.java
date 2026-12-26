/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.setting;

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
import net.minecraft.world.entity.EntityType;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.setting.EntityTypeListSetting;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class EntityTypeListSetting$2
extends AbstractCommand {
    public final /* synthetic */ EntityTypeListSetting this$0;
    private static final long longValue = VectorUtil.calcUtil3_2(4554414255990638064L, 4983852916269503787L, MethodHandles.lookup().lookupClass()).calcLong_10(84370714923637L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public EntityTypeListSetting$2(EntityTypeListSetting entityTypeListSetting, AbstractCommand abstractCommand, String string, String object) {
        EntityTypeListSetting$2 entityTypeListSetting$2 = object2;
        Object object2 = object;
        object = entityTypeListSetting$2;
        ((EntityTypeListSetting$2)object).this$0 = entityTypeListSetting;
        ((AbstractCommand)object)(abstractCommand, string, (String)object2);
    }

    @CommandExecutor
    @CommandExecutor.Argument(value={"entity type"})
    public String remove(EntityType<?> class_12992) {
        EntityTypeListSetting$2 entityTypeListSetting$2;
        long l = longValue ^ 0x2E942910B02CL;
        EntityTypeListSetting$2 entityTypeListSetting$22 = entityTypeListSetting$2 = string;
        EntityType<?> class_12993 = class_12992;
        EntityTypeListSetting entityTypeListSetting = entityTypeListSetting$22.this$0;
        String string = entityTypeListSetting.getElementDisplayName(class_12993);
        if (entityTypeListSetting$22.this$0.remove(class_12992)) {
            long cfr_ignored_0 = 0x2FF37EF3FB850E5AL ^ l;
            Object[] objectArray = new Object[2];
            objectArray[5 >> 3] = string;
            objectArray[2 ^ 3] = entityTypeListSetting$2.this$0.getDisplayString();
            return String.format("Removed entity type %s from the %s list", objectArray);
        }
        long cfr_ignored_1 = 0x87616A40B290388L ^ l;
        Object[] objectArray = new Object[2];
        objectArray[3 >> 2] = string;
        objectArray[2 ^ 3] = entityTypeListSetting$2.this$0.getDisplayString();
        return String.format("%s was not found in the %s list", objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[19];
        listOfString_2 = new String[19];
        EntityTypeListSetting$2.doVoid_116();
        map = new HashMap(13);
        long l = longValue ^ 0xA848E21431BL;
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
        String string = "Z-\u00f4\u009d\u0016\u00c2v\u001e\u00f4\u0002\u00a5(\u00c0E'\u001cC\u00d3\u00ab\u000f\u0011D\u00eb+/\u00a70\u00da\u00f7\u00f9\u00d8jY`B\b\u0087\u00c6\u0084Z'=\u008e1\u00e40\u00a1.@\u001e\u00ce\u0089\u00d9\u0088f\u00cf\u00f7d\u00d8\u00e3xnQ\u00f3vG\u00c7*\u000b\u00ed\u00a6\u00f2L\bq\u00b2\u00b2Y\u0005O\u0006\u00b1\u00b1B~\u0096\u00fd\u00d6yS\u00de)\u0013\u0000\u00cdZ\u0098%\u00a0\u0001G\u00b6_\u0097\u0090\u0011\u0013\u001d\n\u00e5\u00e2'\u0085";
        int n2 = "Z-\u00f4\u009d\u0016\u00c2v\u001e\u00f4\u0002\u00a5(\u00c0E'\u001cC\u00d3\u00ab\u000f\u0011D\u00eb+/\u00a70\u00da\u00f7\u00f9\u00d8jY`B\b\u0087\u00c6\u0084Z'=\u008e1\u00e40\u00a1.@\u001e\u00ce\u0089\u00d9\u0088f\u00cf\u00f7d\u00d8\u00e3xnQ\u00f3vG\u00c7*\u000b\u00ed\u00a6\u00f2L\bq\u00b2\u00b2Y\u0005O\u0006\u00b1\u00b1B~\u0096\u00fd\u00d6yS\u00de)\u0013\u0000\u00cdZ\u0098%\u00a0\u0001G\u00b6_\u0097\u0090\u0011\u0013\u001d\n\u00e5\u00e2'\u0085".length();
        int n3 = 48;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = EntityTypeListSetting$2.calcString_66(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                EntityTypeListSetting$2.listOfString_2[7] = "java/lang/Boolean";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_55(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_66(byte[] byArray) {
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

    private static String calcString_67(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x57F8;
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
            EntityTypeListSetting$2.listOfString_1[n2] = EntityTypeListSetting$2.calcString_66(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_139(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityTypeListSetting$2.calcString_67(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_142(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_122(long l, long l2) {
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
            case 0 -> 62;
            case 1 -> 14;
            case 2 -> 8;
            case 3 -> 2;
            case 4 -> 15;
            case 5 -> 20;
            case 6 -> 7;
            case 7 -> 44;
            case 8 -> 60;
            case 9 -> 50;
            case 10 -> 9;
            case 11 -> 13;
            case 12 -> 54;
            case 13 -> 24;
            case 14 -> 61;
            case 15 -> 32;
            case 16 -> 63;
            case 17 -> 49;
            case 18 -> 51;
            case 19 -> 31;
            case 20 -> 6;
            case 21 -> 45;
            case 22 -> 40;
            case 23 -> 16;
            case 24 -> 18;
            case 25 -> 47;
            case 26 -> 53;
            case 27 -> 42;
            case 28 -> 30;
            case 29 -> 41;
            case 30 -> 43;
            case 31 -> 25;
            case 32 -> 22;
            case 33 -> 11;
            case 34 -> 5;
            case 35 -> 10;
            case 36 -> 36;
            case 37 -> 57;
            case 38 -> 17;
            case 39 -> 33;
            case 40 -> 59;
            case 41 -> 52;
            case 42 -> 56;
            case 43 -> 37;
            case 44 -> 39;
            case 45 -> 35;
            case 46 -> 3;
            case 47 -> 29;
            case 48 -> 12;
            case 49 -> 28;
            case 50 -> 0;
            case 51 -> 21;
            case 52 -> 58;
            case 53 -> 46;
            case 54 -> 26;
            case 55 -> 55;
            case 56 -> 19;
            case 57 -> 27;
            case 58 -> 38;
            case 59 -> 4;
            case 60 -> 23;
            case 61 -> 34;
            case 62 -> 48;
            default -> 1;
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
        EntityTypeListSetting$2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_116() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "M\\\u001baG/QF\u0019=];AER,Y3G@\ba\\7RBR\u03c7";
        objectArray[1] = "i=wzXBb2f5%Zq5o|";
        objectArray[2] = "fb(7+Xzx*k1Lj{az5Dl~;78]`><|-Y`~(7\u001cC}y;`\rTyu\u0003p*YZu;m0Cn4}";
        objectArray[3] = "Y!dW+oY!s\u000b'`Cjs\u0015'uD\u001b!Lw";
        objectArray[4] = "P\u0016+Rw`L\f)\u000emt\\\u000fb\u001fjgZJ/\u0013hx^\n(RdgX\u0011!\u0019ka\u001178\u000el{X'-\fq`M\u0001";
        objectArray[5] = "\u000eUmhzE\u0012Oo4`Q\u0002L$%gB\u0004\ty#|D\bImhDY\u0012SY#|D\bIm";
        objectArray[6] = "!l\u0011!\rT*c\u0000nlZ!h\u00044";
        objectArray[7] = Boolean.TYPE;
        EntityTypeListSetting$2.listOfString_2[7] = "java/lang/Boolean";
        objectArray[8] = "um\u0019\u0002\u0012 iw\u001b^\b4ytPO\f<\u007fq\n\u0002\u0001%s1\rI\u0014!sq\u0019\u0002%;nv\nU4,jz2E\u0013!Iz\nX\t;}";
        objectArray[9] = "f?JW/5\u0013\u001fAX>zr\u0011JS: \u0006";
        objectArray[10] = "R`1S9ER`&\u000f5JH+&\u00115_OZtOm\u0015";
        objectArray[11] = "}FEVHC%BJF&LD\u001c\u001c\u0005XWx\u001bCJY%~AEET\u0019y\u001e\nD&";
        objectArray[12] = "\u0010qJQ\u000b=\tjM/\u0010WL:TM\b-\u001esVHhnLdQO\u0012<\u0005fT/";
        objectArray[13] = "P0@n='\u001a\u007f\u0001aGek4\u0000v%)\u0011fIt IR4^s'3\u0000}\\vG";
        objectArray[14] = "\u001c_E\u0006!Z\u001e\u0001\u0019\tJNJ]E\u0007'4\u001b_\u001c\u0016)T\u001cSX\u0019J\tJRLFvY^\u0002\u001dy";
        objectArray[15] = "|\u0007\u001c.O\u0014$\u0003\u0013>!\u000e%\u0006Yo\u0019rx\u001bHx]\r7\u0005P{";
        objectArray[16] = "Wh&\u001a\u0013\u0013\u0005!$\u001fs\u0007\t+$\u0011\u000fiWh&\u001a\u0013\u0013\u0005!$\u001fsW\r:-\u0017\u0003\n\u0011 :xJP\t3!\u0002\u0018\u0019\u000b6A";
        objectArray[17] = "y\u0005/U!\u0011{[sZJ\u0010/\u001e\u0004K1\u0007&\u000b9q6\u0005#\u0004'*sF%\u0000(P!\u000f'\u0005H";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "\u000e*k\bkAA4s\u000b\u0017Q^*LWz[^0}\u007fvEK2hBQWV;\u0001\f+C],x\nfE\u000bV8\np\\S,jCrY3";
    }

    private static Class calcClass_116(long l, long l2) {
        Class<?> clazz = null;
        int n = EntityTypeListSetting$2.calcInt_122(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EntityTypeListSetting$2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_348(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_349(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_350(long l, long l2) {
        int n = EntityTypeListSetting$2.calcInt_122(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityTypeListSetting$2.calcClass_116(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityTypeListSetting$2.calcClass_116(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityTypeListSetting$2.calcField_348(clazz3, string2, clazz2)) != null) {
                    EntityTypeListSetting$2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityTypeListSetting$2.calcField_349(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityTypeListSetting$2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityTypeListSetting$2.calcClass_116(474452715988061L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_348(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_349(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_350(long l, long l2) {
        int n = EntityTypeListSetting$2.calcInt_122(l, l2);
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
                clazz3 = EntityTypeListSetting$2.calcClass_116(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityTypeListSetting$2.calcClass_116(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityTypeListSetting$2.calcMethod_348(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityTypeListSetting$2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityTypeListSetting$2.calcClass_116(474452715988061L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityTypeListSetting$2.calcMethod_349(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityTypeListSetting$2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityTypeListSetting$2.calcClass_116(474452715988061L, 0L);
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

    private static MethodHandle calcMethodHandle_116(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'P' || c == 'p' || c == '\u00e7' || c == 'O') {
                field = EntityTypeListSetting$2.calcField_350(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'P' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'p' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e7' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EntityTypeListSetting$2.calcMethod_350(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_140(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntityTypeListSetting$2.calcMethodHandle_116(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_143(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityTypeListSetting$2.class, "calcObject_139", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityTypeListSetting$2.class, "calcObject_140", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

