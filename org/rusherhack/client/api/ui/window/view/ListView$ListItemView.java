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
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ScrollableView;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class ListView$ListItemView
extends ScrollableView {
    private final ListView<T> listView;
    public final /* synthetic */ ListView this$0;
    private static final long longValue = VectorUtil.calcUtil3_2(-78533385169390623L, 3304250858183959773L, MethodHandles.lookup().lookupClass()).calcLong_10(137455324746746L);
    private static final Object[] listOfObject = new Object[33];
    private static final String[] listOfString = new String[33];

    public ListView$ListItemView(ListView listView, Window window, ListView<T> listView2, List<T> object) {
        long l = longValue ^ 0x393AD5260A1FL;
        ListView$ListItemView listView$ListItemView = object2;
        Object object2 = object;
        Object object3 = object = listView$ListItemView;
        Object object4 = object;
        ((ListView$ListItemView)object).this$0 = listView;
        ((ScrollableView)object)(window, (List<? extends WindowContent>)object2);
        ((ListView$ListItemView)object4).listView = listView2;
        ((SimpleView)object4).leftPadding = 0.0;
        ((SimpleView)object3).topPadding = 0.0;
        ((SimpleView)object3).contentPadding = 0.0;
    }

    @Override
    public double getWidth() {
        return super.getWidth();
    }

    @Override
    public double getHeight() {
        return super.getHeight();
    }

    public ListView<T> getListView() {
        long l = longValue ^ 0x19E2AD31F95AL;
        return this.listView;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        long l = longValue ^ 0x3386B2B97445L;
        boolean bl = WindowView.isEnabled_140();
        int n4 = n;
        ListView$ListItemView listView$ListItemView = this;
        int n5 = super.keyTyped(n4, n2, n3);
        if (bl) {
            if (n5 != 0) {
                return (2 ^ 3) != 0;
            }
            n5 = listView$ListItemView.getWindow().isFocused();
        }
        if (!bl) return n5 != 0;
        if (n5 == 0) return 0 != 0;
        if (listView$ListItemView.listView.getSelectedItem() == null) return 0 != 0;
        n5 = n4;
        if (!bl) return n5 != 0;
        switch (n5) {
            case 261: {
                ListView$ListItemView listView$ListItemView2 = listView$ListItemView;
                listView$ListItemView2.remove((WindowContent)listView$ListItemView2.listView.getSelectedItem());
                Consumer consumer = listView$ListItemView2.this$0.deleteCallback;
                if (bl) {
                    if (consumer == null) return true;
                    consumer = listView$ListItemView.this$0.deleteCallback;
                }
                consumer.accept(listView$ListItemView.listView.getSelectedItem());
                return true;
            }
            case 265: {
                int n6 = n4 = listView$ListItemView.getContent().indexOf(listView$ListItemView.listView.getSelectedItem());
                if (!bl) return n6 != 0;
                if (n6 <= 0) return 1 != 0;
                listView$ListItemView.listView.setSelectedItem((ListItemContent)listView$ListItemView.getContent().get(n4 - (4 ^ 5)));
                return 1 != 0;
            }
            case 264: {
                int n8 = n4 = listView$ListItemView.getContent().indexOf(listView$ListItemView.listView.getSelectedItem());
                n8 = listView$ListItemView.getContent().size() - (3 >> 1);
                if (!bl) return n7 != 0;
                if (n7 >= n8) return 1 != 0;
                listView$ListItemView.listView.setSelectedItem((ListItemContent)listView$ListItemView.getContent().get(n4 + (3 & 5)));
                return 1 != 0;
            }
        }
        return 0 != 0;
    }

    static {
        ListView$ListItemView.doVoid_160();
    }

    private static IdentifierException calcclass_151_86(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_168(long l, long l2) {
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
            case 0 -> 19;
            case 1 -> 6;
            case 2 -> 34;
            case 3 -> 17;
            case 4 -> 18;
            case 5 -> 14;
            case 6 -> 39;
            case 7 -> 8;
            case 8 -> 1;
            case 9 -> 32;
            case 10 -> 60;
            case 11 -> 22;
            case 12 -> 53;
            case 13 -> 47;
            case 14 -> 3;
            case 15 -> 28;
            case 16 -> 12;
            case 17 -> 35;
            case 18 -> 63;
            case 19 -> 41;
            case 20 -> 61;
            case 21 -> 59;
            case 22 -> 30;
            case 23 -> 21;
            case 24 -> 62;
            case 25 -> 51;
            case 26 -> 56;
            case 27 -> 2;
            case 28 -> 11;
            case 29 -> 46;
            case 30 -> 5;
            case 31 -> 25;
            case 32 -> 38;
            case 33 -> 42;
            case 34 -> 16;
            case 35 -> 33;
            case 36 -> 20;
            case 37 -> 36;
            case 38 -> 44;
            case 39 -> 26;
            case 40 -> 13;
            case 41 -> 23;
            case 42 -> 15;
            case 43 -> 0;
            case 44 -> 10;
            case 45 -> 48;
            case 46 -> 57;
            case 47 -> 50;
            case 48 -> 9;
            case 49 -> 58;
            case 50 -> 37;
            case 51 -> 24;
            case 52 -> 54;
            case 53 -> 31;
            case 54 -> 45;
            case 55 -> 43;
            case 56 -> 7;
            case 57 -> 49;
            case 58 -> 55;
            case 59 -> 27;
            case 60 -> 40;
            case 61 -> 4;
            case 62 -> 29;
            default -> 52;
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
        ListView$ListItemView.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_160() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "G+tR\u007fG[1v\u000eeSK2=\u001fa[M7gRlBAwf\u0015#EA7w\u0013z\u001c^0v\u000b#aA4c\u0010hdA<d";
        objectArray[1] = Double.TYPE;
        ListView$ListItemView.listOfString[1] = "java/lang/Double";
        objectArray[2] = "\u0010lp\\Hd\fvr\u0000Rp\u001cu9\u0011Vx\u001apc\\[a\u00160b\u001b\u0014f\u0016ps\u001dM?\twr\u0005\u0014]\u0016mc$St\b:[\u001bIe6jr\u001flx\u001ai";
        objectArray[3] = "H\u001eI-yNH\u001e^quARU^ouTU$\f6%";
        objectArray[4] = "\u0017\u0015dt\u0000C\u000b\u000ff(\u001aW\u001b\f-9\u001e_\u001d\twt\u0013F\u0011Iv3\\A\u0011\tg5\u0005\u0018\u000e\u000ef-\\z\u0011\u0014w\f\u001bS\u000f";
        objectArray[5] = "\u0002Q=R\f \u001eK?\u000e\u00164\u000eHt\u001f\u0012<\bM.R\u001f%\u0004\r/\u0015P\"\u0004M>\u0013\t{\u000eL4\b\u001b;\u0019\r\u0016\u0015\r!$W?\u0011=:\u0003W?\u0012\n";
        objectArray[6] = Void.TYPE;
        ListView$ListItemView.listOfString[6] = "java/lang/Void";
        objectArray[7] = "P\n5PdsL\u00107\f~g\\\u0013|\u001dzoZ\u0016&PwvVV4\u001bwrJ\n7PaoQ\u001c=\t8QV\u00166\u0011a";
        objectArray[8] = Boolean.TYPE;
        ListView$ListItemView.listOfString[8] = "java/lang/Boolean";
        objectArray[9] = "\rq\u001d\u001ax\u001d\u0013y\u0007U0\u001d\ts\u001f\u00129\u0006IS\u0004\u0015%\u001d\nu\u0019";
        objectArray[10] = "\t\u0001=\u001fkr\u0017\t'P\tn\u0010\u0014";
        objectArray[11] = Integer.TYPE;
        ListView$ListItemView.listOfString[11] = "java/lang/Integer";
        objectArray[12] = "\u0015{\"I,d\u001et3\u0006Mj\u0015\u007f7\\";
        objectArray[13] = "(M}\u001ec\f4W\u007fBy\u0018$T4S}\u0010\"Qn\u001ep\t.\u0011oY?\u000e.Q~_fW1V\u007fG?..Q~_f/.Zm";
        objectArray[14] = "F\u0013\t8\u0002\nZ\t\u000bd\u0018\u001eJ\n@u\u001c\u0016L\u000f\u001a8\u0011\u000f@O\u001b\u007f^\b@\u000f\ny\u0007QJ\u000e\u0000b\u0015\u0011]O9\u007f\u001e\u001bF\u0016-y\u001e\u000bL\u000f\u001a";
        objectArray[15] = "\u0012jQ;\u0016\"Pk7<@<\u00177Q+\u007f3\u00076V1HZRa\u00065[6\u00143\b<";
        objectArray[16] = "\u0010)\u001ab;LR(|jgZ\u0015A\u0015bfU\u000fv|71\u0005\u000be\u0010qc\u000b\u0002";
        objectArray[17] = "x~\u0012uwM:l\u001fwJ\u001eA=\u001eg$Fy>\u0001`tw{j\np{Oxu\r J";
        objectArray[18] = "H.l\u0013&+\u001a'eG[6\u001e8\u000e@? \u001888A\u001a1\u001e!U\u0016%p\u001a)+\u0011+$\u001cDiJ1r\u0018=0\u0016%3s";
        objectArray[19] = "/!3fuOm3>dH\u01a7\u0016c84v\bp11=\"";
        objectArray[20] = "\u007fQ pK\u0002:\\1>\"Y9q?$_C/SXrSQ(Z9/KI3?";
        objectArray[21] = "\t7<\\\u0007\u001c[>5\bz\u0016_9h\u001e\u00171[9a\b\u0013\u0011Q];\u000e\u0016\u0010Se5^K\u0016";
        objectArray[22] = "~I\u0001Z8\u007f.W_BF{ _V&yr3WBZvk|T;";
        objectArray[23] = "c\u0001Pak\u001c3\u001f\u000ey\u0015\f1\u0019j\"g\u0011&\u001c\u0016-~^%eZww\u001bl\f[m$\\\\";
        objectArray[24] = "\"[B\tk3rE\u001c\u0011\u0015-{S\u0015\u0005R\"\u001d\u000f\u0012\u0017m|t\u000e\bD*L\"M\n\u000fl0-TE\f\u0015";
        objectArray[25] = "Sy\u0003.Sh\u0011xe>\u0005hr \t.\u0003vEI\\ySrV%\u001a+]{";
        objectArray[26] = "r!\bd_x;'\u001bd#q.d*2Eb.~\u001dU\u001czyd\u001f*Ld'|a";
        objectArray[27] = "7)\u001bR\u000bY~/\bRw\u024a\u0006-\u0003\n\u001dZgp\u001b\u0012\u0006?";
        objectArray[28] = "\beyFv/\u0007b5I\u0012*\fr\u0016Kt)\u0006qI\u0017|=^gsRq,\u0010\u000e";
        objectArray[29] = "p*$Y0?\"#-\rM6&<F\n)4 <p\u000b\f%&%\u001d\\3d\"-c[=0$@";
        objectArray[30] = "*\u000f[\u0005\u0015n$_\u0006\u0003t?\u007f\bZ\u0017\bV$\tU\u0017D?%\u0013\u0006Ptjs\t\b\u0004\r3/\u001dIo";
        objectArray[31] = "\u0010_\u001bN8\u0014YY\bND\bL\u0003\u0015\u0001)rH\rB\u0013 \u0018G\n\u000e\u001cDNF\fM\u0014=\u0017\u001a\u0018\f\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[32] = "`u+)+<\"g&+\u0016z9m1n.\u0006bfs|k`0oz(";
    }

    private static Class calcClass_160(long l, long l2) {
        Class<?> clazz = null;
        int n = ListView$ListItemView.calcInt_168(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListView$ListItemView.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_480(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_481(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_482(long l, long l2) {
        int n = ListView$ListItemView.calcInt_168(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ListView$ListItemView.calcClass_160(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListView$ListItemView.calcClass_160(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListView$ListItemView.calcField_480(clazz3, string2, clazz2)) != null) {
                    ListView$ListItemView.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListView$ListItemView.calcField_481(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListView$ListItemView.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListView$ListItemView.calcClass_160(845055701994139L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_480(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_481(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_482(long l, long l2) {
        int n = ListView$ListItemView.calcInt_168(l, l2);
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
                clazz3 = ListView$ListItemView.calcClass_160(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListView$ListItemView.calcClass_160(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListView$ListItemView.calcMethod_480(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListView$ListItemView.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListView$ListItemView.calcClass_160(845055701994139L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListView$ListItemView.calcMethod_481(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListView$ListItemView.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListView$ListItemView.calcClass_160(845055701994139L, 0L);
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

    private static MethodHandle calcMethodHandle_160(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ba' || c == 'N' || c == 'L' || c == '\u00ed') {
                field = ListView$ListItemView.calcField_482(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'N' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'L' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListView$ListItemView.calcMethod_482(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'G' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_193(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListView$ListItemView.calcMethodHandle_160(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_197(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListView$ListItemView.class, "calcObject_193", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

