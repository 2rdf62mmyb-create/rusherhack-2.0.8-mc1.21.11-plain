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
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.impl.ResizeableWindowUtil;
import org.rusherhack.client.impl.ResizeableWindowUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class ListItemContentUtil5
extends ListItemContent {
    private final PlayerRelation playerRelation;
    private static final long longValue = VectorUtil.calcUtil3_2(-786344696473882704L, 5010293637952779146L, MethodHandles.lookup().lookupClass()).calcLong_10(218437919355024L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public ListItemContentUtil5(ResizeableWindowUtil resizeableWindowUtil, PlayerRelation playerRelation, ListView windowContent) {
        long l = longValue ^ 0x4AD57568409CL;
        ListItemContentUtil5 listItemContentUtil5 = windowContent2;
        WindowContent windowContent2 = windowContent;
        WindowContent windowContent3 = windowContent = listItemContentUtil5;
        super(resizeableWindowUtil, (ListView<?>)windowContent2);
        ((ListItemContentUtil5)windowContent3).playerRelation = playerRelation;
        long cfr_ignored_0 = 0x56366E783816C128L ^ l;
        windowContent3.contextMenu.add(new ContextAction("Delete", () -> {
            long l = longValue ^ 0x4C1864845EB0L;
            JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager().removeFriend(this.playerRelation.username());
        }));
    }

    @Override
    public String getAsString(ListView$Column object) {
        long l = longValue ^ 0x64E3107D39E4L;
        boolean bl = ResizeableWindowUtil2.isEnabled_1680();
        ListItemContentUtil5 listItemContentUtil5 = object2;
        Object object2 = object;
        object = listItemContentUtil5;
        String string = ((ListView$Column)object2).getName();
        if (bl) {
            long cfr_ignored_0 = 0x705FBCAAE9033193L ^ l;
            if (string.equalsIgnoreCase("username")) {
                return ((ListItemContentUtil5)object).playerRelation.username();
            }
            long cfr_ignored_1 = 0x43ADA2E59642B215L ^ l;
            string = "null";
        }
        return string;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[28];
        listOfString_2 = new String[28];
        ListItemContentUtil5.doVoid_1008();
        map = new HashMap(13);
        long l = longValue ^ 0x3EACC474ED8L;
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
        String string = "\u008b\u00fc\u00f8\u0016 fn\u0002\u0003\u00fc}\u00ab\u00c39\u00c3\u00d9\u0018\u00caM)iN\u00b7\u00e9\"\u0095\u0018ISor\u00cf\u0088\u00b0\u00d6\u00f8\u00a4\u00d1a\u00d3'\u0010\u00a6\u0088CNE\u00c8[\u00ccb\t\u00a6\u00ea\u00f4!)o";
        int n2 = "\u008b\u00fc\u00f8\u0016 fn\u0002\u0003\u00fc}\u00ab\u00c39\u00c3\u00d9\u0018\u00caM)iN\u00b7\u00e9\"\u0095\u0018ISor\u00cf\u0088\u00b0\u00d6\u00f8\u00a4\u00d1a\u00d3'\u0010\u00a6\u0088CNE\u00c8[\u00ccb\t\u00a6\u00ea\u00f4!)o".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ListItemContentUtil5.calcString_1023(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[3];
                ListItemContentUtil5.listOfString[0] = "\u00d9\u00d62\u00a8\u00a3\u00b0hP";
                ListItemContentUtil5.listOfString_2[3] = "java/lang/Boolean";
                ListItemContentUtil5.listOfString_2[10] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_479(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1023(byte[] byArray) {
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

    private static String calcString_1024(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x205E;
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
            ListItemContentUtil5.listOfString_1[n2] = ListItemContentUtil5.calcString_1023(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1263(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListItemContentUtil5.calcString_1024(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1441(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1256(long l, long l2) {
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
            case 1 -> 18;
            case 2 -> 31;
            case 3 -> 55;
            case 4 -> 37;
            case 5 -> 15;
            case 6 -> 54;
            case 7 -> 4;
            case 8 -> 30;
            case 9 -> 17;
            case 10 -> 32;
            case 11 -> 63;
            case 12 -> 8;
            case 13 -> 25;
            case 14 -> 14;
            case 15 -> 35;
            case 16 -> 57;
            case 17 -> 45;
            case 18 -> 23;
            case 19 -> 42;
            case 20 -> 49;
            case 21 -> 52;
            case 22 -> 39;
            case 23 -> 46;
            case 24 -> 33;
            case 25 -> 27;
            case 26 -> 19;
            case 27 -> 43;
            case 28 -> 59;
            case 29 -> 11;
            case 30 -> 41;
            case 31 -> 13;
            case 32 -> 38;
            case 33 -> 10;
            case 34 -> 3;
            case 35 -> 5;
            case 36 -> 50;
            case 37 -> 34;
            case 38 -> 7;
            case 39 -> 29;
            case 40 -> 9;
            case 41 -> 44;
            case 42 -> 6;
            case 43 -> 61;
            case 44 -> 62;
            case 45 -> 56;
            case 46 -> 28;
            case 47 -> 36;
            case 48 -> 24;
            case 49 -> 53;
            case 50 -> 51;
            case 51 -> 0;
            case 52 -> 47;
            case 53 -> 16;
            case 54 -> 12;
            case 55 -> 22;
            case 56 -> 48;
            case 57 -> 58;
            case 58 -> 60;
            case 59 -> 1;
            case 60 -> 2;
            case 61 -> 20;
            case 62 -> 26;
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
        ListItemContentUtil5.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1008() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "GE-\u001dx\f[_/Ab\u0018K\\dPf\u0010MY>\u001dk\tA\u0019?Gc\u0015[\u0019%Q`\u001cKC9\u001dZ\u0015IN/AX\u001cDV>Ze\u0017";
        objectArray[1] = "\u0013vhQ>K\u0018yy\u001eCS\u000b~pW";
        objectArray[2] = "v3}2\u001eTj)\u007fn\u0004@z*4\u007f\u0000H|/n2\rQpohy\u0002E|34N\tO}$h_\u0003Om$bh";
        objectArray[3] = Boolean.TYPE;
        ListItemContentUtil5.listOfString_2[3] = "java/lang/Boolean";
        objectArray[4] = "aRqC0W}Hs\u001f*CmK8\u000e.KkNbC+O~L8\u03be";
        objectArray[5] = "W)\u0002\u0007mcK3\u0000[ww[0KJs\u007f]5\u0011\u0007v{H7K\u04d4";
        objectArray[6] = "CD\n\u001d(SCD\u001dA$\\Y\u000f\u001d_$I^~O\u0006t";
        objectArray[7] = "A\u000e\n=W)]\u0014\baM=M\u0017CpI5K\u0012\u0019=\u03e1";
        objectArray[8] = "}8\u001f8\u0010Ia\"\u001dd\n]q!Vu\u000eUw$\f8\u0003L{d\r\u007fLK{$\u001cy\u0015\u0012d#\u001daLp{9\f@\u000bYen;y\u000eI\u007f$";
        objectArray[9] = "a6#\f\t\u001e},!P\u0013\nm/jA\u0017\u0002k*0\f\u0012\u0006~(j\u019e";
        objectArray[10] = Void.TYPE;
        ListItemContentUtil5.listOfString_2[10] = "java/lang/Void";
        objectArray[11] = "=\u001d7$ r!\u00075x:f1\u0004~i>n7\u0001$$\u040d";
        objectArray[12] = "6s3Ic;({)\u0006\u0001'/f";
        objectArray[13] = "rb\u001a:C!ym\u000bu\"/rf\u000f/";
        objectArray[14] = "\u001f\u000b\f$(\u001a\u0003\u0011\u000ex2\u000e\u0013\u0012Ei6\u0006\u0015\u0017\u001f$;\u001f\u0019W\u001ect\u0018\u0019\u0017\u000fe-A\u0013\u0016\u0005~?\u0001\u0004W<c4\u000b\u001f\u000e(e4\u001b\u0015\u0017\u001f";
        objectArray[15] = "Rl!8\u007fJW29\u0001~^Zv!hfH75~xa^Ls(x|%";
        objectArray[16] = "\u001dx*M\u0014iM(;Xy4$ cL\u001bc_f5L\u0006\u0018\u001d #W\u0002c[v#Jy";
        objectArray[17] = "\u0001\u0001(\u001dc\u001fH\u001co\u001c]\u000f]\u000eWN4\u000b\r\u00049\u0013<\u0002Nbm\u0010?\u0003J\\8\u001fg\u00041";
        objectArray[18] = "\u0002t<]f3D\"<@\u001d%B0,[f\tT+\"Ep\u0003R6(?$qB/>Db'B2E\u0005r*^6{P}rYM";
        objectArray[19] = "\\!W]s\b\u00007_QI\u03cefkQC,\u001eX>^\u001b+e";
        objectArray[20] = "5\u0019Y\u0014\b8`\u0017\n\u0014ixf\u0018\\\r\u0004Lq\u001cV\u0015\u0005\u00022DB\u0011\u0012yt\u0012B\fi=k\u001aY\b\u0003pq@Cs";
        objectArray[21] = "WsN4\u0001H\u0015j\u0019`s\u02b0ld\u00147JS\u0003aJ/";
        objectArray[22] = "2\u001fi$/Np\u0006>p]C\tQ4z/Cx\u000fn&b)5\nh37XkP4~]";
        objectArray[23] = "\u001fNl'iED\u0012)6\u0017\u04fb \u001707pD\u001aB>dp%";
        objectArray[24] = "]<\u0019=\r\r\u0006`\\,s\u03a5bdFw\u0001\u0013\u0002?\u001a2\u0010";
        objectArray[25] = "DQE^YJ\u0000T\u0015[b\u02ddySAA\u0000J\u0002\u0015\u0017A\u001d1@S\u0001Z\u0019J\u0006\u0005\u0001Gb";
        objectArray[26] = "\u001e\u0005j\rb#\u0005Bh\u0010_,\u0010]i\u001e/;2Vs\u000e_w\u0014DwM&>\t\u0003v";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "\f-\u0013j\u0011\u0004^q@ya\u0000\\7d~\u0004\u00021r\u001bn\u0003\u0014J4Mn\u001eo";
    }

    private static Class calcClass_903(long l, long l2) {
        Class<?> clazz = null;
        int n = ListItemContentUtil5.calcInt_1256(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListItemContentUtil5.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2709(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2710(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2711(long l, long l2) {
        int n = ListItemContentUtil5.calcInt_1256(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ListItemContentUtil5.calcClass_903(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListItemContentUtil5.calcClass_903(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListItemContentUtil5.calcField_2709(clazz3, string2, clazz2)) != null) {
                    ListItemContentUtil5.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListItemContentUtil5.calcField_2710(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListItemContentUtil5.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListItemContentUtil5.calcClass_903(943357931063924L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2709(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2710(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2711(long l, long l2) {
        int n = ListItemContentUtil5.calcInt_1256(l, l2);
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
                clazz3 = ListItemContentUtil5.calcClass_903(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListItemContentUtil5.calcClass_903(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListItemContentUtil5.calcMethod_2709(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListItemContentUtil5.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListItemContentUtil5.calcClass_903(943357931063924L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListItemContentUtil5.calcMethod_2710(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListItemContentUtil5.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListItemContentUtil5.calcClass_903(943357931063924L, 0L);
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

    private static MethodHandle calcMethodHandle_903(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'J' || c == '\u00db' || c == '\u00e2' || c == 't') {
                field = ListItemContentUtil5.calcField_2711(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'J' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00db' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListItemContentUtil5.calcMethod_2711(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'b' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1264(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListItemContentUtil5.calcMethodHandle_903(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1442(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListItemContentUtil5.class, "calcObject_1263", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListItemContentUtil5.class, "calcObject_1264", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

