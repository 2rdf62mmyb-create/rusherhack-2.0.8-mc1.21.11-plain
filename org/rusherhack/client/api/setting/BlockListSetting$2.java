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
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class BlockListSetting$2
extends AbstractCommand {
    public final /* synthetic */ BlockListSetting this$0;
    private static final long longValue = VectorUtil.calcUtil3_2(-4414873954669417089L, 8979190005993865074L, MethodHandles.lookup().lookupClass()).calcLong_10(37850800419224L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public BlockListSetting$2(BlockListSetting blockListSetting, AbstractCommand abstractCommand, String string, String object) {
        BlockListSetting$2 blockListSetting$2 = object2;
        Object object2 = object;
        object = blockListSetting$2;
        ((BlockListSetting$2)object).this$0 = blockListSetting;
        ((AbstractCommand)object)(abstractCommand, string, (String)object2);
    }

    @CommandExecutor
    @CommandExecutor.Argument(value={"block"})
    public String removeBlock(BlockReference blockReference) {
        long l = longValue ^ 0x5449C99B960FL;
        BlockListSetting$2 blockListSetting$2 = string;
        String string = blockReference.description();
        if (blockListSetting$2.this$0.removeAll(blockReference.blocks())) {
            long cfr_ignored_0 = 0x23DD8D6207E73D73L ^ l;
            Object[] objectArray = new Object[2];
            objectArray[3 >> 2] = string;
            objectArray[2 ^ 3] = blockListSetting$2.this$0.getDisplayString();
            return String.format("Removed block %s from the %s list", objectArray);
        }
        long cfr_ignored_1 = 0x956E25CB90F70A9L ^ l;
        Object[] objectArray = new Object[2];
        objectArray[3 >> 2] = string;
        objectArray[4 ^ 5] = blockListSetting$2.this$0.getDisplayString();
        return String.format("%s was not found in the %s list", objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[22];
        listOfString_2 = new String[22];
        BlockListSetting$2.doVoid_110();
        map = new HashMap(13);
        long l = longValue ^ 0x166ED6CBD293L;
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
        String string = "\u00d2\u00aa\u00a8\u0084l\u00e6\u00f0\u009d\u00de \u0081\u0003\u0091\u009e\u00a5\u00fe\tL\u00afw\r(?\u00ea\u00fe\u00ca\u00a7\u0089\u0098d\u00e3@\u00e5\u0094\u00ac8\u00f2\b\u0096\u00f8\u00c9\u00c6\u008b\u00c7\u00fb\u00e4vYi_]\u0099 8\u00e5Ds\u009czd\u00c5M;\u00a48\n\u00b5\u00df\u000b\u0002\u00ae\u0004\u00f0\u0098\u00b0a\u0001}Il\u00839\u0096\u00e0\f\u0097\u00d3\u0092/\u008b\u00ec_%!v\u000f\u00ab\u00b4\u00f8\u0015n\u0016\u00b5\u009c\u00df\b\u001c\t\u00aeU7S\u0097N%\u00c76O\u00bb\u00ae\u00b1";
        int n2 = "\u00d2\u00aa\u00a8\u0084l\u00e6\u00f0\u009d\u00de \u0081\u0003\u0091\u009e\u00a5\u00fe\tL\u00afw\r(?\u00ea\u00fe\u00ca\u00a7\u0089\u0098d\u00e3@\u00e5\u0094\u00ac8\u00f2\b\u0096\u00f8\u00c9\u00c6\u008b\u00c7\u00fb\u00e4vYi_]\u0099 8\u00e5Ds\u009czd\u00c5M;\u00a48\n\u00b5\u00df\u000b\u0002\u00ae\u0004\u00f0\u0098\u00b0a\u0001}Il\u00839\u0096\u00e0\f\u0097\u00d3\u0092/\u008b\u00ec_%!v\u000f\u00ab\u00b4\u00f8\u0015n\u0016\u00b5\u009c\u00df\b\u001c\t\u00aeU7S\u0097N%\u00c76O\u00bb\u00ae\u00b1".length();
        int n3 = 64;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = BlockListSetting$2.calcString_56(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                BlockListSetting$2.listOfString_2[2] = "java/lang/Boolean";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_51(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_56(byte[] byArray) {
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

    private static String calcString_57(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x47B9;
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
            BlockListSetting$2.listOfString_1[n2] = BlockListSetting$2.calcString_56(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_129(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockListSetting$2.calcString_57(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_132(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_116(long l, long l2) {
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
            case 0 -> 45;
            case 1 -> 0;
            case 2 -> 28;
            case 3 -> 63;
            case 4 -> 61;
            case 5 -> 43;
            case 6 -> 57;
            case 7 -> 19;
            case 8 -> 11;
            case 9 -> 23;
            case 10 -> 22;
            case 11 -> 38;
            case 12 -> 29;
            case 13 -> 27;
            case 14 -> 48;
            case 15 -> 8;
            case 16 -> 2;
            case 17 -> 31;
            case 18 -> 17;
            case 19 -> 39;
            case 20 -> 56;
            case 21 -> 50;
            case 22 -> 60;
            case 23 -> 4;
            case 24 -> 15;
            case 25 -> 12;
            case 26 -> 54;
            case 27 -> 42;
            case 28 -> 59;
            case 29 -> 34;
            case 30 -> 18;
            case 31 -> 9;
            case 32 -> 14;
            case 33 -> 36;
            case 34 -> 47;
            case 35 -> 35;
            case 36 -> 10;
            case 37 -> 41;
            case 38 -> 37;
            case 39 -> 53;
            case 40 -> 55;
            case 41 -> 33;
            case 42 -> 44;
            case 43 -> 5;
            case 44 -> 7;
            case 45 -> 32;
            case 46 -> 26;
            case 47 -> 13;
            case 48 -> 24;
            case 49 -> 40;
            case 50 -> 49;
            case 51 -> 46;
            case 52 -> 52;
            case 53 -> 58;
            case 54 -> 6;
            case 55 -> 51;
            case 56 -> 62;
            case 57 -> 1;
            case 58 -> 30;
            case 59 -> 3;
            case 60 -> 20;
            case 61 -> 25;
            case 62 -> 16;
            default -> 21;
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
        BlockListSetting$2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_110() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0011v\u000fs\u007fh\rl\r/e|\u001doF>bo\u001b*\u001b8yi\u0017j\u000fsAt\rp;8yi\u0017j\u000f";
        objectArray[1] = "qa\u0006S;y\u0004A\r\\*6eO\u0006W.l\u0011";
        objectArray[2] = Boolean.TYPE;
        BlockListSetting$2.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = "JhR\u001bU\u001aVrPGO\u000eFq\u001bVK\u0006@tA\u001bN\u0002Uv\u001b\u039c";
        objectArray[4] = "C\u0013zC\u0005\u0012H\u001ck\fx\n[\u001bbE";
        objectArray[5] = "9XwzLj%Bu&V~5A>7Rv3Ddz_o?\u0004c1Jk?Dwz|s9I{\u0018Wl\"yu Jv8M4f";
        objectArray[6] = "\u0007v\u007f\u0005N\b\u001bl}YT\u001c\u000bo6HP\u0014\rjl\u0005]\r\u0001*kNH\t\u0001j\u007f\u0005~\u0011\u0007gsgU\u000e\u001cW}_H\u0014\u0006c";
        objectArray[7] = "aIJ~/K}SH\"5_mP\u000331WkUY~4S~W\u0003\u012c";
        objectArray[8] = "i_x]\fpuEz\u0001\u0016deF1\u0010\u0012lcCk]\u001fuo\u0003y\u0016\u001fqs_z]\u001djk@~\u001d\u001a+g_x]<iiNt!\u001bcc_z\u001d\u001d`";
        objectArray[9] = "p5\u0012;eA\u0005\u0015\u00194t\u000ed\u001b\u0012?pT\u0010";
        objectArray[10] = "\u0011iPr.\n\u0011iG.\"\u0005\u000b\"G0\"\u0010\fS\u0015ir";
        objectArray[11] = "\u0004\u0014Q7>N21Q7)\u0012>>K|)\f>+L\rxRk`\u0004";
        objectArray[12] = ";7 :nz081u\u000ft;35/";
        objectArray[13] = "hQ*e;c+P0|I\u012cUSte'gkX0|9\u0005nP(o+;e\u00141qI";
        objectArray[14] = "5wT^z:0j\u0016;<(5}\u0010V\u000f!4\u001aPVx{ob\nT=#P#\u0011\u0003\"=3 \u0013C=E";
        objectArray[15] = "%PV\u0012\u001f\u0013\"V\u001b\u0019#Ov\u0017\rSB[g\r\u0001O#\u0018#\b\bK\u001d\u0013g\u0011\u0016)";
        objectArray[16] = "|=f\u001a\u001bVwy\u007f\u0004y\u0006 \u007fg\u001d\u0005h|=f\u001a\u001bVwy\u007f\u0004yV*;<K\u0001\f(~dtBP#k`JI\u0014:u\u0002";
        objectArray[17] = "\u0013ou>fE\u0011,wg\u001bQ(\"r9!\u0000Jz~h}8\u0017|(8#ZOpyd\u001b";
        objectArray[18] = "\u001c@\u0018\u001abn\u0019]Z\u007f1|\u0005aC\u0004&u\u0010\\y\u0003$p\u001fB\"Dfu\u0017O\u001cO\"l\t-";
        objectArray[19] = "P;Bo\u0002{Q?NusXj;\u0019w\u001dgT0]n\u0003\u0005Q8E}\u0011;Z|\\cs";
        objectArray[20] = "o^KV\tWm\u001dI\u000ftV4MVFL*h\u0013A\u0001\u0017HhCH[";
        Object[] objectArray2 = objectArray;
        objectArray[21] = "R\u0015(1(\u000eU\u0013e:\u0014T\bNsio>SRehmX\u000eJd2\u0014";
    }

    private static Class calcClass_110(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockListSetting$2.calcInt_116(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockListSetting$2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_330(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_331(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_332(long l, long l2) {
        int n = BlockListSetting$2.calcInt_116(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockListSetting$2.calcClass_110(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockListSetting$2.calcClass_110(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockListSetting$2.calcField_330(clazz3, string2, clazz2)) != null) {
                    BlockListSetting$2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockListSetting$2.calcField_331(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockListSetting$2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockListSetting$2.calcClass_110(896925796692796L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_330(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_331(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_332(long l, long l2) {
        int n = BlockListSetting$2.calcInt_116(l, l2);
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
                clazz3 = BlockListSetting$2.calcClass_110(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockListSetting$2.calcClass_110(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockListSetting$2.calcMethod_330(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockListSetting$2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockListSetting$2.calcClass_110(896925796692796L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockListSetting$2.calcMethod_331(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockListSetting$2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockListSetting$2.calcClass_110(896925796692796L, 0L);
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

    private static MethodHandle calcMethodHandle_110(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'T' || c == '\u00ea' || c == 'm' || c == '\u00e6') {
                field = BlockListSetting$2.calcField_332(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'T' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ea' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'm' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockListSetting$2.calcMethod_332(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_130(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockListSetting$2.calcMethodHandle_110(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_133(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockListSetting$2.class, "calcObject_129", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockListSetting$2.class, "calcObject_130", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

