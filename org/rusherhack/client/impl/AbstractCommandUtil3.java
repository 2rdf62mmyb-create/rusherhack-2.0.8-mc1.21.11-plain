/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.EntityType;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.EntityTypeListSetting;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.local.LocalAccess;

public final class AbstractCommandUtil3
extends AbstractCommand {
    public final /* synthetic */ EntityTypeListSetting entityTypeListSetting;
    private static final long longValue = VectorUtil.calcUtil3_2(203236508147487018L, -1627080598742525956L, MethodHandles.lookup().lookupClass()).calcLong_10(176278948149108L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public AbstractCommandUtil3(EntityTypeListSetting entityTypeListSetting, AbstractCommand abstractCommand, String string, String object) {
        AbstractCommandUtil3 abstractCommandUtil3 = object2;
        Object object2 = object;
        object = abstractCommandUtil3;
        ((AbstractCommandUtil3)object).entityTypeListSetting = entityTypeListSetting;
        ((AbstractCommand)object)(abstractCommand, string, (String)object2);
    }

    @CommandExecutor
    @CommandExecutor.Argument(value={"entity type", "color"})
    public String calcString_729(EntityType<?> class_12992, Optional<Color> optional) {
        long l = longValue ^ 0x56EFB1E0567AL;
        EntityType<?> class_12993 = object;
        Object object = class_12992;
        class_12992 = class_12993;
        int n = optional.map(Color::getRGB).orElseGet(class_12992.entityTypeListSetting.search.colorSetting::getValueRGB);
        EntityType<?> class_12994 = class_12992;
        int n2 = n;
        EntityType<?> class_12995 = object;
        EntityTypeListSetting entityTypeListSetting = class_12994.entityTypeListSetting;
        entityTypeListSetting.doclass_1299(class_12995, n2);
        EntityType<?> class_12996 = object;
        EntityTypeListSetting entityTypeListSetting2 = class_12994.entityTypeListSetting;
        object = ((org.rusherhack.client.api.setting.EntityTypeListSetting)entityTypeListSetting2).getElementDisplayName(class_12996);
        Object[] objectArray = new Object[2];
        objectArray[3 & 4] = object;
        objectArray[5 >> 2] = class_12992.entityTypeListSetting.getDisplayString();
        return String.format(SubscriberBase.calcString_1213(string), objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[30];
        listOfString = new String[30];
        AbstractCommandUtil3.doVoid_777();
        long l = longValue ^ 0x5B8BA1EC1122L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00da\u00db'JH\u00a1z\n\u00fc\u0084\u001b\u00e8\u00de\u00c0\u000f\u009a@\u00a8\u00ee\u008a^\u00c6h\u0014K\u00de\u00acl~\u0083\u00ba\u0006D=r4\u001el\u00bc\u0012".getBytes("ISO-8859-1"));
                string = AbstractCommandUtil3.calcString_730(byArray3).intern();
                AbstractCommandUtil3.listOfString[5] = "java/lang/Integer";
                AbstractCommandUtil3.listOfString[6] = "java/lang/Void";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String calcString_730(byte[] byArray) {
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

    private static int calcInt_942(long l, long l2) {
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
            case 0 -> 57;
            case 1 -> 42;
            case 2 -> 11;
            case 3 -> 55;
            case 4 -> 33;
            case 5 -> 2;
            case 6 -> 53;
            case 7 -> 16;
            case 8 -> 45;
            case 9 -> 36;
            case 10 -> 59;
            case 11 -> 1;
            case 12 -> 34;
            case 13 -> 12;
            case 14 -> 63;
            case 15 -> 62;
            case 16 -> 32;
            case 17 -> 8;
            case 18 -> 3;
            case 19 -> 54;
            case 20 -> 25;
            case 21 -> 21;
            case 22 -> 14;
            case 23 -> 43;
            case 24 -> 24;
            case 25 -> 22;
            case 26 -> 23;
            case 27 -> 52;
            case 28 -> 17;
            case 29 -> 49;
            case 30 -> 10;
            case 31 -> 9;
            case 32 -> 47;
            case 33 -> 37;
            case 34 -> 0;
            case 35 -> 38;
            case 36 -> 40;
            case 37 -> 19;
            case 38 -> 4;
            case 39 -> 30;
            case 40 -> 60;
            case 41 -> 56;
            case 42 -> 13;
            case 43 -> 44;
            case 44 -> 58;
            case 45 -> 20;
            case 46 -> 6;
            case 47 -> 29;
            case 48 -> 18;
            case 49 -> 46;
            case 50 -> 41;
            case 51 -> 5;
            case 52 -> 26;
            case 53 -> 35;
            case 54 -> 61;
            case 55 -> 7;
            case 56 -> 31;
            case 57 -> 28;
            case 58 -> 51;
            case 59 -> 50;
            case 60 -> 27;
            case 61 -> 39;
            case 62 -> 15;
            default -> 48;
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
        AbstractCommandUtil3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_777() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "gsk<\t1y{qsh4y{r3F(";
        objectArray[1] = ".)0%\u0018_0!*jP_*+2-YDj\u001b34FF--4";
        objectArray[2] = "|>\u0012}D\u0012w1\u00032%\u001c|:\u0007h";
        objectArray[3] = "me\u0015vXMq\u007f\u0017*BYa|\\;FQgy\u0006vCUr{\\\u0239";
        objectArray[4] = "\u0000RKadG\u0000R\\=hH\u001a\u0019\\#h]\u001dh\u000e}0\u0017";
        objectArray[5] = Integer.TYPE;
        AbstractCommandUtil3.listOfString[5] = "java/lang/Integer";
        objectArray[6] = Void.TYPE;
        AbstractCommandUtil3.listOfString[6] = "java/lang/Void";
        objectArray[7] = "/-l[\u0016Q1%v\u0014wF/)yNK";
        objectArray[8] = "N?\u000b:,:R%\tf6.B&Bw2&D#\u0018:7\"Q!B\u03bc";
        objectArray[9] = "+J\u001b>3w E\nqTu5N\n:o";
        objectArray[10] = "\u0001\u001d-I\u0003(\u001f\u00157\u0006K(\u0005\u001f/AB3E:.FN)\u0002\u00135";
        objectArray[11] = "ku\u0002IC=wo\u0000\u0015Y)glK\u0004]!ai\u0011IX%tkK\u0317";
        objectArray[12] = "!a6V1(={4\n+<-x\u007f\u001b/4+}%V\"-'=\"\u001d7)'}6V\u00002\"|#+&):z?\u001f";
        objectArray[13] = ")\u000br\t{K\"\u0004cF\u0006S1\u0003j\u000f";
        objectArray[14] = "&\u0012\u00150`mS2\u001e?q\"2<\u00154uxF";
        objectArray[15] = "#vZr$O?lX.>[/o\u0013?9H)*N9\"N%jZr\u001aS?pn9\"N%jZ";
        objectArray[16] = "Nmv\u0016\r\u0002RwtJ\u0017\u0016Bt?[\u0010\u0005D1tN\u001a\u0019U1bM\u001d\u0004BmxZ\u001aYrjsK\u001c\u0005H}tJ=\u0016Rz";
        objectArray[17] = "%jG\u000f\u0005&9pES\u001f2)s\u000eB\u001b:/vT\u000f\u0016##6SD\u0003'#vG\u000f2=>qTX#*:}lH\u0004'\u0019}TU\u001e=-";
        objectArray[18] = "7\"$\u000fcHv'h1g\u0002D=\"\\O\u0015uY#_g\tn)!^qx090\f}\u0000c';@\u0000";
        objectArray[19] = "\u0004\u001fNZ\u0019U\u0005N\u0010V}P\\\b~B\u0019LWt\u001bIFC\u0005\u0006J\u0015BU:";
        objectArray[20] = "XiS\u0002?XYj]\u0019R\u0572b+\u0017\u0002)M\u001b`P\u0015=<Yr\u0014\u0000mN\b.\u0010\u0016R\u0000\u000f}\u0012J*]\\lWr";
        objectArray[21] = "1zUr\u0002p4>^yax`}O\"\u001boKcT\u0005\u001cfi\u0004\u000b#\b?p|X=\u0003s\r=R*\\\u007funL!\u0010\u0002";
        objectArray[22] = "\rN!OrELKmqt\u001cK5cOk\u0010QW8\u0000|\u00123\u000b'\f/\u0016\u0003J\"@\u0011";
        objectArray[23] = ";*P\u0001t6ih\u0005\u0016\u0017\u04bf\u000b%\rSywni_\u0005q";
        objectArray[24] = "e'DG[h\"z\u0000Fg\u01e3[&\u0006\u0003\u0017a?'\u0005\r\f";
        objectArray[25] = "\u0004{\u0010sq\u000e\b%\u000b \u001b\u0002R`\u000b+gl\u0004{\u0010sq\u000e\b%\u000b \u001b\u0005\ru\u0016=j\u0003\rf\u000bB*\rK+\u0004 &SPxn";
        objectArray[26] = "8\u0011W=2B9\u0012Y&_\u021d\u0002X\u0014s6Ey\nV&!";
        objectArray[27] = "b\u0002\u0016XF'5\u0019\u0010\u000f<sf\u001eeRGdo\u000bXh@fj\u0004F3\r}uSCQ\u0001#n\u0000)";
        objectArray[28] = "O73\u0005\u0005\u0017Ime\u000by[%:m\u0012H\u001dG63\t\u001bw\u0014jr]\u0013\u0015\u00184i\u000ey";
        Object[] objectArray2 = objectArray;
        objectArray[29] = "Z|``ZPX) ze\u0007\\?\u001dz\b\r\\%,R\u0004\u0013I'9o#\u0001T.P%]\u0018J2)n\u001a\u000f^Ca\u007f\u001bY[!m!\u0000\n1";
    }

    private static Class calcClass_688(long l, long l2) {
        Class<?> clazz = null;
        int n = AbstractCommandUtil3.calcInt_942(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AbstractCommandUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2064(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2065(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2066(long l, long l2) {
        int n = AbstractCommandUtil3.calcInt_942(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = AbstractCommandUtil3.calcClass_688(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AbstractCommandUtil3.calcClass_688(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AbstractCommandUtil3.calcField_2064(clazz3, string2, clazz2)) != null) {
                    AbstractCommandUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AbstractCommandUtil3.calcField_2065(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AbstractCommandUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AbstractCommandUtil3.calcClass_688(150315207177598L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2064(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2065(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2066(long l, long l2) {
        int n = AbstractCommandUtil3.calcInt_942(l, l2);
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
                clazz3 = AbstractCommandUtil3.calcClass_688(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AbstractCommandUtil3.calcClass_688(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AbstractCommandUtil3.calcMethod_2064(clazz, string, clazz2, n2, classArray2)) != null) {
                        AbstractCommandUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AbstractCommandUtil3.calcClass_688(150315207177598L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AbstractCommandUtil3.calcMethod_2065(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AbstractCommandUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AbstractCommandUtil3.calcClass_688(150315207177598L, 0L);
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

    private static MethodHandle calcMethodHandle_688(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'q' || c == '\u00c5' || c == 'o' || c == 'O') {
                field = AbstractCommandUtil3.calcField_2066(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'q' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'o' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AbstractCommandUtil3.calcMethod_2066(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'W' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_945(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AbstractCommandUtil3.calcMethodHandle_688(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1071(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AbstractCommandUtil3.class, "calcObject_945", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

