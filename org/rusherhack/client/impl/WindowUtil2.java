/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.impl.CipherUtil25;
import org.rusherhack.client.impl.ColorUtil4;
import org.rusherhack.client.impl.ScaledElementBaseUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil10;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class WindowUtil2
extends ColorUtil4<CipherUtil25> {
    private final List<CipherUtil25> list;
    private static final long longValue = VectorUtil.calcUtil3_2(155867260159610878L, -2899512548909487705L, MethodHandles.lookup().lookupClass()).calcLong_10(174575365667124L);
    private static final Object[] listOfObject = new Object[51];
    private static final String[] listOfString = new String[51];

    @Subscribe
    private void setEventScreenInitialize(EventScreen$Initialize object) {
        long l = longValue ^ 0x7F935488D1B0L;
        WindowUtil2 windowUtil2 = object2;
        Object object2 = object;
        object = windowUtil2;
        ((ScaledElementBaseUtil)object).animation.restart();
        Object object3 = object;
        ((ScaledElementBaseUtil)object3).setBool_33(3 >> 2);
        ((ScaledElementBaseUtil)object3).setBool_33(5 >> 2);
    }

    public static /* synthetic */ int calcInt_402(WindowUtil2 windowUtil2) {
        long l = longValue ^ 0x61D33593BA02L;
        return windowUtil2.intValue;
    }

    @Subscribe
    private void setEventRusherHackPostInit(EventRusherHack$PostInit object) {
        long l = longValue ^ 0x3AA46B791328L;
        WindowUtil2 windowUtil2 = iterator;
        Iterator<Window> iterator = object;
        object = windowUtil2;
        Iterator<Window> iterator2 = iterator = JsonConfigurationUtil.jsonConfigurationUtil.getLinkedHashSetManager().getFeatures().iterator();
        while (iterator2.hasNext()) {
            Window window = iterator.next();
            iterator2 = iterator;
            Object object2 = object;
            ((WindowUtil2)object).list.add(new CipherUtil25((WindowUtil2)object2, (WindowUtil2)object2, window));
        }
    }

    @Override
    public List<CipherUtil25> getList() {
        long l = longValue ^ 0x6A9FC68798DDL;
        return this.list;
    }

    public WindowUtil2(int n) {
        long l = longValue ^ 0x342E70769BF5L;
        int n2 = n;
        WindowUtil2 windowUtil2 = this;
        super(n2);
        WindowUtil2 windowUtil22 = windowUtil2;
        windowUtil22.list = new ArrayList<CipherUtil25>();
        JsonConfigurationUtil.CONST_4221.subscribe(windowUtil2);
    }

    public static /* synthetic */ int calcInt_403(WindowUtil2 windowUtil2) {
        long l = longValue ^ 0x46375F9CD52AL;
        return windowUtil2.intValue;
    }

    public double getDouble_23() {
        double d;
        double d2;
        double d3;
        block3: {
            WindowUtil2 windowUtil2;
            long l = longValue ^ 0xACC859E548BL;
            WindowUtil2 windowUtil22 = windowUtil2 = iterator;
            d3 = windowUtil2.getDouble_24() + 4.0 + (double)(windowUtil22.intValue * 2);
            double d4 = 0.0;
            Iterator<CipherUtil25> iterator = windowUtil22.list.iterator();
            int[] nArray = VoidUtil10.getIntArray_24();
            while (iterator.hasNext()) {
                CipherUtil25 cipherUtil25 = (CipherUtil25)iterator.next();
                double d5 = windowUtil2.getFontRenderer().getStringWidth(cipherUtil25.window.getDisplayName()) * 0.8;
                if (nArray != null) {
                    double d6;
                    d2 = d4;
                    if (nArray == null) break block3;
                    if (!(d5 > d2)) continue;
                    d5 = d4 = d6;
                }
                if (nArray != null) continue;
            }
            double d7 = d3 + d4;
            d2 = d7;
            d = d7;
        }
        d3 = d2;
        return d;
    }

    @Override
    public Color getColor() {
        long l = longValue ^ 0x6A87C291420CL;
        return JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getWindowsTheme().getPrimaryColor();
    }

    public static /* synthetic */ int calcInt_404(WindowUtil2 windowUtil2) {
        long l = longValue ^ 0x1404B3435822L;
        return windowUtil2.intValue;
    }

    public double getDouble_24() {
        return 18.0;
    }

    static {
        WindowUtil2.doVoid_381();
    }

    private static IdentifierException calcclass_151_175(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_405(long l, long l2) {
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
            case 0 -> 48;
            case 1 -> 60;
            case 2 -> 1;
            case 3 -> 6;
            case 4 -> 10;
            case 5 -> 16;
            case 6 -> 25;
            case 7 -> 53;
            case 8 -> 40;
            case 9 -> 2;
            case 10 -> 21;
            case 11 -> 44;
            case 12 -> 28;
            case 13 -> 47;
            case 14 -> 9;
            case 15 -> 56;
            case 16 -> 4;
            case 17 -> 34;
            case 18 -> 14;
            case 19 -> 24;
            case 20 -> 58;
            case 21 -> 13;
            case 22 -> 30;
            case 23 -> 35;
            case 24 -> 52;
            case 25 -> 8;
            case 26 -> 49;
            case 27 -> 42;
            case 28 -> 12;
            case 29 -> 15;
            case 30 -> 32;
            case 31 -> 50;
            case 32 -> 38;
            case 33 -> 7;
            case 34 -> 27;
            case 35 -> 23;
            case 36 -> 39;
            case 37 -> 63;
            case 38 -> 33;
            case 39 -> 36;
            case 40 -> 46;
            case 41 -> 51;
            case 42 -> 55;
            case 43 -> 61;
            case 44 -> 41;
            case 45 -> 3;
            case 46 -> 19;
            case 47 -> 31;
            case 48 -> 18;
            case 49 -> 22;
            case 50 -> 59;
            case 51 -> 29;
            case 52 -> 0;
            case 53 -> 26;
            case 54 -> 54;
            case 55 -> 20;
            case 56 -> 11;
            case 57 -> 43;
            case 58 -> 37;
            case 59 -> 62;
            case 60 -> 17;
            case 61 -> 5;
            case 62 -> 45;
            default -> 57;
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
        WindowUtil2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_381() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ">\f s\u001b.\"\u0016\"/\u0001:2\u0015i>\u000524\u00103s\u00006!\u0012i\u04af";
        objectArray[1] = "1GXJCN-]Z\u0016YZ=^\u0011\u0007^I;\u001b^\nXV?AV\u000b_\u0015\u001f[V\tPO7ZQ";
        objectArray[2] = Boolean.TYPE;
        WindowUtil2.listOfString[2] = "java/lang/Boolean";
        objectArray[3] = Void.TYPE;
        WindowUtil2.listOfString[3] = "java/lang/Void";
        objectArray[4] = "B qb7N^:s>-ZN98/)RH<bb,V]>8\u04f3";
        objectArray[5] = Integer.TYPE;
        WindowUtil2.listOfString[5] = "java/lang/Integer";
        objectArray[6] = "vV~RPejL|\u000eJqzO7\u001fNy|JmRK}iH7\u00a3";
        objectArray[7] = Double.TYPE;
        WindowUtil2.listOfString[7] = "java/lang/Double";
        objectArray[8] = "7d;r\u0019\u001b+~9.\u0003\u000f;}r?\u0007\u0007=x(r\u0002\u0003(zr\u0472";
        objectArray[9] = "\u001b8\u0000S\u00104\u0007\"\u0002\u000f\n \u0017!I\u001e\u000e(\u0011$\u0013S\u00031\u001dd\u0001\u0018\u00035\u00018\u0002S\u0015(\u001a.\b\nL\u0016\u001d$\u0003\u0012\u0015";
        objectArray[10] = ".s4X[j2i6\u0004A~\"j}\u0015Ev$o'XHo(/!\u0013G{$s}\u0010Fq5/\u001a0Fq5S6\u0018Mz3d!";
        objectArray[11] = "6'LK\u0005k=(]\u0004xs./TM";
        objectArray[12] = "x\u000eX&\u000b{f\u0006Biiga\u001b";
        objectArray[13] = "\ts.v\u0004y\u0017{49cx\u0006`9cE~";
        objectArray[14] = "v@=\u001b~.}O,T\u001f vD(\u000e";
        objectArray[15] = "\n:\u0012w%}\u0016 \u0010+?i\u0006#[:;a\u0000&\u0001w6x\ff\u0007<9l\u0000:[\u0010\u0005m\u000b,\u0010+6j\t-G\u001d";
        objectArray[16] = "G@2\u0000\u0005\u001cG@%\\\t\u0013]\u000b%B\t\u0006Zzw\u001bY";
        objectArray[17] = "\u0002\u0012\u0003U]n\u001e\b\u0001\tGz\u000e\u000bJ\u0018Cr\b\u000e\u0010UFv\u001d\fJ\u0413";
        objectArray[18] = "H~";
        objectArray[19] = "J\u0014(\"R/V\u000e*~H;F\raoL3@\b;\"\u047f";
        objectArray[20] = "C,P[EP_6R\u0007_DO5\u0019\u0016[LI0C[^H\\2\u0019\u04d5";
        objectArray[21] = "`v@0d\u0011|lBl~\u0005lo\t}z\rjjS0w\u0014f*Rw8\u0010gaJ{8-[lBss";
        objectArray[22] = "q:7Z\u001c3l/ox]>t)";
        objectArray[23] = "T\u0006IP\u000b7H\u001cK\f\u0011#X\u001f\u0000\u001d\u00160^ZK\b\u001c,OZk\b\u001c,O6[\r";
        objectArray[24] = "z1 \u0004I\u0004f+\"XS\u0010v(iIW\u0018p-3\u0004R\u001ce/i\u01db";
        objectArray[25] = "FCmj}RML|%\u001aJIPzi?[";
        objectArray[26] = "\u007f\u001f}D\u000bCqCmy\u01a4,'\u0013uG\u0016\u001c{\b&\u0001";
        objectArray[27] = ")=Y^\t5~#\u0003\u001di,;7I\b\u00136,02\nQ(<mH\tTf']\b\u0002X&=%\u000e[U5F";
        objectArray[28] = "P\u001b'\u0016mYGMu\u0014\t\u0517<\u0019(H7WR\u0017:Y4(";
        objectArray[29] = "5\"^;\u0007-i9\r}zga2@l\u0000a\fpWgD`<,L4\u0002\u001d";
        objectArray[30] = "X8\u0012?M*\u0002`\u0002.=8\nx93G6\u0001k=.Q+\u0007\u0004Rw\u0001l\u001a~_,E:g9\u000btV,\u001bzZ>AW";
        objectArray[31] = "h]s/\u0007\u0010dQ~.?\u0174T\u0004y,M\u0007,_}<A";
        objectArray[32] = "T\u0015lN\u0007X\u0002Kg_~\u0007\b\n+3\u0017Y\u001a\u0000gI\u0014\\T\u001bW";
        objectArray[33] = ",Ccu\u0015O9IkeuJ.EKb\u001cY>ChtuE%Y=`\u000bI$Sa\u000f";
        objectArray[34] = "P&}m\u0012rGp/ov\u0112<&j5\fcV3`=\u001c\u0003";
        objectArray[35] = ";oVkz\u001f<$Xc\u001e\u001e\u0000mC<\"\u000ezn\u00156}";
        objectArray[36] = "7l~lw\u0003;mt0\u0018\u001c+gd=d\u001a-\n/;#\u0000.3ye(\u0011W";
        objectArray[37] = "<lj,\u007f\u0016>ge+\u0007\u00028pB6a\u0011\u000faj=j\u00178v\fn;\u001d%|q4c\r4\f";
        objectArray[38] = "<$HHDKg XD5Rp3^SITv^\u0015U\u000eNugC\u000b\u0005_\f";
        objectArray[39] = "|(5mZk*v>|#2$<H}S.M~u I#6$er\u0012R";
        objectArray[40] = "uPd\u0017b :Xw\u0013\u0007p&EB\b|g/P\u007f/nz&9>Q;$6C3\n\u007frK";
        objectArray[41] = "Sq(*NoD'z(*\u0558?q%\u007f\u0017~]&;%T";
        objectArray[42] = "Pl6\u0013t@\\`;\u0012L\u011bl8/G']\u0010{~\r0&";
        objectArray[43] = "0}*XVPb{\"\u0013&\u046f\u000e{,BX\u000414$Q\\";
        objectArray[44] = "/Ay*59tEi&D(sW\u00151|>e\u000bo2yp~;,#t+n@v3&p\u001f";
        objectArray[45] = "@\"\u0016Q~\nK&\u0010\u0004\u001b\u001aCb!\u0014z\u0010Gd\b%|\u0011Idy\u0000eHKb\tS%L^\u001e";
        objectArray[46] = "AU9\u0006o\u000bO\t);\u04e4d\u0019IcQ~\u001fCY1\n\u000f^A\u0003\"@wX\u0018\u000e1;";
        objectArray[47] = ":\u0000-8\\^4\u0012<;#_:\u001e\u0012gE\\0\u001d6ZC]2\u000fMh\u001f_h\u00072c\u001bY=b";
        objectArray[48] = "6&|AR\u0018:*q@j\u0017\n%fJ\u0000\u0005nr0VS~`%hD\u0011\u001a7st\u0017j";
        objectArray[49] = "\\CG4_2H\bF7#o6^\u0004kSa\nVXpZ\u000b";
        Object[] objectArray2 = objectArray;
        objectArray[50] = "[\u0007\u000bG\u00169LQYEr\u03807\u0004\t\u0014L,F\u0013_FN";
    }

    private static Class calcClass_338(long l, long l2) {
        Class<?> clazz = null;
        int n = WindowUtil2.calcInt_405(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            WindowUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1014(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1015(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1016(long l, long l2) {
        int n = WindowUtil2.calcInt_405(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowUtil2.calcClass_338(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowUtil2.calcClass_338(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowUtil2.calcField_1014(clazz3, string2, clazz2)) != null) {
                    WindowUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowUtil2.calcField_1015(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowUtil2.calcClass_338(1018166522657382L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1014(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1015(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1016(long l, long l2) {
        int n = WindowUtil2.calcInt_405(l, l2);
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
                clazz3 = WindowUtil2.calcClass_338(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowUtil2.calcClass_338(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowUtil2.calcMethod_1014(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowUtil2.calcClass_338(1018166522657382L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowUtil2.calcMethod_1015(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowUtil2.calcClass_338(1018166522657382L, 0L);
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

    private static MethodHandle calcMethodHandle_338(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c3' || c == '\u00f4' || c == 't' || c == '\u00ff') {
                field = WindowUtil2.calcField_1016(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 't' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = WindowUtil2.calcMethod_1016(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_421(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = WindowUtil2.calcMethodHandle_338(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_451(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WindowUtil2.class, "calcObject_421", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

