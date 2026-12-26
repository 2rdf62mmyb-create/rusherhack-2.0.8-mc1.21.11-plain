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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.PlayerInfoUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ContextActionUtil
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private static final long longValue = VectorUtil.calcUtil3_2(9069819705684938450L, 6729639199936104802L, MethodHandles.lookup().lookupClass()).calcLong_10(35397858909949L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe(priority=-999)
    private void setEventChatMessage(EventChatMessage object) {
        Object object2;
        String string;
        long l = longValue ^ 0x1B888B8C41B8L;
        String string2 = PlayerInfoUtil.getString_4();
        ContextActionUtil contextActionUtil = object3;
        Object object3 = object;
        object = contextActionUtil;
        Object object4 = object3;
        if (string2 == null) {
            if (((EventChatMessage)object4).getMessage().startsWith("#")) {
                return;
            }
            object4 = object3;
        }
        if (((Boolean)((ContextActionUtil)object).booleanSetting.getValue()).booleanValue()) {
            string = " ";
            object2 = object3;
        } else {
            string = "";
            object2 = object3;
        }
        ((EventChatMessage)object4).setMessage(">" + string + ((EventChatMessage)object2).getMessage());
    }

    public ContextActionUtil() {
        long l = longValue ^ 0x61F02B2082ABL;
        ContextActionUtil contextActionUtil = this;
        long cfr_ignored_0 = 0xA0EEDB8BFD4A421L ^ l;
        long cfr_ignored_1 = 0xC8E84C53D2125CL ^ l;
        super("GreenText", "Puts '>' in front of your messages", ModuleCategory.CHAT);
        ContextActionUtil contextActionUtil2 = this;
        long cfr_ignored_2 = 0x2459D9D07FBCD58DL ^ l;
        contextActionUtil.booleanSetting = new BooleanSetting("Space", (2 ^ 3) != 0);
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[5 >> 3] = this.booleanSetting;
        contextActionUtil.registerSettings(settingArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[29];
        listOfString_2 = new String[29];
        ContextActionUtil.doVoid_458();
        map = new HashMap(13);
        long l = longValue ^ 0x7E1ECC0A08ACL;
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
        String string = "i2\u0011\u000bi\u00c5<\t\u00df}\u000b\u00e4aGJ\u007f*\u00f4\u0011H\u00cb\u009d\u00c3\u000b$\u00f1\u00ecY \u00be~\u00ed\u0010\u00a4\u0089.\\\u00e4d\u009b.D\u0083\u00f4b\u00f2\u0086\u008d5@\u00fe\u00ef-\u00f8\u0088\u00danf\u00c8E$\u0083\u00ff\u00bb\u009cM]f*\u00d9D\u00a5\u00b5\u00c8kt1\u00c6\u00fd^G\u007f}\u00d3\u00b4\u00c1a\u0004K@\u0017r\u0085\u0092\u0006\u0090\u00f4\u008c\u001do.X+\u00db\u009b\u0004y\u00b8\u00d2\u00de\u00a8\u009a\u0098\u00ac";
        int n2 = "i2\u0011\u000bi\u00c5<\t\u00df}\u000b\u00e4aGJ\u007f*\u00f4\u0011H\u00cb\u009d\u00c3\u000b$\u00f1\u00ecY \u00be~\u00ed\u0010\u00a4\u0089.\\\u00e4d\u009b.D\u0083\u00f4b\u00f2\u0086\u008d5@\u00fe\u00ef-\u00f8\u0088\u00danf\u00c8E$\u0083\u00ff\u00bb\u009cM]f*\u00d9D\u00a5\u00b5\u00c8kt1\u00c6\u00fd^G\u007f}\u00d3\u00b4\u00c1a\u0004K@\u0017r\u0085\u0092\u0006\u0090\u00f4\u008c\u001do.X+\u00db\u009b\u0004y\u00b8\u00d2\u00de\u00a8\u009a\u0098\u00ac".length();
        int n3 = 32;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ContextActionUtil.calcString_330(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[3];
                ContextActionUtil.listOfString[1] = "\u00fca\u0084\r\u009c\u00e87\u00e0";
                ContextActionUtil.listOfString_2[9] = "java/lang/Void";
                ContextActionUtil.listOfString_2[11] = "java/lang/Boolean";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_217(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_330(byte[] byArray) {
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

    private static String calcString_331(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7BF7;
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
            ContextActionUtil.listOfString_1[n2] = ContextActionUtil.calcString_330(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_520(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ContextActionUtil.calcString_331(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_571(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_507(long l, long l2) {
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
            case 0 -> 40;
            case 1 -> 6;
            case 2 -> 4;
            case 3 -> 25;
            case 4 -> 52;
            case 5 -> 30;
            case 6 -> 60;
            case 7 -> 23;
            case 8 -> 24;
            case 9 -> 35;
            case 10 -> 15;
            case 11 -> 5;
            case 12 -> 39;
            case 13 -> 62;
            case 14 -> 20;
            case 15 -> 17;
            case 16 -> 45;
            case 17 -> 38;
            case 18 -> 54;
            case 19 -> 12;
            case 20 -> 46;
            case 21 -> 19;
            case 22 -> 57;
            case 23 -> 11;
            case 24 -> 43;
            case 25 -> 58;
            case 26 -> 48;
            case 27 -> 61;
            case 28 -> 14;
            case 29 -> 49;
            case 30 -> 16;
            case 31 -> 18;
            case 32 -> 29;
            case 33 -> 1;
            case 34 -> 41;
            case 35 -> 8;
            case 36 -> 47;
            case 37 -> 21;
            case 38 -> 22;
            case 39 -> 3;
            case 40 -> 33;
            case 41 -> 36;
            case 42 -> 55;
            case 43 -> 51;
            case 44 -> 53;
            case 45 -> 56;
            case 46 -> 27;
            case 47 -> 34;
            case 48 -> 44;
            case 49 -> 9;
            case 50 -> 26;
            case 51 -> 2;
            case 52 -> 0;
            case 53 -> 32;
            case 54 -> 59;
            case 55 -> 31;
            case 56 -> 37;
            case 57 -> 50;
            case 58 -> 42;
            case 59 -> 7;
            case 60 -> 63;
            case 61 -> 13;
            case 62 -> 10;
            default -> 28;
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
        ContextActionUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_458() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "#-{N9F?7y\u0012#R/42\u0003$A)q}\u000e\"^-+u\u000f%\u001d\r1u\r*G%0r";
        objectArray[1] = "Q-\u007f\u0018t4Z\"nW\t,I%g\u001e";
        objectArray[2] = "3\u0017;\u0001]4/\r9]G ?\u000erL@39K/J[55\u000b;\u0001|$(\u00115AH";
        objectArray[3] = "A{rT*~Jtc\u001bKpA\u007fgA";
        objectArray[4] = "@t#z\f_\\n!&\u0016KLmj7\u0012CJh0z\u0017G_jj\u027d";
        objectArray[5] = "\u00172c\u0007Cf\u000b(a[Yr\u001b+*J]z\u001d.p\u0007Pc\u0011nq@\u001fd\u0011.`FF=\u001b/j]Tk\fnGF_g\u001d8phRg\u0011/j";
        objectArray[6] = "\u0019%\u0015(g:\u0005?\u0017t}.\u0015<\\ey&\u00139\u0006(|\"\u0006;\\\u0141";
        objectArray[7] = "'ea6\u000e\b;\u007fcj\u0014\u001c+|({\u0013\u000f-9u}\b\t!ya6>\u0012'{cy\u0012.-crq\u0012\u001a";
        objectArray[8] = "%\u0014\u00172l^9\u000e\u0015nvJ)\r^\u007frB/\b\u00042\u007f[#H\u0015j{E>\u0015^\u007frB/\b\u00042}C+\u0012^YhN$\u00123t\u007f_\u0007\u0003\u0003o\u007fL/";
        objectArray[9] = Void.TYPE;
        ContextActionUtil.listOfString_2[9] = "java/lang/Void";
        objectArray[10] = "&id\u0015-a-fuZAb#dw\u0015m";
        objectArray[11] = Boolean.TYPE;
        ContextActionUtil.listOfString_2[11] = "java/lang/Boolean";
        objectArray[12] = "\u000e7u7l\u001a\u000e7bk`\u0015\u0014|bu`\u0000\u0013\r0,0";
        objectArray[13] = ": 58GY&:7d]M69|uYE0<&8T\\<|4sTX  78XC1'>s\u001ba:6'zPo4&7qZ^,";
        objectArray[14] = "~X\u00105\u001fLbB\u0012i\u0005XrAYx\u0001PtD\u00035\fIx\u0004\u0011~\fMdX\u00125\u0000Vu_\u001b~Ct~N\u0002w\b";
        objectArray[15] = "XsioKvqJuuI*k^ev\u0002;lMc3_=wKosKvPZriE6d\u0004";
        objectArray[16] = "\u000b\u000e\u0019N\u0016\u0015KYI[}az,.1LAQ\u001a\u0019\u000e\f\u0016\u0001\u000f";
        objectArray[17] = "\u0017z\u001br^\u007fL*\nO\u000bG\u0010v\u0015\"G|X.\u0005&'~\u0015'\u0015/\u001c6M7\u0011O";
        objectArray[18] = "*,,%s6w,)6\u001d<~0H\"y.~L,v%\"}#g2}5\u0013";
        objectArray[19] = "H\"\n\u001dX,K(\u0011J)?\u001ew\u001d@n/w#_\u0017\u0012.\u001e(ZALAH\"\n\u001dX,K(\u0011J)";
        objectArray[20] = "nLq6R59O 53)UO#!^(n\u0007{1ZH";
        objectArray[21] = "_!*k\u0013d\u0006!:0+5dfzlFy_.\"|B\u0019]c+lK\"\u0015;;h+";
        objectArray[22] = "<yL^<|e|\u0019\u0003A\u0394\u0000(DV'9joP\\*";
        objectArray[23] = "\u0002L=Cp*U\f<JO<RA\u0007V4<VR/;v{RP\"\u0000>#BTB\u0005+5Q\u0005&B/6R=";
        objectArray[24] = "\u0012v\u0002\\9H\u0011|\u0019\u000bHOJ \f\u0001!Cs.\f\u0011%%\u001dxRW'L\u0016}\u0004\tH";
        objectArray[25] = "c\u001d\u000e\u0013]5t]\u000f\u0015<#gI\u0010W@4p}\u001cP@8lI\n,U7t\u0019K@]ffZq\u0012X+d\u001e\u0015U\\(g&";
        objectArray[26] = "-<Bc;(z|Cj\u0004*}1xv\u007f>y\"P\u001b=y} ] u!m$=";
        objectArray[27] = "[\f:\u001c'=\u0013T*\u0018G}\u001eY-\r<Y\u0003L7q~:\u000f]7J6b\u001fYWAx<Y_>J}j\u00070";
        Object[] objectArray2 = objectArray;
        objectArray[28] = "a\u0007\"U\u0001*8\u0002w\b|<][ HE(3Q6Y\u001dUm\r>\t\u0001;g\u001b/Q|";
    }

    private static Class calcClass_405(long l, long l2) {
        Class<?> clazz = null;
        int n = ContextActionUtil.calcInt_507(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ContextActionUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1215(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1216(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1217(long l, long l2) {
        int n = ContextActionUtil.calcInt_507(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ContextActionUtil.calcClass_405(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ContextActionUtil.calcClass_405(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ContextActionUtil.calcField_1215(clazz3, string2, clazz2)) != null) {
                    ContextActionUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ContextActionUtil.calcField_1216(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ContextActionUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ContextActionUtil.calcClass_405(217300408960667L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1215(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1216(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1217(long l, long l2) {
        int n = ContextActionUtil.calcInt_507(l, l2);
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
                clazz3 = ContextActionUtil.calcClass_405(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ContextActionUtil.calcClass_405(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ContextActionUtil.calcMethod_1215(clazz, string, clazz2, n2, classArray2)) != null) {
                        ContextActionUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ContextActionUtil.calcClass_405(217300408960667L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ContextActionUtil.calcMethod_1216(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ContextActionUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ContextActionUtil.calcClass_405(217300408960667L, 0L);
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

    private static MethodHandle calcMethodHandle_405(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e3' || c == '\u00c5' || c == 'Q' || c == 'h') {
                field = ContextActionUtil.calcField_1217(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ContextActionUtil.calcMethod_1217(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'J' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_521(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ContextActionUtil.calcMethodHandle_405(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_572(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ContextActionUtil.class, "calcObject_520", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ContextActionUtil.class, "calcObject_521", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

