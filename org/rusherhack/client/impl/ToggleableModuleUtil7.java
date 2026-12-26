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
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.BindSetting;
import org.rusherhack.client.impl.BindSettingUtil;
import org.rusherhack.client.impl.IPanelItemUtil;
import org.rusherhack.client.impl.IToggleableUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class ToggleableModuleUtil7
extends IToggleableUtil {
    private static final long longValue = VectorUtil.calcUtil3_2(2327216834330551104L, -4571074654200663450L, MethodHandles.lookup().lookupClass()).calcLong_10(270656806889271L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ToggleableModuleUtil7(PanelBase<?> panelBase, Module object) {
        block3: {
            Object object2;
            Object object3;
            long l;
            block2: {
                l = longValue ^ 0x2BC9E4A8B74FL;
                int n = BindSetting.getInt_85();
                ToggleableModuleUtil7 toggleableModuleUtil7 = object3;
                object3 = object;
                object = toggleableModuleUtil7;
                Object object4 = object3;
                object2 = object4;
                ((IToggleableUtil)object)(panelBase, (IFeature)object4);
                if (n != 0) break block2;
                if (!(object2 instanceof ToggleableModule)) break block3;
                object2 = object3;
            }
            object3 = (ToggleableModule)object2;
            Object object5 = object;
            Object object6 = object;
            long cfr_ignored_0 = 0x14A31FBC379311EDL ^ l;
            long cfr_ignored_1 = 0x3558AB2AAEC4AF3CL ^ l;
            ((PanelItemBase)object).addSubItem(new BindSettingUtil(panelBase, (IPanelItemUtil)object6, new BindSetting((ToggleableModuleUtil7)object6, "Bind", "Keybind to toggle this module", NullKey.INSTANCE, (ToggleableModule)object3)));
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[18];
        listOfString_2 = new String[18];
        ToggleableModuleUtil7.doVoid_1044();
        map = new HashMap(13);
        long l = longValue ^ 0x1AE892A4D9D5L;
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
        String string = "|7P\u000f\u00d0\u0085w= ^\u0081\u00f7\u00c0\u00ba\u00ce\u0088\u00dc\u0096\u0094\u00da\u00d3\u008d\u00cf\u009b\u009e!+J_\u00de\u00db\u009c\u009e\u0096\u0013\u00f2\u001bX\u00afO\u00003\u00a4\u00aa.\u00f8\u00ce\u001b+8\u0093\u0086\u00be\u00feoP\u0010\u00aa;\u00e5\u00ed\u00b2\u00fc\u00a8l^\u000f\u0094\u0001EC1v";
        int n2 = "|7P\u000f\u00d0\u0085w= ^\u0081\u00f7\u00c0\u00ba\u00ce\u0088\u00dc\u0096\u0094\u00da\u00d3\u008d\u00cf\u009b\u009e!+J_\u00de\u00db\u009c\u009e\u0096\u0013\u00f2\u001bX\u00afO\u00003\u00a4\u00aa.\u00f8\u00ce\u001b+8\u0093\u0086\u00be\u00feoP\u0010\u00aa;\u00e5\u00ed\u00b2\u00fc\u00a8l^\u000f\u0094\u0001EC1v".length();
        int n3 = 56;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ToggleableModuleUtil7.calcString_1060(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                ToggleableModuleUtil7.listOfString_2[2] = "java/lang/Void";
                ToggleableModuleUtil7.listOfString_2[6] = "java/lang/Integer";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_497(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1060(byte[] byArray) {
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

    private static String calcString_1061(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1A61;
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
            ToggleableModuleUtil7.listOfString_1[n2] = ToggleableModuleUtil7.calcString_1060(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1306(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ToggleableModuleUtil7.calcString_1061(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1492(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1301(long l, long l2) {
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
            case 0 -> 52;
            case 1 -> 35;
            case 2 -> 29;
            case 3 -> 5;
            case 4 -> 46;
            case 5 -> 12;
            case 6 -> 53;
            case 7 -> 34;
            case 8 -> 24;
            case 9 -> 31;
            case 10 -> 57;
            case 11 -> 21;
            case 12 -> 14;
            case 13 -> 13;
            case 14 -> 49;
            case 15 -> 4;
            case 16 -> 44;
            case 17 -> 58;
            case 18 -> 8;
            case 19 -> 48;
            case 20 -> 28;
            case 21 -> 10;
            case 22 -> 32;
            case 23 -> 60;
            case 24 -> 27;
            case 25 -> 45;
            case 26 -> 15;
            case 27 -> 36;
            case 28 -> 40;
            case 29 -> 16;
            case 30 -> 2;
            case 31 -> 26;
            case 32 -> 55;
            case 33 -> 62;
            case 34 -> 0;
            case 35 -> 47;
            case 36 -> 42;
            case 37 -> 54;
            case 38 -> 33;
            case 39 -> 51;
            case 40 -> 9;
            case 41 -> 22;
            case 42 -> 38;
            case 43 -> 6;
            case 44 -> 7;
            case 45 -> 37;
            case 46 -> 25;
            case 47 -> 18;
            case 48 -> 63;
            case 49 -> 11;
            case 50 -> 20;
            case 51 -> 43;
            case 52 -> 19;
            case 53 -> 3;
            case 54 -> 41;
            case 55 -> 61;
            case 56 -> 50;
            case 57 -> 17;
            case 58 -> 39;
            case 59 -> 59;
            case 60 -> 56;
            case 61 -> 23;
            case 62 -> 1;
            default -> 30;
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
        ToggleableModuleUtil7.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1044() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "z)#</jf3!`5~v0jq1vp50<<o|u1{sot5!~sOt5!~\u0014kp6\u0006s.z";
        objectArray[1] = "sq|+|\u0015ok~wf\u0001\u007fh5fb\tymo+o\u0010u-nl \u0010}m~i )Lbu`b)hfv";
        objectArray[2] = Void.TYPE;
        ToggleableModuleUtil7.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "\u0019\u0012c\u0000P\u0010\u0005\ba\\J\u0004\u0015\u000b*MM\u0017\u0013NfGL\u0001X\"m@F(\u0017\u000eeIG\u00174\u0001wK";
        objectArray[4] = "rMPlJJyBA#7RjEHj";
        objectArray[5] = "\u0016\u001c\n\u0000>3\n\u0006\b\\$'\u001a\u0005CM /\u001c\u0000\u0019\u0000%+\t\u0002C\u043f";
        objectArray[6] = Integer.TYPE;
        ToggleableModuleUtil7.listOfString_2[6] = "java/lang/Integer";
        objectArray[7] = "8QP~I,$KR\"S84H\u00193T+2\rU9U=yHR)\u0015\u0017\"O[\u001b^ ";
        objectArray[8] = ":\u0005I\u0010\u001ej&\u001fKL\u0004~6\u001c\u0000]\u0003m0YMQ\u0001r4\u0019J\u0010\tg6\u0012^J\u0005p;\u0004\u0000}\u0003r8\u0016@Z)g6\u0012^J\u0005p;";
        objectArray[9] = "t_'/\u0015ThE%s\u000f@xFnb\u000bH~C4/\u000eLkAn\u0530";
        objectArray[10] = "zk\u0016\u007f\f\u0004zk\u0001#\u0000\u000b` \u0001=\u0000\u001egQSdP";
        objectArray[11] = "G_T#\u001e^LPEl\u007fPG[A6";
        objectArray[12] = "\u0000uTKPtQp\u000bUn(:*\u001eS\u0002bDz_\u0012\t\u0004\u0000a\u0011A\bzP PJn";
        objectArray[13] = "T~9mh#]p1\u0010nv\b\u001a*zFf\t$W)=!Z*g(l#\u0002Ans8e\u001fx3i~gd";
        objectArray[14] = "_A\u0013\u00005_X\u0003\u0011\u001dL\u0286d\u0004\u0007\u001e*\f\u001b]\u0007\u0002q<";
        objectArray[15] = "\u0018A\u000b\u0010oy\u0014\b\u0002F^Bbh=3\u0018Hi3]\b4i\u0015IQA=?";
        objectArray[16] = "hwu2gEhpqs\\\u000bU/b20A+\u007f#s;'odm :Y?%,+\\";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "^\u0006\u0019w\u0016\u007f\rVM/t-`R\u001fx\t&\u0001\u0007[-\u0005D_RNk\u0016%\n\u0016\u001bgt";
    }

    private static Class calcClass_933(long l, long l2) {
        Class<?> clazz = null;
        int n = ToggleableModuleUtil7.calcInt_1301(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ToggleableModuleUtil7.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2799(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2800(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2801(long l, long l2) {
        int n = ToggleableModuleUtil7.calcInt_1301(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ToggleableModuleUtil7.calcClass_933(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ToggleableModuleUtil7.calcClass_933(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ToggleableModuleUtil7.calcField_2799(clazz3, string2, clazz2)) != null) {
                    ToggleableModuleUtil7.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ToggleableModuleUtil7.calcField_2800(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ToggleableModuleUtil7.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ToggleableModuleUtil7.calcClass_933(815790223057091L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2799(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2800(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2801(long l, long l2) {
        int n = ToggleableModuleUtil7.calcInt_1301(l, l2);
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
                clazz3 = ToggleableModuleUtil7.calcClass_933(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ToggleableModuleUtil7.calcClass_933(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ToggleableModuleUtil7.calcMethod_2799(clazz, string, clazz2, n2, classArray2)) != null) {
                        ToggleableModuleUtil7.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ToggleableModuleUtil7.calcClass_933(815790223057091L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ToggleableModuleUtil7.calcMethod_2800(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ToggleableModuleUtil7.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ToggleableModuleUtil7.calcClass_933(815790223057091L, 0L);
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

    private static MethodHandle calcMethodHandle_933(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 's' || c == '\u00c8' || c == 'k' || c == '\u00d8') {
                field = ToggleableModuleUtil7.calcField_2801(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 's' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'k' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ToggleableModuleUtil7.calcMethod_2801(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00b5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1307(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ToggleableModuleUtil7.calcMethodHandle_933(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1493(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ToggleableModuleUtil7.class, "calcObject_1306", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ToggleableModuleUtil7.class, "calcObject_1307", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

