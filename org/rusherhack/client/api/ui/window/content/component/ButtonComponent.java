/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.content.component;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Predicate;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.local.LocalAccess;

public final class ButtonComponent
extends WindowContent
implements INamed {
    private boolean boolValue;
    private double doubleValue;
    private Runnable runnable;
    private Predicate<ButtonComponent> predicate;
    private double doubleValue_1;
    private String string;
    private static final long longValue = VectorUtil.calcUtil3_2(1931723117609071720L, 2334479523905318119L, MethodHandles.lookup().lookupClass()).calcLong_10(238975295354341L);
    private static final Object[] listOfObject = new Object[28];
    private static final String[] listOfString = new String[28];

    @Override
    public double getHeight() {
        long l = longValue ^ 0xEFC4E2B27BAL;
        int[] nArray = TextComponent.getIntArray_11();
        double d = this.doubleValue;
        double d2 = 0.0;
        if (nArray == null) {
            if (d > d2) {
                return this.doubleValue;
            }
            d = this.getFontRenderer().getFontHeight();
            d2 = 3.0;
        }
        return d + d2;
    }

    public void onClick() {
        block3: {
            ButtonComponent buttonComponent;
            block4: {
                int[] nArray;
                block2: {
                    long l = longValue ^ 0x5D2C32282B8EL;
                    nArray = TextComponent.getIntArray_11();
                    buttonComponent = this;
                    if (nArray != null) break block2;
                    if (buttonComponent.runnable == null) break block3;
                    buttonComponent = this;
                }
                if (nArray != null) break block4;
                if (!buttonComponent.predicate.test(this)) break block3;
                buttonComponent = this;
            }
            buttonComponent.runnable.run();
        }
    }

    public void setHeight(double d) {
        long l = longValue ^ 0x7D70AE1B76BFL;
        this.doubleValue = d;
    }

    @Override
    public void renderContent(double d, double d2, WindowView windowContent) {
        ButtonComponent buttonComponent = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = buttonComponent;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        ButtonComponent buttonComponent = this;
        return (2 & 5) != 0;
    }

    public ButtonComponent(Window window, String string, Runnable object) {
        ButtonComponent buttonComponent = object2;
        Object object2 = object;
        object = buttonComponent;
        ((ButtonComponent)object)(window, string, -1.0, -1.0, (Runnable)object2);
    }

    public void setPressed(boolean bl) {
        long l = longValue ^ 0x11AAE4A527BFL;
        boolean bl2 = bl;
        ButtonComponent buttonComponent = this;
        buttonComponent.boolValue = bl2;
    }

    public boolean isEnabled() {
        long l = longValue ^ 0xB08F62F41A3L;
        return this.predicate.test(this);
    }

    @Override
    public String getName() {
        long l = longValue ^ 0x2B1ACDF44296L;
        return this.string;
    }

    public void setPredicate(Predicate<ButtonComponent> object) {
        long l = longValue ^ 0x337B13D0967CL;
        int[] nArray = TextComponent.getIntArray_11();
        ButtonComponent buttonComponent2 = predicate;
        Predicate<ButtonComponent> predicate = object;
        object = buttonComponent2;
        Predicate<ButtonComponent> predicate2 = predicate;
        if (nArray == null) {
            predicate2 = predicate2 == null ? buttonComponent -> (3 & 5) != 0 : predicate;
        }
        ((ButtonComponent)object).predicate = predicate2;
    }

    public void setWidth(double d) {
        long l = longValue ^ 0x27C5B13A06AL;
        this.doubleValue_1 = d;
    }

    public boolean isPressed() {
        long l = longValue ^ 0x217F56702DF0L;
        return this.boolValue;
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        return 5 >> 3;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = longValue ^ 0x4A06F1CCEEAAL;
        int n2 = n;
        ButtonComponent buttonComponent = this;
        super.mouseReleased(d, d2, n2);
        buttonComponent.boolValue = 3 ^ 3;
    }

    public ButtonComponent(Window window, String string, double d, double d2, Runnable object) {
        long l = longValue ^ 0x36CC9C46A88L;
        ButtonComponent buttonComponent2 = object2;
        Object object2 = object;
        object = buttonComponent2;
        ((WindowContent)object)(window);
        ((ButtonComponent)object).predicate = buttonComponent -> 3 >> 1;
        Object object3 = object;
        Object object4 = object;
        ((ButtonComponent)object).boolValue = 3 & 4;
        ((ButtonComponent)object4).string = string;
        ((ButtonComponent)object4).doubleValue_1 = d;
        ((ButtonComponent)object3).doubleValue = d2;
        ((ButtonComponent)object3).runnable = object2;
    }

    public void setLabel(String object) {
        long l = longValue ^ 0x1CDA550D307L;
        ButtonComponent buttonComponent = object2;
        Object object2 = object;
        object = buttonComponent;
        ((ButtonComponent)object).string = object2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = longValue ^ 0x427B4B4A06DEL;
        int[] nArray = TextComponent.getIntArray_11();
        int n2 = n;
        ButtonComponent buttonComponent = this;
        int n3 = buttonComponent.isHovered(d, d2);
        if (nArray != null) return n3 != 0;
        if (n3 == 0) return 0 != 0;
        n3 = n2;
        if (nArray != null) return n3 != 0;
        if (n3 != 0) return 0 != 0;
        n3 = buttonComponent.predicate.test(buttonComponent) ? 1 : 0;
        if (nArray != null) return n3 != 0;
        if (n3 == 0) return 0 != 0;
        buttonComponent.boolValue = 5 >> 2;
        buttonComponent.onClick();
        return buttonComponent.boolValue;
    }

    public void setAction(Runnable object) {
        long l = longValue ^ 0x5CCC572AB6B7L;
        ButtonComponent buttonComponent = object2;
        Object object2 = object;
        object = buttonComponent;
        ((ButtonComponent)object).runnable = object2;
    }

    @Override
    public double getWidth() {
        long l = longValue ^ 0x539DA02EAFA8L;
        int[] nArray = TextComponent.getIntArray_11();
        double d = this.doubleValue_1;
        double d2 = 0.0;
        if (nArray == null) {
            if (d > d2) {
                return this.doubleValue_1;
            }
            d = this.getFontRenderer().getStringWidth(this.string);
            d2 = 4.0;
        }
        return d + d2;
    }

    @Override
    public boolean charTyped(char c) {
        char c2 = c;
        ButtonComponent buttonComponent = this;
        return 5 >> 3;
    }

    static {
        ButtonComponent.doVoid_151();
    }

    private static IdentifierException calcclass_151_79(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_159(long l, long l2) {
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
            case 0 -> 30;
            case 1 -> 3;
            case 2 -> 36;
            case 3 -> 13;
            case 4 -> 34;
            case 5 -> 27;
            case 6 -> 46;
            case 7 -> 29;
            case 8 -> 22;
            case 9 -> 43;
            case 10 -> 0;
            case 11 -> 54;
            case 12 -> 51;
            case 13 -> 7;
            case 14 -> 53;
            case 15 -> 24;
            case 16 -> 33;
            case 17 -> 58;
            case 18 -> 26;
            case 19 -> 10;
            case 20 -> 61;
            case 21 -> 40;
            case 22 -> 56;
            case 23 -> 55;
            case 24 -> 14;
            case 25 -> 52;
            case 26 -> 2;
            case 27 -> 8;
            case 28 -> 16;
            case 29 -> 5;
            case 30 -> 12;
            case 31 -> 41;
            case 32 -> 28;
            case 33 -> 21;
            case 34 -> 42;
            case 35 -> 9;
            case 36 -> 38;
            case 37 -> 20;
            case 38 -> 17;
            case 39 -> 11;
            case 40 -> 62;
            case 41 -> 1;
            case 42 -> 44;
            case 43 -> 23;
            case 44 -> 31;
            case 45 -> 37;
            case 46 -> 60;
            case 47 -> 19;
            case 48 -> 25;
            case 49 -> 39;
            case 50 -> 4;
            case 51 -> 15;
            case 52 -> 18;
            case 53 -> 48;
            case 54 -> 35;
            case 55 -> 59;
            case 56 -> 63;
            case 57 -> 45;
            case 58 -> 32;
            case 59 -> 57;
            case 60 -> 6;
            case 61 -> 50;
            case 62 -> 49;
            default -> 47;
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
        ButtonComponent.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_151() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\tOQ\u0004\u001dS\u0015USX\u0007G\u0005V\u0018I\u0003O\u0003SB\u0004\u000eV\u000f\u0013CCAQ\u000fSRE\u0018\b\u0005RX^\nH\u0012\u0013UE\u0002V\tSSD\u001b\b$HB^\u0000H%R[Z\u0000H\u0003SB";
        objectArray[1] = "&\\9'(w-S(hUo>T!!";
        objectArray[2] = "=\u0004!;\u0005k!\u001e#g\u001f\u007f1\u001dhv\u001bw7\u00182;\u0016n;X3|Yi;\u0018\"z\u000001\u0019(a\u0012p&X%z\u001an=\u0018#{\u00030\u0006\u0013>a4q?\u0006){\u0012p&";
        objectArray[3] = "\u0003P";
        objectArray[4] = Double.TYPE;
        ButtonComponent.listOfString[4] = "java/lang/Double";
        objectArray[5] = "s_\th``oE\u000b4zt\u007fF@%~|yC\u001ahseu\u0003\u001c#|qy_@ }{h\u0003'\u0000}{h\u007f\u000b(vpnH\u001c";
        objectArray[6] = "-\u0015}J=5-\u0015j\u00161:7^j\b1/0/8Qa";
        objectArray[7] = "\u000e\u0017:\rHV\u0012\r8QRB\u0002\u000es@VJ\u0004\u000b)\r[S\bK(J\u0014T\b\u000b9LM\r\u0002\n3W_M\u0015K\nJTG\u000e\u0012\u001eLTW\u0004\u000b)";
        objectArray[8] = Boolean.TYPE;
        ButtonComponent.listOfString[8] = "java/lang/Boolean";
        objectArray[9] = "sA\u0010['\"mI\n\u0014o\"wC\u0012Sf97p\u0014_m>zA\u0012_";
        objectArray[10] = "OX,y#\bDW=6B\u0006O\\9l";
        objectArray[11] = Void.TYPE;
        ButtonComponent.listOfString[11] = "java/lang/Void";
        objectArray[12] = "\u0010(Wk&Y\u001b'F$Z@\u0014'@hdP";
        objectArray[13] = "w#3\u0000\b3y5!c\u01de\u000e'h2\u0004\u001c6{14R";
        objectArray[14] = "v\u001dX\u0014@\u0007\"\u001bK\u000f.\u0090OBKA\u0016E(\u001d\u0014\u000e@~";
        objectArray[15] = "\u001a~j/Z}\u0014hxL\u03f7@Ha01[xO\u007fot";
        objectArray[16] = "O;A\u0003\u0012h\u0011:[\nv`\u0019;b\u0010\fn\u0012(f\r\u001as\u0014G\u0000V\u0017h\u0019\u007f\\\u000f\u0011>t|WV\u000bwL{I\tN\u000f";
        objectArray[17] = "\u000b[s-4#\u0005MaN\u0481\u001e\\N}<\"p\u001f\u0011}6";
        objectArray[18] = "v\u0019GZmvx\u000fU9\u0169K\"\u0017F\u0000v{}\u0013\u001cA";
        objectArray[19] = "V,\u001c.-]\u0010uZ-C\u0004\u0010PC:.\u001f\u0006|$\u007f-_\u0016h\u001cx3\u0000S\u0010\u001f*y\u0018\u0013(\u00184&]k-[%z\u0007[r_\u007f;e";
        objectArray[20] = "o>WTwga(E7gZ:2\fZ28`+FQ\u000ef{tZ\u000bl<b>Q7";
        objectArray[21] = "p\u0002>lYJ3]>f6X#\u001d,\u001e\bV6\u0004ocO\u001c<\nP#IEw\u0004`|M\u001f6f";
        objectArray[22] = "YM\u0005\u000fdU\u0018L\n\u001fU\u001e\u0014MwMm\\QA\u0016\r4\u000e\u0003+";
        objectArray[23] = "Z9\u001a\u0005`=\u00048\u0000\f\u00045\f9,\rb&!(\u0003\u0005d&a~\fPy\"Yy\u0012\u000f<Z";
        objectArray[24] = ":#yMn~|z?N\u0000)jc\u000f@f:]r'Km<jeA\u001c|>h{&B}$a\u001f";
        objectArray[25] = "\u0014\u000e\u001fc,J\u001a\u0018\r\u0000\u02ebwM\u0019\rrdF\f\u0018\u0002b";
        objectArray[26] = "&@!qVa(V3\u0012\u0243\\t_{oWdsA$*";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "qM#\b\u001c#\u007f[1k\u0002xSX\"\u0000\u0006\u001e(\u0004{S\u000f\u007fh])\u0001e";
    }

    private static Class calcClass_151(long l, long l2) {
        Class<?> clazz = null;
        int n = ButtonComponent.calcInt_159(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ButtonComponent.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_453(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_454(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_455(long l, long l2) {
        int n = ButtonComponent.calcInt_159(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ButtonComponent.calcClass_151(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ButtonComponent.calcClass_151(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ButtonComponent.calcField_453(clazz3, string2, clazz2)) != null) {
                    ButtonComponent.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ButtonComponent.calcField_454(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ButtonComponent.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ButtonComponent.calcClass_151(710099524604281L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_453(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_454(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_455(long l, long l2) {
        int n = ButtonComponent.calcInt_159(l, l2);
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
                clazz3 = ButtonComponent.calcClass_151(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ButtonComponent.calcClass_151(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ButtonComponent.calcMethod_453(clazz, string, clazz2, n2, classArray2)) != null) {
                        ButtonComponent.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ButtonComponent.calcClass_151(710099524604281L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ButtonComponent.calcMethod_454(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ButtonComponent.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ButtonComponent.calcClass_151(710099524604281L, 0L);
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

    private static MethodHandle calcMethodHandle_151(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'f' || c == '\u00ea' || c == '\u00a2' || c == 'H') {
                field = ButtonComponent.calcField_455(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'f' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ea' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ButtonComponent.calcMethod_455(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'L' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_184(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ButtonComponent.calcMethodHandle_151(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_188(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ButtonComponent.class, "calcObject_184", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

