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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.EntityType;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.registry.EntityTypeRegistry;
import org.rusherhack.client.impl.ListArgParser6;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class ObjectArgParser5
implements IArg<EntityType<?>> {
    private static final long longValue = VectorUtil.calcUtil3_2(-3568774634427188084L, -7935470342618118108L, MethodHandles.lookup().lookupClass()).calcLong_10(174419893377678L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public EntityType<?> calcclass_1299(CommandProcessingSink class_1299Array, String object) {
        long l = longValue ^ 0x548A8C178DE4L;
        boolean bl = ListArgParser6.isEnabled_1989();
        ObjectArgParser5 objectArgParser5 = object2;
        Object object2 = object;
        object = objectArgParser5;
        Object object3 = object2;
        EntityType<?>[] class_1299Array2 = class_1299Array = EntityTypeRegistry.getEntityTypes((String)object3);
        if (bl) {
            if (class_1299Array2.length == 0) {
                throw new ArgumentException(string + (String)object2);
            }
            class_1299Array2 = class_1299Array;
        }
        return class_1299Array2[3 & 4];
    }

    @Override
    public List<String> getSuggestions(CommandProcessingSink object, CommandData$ArgumentData object2, String string) {
        long l = longValue ^ 0x51041F725DC7L;
        ObjectArgParser5 objectArgParser5 = iterator;
        Iterator<String> iterator = object2;
        object2 = objectArgParser5;
        object = new ArrayList();
        boolean bl = ListArgParser6.isEnabled_1989();
        for (String string2 : EntityTypeRegistry.ENTITY_TYPES.keySet()) {
            boolean bl2 = string2.contains(string.toLowerCase());
            if (bl) {
                if (!bl2) continue;
                bl2 = object.add(string2);
            }
            if (bl) continue;
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[27];
        listOfString = new String[27];
        ObjectArgParser5.doVoid_774();
        long l = longValue ^ 0x2DE383774928L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00de\u00b7`\u00fbPW\u00d6\t\u0012\u00d2v\u00c5\u001e\u00a4\u0018\u00cd".getBytes("ISO-8859-1"));
                string = ObjectArgParser5.calcString_724(byArray3).intern();
                ObjectArgParser5.listOfString[2] = "java/lang/Boolean";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_365(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_724(byte[] byArray) {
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

    private static int calcInt_937(long l, long l2) {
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
            case 1 -> 32;
            case 2 -> 19;
            case 3 -> 28;
            case 4 -> 9;
            case 5 -> 30;
            case 6 -> 59;
            case 7 -> 29;
            case 8 -> 62;
            case 9 -> 3;
            case 10 -> 14;
            case 11 -> 6;
            case 12 -> 51;
            case 13 -> 4;
            case 14 -> 26;
            case 15 -> 46;
            case 16 -> 54;
            case 17 -> 7;
            case 18 -> 48;
            case 19 -> 15;
            case 20 -> 56;
            case 21 -> 31;
            case 22 -> 2;
            case 23 -> 25;
            case 24 -> 43;
            case 25 -> 12;
            case 26 -> 21;
            case 27 -> 34;
            case 28 -> 23;
            case 29 -> 5;
            case 30 -> 24;
            case 31 -> 27;
            case 32 -> 37;
            case 33 -> 58;
            case 34 -> 18;
            case 35 -> 41;
            case 36 -> 40;
            case 37 -> 20;
            case 38 -> 1;
            case 39 -> 44;
            case 40 -> 17;
            case 41 -> 45;
            case 42 -> 42;
            case 43 -> 8;
            case 44 -> 22;
            case 45 -> 47;
            case 46 -> 10;
            case 47 -> 57;
            case 48 -> 39;
            case 49 -> 0;
            case 50 -> 49;
            case 51 -> 50;
            case 52 -> 61;
            case 53 -> 63;
            case 54 -> 33;
            case 55 -> 16;
            case 56 -> 36;
            case 57 -> 11;
            case 58 -> 52;
            case 59 -> 35;
            case 60 -> 60;
            case 61 -> 53;
            case 62 -> 38;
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
        ObjectArgParser5.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_774() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "z[\u0011\u0004 2dS\u000bKB.cN";
        objectArray[1] = "6I\u001dvv\b=F\f9\u0017\u00066M\bc";
        objectArray[2] = Boolean.TYPE;
        ObjectArgParser5.listOfString[2] = "java/lang/Boolean";
        objectArray[3] = "w1F\tgwk+DU}c{(\u000fDyk}-U\ttrqmTS|nkmSBrkk7S^;Gv7HSlVa3Dupeq0UUl";
        objectArray[4] = "\fOo=\u0011)\u0012Gurr=\u0016";
        objectArray[5] = "\u001bQr\u0000/\u0004\u0005YhOH\u0005\u0014Be\u0015n\u0003";
        objectArray[6] = "8LJ$\u001fj3C[kbr DR\"";
        objectArray[7] = "\u000b{\u00179|\u000f\u0015s\rv\u0001\u001f\u0015";
        objectArray[8] = "\u0011||UD\r\rf~\t^\u0019\u001de5\u0018Z\u0011\u001b`oU_\u0015\u000eb5\u03db";
        objectArray[9] = "0~F\u00189?0~QD50*5QZ5%-D\u0003\u0003e";
        objectArray[10] = " ]XVj*<GZ\np>,D\u0011\u001bt6*AKVq2?C\u0011\u04dc";
        objectArray[11] = "$k&%7v/d7jZr/x\u0003!ho+d3!";
        objectArray[12] = "cDRRLLUaRR[\u0010YnH\u0019[\u000eY{Oh\tP\u00011\u0007";
        objectArray[13] = "dl8GaZxv:\u001b{Nhuq\n|]n0<\u0006~Bjp;Gc]d}:\u001a`Feyq*|Bf\u007f1\rC]d}:\u001a`Fey\f\u0000}D";
        objectArray[14] = ";-R\b$0;-ET(?!fEJ(*&\u0017\u0017\u0014p`";
        objectArray[15] = "JOi;l\u0007\tCzl\u0011X\u001cRYjm;LAi?\u007fZ\u001cY3e\u0011";
        objectArray[16] = "EEgyFO\u0002\u001enz \u001b\u0012SMx\\\u0015\u0003^\\oX\u0019\u0004/<z\u0010\u0004\u001fHqz^K\u007f\u001fx.EE\u0002Qcp\u001ct";
        objectArray[17] = "\u000b\tD\u0015z\u0011KIH\u001c\u0003\u001e6O\\\u0004l\u0015N\u001a\u0002Bzw\b\u0017F\u0017a\u000f]I\u0000\u0001\u0003";
        objectArray[18] = "Rm>k-u\u000ftpa\u0012\u00f5m?7s( T9>t,\u0018";
        objectArray[19] = ">\u0000M\u007f/\u001ds\u0000\u00030O\u0011e\u0002\u0001f.\u001cydM6/\u0004r\u000f\u0013c.\u0016\u0002]\u0006vuB;[\u000fqqz";
        objectArray[20] = "\u001aA o'\u0000B]`V/Q\u0016/ki=\u0001KAq8!=CTil~\u0004E]nhF";
        objectArray[21] = "KO)D/t\f\u0014 GI\u00027y\u000f\u007f\u0018\u0018-t\u0016n\u0012OJI%\u001f4s\tE6H";
        objectArray[22] = "\u0016Ny_\n_BI(_2TDU\u0000XBH-\u0017=L\b\f\u0014\u00114K\f4";
        objectArray[23] = "\ba\u0004n\u0019{Xy^4w{In\u0015?\u000b}O\u0003T6Hp\rh\u00001\u0019p5";
        objectArray[24] = "4\u0012\u0010s\u0001\u000b`\u0015As9\u0006b\u0002S\u0019B_tN\u001ewX\u000ehr";
        objectArray[25] = "\u000f\u001f-T`'B\u001fc\u001b\u0000<T?z[m:x\u0012fI\u0000|WKmDg1W\u0005\"$";
        Object[] objectArray2 = objectArray;
        objectArray[26] = "\u001at\u0011^\"5Z4\u001dW[\u0530'=S\u000fclE1\rT5S\u001bh_C;4Vh\u0011\f[:Lv\u000b\bf-\\0U3";
    }

    private static Class calcClass_685(long l, long l2) {
        Class<?> clazz = null;
        int n = ObjectArgParser5.calcInt_937(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ObjectArgParser5.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2055(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2056(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2057(long l, long l2) {
        int n = ObjectArgParser5.calcInt_937(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ObjectArgParser5.calcClass_685(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ObjectArgParser5.calcClass_685(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ObjectArgParser5.calcField_2055(clazz3, string2, clazz2)) != null) {
                    ObjectArgParser5.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ObjectArgParser5.calcField_2056(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ObjectArgParser5.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ObjectArgParser5.calcClass_685(79600834167828L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2055(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2056(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2057(long l, long l2) {
        int n = ObjectArgParser5.calcInt_937(l, l2);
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
                clazz3 = ObjectArgParser5.calcClass_685(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ObjectArgParser5.calcClass_685(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ObjectArgParser5.calcMethod_2055(clazz, string, clazz2, n2, classArray2)) != null) {
                        ObjectArgParser5.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ObjectArgParser5.calcClass_685(79600834167828L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ObjectArgParser5.calcMethod_2056(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ObjectArgParser5.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ObjectArgParser5.calcClass_685(79600834167828L, 0L);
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

    private static MethodHandle calcMethodHandle_685(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c5' || c == '\u00d5' || c == '\u00d0' || c == '\u00fd') {
                field = ObjectArgParser5.calcField_2057(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ObjectArgParser5.calcMethod_2057(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'f' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_940(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ObjectArgParser5.calcMethodHandle_685(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1065(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ObjectArgParser5.class, "calcObject_940", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

