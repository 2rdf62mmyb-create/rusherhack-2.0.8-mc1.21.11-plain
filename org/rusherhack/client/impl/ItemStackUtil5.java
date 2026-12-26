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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EnderChestBlock;
import net.minecraft.core.NonNullList;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.ExtraTooltips;
import org.rusherhack.client.impl.ItemStackUtil3;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.local.LocalAccess;

public final class ItemStackUtil5
extends ItemStackUtil3 {
    public final /* synthetic */ ExtraTooltips extraTooltips;
    private static final long longValue = VectorUtil.calcUtil3_2(1448517257550541153L, 246182538391140614L, MethodHandles.lookup().lookupClass()).calcLong_10(91328939579851L);
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public ItemStackUtil5(ExtraTooltips object) {
        ItemStackUtil5 itemStackUtil5 = object2;
        Object object2 = object;
        object = itemStackUtil5;
        Object object3 = ((ItemStackUtil5)object).extraTooltips = object2;
        ((ItemStackUtil3)object)((ExtraTooltips)object3, arg_0 -> ItemStackUtil5.lambda$new$0((ExtraTooltips)object3, arg_0));
    }

    public NonNullList<ItemStack> getclass_2371() {
        NonNullList class_23712;
        block2: {
            int n;
            long l = longValue ^ 0x31A6BF055C40L;
            ItemStackUtil5 itemStackUtil5 = this;
            NonNullList class_23713 = NonNullList.method_10213((int)((int)longValue_1), (Object)ItemStack.EMPTY);
            int n2 = VoidUtil8.getInt_79();
            int n3 = n = 2 & 5;
            while (true) {
                ItemStackUtil5 itemStackUtil52 = itemStackUtil5;
                ExtraTooltips extraTooltips = itemStackUtil52.extraTooltips;
                if (n3 >= extraTooltips.fileReaderUtil.NonNullList.size()) break;
                class_23712 = class_23713;
                if (n2 != 0) {
                    ItemStackUtil5 itemStackUtil53 = itemStackUtil5;
                    ExtraTooltips extraTooltips2 = itemStackUtil53.extraTooltips;
                    int n4 = n++;
                    class_23712.set(n4, (Object)((ItemStack)extraTooltips2.fileReaderUtil.NonNullList.get(n4)));
                    n3 = n;
                    continue;
                }
                break block2;
                break;
            }
            class_23712 = class_23713;
        }
        return class_23712;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static /* synthetic */ boolean lambda$new$0(ExtraTooltips extraTooltips, ItemStack object) {
        ExtraTooltips extraTooltips2;
        long l = longValue ^ 0x6A1929D88D73L;
        int n = VoidUtil8.getInt_79();
        ExtraTooltips extraTooltips3 = extraTooltips;
        extraTooltips = object;
        ExtraTooltips extraTooltips4 = extraTooltips2 = extraTooltips3;
        boolean bl = (Boolean)extraTooltips4.booleanSetting_2.getValue();
        if (n == 0) return bl;
        if (!bl) return false;
        ExtraTooltips extraTooltips5 = extraTooltips;
        Item class_17922 = ((ItemStack)extraTooltips5).method_7909();
        bl = Block.method_9503((Item)class_17922) instanceof EnderChestBlock;
        if (n == 0) return bl;
        if (!bl) return false;
        return 5 >> 2;
    }

    @Override
    public int getInt_71() {
        long l = longValue ^ 0x7C27E5355CC9L;
        ItemStackUtil5 itemStackUtil5 = this;
        ExtraTooltips extraTooltips = itemStackUtil5.extraTooltips;
        return extraTooltips.colorSetting_1.getValueRGB();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[34];
        listOfString = new String[34];
        ItemStackUtil5.doVoid_841();
        long l = longValue ^ 0x745CB9399A9AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 6730001936651931431L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                longValue_1 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                ItemStackUtil5.listOfString[2] = "java/lang/Integer";
                ItemStackUtil5.listOfString[12] = "java/lang/Boolean";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_395(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1025(long l, long l2) {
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
            case 0 -> 5;
            case 1 -> 34;
            case 2 -> 39;
            case 3 -> 2;
            case 4 -> 26;
            case 5 -> 19;
            case 6 -> 30;
            case 7 -> 46;
            case 8 -> 12;
            case 9 -> 25;
            case 10 -> 55;
            case 11 -> 41;
            case 12 -> 35;
            case 13 -> 18;
            case 14 -> 52;
            case 15 -> 44;
            case 16 -> 6;
            case 17 -> 13;
            case 18 -> 60;
            case 19 -> 14;
            case 20 -> 37;
            case 21 -> 61;
            case 22 -> 7;
            case 23 -> 8;
            case 24 -> 42;
            case 25 -> 21;
            case 26 -> 63;
            case 27 -> 28;
            case 28 -> 23;
            case 29 -> 40;
            case 30 -> 33;
            case 31 -> 16;
            case 32 -> 62;
            case 33 -> 54;
            case 34 -> 4;
            case 35 -> 22;
            case 36 -> 31;
            case 37 -> 53;
            case 38 -> 24;
            case 39 -> 15;
            case 40 -> 9;
            case 41 -> 48;
            case 42 -> 36;
            case 43 -> 17;
            case 44 -> 29;
            case 45 -> 27;
            case 46 -> 32;
            case 47 -> 20;
            case 48 -> 51;
            case 49 -> 10;
            case 50 -> 11;
            case 51 -> 3;
            case 52 -> 47;
            case 53 -> 57;
            case 54 -> 45;
            case 55 -> 38;
            case 56 -> 0;
            case 57 -> 56;
            case 58 -> 1;
            case 59 -> 43;
            case 60 -> 49;
            case 61 -> 50;
            case 62 -> 58;
            default -> 59;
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
        ItemStackUtil5.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_841() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "(\u001a\\F\u0011R4\u0000^\u001a\u000bF$\u0003\u0015\u000b\u000fN\"\u0006OF\nJ7\u0004\u0015\u0485";
        objectArray[1] = "?\u001c\u001d7&y#\u0006\u001fk<m3\u0005Tz8e5\u0000\u000e75|9@\t| x9\u0000\u001d7\u0017c<\u0001\bJ1x$\u0007\u0014~";
        objectArray[2] = Integer.TYPE;
        ItemStackUtil5.listOfString[2] = "java/lang/Integer";
        objectArray[3] = "!8c9kz=\"aeqn-!*tuf+$p9pb>&*\u0412";
        objectArray[4] = ">\u001fk\u0011l`>\u001f|M`o$T|S`z#%.\n0";
        objectArray[5] = "\u001ap\u0006/\u000fj\u0006j\u0004s\u0015~\u0016iOb\u0011v\u0010l\u0015/\u0014r\u0005nO\u037d";
        objectArray[6] = "xyVy\u0000KdcT%\u001a_t`\u001f4\u001dLr%B2\u0006J~eVy![c\u007fX9\u0015";
        objectArray[7] = "I\u0011O2\u0007>B\u001e^}f0I\u0015Z'";
        objectArray[8] = "$r8\t\u0016P$r/U\u001a_>9/K\u001aJ9H~\u0015O\u0001";
        objectArray[9] = "}Mn|\u0010}}My \u001crg\u0006y>\u001cg`w+eD&";
        objectArray[10] = "OSbs\u001c(SI`/\u0006<CJ+>\u0001/E\u000fv8\u001a)IObs,2OM`<\u0000\u000eEUq4\u0000:";
        objectArray[11] = "*.N*>\u0007!!_eR\u0004/#]*~";
        objectArray[12] = Boolean.TYPE;
        ItemStackUtil5.listOfString[12] = "java/lang/Boolean";
        objectArray[13] = "N\u0004\u000eD\u0006GN\u0004\u0019\u0018\nHTO\u0019\u0006\n]S>K]R\u0017";
        objectArray[14] = "\u0004G.TU\u001a\u0004G9\bY\u0015\u001e\f9\u0016Y\u0000\u0019}hI\u000fB";
        objectArray[15] = ")A\u001fV\u001cN5[\u001d\n\u0006Z%XV\u001b\u0002R#]\fV\u0007V6_V\u0384";
        objectArray[16] = "O-\u0013F]@Z\u007f\u0002\u001f2LKm\u0001\u001e^~\u001f)[@\t)\u001fa]\u0002\u0002\u0014Y+\u001a@2\u0014D,Y\u0015RVYu\u0019y[\u0015T.\u000e\u0010NGEwa";
        objectArray[17] = "Q\u001d\u0013uA\u0018[AEi{AkC\u0003g\u0015\u0017UA\u001eaK(Q\u0006\u0017bD\u0016S\u001b\u0011<{";
        objectArray[18] = "kL7i%!a\u0010au\u001f\u0382QAdb ~8T6sy\u0011";
        objectArray[19] = "(i\u000bS\u0013\u000e.q\u0011Lm\u04b1\u0013*\u0018\u001d\u0016L.lRZT|";
        objectArray[20] = "\u0003&\u0015\u0010?_\nzH\u0019^\u0000Sv\u0010\u001e\t^\n KroSSy\u0015Cf\u000f\u000ep";
        objectArray[21] = "F|.Yoq\u001er\"E\u000en\u0017m\u001cBj|\u0017\u0011\u007fI39\u0016q=Tjyz";
        objectArray[22] = ":3xx*B->xE\u0510.ee=)-\u0017`g\u007ft";
        objectArray[23] = "b\u000e3\u0018R\u001aw\\\"A=\bfNA\u001eMOp\u0002|X\u0007\b22|E\u0000KgR>XY\u000b\u000b\u000f#\u001a\u0005\u001fkM>CEs";
        objectArray[24] = "1Aq\u0005>>$\u0013`\\Q85\u0001\u0003\u0003!k#M>Ek,a}>Xlo4\u001d|E5/X";
        objectArray[25] = "\u0013*A#\u0000>\u0016(\u0003~ahGj &\u0005zGL1\u0005a>Z*\u0005\u007f\\x\u0010mGO";
        objectArray[26] = "(}.iSKw1+z3Mx|pg_\u007f$=(;3\u0016ycj`WMi:y\u0000\u000eU+ipcQ\u0019.z\u0010";
        objectArray[27] = "P\u001a\rT\u0001HEH\u001c\rnZXT\u0012kWQ\u0005]OV\u0011\u001bB\u001f\u007f";
        objectArray[28] = "]L\u001b1[=JA\u001b\f\u0426QRA\u00116\u0004<\u0007Y_c";
        objectArray[29] = "l:0MW^{70p\u01c6253s\bNS;;q\u0010";
        objectArray[30] = "?\u0000;Imcd\u0018,T\u000fqg\u001d!\\f}^\u0013!Lb\u001b0\u00067\u0000viz\u001d$\u000f\u000f";
        objectArray[31] = "q)\u007f{\\+$11.e\u0210\u0018'33Z)q2a\"\u0003";
        objectArray[32] = "l{^$pXf'\b8J\u0229Vy['w\u000e:nV'";
        Object[] objectArray2 = objectArray;
        objectArray[33] = "2\r\u0001\u0005Z\u0006;Q\\\f;RnL\u0000\u0000W`<\u0001XV;\toS\u001a\u0007_R\u007f\n\tg";
    }

    private static Class calcClass_747(long l, long l2) {
        Class<?> clazz = null;
        int n = ItemStackUtil5.calcInt_1025(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ItemStackUtil5.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2241(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2242(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2243(long l, long l2) {
        int n = ItemStackUtil5.calcInt_1025(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemStackUtil5.calcClass_747(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemStackUtil5.calcClass_747(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemStackUtil5.calcField_2241(clazz3, string2, clazz2)) != null) {
                    ItemStackUtil5.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemStackUtil5.calcField_2242(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemStackUtil5.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemStackUtil5.calcClass_747(561793508553229L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2241(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2242(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2243(long l, long l2) {
        int n = ItemStackUtil5.calcInt_1025(l, l2);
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
                clazz3 = ItemStackUtil5.calcClass_747(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemStackUtil5.calcClass_747(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemStackUtil5.calcMethod_2241(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemStackUtil5.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemStackUtil5.calcClass_747(561793508553229L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemStackUtil5.calcMethod_2242(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemStackUtil5.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemStackUtil5.calcClass_747(561793508553229L, 0L);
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

    private static MethodHandle calcMethodHandle_747(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c9' || c == '\u00ba' || c == 'z' || c == 'F') {
                field = ItemStackUtil5.calcField_2243(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ba' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'z' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ItemStackUtil5.calcMethod_2243(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'D' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1034(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ItemStackUtil5.calcMethodHandle_747(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1174(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemStackUtil5.class, "calcObject_1034", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

