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
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.core.NonNullList;
import net.minecraft.util.Tuple;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.CraftingMenuUtil;
import org.rusherhack.client.impl.ExtraCraft;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ModuleCommandUtil
extends ModuleCommand {
    private CraftingMenuUtil craftingMenuUtil;
    public final /* synthetic */ ExtraCraft extraCraft;
    private static final long longValue = VectorUtil.calcUtil3_2(2226496042642287088L, -1220462139870189747L, MethodHandles.lookup().lookupClass()).calcLong_10(11908431519385L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block3: {
            block2: {
                long l = longValue ^ 0x1B17EEE4D610L;
                int n = VoidUtil8.getInt_79();
                ModuleCommandUtil moduleCommandUtil = object2;
                Object object2 = object;
                Object object3 = object = moduleCommandUtil;
                if (n == 0) break block2;
                if (((ModuleCommandUtil)object3).craftingMenuUtil == null) break block3;
                Globals.Minecraft.method_1507((Screen)((ModuleCommandUtil)object).craftingMenuUtil);
                object3 = object;
            }
            ((ModuleCommandUtil)object3).craftingMenuUtil = null;
            JsonConfigurationUtil.CONST_4221.unsubscribe(object);
        }
    }

    public ModuleCommandUtil(ExtraCraft extraCraft, IModule iFeature) {
        long l = longValue ^ 0x486D07788F1EL;
        ModuleCommandUtil moduleCommandUtil = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = moduleCommandUtil;
        ((ModuleCommandUtil)iFeature).extraCraft = extraCraft;
        super((IModule)iFeature2);
        ((ModuleCommandUtil)iFeature).craftingMenuUtil = null;
        String[] stringArray = new String[3 >> 1];
        long cfr_ignored_0 = 0xE4BA3343F9FEE78L ^ l;
        stringArray[3 & 4] = "recipe";
        ((AbstractCommand)iFeature).addAliases(stringArray);
    }

    @CommandExecutor(subCommand={"get"})
    @CommandExecutor.Argument(value={"recipe name"})
    private String calcString_340(String object) {
        long l = longValue ^ 0x3B087154403EL;
        int n = VoidUtil8.getInt_78();
        ModuleCommandUtil moduleCommandUtil = class_87862;
        RecipeHolder<?> class_87862 = object;
        object = moduleCommandUtil;
        RecipeHolder<?> class_87863 = class_87862 = ((ModuleCommandUtil)object).extraCraft.hashMap.get(class_87862);
        if (n == 0) {
            if (class_87863 == null) {
                long cfr_ignored_0 = 0x253A0DD18F231F50L ^ l;
                return "Recipe not found";
            }
            class_87863 = class_87862;
        }
        RecipeHolder<?> class_87864 = class_87863;
        int n2 = 3;
        int n3 = 3;
        Recipe class_18602 = class_87864.value();
        class_87862 = ExtraCraft.calcclass_3545(class_18602, n3, n2);
        long cfr_ignored_1 = 0x293FC22854EA7637L ^ l;
        Object object2 = object;
        ((ModuleCommandUtil)object2).craftingMenuUtil = new CraftingMenuUtil((Tuple<NonNullList<ItemStack>, ItemStack>)class_87862);
        JsonConfigurationUtil.CONST_4221.subscribe(object);
        return Timer.calcString_1251("w:]$].\u00188])Q:]");
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[39];
        listOfString_2 = new String[39];
        ModuleCommandUtil.doVoid_469();
        map = new HashMap(13);
        long l = longValue ^ 0x123BCC4E6735L;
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00ff\u0000Ne\u00c4\u009ey\u00bb\u00ecQ\u00e8`\u00cb\u008eB\u00a3(\u00b5\u00eeou\u0092\u00d0V\u001e\u00f4\u00db]{\u00a8\n\u0005\u0015e\u0010\u00e1\u00ce\u00b1\u00e1\u00b6nU\u00d1\u00ba\u0018\u00e4'\u008b<E\u00c9\u00f0\u00e8#\u00d8\u0092\u0011 \u009f\u00f5\u00af\u00a1\u00e7P\u008b-W\u00be\u00b0\u00b2U/\u00fe\t1\u00db\u00ceD0v\u00a5\u001e\u0089c\u0090\u00a6r\u00c3\u00ac\\";
        int n2 = "\u00ff\u0000Ne\u00c4\u009ey\u00bb\u00ecQ\u00e8`\u00cb\u008eB\u00a3(\u00b5\u00eeou\u0092\u00d0V\u001e\u00f4\u00db]{\u00a8\n\u0005\u0015e\u0010\u00e1\u00ce\u00b1\u00e1\u00b6nU\u00d1\u00ba\u0018\u00e4'\u008b<E\u00c9\u00f0\u00e8#\u00d8\u0092\u0011 \u009f\u00f5\u00af\u00a1\u00e7P\u008b-W\u00be\u00b0\u00b2U/\u00fe\t1\u00db\u00ceD0v\u00a5\u001e\u0089c\u0090\u00a6r\u00c3\u00ac\\".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ModuleCommandUtil.calcString_341(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[3];
                ModuleCommandUtil.listOfString[0] = "\u0085s\u00f24\u00e6V\u00b6\u0095";
                ModuleCommandUtil.listOfString_2[1] = "java/lang/Integer";
                ModuleCommandUtil.listOfString_2[6] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_221(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_341(byte[] byArray) {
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

    private static String calcString_342(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4DBA;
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
            ModuleCommandUtil.listOfString_1[n2] = ModuleCommandUtil.calcString_341(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_534(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ModuleCommandUtil.calcString_342(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_587(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_523(long l, long l2) {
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
            case 0 -> 14;
            case 1 -> 8;
            case 2 -> 10;
            case 3 -> 35;
            case 4 -> 26;
            case 5 -> 56;
            case 6 -> 2;
            case 7 -> 7;
            case 8 -> 63;
            case 9 -> 59;
            case 10 -> 37;
            case 11 -> 41;
            case 12 -> 36;
            case 13 -> 11;
            case 14 -> 23;
            case 15 -> 57;
            case 16 -> 62;
            case 17 -> 15;
            case 18 -> 45;
            case 19 -> 19;
            case 20 -> 32;
            case 21 -> 0;
            case 22 -> 58;
            case 23 -> 6;
            case 24 -> 46;
            case 25 -> 16;
            case 26 -> 34;
            case 27 -> 51;
            case 28 -> 5;
            case 29 -> 24;
            case 30 -> 33;
            case 31 -> 39;
            case 32 -> 17;
            case 33 -> 20;
            case 34 -> 21;
            case 35 -> 12;
            case 36 -> 47;
            case 37 -> 9;
            case 38 -> 22;
            case 39 -> 3;
            case 40 -> 60;
            case 41 -> 55;
            case 42 -> 18;
            case 43 -> 44;
            case 44 -> 50;
            case 45 -> 25;
            case 46 -> 53;
            case 47 -> 49;
            case 48 -> 31;
            case 49 -> 42;
            case 50 -> 48;
            case 51 -> 4;
            case 52 -> 40;
            case 53 -> 54;
            case 54 -> 38;
            case 55 -> 52;
            case 56 -> 43;
            case 57 -> 61;
            case 58 -> 1;
            case 59 -> 29;
            case 60 -> 13;
            case 61 -> 28;
            case 62 -> 30;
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
        ModuleCommandUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_469() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u007feF\t\bnc\u007fDU\u0012zs|\u000fD\u0016ruyU\t\u0013v`{\u000f\u035b";
        objectArray[1] = Integer.TYPE;
        ModuleCommandUtil.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = "G7sj5\u000b[-q6/\u001fK.:'+\u0017M+`j.\u0013X):\u0112";
        objectArray[3] = ")G=D\u0005`5]?\u0018\u001ft%^t\t\u001b|#[.D\u001ex6Yt\u03cb";
        objectArray[4] = ";\u001cj@\u0015\u0011;\u001c}\u001c\u0019\u001e!W}\u0002\u0019\u000b&&-_H";
        objectArray[5] = "\r\u0019HMM1\r\u0019_\u0011A>\u0017R_\u000fA+\u0010#\bP\u0017";
        objectArray[6] = Void.TYPE;
        ModuleCommandUtil.listOfString_2[6] = "java/lang/Void";
        objectArray[7] = "\b\u0001\u00050{}\u0014\u001b\u0007lai\u0004\u0018L}fz\u0002]\u0007hlf\u0013]'hlf\u00131\u0017m";
        objectArray[8] = "_k%pI@Td4?(N_o0e";
        objectArray[9] = ">\u0003O{Hb>\u0003X'Dm$HX9Dx#9\n`\u0014";
        objectArray[10] = "9p,\u0016|]%j.JfI5ie[bA3l?\u0016oX?,\fTaJ7n8";
        objectArray[11] = "V0|dl\"J*~8v6Z)5)r>\\,od\u0441";
        objectArray[12] = "ba\f&\u000f\u0003~{\u000ez\u0015\u0017nxEk\u0012\u0004h=\bg\u0010\u001bl}\u000f&<\u0014~g\u0019i\u001e\u0002N|\u0006e\u001c\u0018i";
        objectArray[13] = "1l.T\u0011$DL%[\u0000k9T6\\\t\"Q";
        objectArray[14] = "\u0001d\nRW0\u001d~\b\u000eM$\r}C\u001fJ7\u000b8\u0018\bL)\u001d89\u0015H \u001c";
        objectArray[15] = "`E\tb{KkJ\u0018-\u0006SxM\u0011d";
        objectArray[16] = "\u0018zYR\u0003\u0005\u0006rC\u001de\u0011\u0001sbR]";
        objectArray[17] = "\"%l@JY>?n\u001cPM.<%\rTE(9\u007f@QA=;%\u055b";
        objectArray[18] = "\u007f\\~05\u0013cF|l/\u0007sE7}(\u0014u\u0000zq*\u000bq@}0\"\u001esKij.\t~]7Z.\u0015`Om}/#hM|n3\u000f\u007f@";
        objectArray[19] = "*b E\u000fl*b7\u0019\u0003c0)7\u0007\u0003v7Xl\\Z3";
        objectArray[20] = "](%l\u0012&](20\u001e)Gc2.\u001e<@\u0012`zI\u007f";
        objectArray[21] = "T&hG)MT&\u007f\u001b%BNm\u007f\u0005%WI\u001c/\\p\u0011";
        objectArray[22] = "`_i({GoPx\u0015\u04c8w5\u000ea/c\u001c<]\u007fp\u0005";
        objectArray[23] = "O6A8vSNjTd\u0011W\u000ff@bkM\u0018a;4wB\nlEj(T\u0003\f\u0007fcTIe\\s+Fr";
        objectArray[24] = "}NO\\\u001fg<CX\u001a}4!Ax\u0001\u001c46@JeLc\"_\u000fXBawB1Y\u0012/5\u0016X\u0002\u0007g'-";
        objectArray[25] = "8+l\u0005ZK#1oS<\u001a?6\u001e\u0002Z\u001b**`\\\u0005\r#J#YR\r24}\u0006D\u0004R";
        objectArray[26] = "qMDfT\u00016\f\u001f=0\u01c7H\b\u001cn_\u0004rP\u0011hU";
        objectArray[27] = "9Jz=PG~\u000b!f4\u03dd\u0000^qbKO8L#2\u000f";
        objectArray[28] = "\u00137Cg\u0013$\u001f1\u0000c*ix'Ca\u00164\u0000'O8\u0016E\u00112\u0005g[=\u0011>\\g*";
        objectArray[29] = "vT_\u001e: y[N#\u0194\u0010#\u0005W\u0019\"{*VIFD";
        objectArray[30] = "J&\nS*fXtZ\u0017@\u01de!}U^z8\u001ffO],";
        objectArray[31] = "B\u000f\u0014i\f=UZ\u0015g`/I\u0000\fPYu\u0015^tjX P\u001e\u0004hZ+Oe";
        objectArray[32] = ">,H'{.4o\u001a&\u0000{hn\u0010~lI</H&\u0000\"?v\u001e\u007f\u007fu\u007f#M\u0019<qwjKpgd?xp";
        objectArray[33] = "2dk:9k38~f^ii%la%\u007fu?{f^)i0ik w6&`\u000bb{}&*b9n54\u0011";
        objectArray[34] = "\u0002J}7\u0016XE\u000b&lrW;\u000b?9\u0000U@M}gC:\u0005M($\u001dAC\u000fvgr";
        objectArray[35] = "\u0011M*yRC\u0014Ea~#\u0017E}*9\u001bLUM zIM";
        objectArray[36] = "\u0001\u0012t8\u0016\u001fG\u001ehzn\u0566>^+;_GA_w.\u0003";
        objectArray[37] = "y7\u0018r\"_keH6H\u0252\u0012k\u001ei6\u001cbi\u001cb)g+9^7.\f\"j@hH^-~\u001ck#W~`C\r%\u0017qj\u001a|%\fv{&";
        Object[] objectArray2 = objectArray;
        objectArray[38] = ":\u0018c)F\u001e)\u0017}y,\u0002S@|}\u0010_+@p$\u0010.:U:{]V:Yc{,";
    }

    private static Class calcClass_416(long l, long l2) {
        Class<?> clazz = null;
        int n = ModuleCommandUtil.calcInt_523(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ModuleCommandUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1248(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1249(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1250(long l, long l2) {
        int n = ModuleCommandUtil.calcInt_523(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ModuleCommandUtil.calcClass_416(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ModuleCommandUtil.calcClass_416(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ModuleCommandUtil.calcField_1248(clazz3, string2, clazz2)) != null) {
                    ModuleCommandUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ModuleCommandUtil.calcField_1249(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ModuleCommandUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ModuleCommandUtil.calcClass_416(573916274161846L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1248(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1249(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1250(long l, long l2) {
        int n = ModuleCommandUtil.calcInt_523(l, l2);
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
                clazz3 = ModuleCommandUtil.calcClass_416(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ModuleCommandUtil.calcClass_416(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ModuleCommandUtil.calcMethod_1248(clazz, string, clazz2, n2, classArray2)) != null) {
                        ModuleCommandUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ModuleCommandUtil.calcClass_416(573916274161846L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ModuleCommandUtil.calcMethod_1249(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ModuleCommandUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ModuleCommandUtil.calcClass_416(573916274161846L, 0L);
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

    private static MethodHandle calcMethodHandle_416(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ca' || c == 'o' || c == '\u00f1' || c == '\u00f8') {
                field = ModuleCommandUtil.calcField_1250(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ca' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'o' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ModuleCommandUtil.calcMethod_1250(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_535(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ModuleCommandUtil.calcMethodHandle_416(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_588(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ModuleCommandUtil.class, "calcObject_534", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ModuleCommandUtil.class, "calcObject_535", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

