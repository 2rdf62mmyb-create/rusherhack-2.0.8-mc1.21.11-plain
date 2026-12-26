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
import net.minecraft.client.GuiMessage;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.util.FormattedCharSequence;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.render.EventPayload;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventGuiMessageLineGuiGraphics
extends EventCancellable {
    private final GuiMessage.class_7590 class_303class_7590;
    private final GuiGraphics GuiGraphics;
    private final int intValue;
    private final FormattedCharSequence FormattedCharSequence;
    private final ChatComponent.class_12233 class_338class_12233;
    private final int intValue_1;
    private final int intValue_2;
    private static final long longValue = VectorUtil.calcUtil3_2(1940255265506892980L, 9042317933660568973L, MethodHandles.lookup().lookupClass()).calcLong_10(260748253368565L);
    private static final Object[] listOfObject = new Object[25];
    private static final String[] listOfString = new String[25];

    public ChatComponent.class_12233 getclass_338class_12233() {
        long l = longValue ^ 0x57ED3B7B82B5L;
        return this.class_338class_12233;
    }

    public GuiGraphics getclass_332() {
        long l = longValue ^ 0x1E5F09A79B64L;
        return this.GuiGraphics;
    }

    public int getInt_22() {
        long l = longValue ^ 0x1AB720910BA3L;
        return this.intValue;
    }

    public int getInt_23() {
        long l = longValue ^ 0x6A76192B572DL;
        return this.intValue_1;
    }

    public EventGuiMessageLineGuiGraphics(ChatComponent.class_12233 class_122332, GuiGraphics class_3322, FormattedCharSequence class_54812, GuiMessage.class_7590 class_75902, int n, int n2, int n3) {
        block0: {
            long l = longValue ^ 0xFAB9E9A8F76L;
            int n4 = n3;
            EventGuiMessageLineGuiGraphics eventGuiMessageLineGuiGraphics = this;
            String[] stringArray = EventPayload.getStringArray_5();
            EventGuiMessageLineGuiGraphics eventGuiMessageLineGuiGraphics2 = eventGuiMessageLineGuiGraphics;
            EventGuiMessageLineGuiGraphics eventGuiMessageLineGuiGraphics3 = eventGuiMessageLineGuiGraphics;
            EventGuiMessageLineGuiGraphics eventGuiMessageLineGuiGraphics4 = eventGuiMessageLineGuiGraphics;
            eventGuiMessageLineGuiGraphics.class_338class_12233 = class_122332;
            eventGuiMessageLineGuiGraphics4.GuiGraphics = class_3322;
            eventGuiMessageLineGuiGraphics4.FormattedCharSequence = class_54812;
            eventGuiMessageLineGuiGraphics3.class_303class_7590 = class_75902;
            eventGuiMessageLineGuiGraphics3.intValue = n;
            eventGuiMessageLineGuiGraphics2.intValue_2 = n2;
            eventGuiMessageLineGuiGraphics2.intValue_1 = n4;
            String[] stringArray2 = stringArray;
            if (!Setting.isEnabled_2549()) break block0;
            EventPayload.setStringArray_5(new String[4]);
        }
    }

    public int getInt_24() {
        long l = longValue ^ 0x4ECA1DB28164L;
        return this.intValue_2;
    }

    public FormattedCharSequence getclass_5481() {
        long l = longValue ^ 0x2BF0ADEF6495L;
        return this.FormattedCharSequence;
    }

    public GuiMessage.class_7590 getclass_303class_7590() {
        long l = longValue ^ 0x12A3C81B33BBL;
        return this.class_303class_7590;
    }

    static {
        EventGuiMessageLineGuiGraphics.doVoid_236();
    }

    private static IdentifierException calcclass_151_128(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_255(long l, long l2) {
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
            case 0 -> 15;
            case 1 -> 59;
            case 2 -> 32;
            case 3 -> 31;
            case 4 -> 9;
            case 5 -> 44;
            case 6 -> 62;
            case 7 -> 4;
            case 8 -> 54;
            case 9 -> 40;
            case 10 -> 17;
            case 11 -> 38;
            case 12 -> 58;
            case 13 -> 60;
            case 14 -> 49;
            case 15 -> 42;
            case 16 -> 6;
            case 17 -> 14;
            case 18 -> 50;
            case 19 -> 26;
            case 20 -> 29;
            case 21 -> 20;
            case 22 -> 22;
            case 23 -> 2;
            case 24 -> 56;
            case 25 -> 19;
            case 26 -> 8;
            case 27 -> 18;
            case 28 -> 43;
            case 29 -> 48;
            case 30 -> 27;
            case 31 -> 24;
            case 32 -> 0;
            case 33 -> 61;
            case 34 -> 21;
            case 35 -> 37;
            case 36 -> 13;
            case 37 -> 47;
            case 38 -> 12;
            case 39 -> 23;
            case 40 -> 55;
            case 41 -> 28;
            case 42 -> 25;
            case 43 -> 46;
            case 44 -> 1;
            case 45 -> 33;
            case 46 -> 53;
            case 47 -> 5;
            case 48 -> 35;
            case 49 -> 57;
            case 50 -> 3;
            case 51 -> 36;
            case 52 -> 39;
            case 53 -> 30;
            case 54 -> 51;
            case 55 -> 11;
            case 56 -> 45;
            case 57 -> 16;
            case 58 -> 52;
            case 59 -> 41;
            case 60 -> 10;
            case 61 -> 7;
            case 62 -> 34;
            default -> 63;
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
        EventGuiMessageLineGuiGraphics.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_236() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "J+k\bL9V1iTV-F2\"ER%@7x\bW!U5\"CH)K-\u007f\bY-H<\"T[\"A<~\b\u034f";
        objectArray[1] = "\u001eY2):8\u001eY%u67\u0004\u0012%k6\"\u0003cu7du\u0013P't$\u000eG\t\u007f7";
        objectArray[2] = "].Lhj.A4N4p:Q7\u0005%w)WrX#l/[2LhK>F(B(\u007f";
        objectArray[3] = Boolean.TYPE;
        EventGuiMessageLineGuiGraphics.listOfString[3] = "java/lang/Boolean";
        objectArray[4] = "\u00026t%V$\u001e,vyL0\u000e/=hH8\b*g%M<\u001d(=nR4\u00030`%C0\u0000!=yA?\t!a%\u0252";
        objectArray[5] = "XF'\u0013\u0018/-f,\u001c\t`P~?\u001b\u0000)8";
        objectArray[6] = Void.TYPE;
        EventGuiMessageLineGuiGraphics.listOfString[6] = "java/lang/Void";
        objectArray[7] = "#\u0007\"1*+#\u00075m&$9L5s&1>=g*v";
        objectArray[8] = "\u0014cH\u0012IMaCC\u001dX\u0002\u001c[P\u001aQKt";
        objectArray[9] = Integer.TYPE;
        EventGuiMessageLineGuiGraphics.listOfString[9] = "java/lang/Integer";
        objectArray[10] = "56eQ\u001e\u000e56r\r\u0012\u0001/}r\u0013\u0012\u0014(\f$KKV";
        objectArray[11] = "G\u0013)\u0017\u0001xG\u0013>K\rw]X>U\rbZ)n\n^";
        objectArray[12] = "W1M+MyW1ZwAvMzZiAcJ\u000b\n6\u00184Z8XvSO\bf\u000b6\u0013";
        objectArray[13] = "\n\u0011\u0000Aba\u0001\u001e\u0011\u000e\u0003o\n\u0015\u0015T";
        objectArray[14] = "+?d#O q0$$*\u054f\u0012jyoT?tat4EN";
        objectArray[15] = "iK3f\u0010jo\u000f84!\u03b4S\br%Dv8\ttf^\u0013oMy;O#*E75!";
        objectArray[16] = "2DrBsv/\u000f3>\u0368\u0010c\u0016>\u000fg-;\u00102B";
        objectArray[17] = "\u0018\b14\u0002L\u0005CpH\u04fd*\fYav\b\u001b\u0013K?";
        objectArray[18] = "\u0004q\u007f,\u0013\u0002\u0019:>P\u0168dU#3a\u0007Y\r%?,";
        objectArray[19] = "T\u0000\u001c75`IK]K\u0468\u0006\u000b\u0000\u0011':~\u0003C_-";
        objectArray[20] = "dy0qq\u0002y2q\r\u01cad5+|<eYm-pq";
        objectArray[21] = "\r\u0015;q\u0006\u0014\u0010^z\r\u01e0rRA6h\u0012\u000fRVd7";
        objectArray[22] = "P\"\u0011|IUMiP\u0000\u04253\u0001bB\u007f\u0018YYvY~";
        objectArray[23] = "QmbZ\u0013-L&#&\u0014K\u0003<(\u0019\u001dqPm+I}v^'lFG%\u000f$<&";
        Object[] objectArray2 = objectArray;
        objectArray[24] = "V;;\u0012c\u0017P\u007f0@R\u00balxzQ7\u000b\u0007y|\u0012-n";
    }

    private static Class calcClass_226(long l, long l2) {
        Class<?> clazz = null;
        int n = EventGuiMessageLineGuiGraphics.calcInt_255(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventGuiMessageLineGuiGraphics.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_678(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_679(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_680(long l, long l2) {
        int n = EventGuiMessageLineGuiGraphics.calcInt_255(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventGuiMessageLineGuiGraphics.calcClass_226(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventGuiMessageLineGuiGraphics.calcClass_226(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventGuiMessageLineGuiGraphics.calcField_678(clazz3, string2, clazz2)) != null) {
                    EventGuiMessageLineGuiGraphics.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventGuiMessageLineGuiGraphics.calcField_679(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventGuiMessageLineGuiGraphics.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventGuiMessageLineGuiGraphics.calcClass_226(918330303686931L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_678(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_679(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_680(long l, long l2) {
        int n = EventGuiMessageLineGuiGraphics.calcInt_255(l, l2);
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
                clazz3 = EventGuiMessageLineGuiGraphics.calcClass_226(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventGuiMessageLineGuiGraphics.calcClass_226(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventGuiMessageLineGuiGraphics.calcMethod_678(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventGuiMessageLineGuiGraphics.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventGuiMessageLineGuiGraphics.calcClass_226(918330303686931L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventGuiMessageLineGuiGraphics.calcMethod_679(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventGuiMessageLineGuiGraphics.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventGuiMessageLineGuiGraphics.calcClass_226(918330303686931L, 0L);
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

    private static MethodHandle calcMethodHandle_226(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d9' || c == '\u00cd' || c == '\u00f6' || c == 'I') {
                field = EventGuiMessageLineGuiGraphics.calcField_680(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00cd' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventGuiMessageLineGuiGraphics.calcMethod_680(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'D' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_281(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventGuiMessageLineGuiGraphics.calcMethodHandle_226(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_296(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventGuiMessageLineGuiGraphics.class, "calcObject_281", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

