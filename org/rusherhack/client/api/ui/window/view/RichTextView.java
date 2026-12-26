/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.view;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;
import org.rusherhack.client.api.ui.window.view.RichTextView$RichTextComponent;
import org.rusherhack.client.api.ui.window.view.ScrollableView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.local.LocalAccess;

public class RichTextView
extends ScrollableView {
    private final List<RichTextView$RichTextComponent> list;
    private final Queue<RichTextView$RichTextComponent> queue;
    private static final long longValue = VectorUtil.calcUtil3_2(-3745821832444034110L, 2132403677243808783L, MethodHandles.lookup().lookupClass()).calcLong_10(256488888615549L);
    private static final Object[] listOfObject = new Object[34];
    private static final String[] listOfString = new String[34];

    public RichTextView(String string, Window iScrollable) {
        long l = longValue ^ 0x4CB04D42324CL;
        RichTextView richTextView = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        IScrollable iScrollable3 = iScrollable = richTextView;
        super(string, (Window)iScrollable2, null);
        IScrollable iScrollable4 = iScrollable;
        ((RichTextView)iScrollable3).list = new ArrayList<RichTextView$RichTextComponent>();
        IScrollable iScrollable5 = iScrollable;
        ((RichTextView)iScrollable4).queue = new ConcurrentLinkedQueue<RichTextView$RichTextComponent>();
        ((WindowView)iScrollable3).setContentList(((RichTextView)iScrollable3).list);
    }

    public void add(Component object, int n) {
        long l = longValue ^ 0x75A3A6797A4EL;
        RichTextView richTextView = windowContent;
        WindowContent windowContent = object;
        object = richTextView;
        windowContent = new RichTextView$RichTextComponent(((WindowContent)object).getWindow(), (Component)windowContent);
        ((RichTextView)object).newComponent((RichTextView$RichTextComponent)windowContent, n);
    }

    public void newComponent(RichTextView$RichTextComponent windowContent, int n) {
        long l = longValue ^ 0x602256C885BEL;
        RichTextView richTextView = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = richTextView;
        ((ParagraphComponent)windowContent2).setColor(n);
        ((RichTextView)windowContent).queue.add((RichTextView$RichTextComponent)windowContent2);
    }

    @Override
    public void renderViewContent(double d, double d2) {
        long l = longValue ^ 0x2305BD3B76FL;
        RichTextView richTextView = this;
        RichTextView richTextView2 = richTextView;
        super.renderViewContent(d, d2);
        while (!richTextView2.queue.isEmpty()) {
            RichTextView richTextView3 = this;
            richTextView3.list.add(richTextView3.queue.poll());
            richTextView2 = this;
        }
    }

    public void add(String object, int n) {
        Object object2;
        block3: {
            block2: {
                long l = longValue ^ 0xE3C25A385A5L;
                boolean bl = WindowView.isEnabled_140();
                RichTextView richTextView = object2;
                object2 = object;
                object = richTextView;
                if (!bl) break block2;
                if (!((String)object2).contains("\u00a7")) break block3;
                ((RichTextView)object).add((Component)Component.method_43470((String)object2), n);
            }
            return;
        }
        object2 = new RichTextView$RichTextComponent(((WindowContent)object).getWindow(), (String)object2);
        ((RichTextView)object).newComponent((RichTextView$RichTextComponent)object2, n);
    }

    @Override
    public boolean shouldAutoJumpToBottom() {
        return (4 ^ 5) != 0;
    }

    public RichTextView(Window iScrollable) {
        long l = longValue ^ 0x53C5CE643EA0L;
        RichTextView richTextView = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        IScrollable iScrollable3 = iScrollable = richTextView;
        super((Window)iScrollable2, null);
        IScrollable iScrollable4 = iScrollable;
        ((RichTextView)iScrollable3).list = new ArrayList<RichTextView$RichTextComponent>();
        IScrollable iScrollable5 = iScrollable;
        ((RichTextView)iScrollable4).queue = new ConcurrentLinkedQueue<RichTextView$RichTextComponent>();
        ((WindowView)iScrollable3).setContentList(((RichTextView)iScrollable3).list);
    }

    public void clear() {
        long l = longValue ^ 0x2F564C9B265L;
        RichTextView richTextView = list;
        List<WindowContent> list = richTextView.getContent();
        synchronized (list) {
            richTextView.list.clear();
            return;
        }
    }

    static {
        RichTextView.doVoid_161();
    }

    private static IdentifierException calcclass_151_87(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_169(long l, long l2) {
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
            case 0 -> 2;
            case 1 -> 54;
            case 2 -> 36;
            case 3 -> 46;
            case 4 -> 19;
            case 5 -> 29;
            case 6 -> 43;
            case 7 -> 34;
            case 8 -> 13;
            case 9 -> 51;
            case 10 -> 4;
            case 11 -> 53;
            case 12 -> 55;
            case 13 -> 39;
            case 14 -> 3;
            case 15 -> 52;
            case 16 -> 57;
            case 17 -> 8;
            case 18 -> 58;
            case 19 -> 44;
            case 20 -> 6;
            case 21 -> 18;
            case 22 -> 33;
            case 23 -> 50;
            case 24 -> 23;
            case 25 -> 9;
            case 26 -> 48;
            case 27 -> 31;
            case 28 -> 59;
            case 29 -> 25;
            case 30 -> 10;
            case 31 -> 62;
            case 32 -> 27;
            case 33 -> 21;
            case 34 -> 45;
            case 35 -> 7;
            case 36 -> 17;
            case 37 -> 12;
            case 38 -> 20;
            case 39 -> 22;
            case 40 -> 49;
            case 41 -> 15;
            case 42 -> 16;
            case 43 -> 28;
            case 44 -> 63;
            case 45 -> 47;
            case 46 -> 5;
            case 47 -> 38;
            case 48 -> 26;
            case 49 -> 40;
            case 50 -> 37;
            case 51 -> 1;
            case 52 -> 56;
            case 53 -> 35;
            case 54 -> 24;
            case 55 -> 41;
            case 56 -> 32;
            case 57 -> 14;
            case 58 -> 60;
            case 59 -> 30;
            case 60 -> 0;
            case 61 -> 61;
            case 62 -> 42;
            default -> 11;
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
        RichTextView.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_161() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "a\u000fDgb\u001c}\u0015F;x\bm\u0016\r*|\u0000k\u0013Wgq\u0019gSV >\u001eg\u0013G&gGx\u0014F>>>g\u0013G&g?g\u0018T";
        objectArray[1] = "\u0016>r-,!\b6hbN=\u000f+";
        objectArray[2] = Void.TYPE;
        RichTextView.listOfString[2] = "java/lang/Void";
        objectArray[3] = "d\u0004\t`h]x\u001e\u000b<rIh\u001d@-vAn\u0018\u001a`{XbX\u001b'4_b\u0018\n!m\u0006}\u001f\u000b94zb\u0015\u0006\u001a\u007fP\u007f \u0007+m";
        objectArray[4] = "\u0003\bc\u00127-\u001f\u0012aN-9\u000f\u0011*_)1\t\u0014p\u0012$(\u0005TqUk/\u0005\u0014`S2v\u001a\u0013aKk\n\u0005\u0019lh  \u0018,mY2|>\u0013gT\u0011=\u0014\u000eGS((\u0003\u0014aR1";
        objectArray[5] = Integer.TYPE;
        RichTextView.listOfString[5] = "java/lang/Integer";
        objectArray[6] = "M~\\8\u000f1Qd^d\u0015%Ag\u0015u\u0011-GbO8\u001c4K\"N\u007fS3Kb_y\njAcUb\u0018*V\"l\u007f\u0013 M{xy\u00130GbO";
        objectArray[7] = "\u001aq\u0006\u000eoU\u0006k\u0004RuA\u0016hOCqI\u0010m\u0015\u000e|P\u001c-\u0007E|T\u0000q\u0004\u000ejI\u001bg\u000eW3w\u001cm\u0005Oj";
        objectArray[8] = "\n\\r$\u0017K\n\\ex\u001bD\u0010\u0017ef\u001bQ\u0017f7?K";
        objectArray[9] = "<iA\\*m<iV\u0000&b&\"V\u001e&w!S\u0007Gq5";
        objectArray[10] = "c\u001c\u0011?\u0010Zh\u0013\u0000pmB{\u0014\t9";
        objectArray[11] = "\u0010Z}\u0012|\u0017\u0010ZjNp\u0018\n\u0011jPp\r\r`<\u000e$N";
        objectArray[12] = Boolean.TYPE;
        RichTextView.listOfString[12] = "java/lang/Boolean";
        objectArray[13] = "\u001d\u000ee\u0015$}\u0016\u0001tZIy\u0016\u001d@\u0011{d\u0012\u0001p\u0011";
        objectArray[14] = "\u0003<m\b\u0018a\u001d4wGga\f(~";
        objectArray[15] = ",#D2BJ09FnX^ :\r\u007f\\V&?W2QO*\u007fVu\u001eH*?GsG\u0011 >MhUQ7\u007f@s]O,?FrD\u0011\u00130Q}WM\"!K__R3>My^K";
        objectArray[16] = "~4[E97u;J\nX9~0NP";
        objectArray[17] = "\t\u000e:K9}\u0012Ek$' \u0010|cB  \nK@E'1l\u000e4N:)\u0000\rzX6MUZf\u001f7/P\b~F\\";
        objectArray[18] = "-^H\u0010^\t.]\u0015H7\u0006?*J\nK\u0016DWB\u0013\t\b?\u001a\u0013\rIg";
        objectArray[19] = "\u0006WzO]\u0000\u0005\u0019lC9\u0005S\u000b\u0010CASY\r*J\u0002\tZg DXRP\u001cm\u0015F\u0012?";
        objectArray[20] = "\u0019pky{9S5nn\u0005/Nv@s`1DofryI\u0018b:de,\\64v\u0005rDm2jw Sb7\u0014<$A2`v9vYk\u000b";
        objectArray[21] = "]+?u7h\u0017n:bIqgo;v.'\u00176/'\"\u0018Z61\u007fvh\u0003\"`sI";
        objectArray[22] = "V'9\f\u000f<Mlhc\u0005aOU`\u0005\u0016aUb\u0007ZZfUzkY\u0014pY\u001e";
        objectArray[23] = "F-\u0018Sl@\u001d$\u000f\r\t\u0015\u0015;\u0002Te'D|^\f1pGw\u001b\u0003e\u0016H6RX\t@@$\bXk\u0002\u0017z\u00053";
        objectArray[24] = "5i+\f+?.\"zc\u023b\u000f`=t]!t-lj\u001dN";
        objectArray[25] = "*\u000bm^{e)\b0\u0006\u0012s$Vn<xs|T`\u0006q0&W\n";
        objectArray[26] = "o\f\u0017UEW0\u001e\u001bN%]>\u0013!UC^4\u0010~\bZS(Q\u0018WE\u000foo";
        objectArray[27] = "\u0017t\\N\u0002c\u00185\u0015\u0015nnO\"Y\u0017\u000fcSD\u0014NWoO\"B\u000e\u0015c(tH\u001fPjS9\u0019\u0001\u0010\u0005";
        objectArray[28] = "zYS\u000b?h0\u001cV\u001cA\u03e3@I\n\u0001#q.J\t\\{";
        objectArray[29] = "\u0001R\u001a~]X\t\b\u0000\"6\u001d\u0005I4zR\u0001\u00125DzR_\u0016G\u0016m]Zh\f\u0012\u007f\r\r\n\t@gTf";
        objectArray[30] = "\\EF\u0010S\n\u0016\u0000C\u0007-\u022ef\u0005\u0016\u0017K\u001e\n\u0006X\u0001G";
        objectArray[31] = "Q\u000f&\u0019s/R\f{A\u001a(TZA\u0011b~^\\{\u0018!$]6q\u0016{\u007fWM<Ge?8";
        objectArray[32] = "\u001b#M0!*\u0018m[<E-F~N,E\u007fOq\u001c='z\u001diEV";
        Object[] objectArray2 = objectArray;
        objectArray[33] = "NF=NT@\u0004\u00038Y*Y\u0018S]\u001d@J\u0014ZmFI]J?fDN\t\nM4SA\ft\u00060A\u0011[\u0016\u0003bYH0";
    }

    private static Class calcClass_161(long l, long l2) {
        Class<?> clazz = null;
        int n = RichTextView.calcInt_169(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            RichTextView.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_483(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_484(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_485(long l, long l2) {
        int n = RichTextView.calcInt_169(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = RichTextView.calcClass_161(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RichTextView.calcClass_161(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RichTextView.calcField_483(clazz3, string2, clazz2)) != null) {
                    RichTextView.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RichTextView.calcField_484(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RichTextView.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RichTextView.calcClass_161(1188286555606366L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_483(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_484(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_485(long l, long l2) {
        int n = RichTextView.calcInt_169(l, l2);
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
                clazz3 = RichTextView.calcClass_161(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RichTextView.calcClass_161(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RichTextView.calcMethod_483(clazz, string, clazz2, n2, classArray2)) != null) {
                        RichTextView.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RichTextView.calcClass_161(1188286555606366L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RichTextView.calcMethod_484(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RichTextView.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RichTextView.calcClass_161(1188286555606366L, 0L);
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

    private static MethodHandle calcMethodHandle_161(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ba' || c == 'T' || c == 'I' || c == '\u00ff') {
                field = RichTextView.calcField_485(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'I' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = RichTextView.calcMethod_485(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_194(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RichTextView.calcMethodHandle_161(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_198(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RichTextView.class, "calcObject_194", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

