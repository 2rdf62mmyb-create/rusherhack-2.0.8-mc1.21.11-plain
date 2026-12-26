/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.player;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.world.phys.Vec3;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public class EventMove
extends EventCancellable {
    private double doubleValue;
    private double doubleValue_1;
    private double doubleValue_2;
    private static String string;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public double getX() {
        long l = longValue ^ 0x2A83B514835EL;
        return this.doubleValue;
    }

    public void setY(double d) {
        long l = longValue ^ 0xCE4E88BD2B9L;
        this.doubleValue_2 = d;
    }

    public Vec3 getMotion() {
        long l = longValue ^ 0x57BF6BC3A9C0L;
        return new Vec3(this.doubleValue, this.doubleValue_2, this.doubleValue_1);
    }

    public void setX(double d) {
        long l = longValue ^ 0x8B70568EB30L;
        this.doubleValue = d;
    }

    public void setMotion(Vec3 object) {
        long l = longValue ^ 0x76F49D5BFCA0L;
        EventMove eventMove = eventMove2;
        EventMove eventMove2 = object;
        object = eventMove;
        ((EventMove)object).setMotion(((Vec3)eventMove2).x, ((Vec3)eventMove2).y, ((Vec3)eventMove2).z);
    }

    public EventMove(Vec3 object) {
        long l = longValue ^ 0x735F2DFEE426L;
        EventMove eventMove = eventMove2;
        EventMove eventMove2 = object;
        Object object2 = object = eventMove;
        ((EventMove)object2).setMotion((Vec3)eventMove2);
    }

    public double getZ() {
        long l = longValue ^ 0x3464F6DF73E3L;
        return this.doubleValue_1;
    }

    public void setMotion(double d, double d2, double d3) {
        long l = longValue ^ 0x549CC4684EEL;
        EventMove eventMove = this;
        this.doubleValue = d;
        eventMove.doubleValue_2 = d2;
        eventMove.doubleValue_1 = d3;
    }

    public void setZ(double d) {
        long l = longValue ^ 0x5D4CF4CB2D0L;
        this.doubleValue_1 = d;
    }

    public double getY() {
        long l = longValue ^ 0x6A68B4CFFC74L;
        return this.doubleValue_2;
    }

    @Override
    public Stage getPreferredStage() {
        long l = longValue ^ 0x70EEB936E69AL;
        return Stage.PRE;
    }

    public static void setString(String string) {
        EventMove.string = string;
    }

    public static String getString() {
        return string;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-7796426314507117248L, 5397681329688782805L, MethodHandles.lookup().lookupClass()).calcLong_10(225666044015854L);
        long l = longValue ^ 0x54D4F746649FL;
        listOfObject = new Object[18];
        listOfString = new String[18];
        EventMove.doVoid_39();
        if (EventMove.getString() != null) {
            EventMove.setString("LDlXFb");
        }
    }

    private static int calcInt_39(long l, long l2) {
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
            case 0 -> 12;
            case 1 -> 38;
            case 2 -> 52;
            case 3 -> 37;
            case 4 -> 42;
            case 5 -> 14;
            case 6 -> 6;
            case 7 -> 40;
            case 8 -> 59;
            case 9 -> 54;
            case 10 -> 44;
            case 11 -> 2;
            case 12 -> 34;
            case 13 -> 60;
            case 14 -> 48;
            case 15 -> 33;
            case 16 -> 63;
            case 17 -> 62;
            case 18 -> 31;
            case 19 -> 0;
            case 20 -> 36;
            case 21 -> 58;
            case 22 -> 46;
            case 23 -> 23;
            case 24 -> 55;
            case 25 -> 29;
            case 26 -> 1;
            case 27 -> 61;
            case 28 -> 4;
            case 29 -> 53;
            case 30 -> 26;
            case 31 -> 43;
            case 32 -> 32;
            case 33 -> 28;
            case 34 -> 27;
            case 35 -> 19;
            case 36 -> 24;
            case 37 -> 5;
            case 38 -> 57;
            case 39 -> 50;
            case 40 -> 11;
            case 41 -> 15;
            case 42 -> 35;
            case 43 -> 17;
            case 44 -> 13;
            case 45 -> 30;
            case 46 -> 16;
            case 47 -> 45;
            case 48 -> 8;
            case 49 -> 49;
            case 50 -> 21;
            case 51 -> 7;
            case 52 -> 10;
            case 53 -> 22;
            case 54 -> 18;
            case 55 -> 41;
            case 56 -> 39;
            case 57 -> 25;
            case 58 -> 47;
            case 59 -> 51;
            case 60 -> 3;
            case 61 -> 56;
            case 62 -> 9;
            default -> 20;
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
        EventMove.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_39() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "@+\"fXr\\1 :BfL2k+FnJ71fKwFw >Oi[*k8FfV<7foqJ71\u0005EqJ";
        objectArray[1] = Double.TYPE;
        EventMove.listOfString[1] = "java/lang/Double";
        objectArray[2] = "tG\u0005g+[tG\u0012;'Tn\f\u0012%'Ai}C}u";
        objectArray[3] = Void.TYPE;
        EventMove.listOfString[3] = "java/lang/Void";
        objectArray[4] = "\u0000[]\u0013\u0001#\u000bTL\\|;\u0018SE\u0015";
        objectArray[5] = "b\u00107#M9~\n5\u007fW-n\t~nP>hL5{Z\"yL#y^+hL\u0003y^+h";
        objectArray[6] = "\u001cy'O{'\u0017v6\u0000\u001a)\u001c}2Z";
        objectArray[7] = "\u0015s?PK}\f :\"\u02bfDEp&\u001f\u001c#\u00060=\u0013";
        objectArray[8] = "KHg\u0018`$R\u001bbj\u0159\u001d\u001bK~W7zX\u000be[";
        objectArray[9] = "{Kr\u0007)W8T8BOR#[&V\u0018\u0005y\u000bx:v\u00072\u000by]5G)\u0007";
        objectArray[10] = "|<\u001b\u0018>\u0013:4\r\u0006Q'\u001d\u0000aY \u0005=\"\r\u001f(\u0013#";
        objectArray[11] = "Yw\"/wj@$']\u00ceS\u000b#;1t*V06b\u001b";
        objectArray[12] = "\u000f\u0018o;>XL\u0007%~X]W\b;j\u000f\n\rXf\u0006a\bFXda\"H]T";
        objectArray[13] = "J(L]\u001d`S{I/;Y\u001a+U\u0012J>YkN\u001e";
        objectArray[14] = ",\\|\u001b?'5\u000fyi#\u001e~\be\u0005<g#\u001bhVS$ _~\u0007i/:\nmi";
        objectArray[15] = "B\u0018S\fy{\u0001\u0007\u0019I\u001f~\u001a\b\u0007]H)@X[1&+\u000bXXVek\u0010T";
        objectArray[16] = "B3\u0017\tg\u0005[`\u0012{pQWN\u0019\u0007j[M\u000bG@{\u0001\u0010l\u0004\u0000`\r+2E\u000b6\u0007Lq\u0005\u0010:<\u00120\u000eF0[Qp\u0015J\u000b\u0006N0\u0015\u00151\rTe\u0006{";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "\\S\u0011.KUE\u0000\u0014\\\\\u0001I.\u001f F\u000bSkA!\u0017QS\u0000\u0002>]\u00145Q\u001dgL\u0002\u000fZ\u00072_l";
    }

    private static Class calcClass_39(long l, long l2) {
        Class<?> clazz = null;
        int n = EventMove.calcInt_39(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventMove.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_117(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_118(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_119(long l, long l2) {
        int n = EventMove.calcInt_39(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventMove.calcClass_39(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventMove.calcClass_39(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventMove.calcField_117(clazz3, string2, clazz2)) != null) {
                    EventMove.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventMove.calcField_118(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventMove.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventMove.calcClass_39(480088994036201L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_117(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_118(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_119(long l, long l2) {
        int n = EventMove.calcInt_39(l, l2);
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
                clazz3 = EventMove.calcClass_39(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventMove.calcClass_39(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventMove.calcMethod_117(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventMove.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventMove.calcClass_39(480088994036201L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventMove.calcMethod_118(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventMove.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventMove.calcClass_39(480088994036201L, 0L);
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

    private static MethodHandle calcMethodHandle_39(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'H' || c == 'P' || c == '\u00e3' || c == '\u00d6') {
                field = EventMove.calcField_119(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'P' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventMove.calcMethod_119(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_44(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventMove.calcMethodHandle_39(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_44(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventMove.class, "calcObject_44", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

