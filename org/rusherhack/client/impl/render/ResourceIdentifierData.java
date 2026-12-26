/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.shaders.ShaderType;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.IdentifierException;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class ResourceIdentifierData
extends Record
implements IFeature {
    private final Resource Resource;
    private final Identifier Identifier;
    private final ShaderType shaderType;
    private final String string;
    private static String[] listOfString;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString_1;

    @Override
    public final boolean equals(Object object) {
        ResourceIdentifierData resourceIdentifierData = object2;
        Object object2 = object;
        object = resourceIdentifierData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ResourceIdentifierData.class, "\u0231;\u04c5;Y;\u04c4", "string", "Identifier", "Resource", "shaderType"}, object, object2);
    }

    @Override
    public String getDescription() {
        return "";
    }

    public String getString() {
        long l = longValue ^ 0x1D444A1A9CDEL;
        return this.string;
    }

    public Resource getclass_3298() {
        long l = longValue ^ 0x333600D619F7L;
        return this.Resource;
    }

    public ShaderType getShaderType() {
        long l = longValue ^ 0x7422D862624FL;
        return this.shaderType;
    }

    public Identifier getclass_2960() {
        long l = longValue ^ 0x1A14035AE4D3L;
        return this.Identifier;
    }

    @Override
    public String getName() {
        long l = longValue ^ 0x22FA02ED370EL;
        return this.string;
    }

    public ResourceIdentifierData(String string, Identifier class_29602, Resource class_32982, ShaderType object) {
        ResourceIdentifierData resourceIdentifierData = resourceIdentifierData2;
        ResourceIdentifierData resourceIdentifierData2 = object;
        Object object2 = object = resourceIdentifierData;
        Object object3 = object;
        object3.string = string;
        object3.Identifier = class_29602;
        object2.Resource = class_32982;
        object2.shaderType = resourceIdentifierData2;
    }

    @Override
    public String getDisplayName() {
        long l = longValue ^ 0x5E7416F7514EL;
        ResourceIdentifierData resourceIdentifierData = this;
        int n = resourceIdentifierData.string.indexOf("/");
        if (n != -1) {
            return resourceIdentifierData.string.substring(n + (3 & 5));
        }
        return IFeature.super.getDisplayName();
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ResourceIdentifierData.class, "\u0231;\u04c5;Y;\u04c4", "string", "Identifier", "Resource", "shaderType"}, this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ResourceIdentifierData.class, "\u0231;\u04c5;Y;\u04c4", "string", "Identifier", "Resource", "shaderType"}, this);
    }

    public static void setStringArray_7(String[] stringArray) {
        listOfString = stringArray;
    }

    public static String[] getStringArray_7() {
        return listOfString;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(8117431070379777000L, -367405742433015110L, MethodHandles.lookup().lookupClass()).calcLong_10(182435456277873L);
        long l = longValue ^ 0x6053647075B8L;
        listOfObject = new Object[22];
        listOfString_1 = new String[22];
        ResourceIdentifierData.doVoid_325();
        if (ResourceIdentifierData.getStringArray_7() != null) {
            ResourceIdentifierData.setStringArray_7(new String[2]);
        }
    }

    private static IdentifierException calcclass_151_152(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_339(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_1[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 24;
            case 1 -> 50;
            case 2 -> 48;
            case 3 -> 31;
            case 4 -> 19;
            case 5 -> 4;
            case 6 -> 60;
            case 7 -> 8;
            case 8 -> 11;
            case 9 -> 34;
            case 10 -> 6;
            case 11 -> 33;
            case 12 -> 49;
            case 13 -> 28;
            case 14 -> 51;
            case 15 -> 20;
            case 16 -> 43;
            case 17 -> 10;
            case 18 -> 13;
            case 19 -> 36;
            case 20 -> 55;
            case 21 -> 45;
            case 22 -> 44;
            case 23 -> 25;
            case 24 -> 14;
            case 25 -> 40;
            case 26 -> 38;
            case 27 -> 61;
            case 28 -> 30;
            case 29 -> 27;
            case 30 -> 12;
            case 31 -> 47;
            case 32 -> 17;
            case 33 -> 32;
            case 34 -> 41;
            case 35 -> 3;
            case 36 -> 59;
            case 37 -> 54;
            case 38 -> 57;
            case 39 -> 9;
            case 40 -> 35;
            case 41 -> 2;
            case 42 -> 58;
            case 43 -> 23;
            case 44 -> 26;
            case 45 -> 21;
            case 46 -> 1;
            case 47 -> 56;
            case 48 -> 53;
            case 49 -> 15;
            case 50 -> 37;
            case 51 -> 0;
            case 52 -> 46;
            case 53 -> 52;
            case 54 -> 5;
            case 55 -> 29;
            case 56 -> 42;
            case 57 -> 39;
            case 58 -> 62;
            case 59 -> 7;
            case 60 -> 63;
            case 61 -> 16;
            case 62 -> 18;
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
        ResourceIdentifierData.listOfString_1[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_325() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "f\nu\u007fU\u001cz\u0010w#O\bj\u0013<2K\u0000l\u0016f\u007fN\u0004y\u0014<#B\u0007m\u001d`\u007f\u03b8";
        objectArray[1] = "+UF(\b=+UQt\u000421\u001eQj\u0004'6o\u00033T";
        objectArray[2] = "B\u0010bD Y^\n`\u0018:MN\t+\t=^HLp\u001e;@^LS\u000f _D\rk";
        objectArray[3] = "\u00190=2A\u001f\u0012?,}<\u0007\u00018%4";
        objectArray[4] = Integer.TYPE;
        ResourceIdentifierData.listOfString_1[4] = "java/lang/Integer";
        objectArray[5] = "G\u0005;bq\fG\u0005,>}\u0003]N, }\u0016Z?|~%]";
        objectArray[6] = "_9=]t=*\u00196RerW\u0001%Ul;?";
        objectArray[7] = Void.TYPE;
        ResourceIdentifierData.listOfString_1[7] = "java/lang/Void";
        objectArray[8] = "H<B4KL=\u001cI;Z\u0003@\u0004Z<SJ(";
        objectArray[9] = "]M&\u001aja]M1FfnG\u00061Xf{@w`\r18";
        objectArray[10] = "\u0015N?+D\u007f\u001c@<b\u0007r\u001a@(`\u001atXR:dMu\u0004R|VAq\u0012D QP`\u0013";
        objectArray[11] = "U]?\u0012\u001c9^R.]}7UY*\u0007";
        objectArray[12] = ")W\n4gA1J\u001eJ_<rVK+i]#]H%";
        objectArray[13] = "+s\u00048\u0003j3n\u0010F\u04a7\u0017unG4Qk7)@|";
        objectArray[14] = "E+0\u001as\u0005]6$d\u04d6x\u001a$r\u001b'AA3r[";
        objectArray[15] = "WdU/HEOyAQ\u02358\t;B#L\u0000\nh\u00124!";
        objectArray[16] = "Dk(\u0003<O\\v<}<2\u001d0(\u0010$\f\u001c1,\u001cU\u000b\u0019p8\fk\n\u0018t4}";
        objectArray[17] = "c/G\u0014&\u0019+7U\u0017\u0016\u0000?:A^Q\u000fYlUE,Q!$MW/abnIQ/\u001a&(@E\u0016";
        objectArray[18] = "\u0002g\u0013n\u0000B\u001az\u0007\u0010\u018d?\\8\u0004b\u0004\u0007_kTui\u0003\u0013~\u001ch\u0005\u0004\u001a9\t\u0010";
        objectArray[19] = "aM<.m\u001fyP(P\u023db;R*j4\u001asJ8i";
        objectArray[20] = "fO%k\u001aS.W7h*P!\\5-PJ:YNj\u0012N#\u000f5.TG76t(A\u0011lN<0S\u0012\\";
        Object[] objectArray2 = objectArray;
        objectArray[21] = "M\u0012gP>'\u000e\u0012m\u000eNyw\u0012\u007f\u0006te\u000fZg\u0014wUMQmW~-\u0005I\u007fTN";
    }

    private static Class calcClass_293(long l, long l2) {
        Class<?> clazz = null;
        int n = ResourceIdentifierData.calcInt_339(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ResourceIdentifierData.listOfObject[n] = clazz = RenameBridge.forName(listOfString_1[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_879(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_880(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_881(long l, long l2) {
        int n = ResourceIdentifierData.calcInt_339(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_1[n];
            int n2 = string.indexOf(8);
            Class clazz = ResourceIdentifierData.calcClass_293(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResourceIdentifierData.calcClass_293(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResourceIdentifierData.calcField_879(clazz3, string2, clazz2)) != null) {
                    ResourceIdentifierData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResourceIdentifierData.calcField_880(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResourceIdentifierData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResourceIdentifierData.calcClass_293(802798541085658L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_879(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_880(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_881(long l, long l2) {
        int n = ResourceIdentifierData.calcInt_339(l, l2);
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
                String string2 = listOfString_1[n];
                int n3 = string2.indexOf(8);
                clazz3 = ResourceIdentifierData.calcClass_293(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResourceIdentifierData.calcClass_293(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResourceIdentifierData.calcMethod_879(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResourceIdentifierData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResourceIdentifierData.calcClass_293(802798541085658L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResourceIdentifierData.calcMethod_880(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResourceIdentifierData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResourceIdentifierData.calcClass_293(802798541085658L, 0L);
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

    private static MethodHandle calcMethodHandle_293(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'm' || c == '$' || c == 'r' || c == '\u00f1') {
                field = ResourceIdentifierData.calcField_881(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'm' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '$' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'r' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ResourceIdentifierData.calcMethod_881(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'f' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_361(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ResourceIdentifierData.calcMethodHandle_293(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_383(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ResourceIdentifierData.class, "calcObject_361", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

