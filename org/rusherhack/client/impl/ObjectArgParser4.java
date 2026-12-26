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
import net.minecraft.IdentifierException;
import net.minecraft.world.level.block.Block;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.registry.BlockRegistry;
import org.rusherhack.client.impl.ListArgParser6;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class ObjectArgParser4
implements IArg<Block> {
    private static final long longValue = VectorUtil.calcUtil3_2(-7819788337715550905L, 7911352989580793382L, MethodHandles.lookup().lookupClass()).calcLong_10(103891640529474L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public List<String> getSuggestions(CommandProcessingSink object, CommandData$ArgumentData object2, String string) {
        long l = longValue ^ 0x119537A03E38L;
        ObjectArgParser4 objectArgParser4 = iterator;
        Iterator<String> iterator = object2;
        object2 = objectArgParser4;
        object = new ArrayList();
        iterator = BlockRegistry.BLOCKS.keySet().iterator();
        boolean bl = ListArgParser6.isEnabled_1989();
        while (iterator.hasNext()) {
            String string2 = iterator.next();
            boolean bl2 = string2.contains(string.toLowerCase());
            if (bl) {
                if (!bl2) continue;
                bl2 = object.add(string2);
            }
            if (bl) continue;
        }
        return object;
    }

    public Block calcclass_2248(CommandProcessingSink class_2248Array, String object) {
        long l = longValue ^ 0x60F8806B96DEL;
        boolean bl = ListArgParser6.isEnabled_1989();
        ObjectArgParser4 objectArgParser4 = object2;
        Object object2 = object;
        object = objectArgParser4;
        Object object3 = object2;
        Block[] class_2248Array2 = class_2248Array = BlockRegistry.getBlocks((String)object3);
        if (bl) {
            if (class_2248Array2.length == 0) {
                throw new ArgumentException(string + (String)object2);
            }
            class_2248Array2 = class_2248Array;
        }
        return class_2248Array2[2 & 5];
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[27];
        listOfString = new String[27];
        ObjectArgParser4.doVoid_677();
        long l = longValue ^ 0x3C7F7A076346L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("e4\u00b4 O\u00ba\b\u00f0\u001d1x\u00d6<\u00ab\u00a8\u001c".getBytes("ISO-8859-1"));
                string = ObjectArgParser4.calcString_605(byArray3).intern();
                ObjectArgParser4.listOfString[4] = "java/lang/Boolean";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_313(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_605(byte[] byArray) {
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

    private static int calcInt_809(long l, long l2) {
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
            case 0 -> 13;
            case 1 -> 43;
            case 2 -> 42;
            case 3 -> 55;
            case 4 -> 2;
            case 5 -> 53;
            case 6 -> 10;
            case 7 -> 30;
            case 8 -> 46;
            case 9 -> 40;
            case 10 -> 44;
            case 11 -> 1;
            case 12 -> 28;
            case 13 -> 49;
            case 14 -> 27;
            case 15 -> 39;
            case 16 -> 14;
            case 17 -> 59;
            case 18 -> 23;
            case 19 -> 45;
            case 20 -> 32;
            case 21 -> 41;
            case 22 -> 26;
            case 23 -> 25;
            case 24 -> 3;
            case 25 -> 8;
            case 26 -> 20;
            case 27 -> 61;
            case 28 -> 47;
            case 29 -> 57;
            case 30 -> 54;
            case 31 -> 33;
            case 32 -> 52;
            case 33 -> 63;
            case 34 -> 51;
            case 35 -> 6;
            case 36 -> 19;
            case 37 -> 29;
            case 38 -> 4;
            case 39 -> 56;
            case 40 -> 62;
            case 41 -> 24;
            case 42 -> 35;
            case 43 -> 0;
            case 44 -> 18;
            case 45 -> 22;
            case 46 -> 12;
            case 47 -> 21;
            case 48 -> 11;
            case 49 -> 9;
            case 50 -> 50;
            case 51 -> 60;
            case 52 -> 5;
            case 53 -> 16;
            case 54 -> 48;
            case 55 -> 34;
            case 56 -> 17;
            case 57 -> 7;
            case 58 -> 15;
            case 59 -> 38;
            case 60 -> 31;
            case 61 -> 37;
            case 62 -> 58;
            default -> 36;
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
        ObjectArgParser4.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_677() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ")'&_K`5=$\u0003Qt%>o\u0012U|#;5_Px69o\u021f";
        objectArray[1] = "\u000f^k\u0016=Y\u000f^|J1V\u0015\u0015|T1C\u0012d.\ra";
        objectArray[2] = "={\u0016Q#o#s\f\u001eAs$n";
        objectArray[3] = "2B\u0004\u0006TU9M\u0015I5[2F\u0011\u0013";
        objectArray[4] = Boolean.TYPE;
        ObjectArgParser4.listOfString[4] = "java/lang/Boolean";
        objectArray[5] = "TW,\\\u0004\u000eHM.\u0000\u001e\u001aXNe\u0011\u001a\u0012^K?\\\u0017\u000bR\u000b>\u0006\u001f\u0017H\u000b9\u0017\u0011\u0012HQ9\u000bX9WJ(\u0019$\u001e\\L8\u0006\u0004\u0002";
        objectArray[6] = "\u001ex$Rs\u0007\u0000p>\u001d\u0010\u0013\u0004";
        objectArray[7] = "oX\u0011'\u0006DqP\u000bhaE`K\u00062GC";
        objectArray[8] = "\n\u0014pXe4\u0001\u001ba\u0017\u0018,\u0012\u001ch^";
        objectArray[9] = "HM% z.VE?o\u0007>V";
        objectArray[10] = "N \u0002h\u001e$R:\u00004\u00040B9K%\u00008D<\u0011h\u0005<Q>K\u04e2";
        objectArray[11] = "^OT\u0013\u0010jU@E\\}nU\\q\u0017OsQ@A\u0017";
        objectArray[12] = "\u0002\u00129@\"p\u001e\b;\u001c8d\u000e\u000bp\r?w\bN=\u0001=h\f\u000e:@ w\u0002\u0003;\u001d#l\u0003\u0007p-?h\u0000\u00010\n\u0000w\u0002\u0003;\u001d#l\u0003\u0007\r\u0007>n";
        objectArray[13] = "%\b/$t\u0004%\b8xx\u000b?C8fx\u001e82i8-U";
        objectArray[14] = "n\u00144%\tjX14%\u001e6T>.n\u001e(T+)\u001fOv\u0001`a";
        objectArray[15] = "\u0014B{\u001e`.\u0015Ay\u0002\u0005rE\r\u001d\u0016y\u0011\u0016\u0007yBa!Y\u0004&\u001e\u0005";
        objectArray[16] = "h0C:4i;i\u0015<\u000b{9q97l\u007f7vsm4,/0\u0019(o$:\r\u001ah0.(a\u001ekyqT";
        objectArray[17] = "lHy$,Vf\f8\u0019>.4O\u007fe)@3N=\"W\u00172\r~g9\u00103O9\u0019";
        objectArray[18] = ",o\u0000@B\nc,\u0001\n,\u009b\u0013lV\tS\u0018loFHUv";
        objectArray[19] = "h&s,\\6-}{9a71\u007f7>\u0000:-\u0019t&\n='wwoX`V\" l\u001e2)!0-\u0018\\";
        objectArray[20] = "\u0007\u0018W++]\\\u0018E~\u0012OR\u0004)tvGD\nC s\u001d\\h\u0012%)YP\u0017\u00115h_>";
        objectArray[21] = ",]e\u0010d!{\u000bw\u0002\\-x\u0016X\u0010,1\u0011VuF##nUe\u0007%M";
        objectArray[22] = "a&~*~z.%!v\u001a+#0;zf-%]|#a'g1+us5_";
        objectArray[23] = "\b293U\u0017[ko5j pHB\u00191j\b14?\u000fU\t26#";
        objectArray[24] = "\u000e(\u001cF\u0015X\u0004l]{\u00be _}\u001eC\u000b\u001c\u0013w\u0007\u0011n\u001eP(\u001cF\u0004[\u000b \t{_N\u0005q\u0015B\u001e\u001f\u0000-g";
        objectArray[25] = "W\u0005|d@D\u0000SnvxN\u0007E{\tBL\u000bOec\u0016IQW\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[26] = "oF\u000fLkP*\u001d\u0007YVF6=PH;@\u001a\u0010LZV\u0004nAL\n<A5IY7";
    }

    private static Class calcClass_599(long l, long l2) {
        Class<?> clazz = null;
        int n = ObjectArgParser4.calcInt_809(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ObjectArgParser4.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1797(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1798(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1799(long l, long l2) {
        int n = ObjectArgParser4.calcInt_809(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ObjectArgParser4.calcClass_599(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ObjectArgParser4.calcClass_599(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ObjectArgParser4.calcField_1797(clazz3, string2, clazz2)) != null) {
                    ObjectArgParser4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ObjectArgParser4.calcField_1798(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ObjectArgParser4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ObjectArgParser4.calcClass_599(263833717526623L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1797(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1798(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1799(long l, long l2) {
        int n = ObjectArgParser4.calcInt_809(l, l2);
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
                clazz3 = ObjectArgParser4.calcClass_599(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ObjectArgParser4.calcClass_599(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ObjectArgParser4.calcMethod_1797(clazz, string, clazz2, n2, classArray2)) != null) {
                        ObjectArgParser4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ObjectArgParser4.calcClass_599(263833717526623L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ObjectArgParser4.calcMethod_1798(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ObjectArgParser4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ObjectArgParser4.calcClass_599(263833717526623L, 0L);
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

    private static MethodHandle calcMethodHandle_599(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a2' || c == '\u00eb' || c == '\u00d2' || c == '\u00fe') {
                field = ObjectArgParser4.calcField_1799(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00eb' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ObjectArgParser4.calcMethod_1799(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'h' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_809(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ObjectArgParser4.calcMethodHandle_599(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_911(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ObjectArgParser4.class, "calcObject_809", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

