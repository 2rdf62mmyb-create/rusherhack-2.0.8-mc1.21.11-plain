/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.command;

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
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.FeatureCommand;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.local.LocalAccess;

public class ToggleableFeatureCommand
extends FeatureCommand {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    @CommandExecutor
    private String getString() {
        long l = longValue ^ 0x1C8F0279E6ECL;
        String string = Command.getString();
        ToggleableFeatureCommand toggleableFeatureCommand = iFeature;
        IFeature iFeature = toggleableFeatureCommand.getFeature();
        IFeature iFeature2 = iFeature;
        if (string != null) {
            if (iFeature2 instanceof IToggleable) {
                IToggleable iToggleable = (IToggleable)((Object)iFeature);
                iToggleable.toggle();
                long cfr_ignored_0 = 0x2A54C39E7CE35966L ^ l;
                long cfr_ignored_1 = 0x666AAA160EFA27E3L ^ l;
                return "Toggled " + iFeature.getName() + " to " + iToggleable.isToggled();
            }
            iFeature2 = iFeature;
        }
        long cfr_ignored_2 = 0x10FC2D33501E163L ^ l;
        long cfr_ignored_3 = 0x6718C135A3C9579L ^ l;
        return "Feature " + iFeature2.getName() + " is not toggleable";
    }

    public ToggleableFeatureCommand(IFeatureConfigurable iFeature) {
        ToggleableFeatureCommand toggleableFeatureCommand = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = toggleableFeatureCommand;
        super((IFeatureConfigurable)iFeature2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ToggleableFeatureCommand.longValue = VectorUtil.calcUtil3_2(3827627358816791376L, -1387282748827255231L, MethodHandles.lookup().lookupClass()).calcLong_10(158548776598463L);
                ToggleableFeatureCommand.listOfObject = new Object[17];
                ToggleableFeatureCommand.listOfString_2 = new String[17];
                ToggleableFeatureCommand.doVoid_65();
                ToggleableFeatureCommand.map = new HashMap<K, V>(13);
                var0 = ToggleableFeatureCommand.longValue ^ 117402345332362L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[4];
                var7_4 = 0;
                var6_5 = "\u00a3'\u00f4\u00a3[\u0015t\u00e4J\u0013\u0011\u00b4\u00a8\u0099\u00a1\u00af\u0013\u00b4\u00d0\u0088m\b\u00b2\u00d8\u00c4%\u0093\u00c4\u00f2\u00e2w\f\u0018q\u008b0\u00f4Fx\u009b\"\u00e0\u00eeE\u0099\u00d1\u00cf6\u00dc$\u000e\u008d\u00a0\u00b8\u00d1\u00b4\u00e7";
                var8_6 = "\u00a3'\u00f4\u00a3[\u0015t\u00e4J\u0013\u0011\u00b4\u00a8\u0099\u00a1\u00af\u0013\u00b4\u00d0\u0088m\b\u00b2\u00d8\u00c4%\u0093\u00c4\u00f2\u00e2w\f\u0018q\u008b0\u00f4Fx\u009b\"\u00e0\u00eeE\u0099\u00d1\u00cf6\u00dc$\u000e\u008d\u00a0\u00b8\u00d1\u00b4\u00e7".length();
                var5_7 = 32;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = ToggleableFeatureCommand.calcString_18(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u008a\u001a]\u00f4\u008e\u00d5\u001b\u00b0;_\u00d4dU\u0098\u00e6b(\u00e8\u00f3\u00a3I\u00cd\u009aJ\u00ef1\u007f\u00fe\u00f3i_\u0080\u00e1\\\u008aT\u00db\u0007$bO&Ts\u00b6\u00b1(l\"\u00e2\u0005b\u0090\u0011O\u0097\u0011";
                    var8_6 = "\u008a\u001a]\u00f4\u008e\u00d5\u001b\u00b0;_\u00d4dU\u0098\u00e6b(\u00e8\u00f3\u00a3I\u00cd\u009aJ\u00ef1\u007f\u00fe\u00f3i_\u0080\u00e1\\\u008aT\u00db\u0007$bO&Ts\u00b6\u00b1(l\"\u00e2\u0005b\u0090\u0011O\u0097\u0011".length();
                    var5_7 = 16;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = ToggleableFeatureCommand.calcString_18(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl54:
                // 1 sources

                ** continue;
            }
        }
        ToggleableFeatureCommand.listOfString = var9_3;
        ToggleableFeatureCommand.listOfString_1 = new String[4];
        ToggleableFeatureCommand.listOfString[3] = "\u00d1m\u00cdO\u00d8\u0089\u0098Xk\u00b6#H\u00b3\u00bc\u00b6\u00d0o]\t\\\u00d4M\u0098\r";
        ToggleableFeatureCommand.listOfString_2[1] = "java/lang/Void";
        ToggleableFeatureCommand.listOfString_2[9] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_25(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_18(byte[] byArray) {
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

    private static String calcString_19(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x521C;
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
            ToggleableFeatureCommand.listOfString_1[n2] = ToggleableFeatureCommand.calcString_18(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_71(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ToggleableFeatureCommand.calcString_19(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_71(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_65(long l, long l2) {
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
            case 0 -> 42;
            case 1 -> 5;
            case 2 -> 16;
            case 3 -> 34;
            case 4 -> 19;
            case 5 -> 3;
            case 6 -> 30;
            case 7 -> 45;
            case 8 -> 54;
            case 9 -> 6;
            case 10 -> 40;
            case 11 -> 48;
            case 12 -> 10;
            case 13 -> 63;
            case 14 -> 2;
            case 15 -> 18;
            case 16 -> 12;
            case 17 -> 9;
            case 18 -> 29;
            case 19 -> 58;
            case 20 -> 55;
            case 21 -> 46;
            case 22 -> 38;
            case 23 -> 0;
            case 24 -> 21;
            case 25 -> 43;
            case 26 -> 62;
            case 27 -> 37;
            case 28 -> 20;
            case 29 -> 47;
            case 30 -> 56;
            case 31 -> 31;
            case 32 -> 61;
            case 33 -> 36;
            case 34 -> 1;
            case 35 -> 13;
            case 36 -> 25;
            case 37 -> 50;
            case 38 -> 14;
            case 39 -> 51;
            case 40 -> 28;
            case 41 -> 57;
            case 42 -> 17;
            case 43 -> 49;
            case 44 -> 7;
            case 45 -> 44;
            case 46 -> 52;
            case 47 -> 4;
            case 48 -> 24;
            case 49 -> 59;
            case 50 -> 53;
            case 51 -> 27;
            case 52 -> 32;
            case 53 -> 15;
            case 54 -> 26;
            case 55 -> 8;
            case 56 -> 35;
            case 57 -> 41;
            case 58 -> 22;
            case 59 -> 60;
            case 60 -> 39;
            case 61 -> 11;
            case 62 -> 33;
            default -> 23;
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
        ToggleableFeatureCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_65() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "{\u000b/o_\u0019g\u0011-3E\rw\u0012f\"B\u001eqW!/Y\tf\u001f)\"H\u001f:0\u001c.J\u000bx\u001c)#A\t";
        objectArray[1] = Void.TYPE;
        ToggleableFeatureCommand.listOfString_2[1] = "java/lang/Void";
        objectArray[2] = "|k$\u0002\u0012:`q&^\b.prmO\f&vw7\u0002\u0001?z7%I\u0001;fk&\u0002\u0003 ~t\"B\u0004aPv.A\u0001!w";
        objectArray[3] = "QQ8++0Z^)dV(IY -";
        objectArray[4] = "vw\u0015tL9jm\u0017(V-zn\\9Q>|+\u001b4J)kc\u00139[?7L<;S)}";
        objectArray[5] = "0i\u000be,m,s\t96y<pB(2q:u\u0018e?h65\n.?l*i\te=w2v\r%:6\u000bt\u000b,2}>y\u0000.\u0018}>o\u00199;[0v\u0001*0|";
        objectArray[6] = "98\u00137\u001d+98\u0004k\u0011$#s\u0004u\u00111$\u0002V,A";
        objectArray[7] = "\u0018\u001a[\u001dm7\u0004\u0000YAw#\u0014\u0003\u0012Ps+\u0012\u0006H\u001d~2\u001eFZV~6\u0002\u001aY\u001d|-\u001a\u0005]]{l1\r]Gj0\u0012+S^r#\u0019\f";
        objectArray[8] = "\u0012%pLO}\u000e?r\u0010Ui\u001e<9\u0001Rz\u0018yq\u0007\\|\b%rLtN\u00186c\u0017Om>8y\u0004To\b%v\u0000Qm";
        objectArray[9] = Boolean.TYPE;
        ToggleableFeatureCommand.listOfString_2[9] = "java/lang/Boolean";
        objectArray[10] = "4\u0011A v\u0012?\u001ePo\u0017\u001c4\u0015T5";
        objectArray[11] = ")c+},4~|os\u0012\"\u0012\"-hh0+r4kcN.f$clw~\u007f'h\u0012";
        objectArray[12] = "s\u000ekMbJwD0\u0013\u0001I\"\u0000D\u001ahZ2\u0006gw<A*A:\u000eg_ \u0015\n";
        objectArray[13] = "Q>w+\\v\u000e7-OY}Q;u\"%#\u0006o) H$G2sO";
        objectArray[14] = "E2\u001e\u0001o\u001f\u001a;Dew\bv?\u0017\nr\u001eFXF\u001f*\t@?B\u0019l\u0016*";
        objectArray[15] = "\u0014|\u0004I=`AeFTZ\u04da-=\u001cV<eB<\u0007@8\u0019";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "7g'e\u001c'tfdg!s`g\u00193Dq\r!:#G`b !5C\u001c";
    }

    private static Class calcClass_65(long l, long l2) {
        Class<?> clazz = null;
        int n = ToggleableFeatureCommand.calcInt_65(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ToggleableFeatureCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_195(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_196(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_197(long l, long l2) {
        int n = ToggleableFeatureCommand.calcInt_65(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ToggleableFeatureCommand.calcClass_65(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ToggleableFeatureCommand.calcClass_65(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ToggleableFeatureCommand.calcField_195(clazz3, string2, clazz2)) != null) {
                    ToggleableFeatureCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ToggleableFeatureCommand.calcField_196(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ToggleableFeatureCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ToggleableFeatureCommand.calcClass_65(761213369401898L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_195(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_196(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_197(long l, long l2) {
        int n = ToggleableFeatureCommand.calcInt_65(l, l2);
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
                clazz3 = ToggleableFeatureCommand.calcClass_65(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ToggleableFeatureCommand.calcClass_65(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ToggleableFeatureCommand.calcMethod_195(clazz, string, clazz2, n2, classArray2)) != null) {
                        ToggleableFeatureCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ToggleableFeatureCommand.calcClass_65(761213369401898L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ToggleableFeatureCommand.calcMethod_196(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ToggleableFeatureCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ToggleableFeatureCommand.calcClass_65(761213369401898L, 0L);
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

    private static MethodHandle calcMethodHandle_65(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f6' || c == 'y' || c == '\u00d8' || c == '\u00f8') {
                field = ToggleableFeatureCommand.calcField_197(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'y' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d8' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ToggleableFeatureCommand.calcMethod_197(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_72(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ToggleableFeatureCommand.calcMethodHandle_65(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_72(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ToggleableFeatureCommand.class, "calcObject_71", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ToggleableFeatureCommand.class, "calcObject_72", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

