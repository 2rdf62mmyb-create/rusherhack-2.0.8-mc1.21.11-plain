/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.local.LocalAccess;

public interface INotificationManager
extends ILog {
    public static final long longValue = VectorUtil.calcUtil3_2(8931104712752490452L, 3261987110566991864L, MethodHandles.lookup().lookupClass()).calcLong_10(150156672917467L);
    public static final Object[] listOfObject = new Object[34];
    public static final String[] listOfString = new String[34];

    default public void send(NotificationType notificationType, String string, String object) {
        long l = longValue ^ 0x570CDA882CBCL;
        INotificationManager iNotificationManager = object2;
        Object object2 = object;
        object = iNotificationManager;
        NotificationType notificationType2 = notificationType;
        object.send(notificationType2, string, (String)object2, notificationType2.getTypeID());
    }

    default public void send(NotificationType notificationType, Component class_25612, int n) {
        long l = longValue ^ 0x5C3F3EE6E232L;
        int n2 = n;
        INotificationManager iNotificationManager = this;
        iNotificationManager.send(notificationType, "", class_25612, n2);
    }

    @Override
    default public void debug(String object) {
        long l = longValue ^ 0x288C023AF041L;
        INotificationManager iNotificationManager = object2;
        Object object2 = object;
        object = iNotificationManager;
        object.send(NotificationType.DEBUG, (String)object2);
    }

    default public void chat(String string, Style object) {
        long l = longValue ^ 0x7A2467A65F8FL;
        INotificationManager iNotificationManager = iNotificationManager2;
        INotificationManager iNotificationManager2 = object;
        object = iNotificationManager;
        object.chat((Component)Component.method_43470((String)string).method_27696((Style)iNotificationManager2));
    }

    default public void chat(String object) {
        long l = longValue ^ 0x41F84FAEC661L;
        INotificationManager iNotificationManager = object2;
        Object object2 = object;
        object = iNotificationManager;
        object.chat((String)object2, Style.EMPTY);
    }

    default public void chat(Component class_25612) {
        int n;
        long l = longValue ^ 0x30EE0AF1E9EL;
        INotificationManager iNotificationManager = this;
        int n2 = n = RusherHackAPI.colors().primaryColor().getRealValue().getRGB();
        iNotificationManager.chat(class_25612, n2, Style.EMPTY.method_36139(n2), 3 ^ 3);
    }

    default public void send(NotificationType notificationType, String object) {
        long l = longValue ^ 0x651191AB874DL;
        INotificationManager iNotificationManager = object2;
        Object object2 = object;
        object = iNotificationManager;
        object.send(notificationType, "", (String)object2);
    }

    @Override
    default public void error(String object) {
        long l = longValue ^ 0xBE4302A2E63L;
        INotificationManager iNotificationManager = object2;
        Object object2 = object;
        object = iNotificationManager;
        object.send(NotificationType.ERROR, (String)object2);
    }

    @Override
    default public void info(String object) {
        long l = longValue ^ 0x6E194FA00EE3L;
        INotificationManager iNotificationManager = object2;
        Object object2 = object;
        object = iNotificationManager;
        object.send(NotificationType.INFO, (String)object2);
    }

    default public void send(NotificationType notificationType, Component object) {
        long l = longValue ^ 0x2E4C613BC0D9L;
        INotificationManager iNotificationManager = iNotificationManager2;
        INotificationManager iNotificationManager2 = object;
        object = iNotificationManager;
        object.send(notificationType, "", (Component)iNotificationManager2);
    }

    public boolean shouldNotifyModuleToggles();

    default public void send(NotificationType notificationType, String string, int n) {
        long l = longValue ^ 0x4AC31547A253L;
        int n2 = n;
        INotificationManager iNotificationManager = this;
        iNotificationManager.send(notificationType, "", string, n2);
    }

    @Override
    default public void warn(String object) {
        long l = longValue ^ 0x39C729916EECL;
        INotificationManager iNotificationManager = object2;
        Object object2 = object;
        object = iNotificationManager;
        object.send(NotificationType.WARNING, (String)object2);
    }

    public void send(NotificationType var1, String var2, Component var3, int var4);

    public void chat(Component var1, int var2, Style var3, int var4);

    default public void send(NotificationType notificationType, String string, Component object) {
        long l = longValue ^ 0x5B3EF13B52EL;
        INotificationManager iNotificationManager = iNotificationManager2;
        INotificationManager iNotificationManager2 = object;
        object = iNotificationManager;
        NotificationType notificationType2 = notificationType;
        object.send(notificationType2, string, (Component)iNotificationManager2, notificationType2.getTypeID());
    }

    default public void send(NotificationType notificationType, String string, String string2, int n) {
        long l = longValue ^ 0x4B0631110A68L;
        int n2 = n;
        INotificationManager iNotificationManager = this;
        iNotificationManager.send(notificationType, string, (Component)Component.method_43470((String)string2), n2);
    }

    static {
        INotificationManager.doVoid_124();
    }

    private static int calcInt_130(long l, long l2) {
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
            case 0 -> 23;
            case 1 -> 30;
            case 2 -> 54;
            case 3 -> 13;
            case 4 -> 12;
            case 5 -> 43;
            case 6 -> 60;
            case 7 -> 31;
            case 8 -> 29;
            case 9 -> 40;
            case 10 -> 35;
            case 11 -> 27;
            case 12 -> 26;
            case 13 -> 57;
            case 14 -> 63;
            case 15 -> 8;
            case 16 -> 36;
            case 17 -> 52;
            case 18 -> 56;
            case 19 -> 28;
            case 20 -> 45;
            case 21 -> 0;
            case 22 -> 7;
            case 23 -> 37;
            case 24 -> 20;
            case 25 -> 10;
            case 26 -> 18;
            case 27 -> 48;
            case 28 -> 21;
            case 29 -> 49;
            case 30 -> 6;
            case 31 -> 11;
            case 32 -> 61;
            case 33 -> 2;
            case 34 -> 16;
            case 35 -> 33;
            case 36 -> 47;
            case 37 -> 5;
            case 38 -> 44;
            case 39 -> 51;
            case 40 -> 50;
            case 41 -> 15;
            case 42 -> 46;
            case 43 -> 22;
            case 44 -> 55;
            case 45 -> 14;
            case 46 -> 38;
            case 47 -> 3;
            case 48 -> 39;
            case 49 -> 53;
            case 50 -> 59;
            case 51 -> 32;
            case 52 -> 9;
            case 53 -> 41;
            case 54 -> 4;
            case 55 -> 24;
            case 56 -> 25;
            case 57 -> 1;
            case 58 -> 62;
            case 59 -> 58;
            case 60 -> 34;
            case 61 -> 42;
            case 62 -> 19;
            default -> 17;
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
        INotificationManager.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_124() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "s$:5:^o>8i J\u007f=sx$By8)5)[ux.b;_y;sR\u0006Dh?;r+Jh?2u\u0005Jr7:~:";
        objectArray[1] = "S^Ko4ZXQZ IBKVSi";
        objectArray[2] = "ZspaQnZsg=]a@8g#]tGI6z\u00044";
        objectArray[3] = Void.TYPE;
        INotificationManager.listOfString[3] = "java/lang/Void";
        objectArray[4] = "3gT1nb/}Vmtv?~\u001d|se9;]ph~:|P~h~3{\u001dQsc5sZ|}c5z]Keg9";
        objectArray[5] = Integer.TYPE;
        INotificationManager.listOfString[5] = "java/lang/Integer";
        objectArray[6] = "/^dF>?/^s\u001a205\u0015s\u00042%2d\"]eg";
        objectArray[7] = "\"\u0001+n\r+\"\u0001<2\u0001$8J<,\u00011?;jrUr";
        objectArray[8] = "x\u001cC\u0013#Me\t\u001b1b@}\u000f";
        objectArray[9] = "\u0017,!\u0011W7\u000b6#MM#\u001b5h\\I+\u001d02\u0011D2\u0011p5FV6\u001d3h|J.\u0017,5";
        objectArray[10] = "\u0015S{p;*\tIy,!>\u0019J2=%6\u001fOhp(/\u0013\u000fo;=+\u0013O{p\n0\u0016Nn\r,+\u000eHr9";
        objectArray[11] = ".yV\u0000\u0001G2cT\\\u001bS\"`\u001fM\u001f[$eE\u0000\u0012B(%c[\u0000Z$yyO\u0010Y\u0000[x";
        objectArray[12] = "-fx6pi&iiy\u0011g-bm#";
        objectArray[13] = "\u001cXoj*%\u0010\u001fx\u0005.}\u0013X\u001e9u$\u0018\u0015a}?q\u0019$\"=*d\u0007\u001f\"9#\u007fz\u001d|a?dDX.f\"\u001dF\u001cq|8&F\u0018xgE'\u001a^te*}B\u0014&\u0005";
        objectArray[14] = "\u0018iR4K+D?\u00011%\u001fy\\y\t%iLjY=\\5\u001a9\\";
        objectArray[15] = "Xe|\n&<\u001d7{\u0017_g\f{x\u00173UZ9!Kn\u0002]?w\t\"9];~\u0012_;\u0003cb\ta~Qd\u007fp";
        objectArray[16] = "\r\b\u001f\u000fK\u0019\u0001O\b`OA\u0002\bnYNC\bM\t\n\\\u001f\btW\u0002@[\u0012J\u0012PGFkN\u000e\u001aNA\u0004\u0014VP\u001c!";
        objectArray[17] = "B\\]!G[\u001e\n\u000e$)M\u0014Om7QO8\u007f1z\u0011M\u0000N\nz\u0015D\u001b3";
        objectArray[18] = "\b=5_\u0003\u0011\u0004z\"0\u0017D\b-D\u000b\u0003E\t/=WU\u0016\fA}Z\u000eJW&.HRJn}t\t\u000e\u0018\u00119>\\\u000f)Ry+I\u0011\u0012R}\"Rl\u0013\u000e;.P\u0003IVq|0";
        objectArray[19] = "B4A\u001e%\u0013\u00189\u001b\u0015HC\u0012.y+\u0002,CjL\u001d5\u0017CnE\u0006H";
        objectArray[20] = "f=~je\u000f5=3d\u0001\u0011\"%'d{\u0018\u0013#&j{ig{sac\u0002: +o\u0001";
        objectArray[21] = "n)-Nt??!=K\n,9$0WqG`9kJn!39&D\n";
        objectArray[22] = ">@R8R/x\u000f\u000e=juoC\f0\u0006G8\u0000RfT\u0010;]\b-\u0013.~\u000f\u000f0j,}\u0001\u0003oUj2]\u0006W";
        objectArray[23] = "Qk\fch\u0012],\u001b\f|GQ{}7hFPy\u0004k>\u0015U\u0017DfeI\u000ep\u0017t9I7.\u0017nd\u0013P}\u00052d*\rw\u0007fgEW/M4\u0007";
        objectArray[24] = "g\u0014\u0006p}\u0004#^SqL\u001e6X_u ,g\u001f\u0003-t{bN]qu\u001c1\\\u0001qLG$\u001aP*s\u0001kFU\u0012";
        objectArray[25] = "vZ3q0)*\f`t^\u001c\u0000\u007f\u0002Y^k\"Y8x'7t\n=";
        objectArray[26] = "\u0006'K:v}[|\u00134\u0014yTd ;}rgq\u001e+y\u0016\u0004~\u0018,y)^sB'\u0014";
        objectArray[27] = ":\t$GD\u00176N3(PB:\u0019U\u0013DC;\u001b,O\u0012\u0010>ulBILe\u0012?P\u0015L\\O5RAO3\u0015m\u0018\u0013/";
        objectArray[28] = "2n%\u00174+n8v\u0012Z\r@[\u000f1\u001c\u001d\t:&\u001c=<pfpO8";
        objectArray[29] = "Iu\u000b*&~\u0015#X/HF4T Msh\u001e}\t4/>Mx";
        objectArray[30] = "\u0010M\u001a^_BU\u001f\u001dC&\u0012HB\u001aHqF\u0015\u0014@\u001c&EKK\u0004]\u0018\u0000\u0019L\u0019";
        objectArray[31] = "\u0003\u007f\u0007l\u001a-\u000f8\u0010\u0003\u000ex\u0003ov8\u001ay\u0002m\u000fdL*\u0007\u0003Oi\u0017v\\d\u001c{Kve:\u001ca\u0016,\u0002i\u000e=\u0016\u0015Y;\u0019z\b.Y?\u0010au/\u0005y\u001cc\u001au]3N\u0003";
        objectArray[32] = "HL|\r\u001b-D\u000bkb\u000fxH\\\rY\u001byI^t\u0005M*L04\b\u0016v\u0017Wg\u001aJv.\f=[\u0016$QHw\u000e\u0017\u0015\u0014Pw\b\u0014zN\b=Zt";
        Object[] objectArray2 = objectArray;
        objectArray[33] = "-X\u0003\u0001\u00121!\u001f\u0014n\u0016i\"XrRM0)\u0015\r\u0016\u0007e($H\u000e\u0007c+K\u0012VM1K";
    }

    private static Class calcClass_124(long l, long l2) {
        Class<?> clazz = null;
        int n = INotificationManager.calcInt_130(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            INotificationManager.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_372(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_373(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_374(long l, long l2) {
        int n = INotificationManager.calcInt_130(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = INotificationManager.calcClass_124(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = INotificationManager.calcClass_124(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = INotificationManager.calcField_372(clazz3, string2, clazz2)) != null) {
                    INotificationManager.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = INotificationManager.calcField_373(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        INotificationManager.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = INotificationManager.calcClass_124(847662878014108L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_372(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_373(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_374(long l, long l2) {
        int n = INotificationManager.calcInt_130(l, l2);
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
                clazz3 = INotificationManager.calcClass_124(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = INotificationManager.calcClass_124(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = INotificationManager.calcMethod_372(clazz, string, clazz2, n2, classArray2)) != null) {
                        INotificationManager.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = INotificationManager.calcClass_124(847662878014108L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = INotificationManager.calcMethod_373(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        INotificationManager.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = INotificationManager.calcClass_124(847662878014108L, 0L);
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

    private static MethodHandle calcMethodHandle_124(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'L' || c == 'b' || c == 'e' || c == 'H') {
                field = INotificationManager.calcField_374(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'L' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'b' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = INotificationManager.calcMethod_374(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_153(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = INotificationManager.calcMethodHandle_124(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_156(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(INotificationManager.class, "calcObject_153", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

