/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.feature;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public interface IFeatureConfigurable
extends IFeature {
    public static final long longValue = VectorUtil.calcUtil3_2(-401454252058188402L, -2149578224359498132L, MethodHandles.lookup().lookupClass()).calcLong_10(104435032912248L);
    public static final String string;
    public static final Object[] listOfObject;
    public static final String[] listOfString;

    default public void registerSettings(Setting<?> ... settingArray) {
        int n;
        long l = longValue ^ 0x5CE8858915E1L;
        IFeatureConfigurable iFeatureConfigurable = this;
        int n2 = settingArray.length;
        int n3 = n = 2 & 5;
        while (n3 < n2) {
            Setting<?> setting = settingArray[n];
            iFeatureConfigurable.getSettings().add(setting);
            setting.setAttachedFeature(iFeatureConfigurable);
            n3 = ++n;
        }
    }

    public List<Setting<?>> getSettings();

    default public Setting<?> getSetting(String string) {
        long l = longValue ^ 0x4C68D4239143L;
        IFeatureConfigurable iFeatureConfigurable = iFeature;
        String[] stringArray = string.replace(":", ".").split(DispatchException.calcString_1200(IFeatureConfigurable.string));
        String string2 = stringArray[5 >> 3];
        Iterator<Setting<?>> iterator = iFeatureConfigurable.getSettings().iterator();
        int[] nArray = NullSetting.getIntArray_29();
        block0: while (true) {
            boolean bl = iterator.hasNext();
            block1: while (bl) {
                IFeature iFeature = iterator.next();
                String[] stringArray2 = iFeature.getAliases();
                int n = stringArray2.length;
                int n2 = 3 >> 2;
                block2: while (true) {
                    int n3;
                    int n4 = n3 = n2;
                    while (true) {
                        if (n4 >= n) continue block0;
                        n2 = stringArray2[n3].equalsIgnoreCase(string2) ? 1 : 0;
                        if (nArray == null) continue block2;
                        if (nArray == null) continue block1;
                        if (nArray == null) continue;
                        if (n2 != 0) {
                            if (stringArray.length > (3 & 5)) {
                                return ((Setting)iFeature).getSubSetting(string.substring(string2.length() + (3 & 5)));
                            }
                            return iFeature;
                        }
                        n4 = ++n3;
                    }
                    break;
                }
            }
            break;
        }
        return null;
    }

    @Override
    default public boolean reset() {
        boolean bl;
        block2: {
            long l = longValue ^ 0x54A40C1E860DL;
            int[] nArray = NullSetting.getIntArray_29();
            IFeatureConfigurable iFeatureConfigurable = this;
            Object object = this = iFeatureConfigurable.getSettings().iterator();
            while (object.hasNext()) {
                bl = ((Setting)this.next()).reset();
                if (nArray != null) {
                    object = this;
                    continue;
                }
                break block2;
            }
            bl = true;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[37];
        listOfString = new String[37];
        IFeatureConfigurable.doVoid_1178();
        long l = longValue ^ 0x2723B36C8AC5L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00d8\u0015\u00f1S;\u0081\u00a1\u00d2".getBytes("ISO-8859-1"));
                string = IFeatureConfigurable.calcString_1214(byArray3).intern();
                IFeatureConfigurable.listOfString[1] = "java/lang/Boolean";
                IFeatureConfigurable.listOfString[10] = "java/lang/Void";
                IFeatureConfigurable.listOfString[18] = "java/lang/Integer";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_565(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1214(byte[] byArray) {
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

    private static int calcInt_1469(long l, long l2) {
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
            case 0 -> 59;
            case 1 -> 3;
            case 2 -> 5;
            case 3 -> 51;
            case 4 -> 40;
            case 5 -> 6;
            case 6 -> 12;
            case 7 -> 61;
            case 8 -> 49;
            case 9 -> 20;
            case 10 -> 0;
            case 11 -> 52;
            case 12 -> 34;
            case 13 -> 29;
            case 14 -> 19;
            case 15 -> 26;
            case 16 -> 44;
            case 17 -> 8;
            case 18 -> 36;
            case 19 -> 25;
            case 20 -> 28;
            case 21 -> 50;
            case 22 -> 56;
            case 23 -> 27;
            case 24 -> 9;
            case 25 -> 24;
            case 26 -> 14;
            case 27 -> 54;
            case 28 -> 57;
            case 29 -> 4;
            case 30 -> 62;
            case 31 -> 37;
            case 32 -> 42;
            case 33 -> 30;
            case 34 -> 11;
            case 35 -> 55;
            case 36 -> 43;
            case 37 -> 60;
            case 38 -> 38;
            case 39 -> 48;
            case 40 -> 46;
            case 41 -> 31;
            case 42 -> 7;
            case 43 -> 53;
            case 44 -> 32;
            case 45 -> 17;
            case 46 -> 13;
            case 47 -> 10;
            case 48 -> 1;
            case 49 -> 2;
            case 50 -> 33;
            case 51 -> 21;
            case 52 -> 41;
            case 53 -> 16;
            case 54 -> 18;
            case 55 -> 58;
            case 56 -> 39;
            case 57 -> 45;
            case 58 -> 47;
            case 59 -> 15;
            case 60 -> 35;
            case 61 -> 63;
            case 62 -> 23;
            default -> 22;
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
        IFeatureConfigurable.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1178() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "/ez\u0011\u001a\u001a3\u007fxM\u0000\u000e#|3\\\u0007\u001d%9nZ\u001c\u001b)yz\u0011;\n4ctQ\u000f";
        objectArray[1] = Boolean.TYPE;
        IFeatureConfigurable.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "?I\u000e\u00181L!A\u0014WVM0Z\u0019\rpK";
        objectArray[3] = "%>M*a\b.1\\e\u0000\u0006%:X?";
        objectArray[4] = "z?B\u0017\u0017^d7XXuBc*";
        objectArray[5] = "qYi\u0012f\u0002mCkN|\u0016}@ _{\u0005{\u0005hYu\u0003kYk\u0012]1{JzIf\u0012]D`Z}\u0010kYo^x\u0012";
        objectArray[6] = "\u001e\u0005Fg\u0007N\u0002\u001fD;\u001dZ\u0012\u001c\u000f*\u001aI\u0014YR,\u0001O\u0018\u0019Fg;N\u001d\u001br,\u0001O\u0018\u0019F";
        objectArray[7] = "'o";
        objectArray[8] = "\u001e$]\u007f\u000e\n\u001e$J#\u0002\u0005\u0004oJ=\u0002\u0010\u0003\u001e\u0018dR";
        objectArray[9] = "\u000b,\u001d0\u0004>\u00176\u001fl\u001e*\u00075T}\u00199\u0001p\u001c{\u0017?\u0011,\u001f0?\r\u0001?\u000ek\u0004.";
        objectArray[10] = Void.TYPE;
        IFeatureConfigurable.listOfString[10] = "java/lang/Void";
        objectArray[11] = "{?jWJCg%h\u000bPWw&#\u001aWDqcx\rQZgc]\u0018QD";
        objectArray[12] = "Cy&1\u0014\\Hv7~iD[q>7";
        objectArray[13] = "\nP\"gm\\\u007fp)h|\u0013\u0002h:ouZj";
        objectArray[14] = "J<Z#L4V&X\u007fV F%\u0013nQ3@`^bS,D Y#[9F+MyW.K=\u0013IW2U/InV\u0004]-X}J(J ";
        objectArray[15] = "~B\u000ev\u000b?bX\f*\u0011+r[G;\u00168t\u001e\u00006\r/cV\b;\u001c9?y'9\u0014/u";
        objectArray[16] = "R\u0004\b\fEw'$\u0003\u0003T8Z<\u0010\u0004]q2";
        objectArray[17] = "PXs?\u0002k[Wbpoo[KV;]r_Wf;";
        objectArray[18] = Integer.TYPE;
        IFeatureConfigurable.listOfString[18] = "java/lang/Integer";
        objectArray[19] = "UK:>(RY\u001crkPFeK<5l\r\u000fA&(ijU\u0004,f7\u0000_\u001e1cP";
        objectArray[20] = "he&u}Sb\u007f;p\u001aB ~(5\u001a\t'uu.p\u0003=hpIp@( &1z\\#eI";
        objectArray[21] = "\u001fW#M +\u0000F!rj!\u0001a9\u000ex'\u001dE)<|%\u0001U?\u001f\u0011r\u001eY=B.,\u0001Y(r/<\u001bK>Bt7\u0013AE";
        objectArray[22] = "q#0b&917$z@m'=M8:k$lwh\u007fuqQ?n*}p,3c0\u0004";
        objectArray[23] = "B\u001aB\u000e?!]\u000b@1a+\\>Y[U+\\\u0019EWaF\u0010\u001aK\ri,\u001a\u0000V\b\u000e$_\u0003\u001b\u0000i;N\u0001$";
        objectArray[24] = "^TJNNcAEHq\u0005iGFPq\rhVR\u0017\f\u0001eL+";
        objectArray[25] = ",,?o3c&6\"jTde.97/Hs57)9Bu(=Sdvso79nlnjP!8ceh--5y\u001c";
        objectArray[26] = "5@C2jEbT\u000fkSXaN\u0001\niDcQ@09\u0001}\u0004}";
        objectArray[27] = ",\u001c\u0003,.\u0018mPOn\u0016\r\u001d]B8*FwWX%/!-\u0012RkqK'\bOn\u0016";
        objectArray[28] = "'dY\u0003\u000eE3kJ\u001cj\u001b#u|\u0002\u000b\u001d5dNf\u0000\r>3Z\u001e\n\u00115v5";
        objectArray[29] = "Ttc\u0012SL^n~\u00174\\\tshG_Kd`1E\u000fH\u0000rl\u0011\b&\u000f6g\u0015ZB\u001dk3\u00124\u0016\u001bd0I^\u001c\u0001y5.";
        objectArray[30] = "+!)|q#k5=d\u0017\u007fm>.ukykSmb)&((:ve\u007f\u0011";
        objectArray[31] = "i/^`3\u007fc5CeTq46^ 4\u001521J5$,6!P>T";
        objectArray[32] = "fd~0Zaez}$:u0iZ1Ff<sn': /ha:\u0007`;|y\\";
        objectArray[33] = "i?MW\u0000J>+\u0001\u000e9Q9:5\u0002IMP3\u001f\u0005@\n-?\u0012\u001f9";
        objectArray[34] = "W\nc6rA\u001bPy4\u0003\u011fkTlvi\t\u0019Y$6z1";
        objectArray[35] = "\u0001\u00010\u0017,v\u0002\u001f3\u0003Lc:NpA&d[\b\"\u0017}\r\u0004Ou\u0011%lB\u001d#JL";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "msE\u0019+\u0007giX\u001cL\u0016 fQY6\f;c*N-\u00164|\u0013J=\f?\f\u001aZ#Q:f\u0010@>T]";
    }

    private static Class calcClass_1059(long l, long l2) {
        Class<?> clazz = null;
        int n = IFeatureConfigurable.calcInt_1469(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IFeatureConfigurable.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3177(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3178(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3179(long l, long l2) {
        int n = IFeatureConfigurable.calcInt_1469(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = IFeatureConfigurable.calcClass_1059(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IFeatureConfigurable.calcClass_1059(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IFeatureConfigurable.calcField_3177(clazz3, string2, clazz2)) != null) {
                    IFeatureConfigurable.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IFeatureConfigurable.calcField_3178(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IFeatureConfigurable.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IFeatureConfigurable.calcClass_1059(280578842194682L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3177(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3178(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3179(long l, long l2) {
        int n = IFeatureConfigurable.calcInt_1469(l, l2);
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
                clazz3 = IFeatureConfigurable.calcClass_1059(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IFeatureConfigurable.calcClass_1059(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IFeatureConfigurable.calcMethod_3177(clazz, string, clazz2, n2, classArray2)) != null) {
                        IFeatureConfigurable.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IFeatureConfigurable.calcClass_1059(280578842194682L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IFeatureConfigurable.calcMethod_3178(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IFeatureConfigurable.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IFeatureConfigurable.calcClass_1059(280578842194682L, 0L);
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

    private static MethodHandle calcMethodHandle_1059(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'S' || c == '\u00d3' || c == 'x' || c == 'K') {
                field = IFeatureConfigurable.calcField_3179(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'S' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'x' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IFeatureConfigurable.calcMethod_3179(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1482(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IFeatureConfigurable.calcMethodHandle_1059(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1688(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IFeatureConfigurable.class, "calcObject_1482", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

