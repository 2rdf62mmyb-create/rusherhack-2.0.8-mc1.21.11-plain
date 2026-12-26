/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.IdentifierException;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.render.EventPayload;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventRenderFog
extends Event {
    private float floatValue;
    private float floatValue_1;
    private float floatValue_2;
    private float floatValue_3;
    private float floatValue_4;
    private float floatValue_5;
    private float floatValue_6;
    private float floatValue_7;
    private float floatValue_8;
    private float floatValue_9;
    private final FogRenderer.class_4596 class_758class_4596;
    private static final long longValue = VectorUtil.calcUtil3_2(8413097274806148480L, -4723598881331003125L, MethodHandles.lookup().lookupClass()).calcLong_10(99406353097443L);
    private static final Object[] listOfObject = new Object[25];
    private static final String[] listOfString = new String[25];

    public float getSkyEnd() {
        long l = longValue ^ 0x3E0DAE17D50DL;
        return this.floatValue_8;
    }

    public float getEnvironmentalStart() {
        long l = longValue ^ 0x3FBA6A739618L;
        return this.floatValue_5;
    }

    public float getRed() {
        long l = longValue ^ 0x40947BE453E3L;
        return this.floatValue_3;
    }

    public float getRenderDistanceStart() {
        long l = longValue ^ 0x71F26ADA2855L;
        return this.floatValue_9;
    }

    public float getFloat_4() {
        long l = longValue ^ 0x2C6987F2F4A7L;
        return this.floatValue_5;
    }

    public void setFloat(float f) {
        long l = longValue ^ 0x5022DECDCA7EL;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.floatValue_8 = f2;
    }

    public float getGreen() {
        long l = longValue ^ 0x56E4AD2E81EBL;
        return this.floatValue_2;
    }

    public float getAlpha() {
        long l = longValue ^ 0x4D1E5A0F07F1L;
        return this.floatValue_1;
    }

    public void setFloat_1(float f) {
        long l = longValue ^ 0x387E10E65B3CL;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.floatValue_1 = f2;
    }

    public void setFloat_2(float f) {
        long l = longValue ^ 0x1954678C1C72L;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.floatValue_3 = f2;
    }

    public FogRenderer.class_4596 getclass_758class_4596() {
        long l = longValue ^ 0x624940983417L;
        return this.class_758class_4596;
    }

    public void setFloat_3(float f) {
        long l = longValue ^ 0x10DA48101601L;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.floatValue_2 = f2;
    }

    public void setFloat_4(float f) {
        EventRenderFog eventRenderFog;
        long l = longValue ^ 0x11EFD3A5D3ACL;
        float f2 = f;
        EventRenderFog eventRenderFog2 = eventRenderFog = this;
        eventRenderFog.floatValue_6 = f2;
        eventRenderFog2.floatValue_8 = eventRenderFog.floatValue_4 = f2;
        eventRenderFog2.floatValue = f2;
    }

    public void setFloat_5(float f) {
        long l = longValue ^ 0x3D5E5392E720L;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.floatValue_6 = f2;
    }

    public float getRenderDistanceEnd() {
        long l = longValue ^ 0x29A8830DC189L;
        return this.floatValue_4;
    }

    public void setFloat_6(float f) {
        long l = longValue ^ 0x5F8BA1CFB3AL;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.floatValue_4 = f2;
    }

    public float getBlue() {
        long l = longValue ^ 0x15F89FD0E707L;
        return this.floatValue_7;
    }

    public float getFloat_5() {
        long l = longValue ^ 0x2336597B446FL;
        return this.floatValue_6;
    }

    public void setFloat_7(float f) {
        long l = longValue ^ 0x9EE4ED935B2L;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.floatValue_7 = f2;
    }

    public float getEnvironmentalEnd() {
        long l = longValue ^ 0x51B84BAD0BD6L;
        return this.floatValue_6;
    }

    public float getCloudEnd() {
        long l = longValue ^ 0x4A92CCD5670BL;
        return this.floatValue;
    }

    public EventRenderFog(FogRenderer.class_4596 class_45962, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        long l = longValue ^ 0xAC7F9374B55L;
        float f11 = f10;
        EventRenderFog eventRenderFog = this;
        String[] stringArray = EventPayload.getStringArray_5();
        EventRenderFog eventRenderFog2 = eventRenderFog;
        EventRenderFog eventRenderFog3 = eventRenderFog;
        EventRenderFog eventRenderFog4 = eventRenderFog;
        EventRenderFog eventRenderFog5 = eventRenderFog;
        EventRenderFog eventRenderFog6 = eventRenderFog;
        eventRenderFog.class_758class_4596 = class_45962;
        eventRenderFog6.floatValue_5 = f;
        eventRenderFog6.floatValue_6 = f2;
        eventRenderFog5.floatValue_9 = f3;
        eventRenderFog5.floatValue_4 = f4;
        eventRenderFog4.floatValue_8 = f5;
        eventRenderFog4.floatValue = f6;
        eventRenderFog3.floatValue_3 = f7;
        eventRenderFog3.floatValue_2 = f8;
        eventRenderFog2.floatValue_7 = f9;
        eventRenderFog2.floatValue_1 = f11;
        String[] stringArray2 = stringArray;
        if (stringArray2 == null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public void setFloat_8(float f) {
        long l = longValue ^ 0x184C36AA6E9DL;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.floatValue_9 = f2;
    }

    public void setFloat_9(float f) {
        long l = longValue ^ 0x113505D3D5E1L;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.floatValue = f2;
    }

    public void setFloat_10(float f) {
        long l = longValue ^ 0x488FE96DAC86L;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.floatValue_5 = f2;
    }

    public void setFloat_11(float f) {
        EventRenderFog eventRenderFog;
        long l = longValue ^ 0x3C3D0E15AAF7L;
        float f2 = f;
        EventRenderFog eventRenderFog2 = eventRenderFog = this;
        eventRenderFog2.floatValue_5 = f2;
        eventRenderFog2.floatValue_9 = f2;
    }

    static {
        EventRenderFog.doVoid_228();
    }

    private static IdentifierException calcclass_151_127(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_247(long l, long l2) {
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
            case 0 -> 35;
            case 1 -> 7;
            case 2 -> 40;
            case 3 -> 18;
            case 4 -> 50;
            case 5 -> 5;
            case 6 -> 63;
            case 7 -> 43;
            case 8 -> 47;
            case 9 -> 45;
            case 10 -> 60;
            case 11 -> 34;
            case 12 -> 61;
            case 13 -> 58;
            case 14 -> 26;
            case 15 -> 4;
            case 16 -> 48;
            case 17 -> 21;
            case 18 -> 0;
            case 19 -> 62;
            case 20 -> 51;
            case 21 -> 28;
            case 22 -> 44;
            case 23 -> 52;
            case 24 -> 13;
            case 25 -> 39;
            case 26 -> 53;
            case 27 -> 32;
            case 28 -> 57;
            case 29 -> 9;
            case 30 -> 38;
            case 31 -> 42;
            case 32 -> 31;
            case 33 -> 15;
            case 34 -> 10;
            case 35 -> 54;
            case 36 -> 12;
            case 37 -> 27;
            case 38 -> 59;
            case 39 -> 33;
            case 40 -> 25;
            case 41 -> 29;
            case 42 -> 37;
            case 43 -> 8;
            case 44 -> 23;
            case 45 -> 19;
            case 46 -> 11;
            case 47 -> 46;
            case 48 -> 14;
            case 49 -> 56;
            case 50 -> 1;
            case 51 -> 17;
            case 52 -> 49;
            case 53 -> 6;
            case 54 -> 30;
            case 55 -> 55;
            case 56 -> 2;
            case 57 -> 20;
            case 58 -> 24;
            case 59 -> 22;
            case 60 -> 16;
            case 61 -> 3;
            case 62 -> 36;
            default -> 41;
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
        EventRenderFog.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_228() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "5{\u001a`Zx)a\u0018<@l9bS-Dd?g\t`A`*eS+^h4}\u000e`Ol7lS<Mc>l\u000f`m{?g\t\u001cMc>l\u000f\bGj";
        objectArray[1] = Float.TYPE;
        EventRenderFog.listOfString[1] = "java/lang/Float";
        objectArray[2] = ")vw\"\u001d\u0014)v`~\u0011\u001b3=``\u0011\u000e4L49HY$\u007fb\u007f\u0003\"s&::";
        objectArray[3] = "NbRX\u0002\u0013RxP\u0004\u0018\u0007B{\u001b\u0015\u001f\u0014D>F\u0013\u0004\u0012H~RX#\u0003Ud\\\u0018\u0017";
        objectArray[4] = Boolean.TYPE;
        EventRenderFog.listOfString[4] = "java/lang/Boolean";
        objectArray[5] = "\u001doqxGm\u001dof$Kb\u0007$f:Kw\u0000U4c\u001b";
        objectArray[6] = Void.TYPE;
        EventRenderFog.listOfString[6] = "java/lang/Void";
        objectArray[7] = "jM(TwLvW*\bmXfTa\u0019iP`Q;TlTuSa\u001fs\\kK<TbXhZa\b`WaZ=T\u0273";
        objectArray[8] = "aiW:\u001d\"\u0014I\\5\fmiQO2\u0005$\u0001";
        objectArray[9] = "<E(|\u000bU7J93j[<A=i";
        objectArray[10] = "\u00121Ss\u0015\u0000BaI\u0011\u022ez\u0012h\u001bo\t\u001dQ=\u0018h";
        objectArray[11] = "r/\r\u000bvv\"\u007f\u0017i\u03c1\fr!\u001c\u0016#<z>\u0001U";
        objectArray[12] = "[xn\\/f\u000b(t>\u02d5\u001c[!&@3{\u0018t%G";
        objectArray[13] = "\u0007!\\Zi\u0010\u0007{\rU\u0019\u03ba=x\fZy\u000bP;[Rxa";
        objectArray[14] = "wtN\fj\u0014'$Tn\u03e7nw-\u0006\u0010v\t4x\u0005\u0017";
        objectArray[15] = "]JvJbv\r\u001al(\u0463\f]\u0013>V~k\u001eF=Q";
        objectArray[16] = "\b]=*tCX\r'H\u02829\b\u0004u6h^KQv1";
        objectArray[17] = "EEP/x1\u0015\u0015JM\u0455KE\u001c\u00183d,\u0006I\u001b4";
        objectArray[18] = "`}~Z\u001fR0-d8\u011c(`$6F\u0003O#q5A";
        objectArray[19] = "\u0010@Cr\u001cp@\u0010Y\u0010\u01b2\n\u0010\u0019\u000bn\u0000mSL\bi";
        objectArray[20] = "V;l\u000ep?\u0006kvl\u00e9EVb$\u0012l\"\u00157'\u0015";
        objectArray[21] = "qcT\u000e\"\u0014!3Nl'nsfW\u001d!\u0011t?I\u0011NU,pT\u00031RunXl";
        objectArray[22] = "_v5\bi[\u000f&/j\u0422!_/}\u0014uF\u001cz~\u0013";
        objectArray[23] = "\u000fx;\rM{\u000f\"j\u0002=\u01ee5!k\r]`Xb<\u0005\\\n\twf@\u0001pUez\u0004=";
        Object[] objectArray2 = objectArray;
        objectArray[24] = "\u0006[XdhaFYZ#X\u00d6;\u0007J'2aIFY!7\u0002";
    }

    private static Class calcClass_218(long l, long l2) {
        Class<?> clazz = null;
        int n = EventRenderFog.calcInt_247(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventRenderFog.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_654(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_655(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_656(long l, long l2) {
        int n = EventRenderFog.calcInt_247(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRenderFog.calcClass_218(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRenderFog.calcClass_218(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRenderFog.calcField_654(clazz3, string2, clazz2)) != null) {
                    EventRenderFog.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRenderFog.calcField_655(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRenderFog.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRenderFog.calcClass_218(651243512147052L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_654(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_655(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_656(long l, long l2) {
        int n = EventRenderFog.calcInt_247(l, l2);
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
                clazz3 = EventRenderFog.calcClass_218(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRenderFog.calcClass_218(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRenderFog.calcMethod_654(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRenderFog.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRenderFog.calcClass_218(651243512147052L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRenderFog.calcMethod_655(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRenderFog.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRenderFog.calcClass_218(651243512147052L, 0L);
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

    private static MethodHandle calcMethodHandle_218(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'Q' || c == 'X' || c == '\u00e1' || c == '\u00e0') {
                field = EventRenderFog.calcField_656(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Q' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'X' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventRenderFog.calcMethod_656(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fe' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_273(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventRenderFog.calcMethodHandle_218(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_288(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventRenderFog.class, "calcObject_273", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

