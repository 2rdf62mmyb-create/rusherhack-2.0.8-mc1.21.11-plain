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
import java.security.Key;
import java.util.ArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class SplitView
extends WindowView {
    private static final int CONST_294 = 1;
    private WindowView windowView;
    private WindowView windowView_1;
    private final double doubleValue;
    private WindowView windowView_2;
    private static final long longValue = VectorUtil.calcUtil3_2(-1869875738745590418L, 7428818324345316791L, MethodHandles.lookup().lookupClass()).calcLong_10(167209416784937L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public SplitView(String string, Window window, WindowView windowView, WindowView windowView2, double d, WindowView windowView3) {
        long l = longValue ^ 0x2A782CF83437L;
        boolean bl = WindowView.isEnabled_141();
        SplitView splitView = windowView4;
        WindowView windowView4 = windowView3;
        WindowView windowView5 = windowView3 = splitView;
        WindowView windowView6 = windowView5;
        WindowView windowView7 = windowView3;
        windowView3(string, window, new ArrayList());
        ((SplitView)windowView7).windowView = windowView;
        ((SplitView)windowView7).windowView_1 = windowView2;
        ((SplitView)windowView3).doubleValue = d;
        ((SplitView)windowView5).windowView_2 = windowView4;
        windowView5.add(((SplitView)windowView3).windowView);
        if (!bl) {
            if (((SplitView)windowView6).windowView_1 != null) {
                WindowView windowView8 = windowView3;
                windowView8.add(((SplitView)windowView8).windowView_1);
            }
            windowView6 = windowView3;
        }
        windowView6.add(((SplitView)windowView6).windowView_2);
    }

    public SplitView(String string, Window window, WindowView windowView, WindowView windowView2) {
        SplitView splitView = windowView3;
        WindowView windowView3 = windowView2;
        windowView2 = splitView;
        super(string, window, windowView, null, 0.0, windowView3);
    }

    @Override
    public void renderViewContent(double d, double d2) {
        long l = longValue ^ 0x2777C3FB620FL;
        boolean bl = WindowView.isEnabled_141();
        SplitView splitView = this;
        SplitView splitView2 = this;
        double d3 = (splitView.getViewWidth() - splitView2.doubleValue) / 2.0 - 2.0;
        double d4 = splitView2.getY() + 1.0;
        double d5 = splitView.getViewHeight() - 2.0;
        splitView.windowView.setX(this.getX() + 1.0);
        this.windowView.setY(d4);
        SplitView splitView3 = this;
        splitView3.windowView.setViewWidth(d3);
        splitView3.windowView.setViewHeight(d5);
        splitView3.getHandler().getViewHandler().handleRenderViewContent(this.windowView, d, d2);
        WindowView windowView = splitView.windowView_1;
        if (!bl) {
            if (windowView != null) {
                this.windowView_1.setX(this.getX() + 1.0 + d3 + 1.0);
                this.windowView_1.setY(d4);
                SplitView splitView4 = this;
                SplitView splitView5 = this;
                splitView4.windowView_1.setViewWidth(splitView5.doubleValue);
                splitView4.windowView_1.setViewHeight(d5);
                splitView5.getHandler().getViewHandler().handleRenderViewContent(this.windowView_1, d, d2);
            }
            windowView = this.windowView_2;
        }
        windowView.setX(this.getX() + this.getViewWidth() - 1.0 - d3);
        this.windowView_2.setY(d4);
        SplitView splitView6 = this;
        splitView6.windowView_2.setViewWidth(d3);
        splitView6.windowView_2.setViewHeight(d5);
        splitView6.getHandler().getViewHandler().handleRenderViewContent(this.windowView_2, d, d2);
        if (bl) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public SplitView(Window window, WindowView windowView, WindowView windowView2) {
        long l = longValue ^ 0xF1E0DE708FEL;
        SplitView splitView = windowView3;
        WindowView windowView3 = windowView2;
        windowView2 = splitView;
        super(string, window, windowView, windowView3);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[31];
        listOfString = new String[31];
        SplitView.doVoid_167();
        long l = longValue ^ 0x2FEF5CB069E4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("7\u009c\u00f9\u0003c\u0083\u007f\u00e3".getBytes("ISO-8859-1"));
                string = SplitView.calcString_98(byArray3).intern();
                SplitView.listOfString[1] = "java/lang/Double";
                SplitView.listOfString[3] = "java/lang/Void";
                SplitView.listOfString[5] = "java/lang/Boolean";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_90(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_98(byte[] byArray) {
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

    private static int calcInt_175(long l, long l2) {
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
            case 0 -> 44;
            case 1 -> 22;
            case 2 -> 20;
            case 3 -> 53;
            case 4 -> 60;
            case 5 -> 1;
            case 6 -> 40;
            case 7 -> 27;
            case 8 -> 62;
            case 9 -> 30;
            case 10 -> 12;
            case 11 -> 2;
            case 12 -> 31;
            case 13 -> 19;
            case 14 -> 16;
            case 15 -> 7;
            case 16 -> 42;
            case 17 -> 14;
            case 18 -> 59;
            case 19 -> 38;
            case 20 -> 21;
            case 21 -> 15;
            case 22 -> 55;
            case 23 -> 3;
            case 24 -> 0;
            case 25 -> 37;
            case 26 -> 25;
            case 27 -> 49;
            case 28 -> 51;
            case 29 -> 33;
            case 30 -> 4;
            case 31 -> 47;
            case 32 -> 56;
            case 33 -> 6;
            case 34 -> 32;
            case 35 -> 24;
            case 36 -> 29;
            case 37 -> 23;
            case 38 -> 48;
            case 39 -> 43;
            case 40 -> 35;
            case 41 -> 50;
            case 42 -> 17;
            case 43 -> 45;
            case 44 -> 34;
            case 45 -> 61;
            case 46 -> 8;
            case 47 -> 11;
            case 48 -> 18;
            case 49 -> 5;
            case 50 -> 36;
            case 51 -> 41;
            case 52 -> 9;
            case 53 -> 46;
            case 54 -> 10;
            case 55 -> 26;
            case 56 -> 58;
            case 57 -> 28;
            case 58 -> 13;
            case 59 -> 57;
            case 60 -> 63;
            case 61 -> 39;
            case 62 -> 54;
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
        SplitView.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_167() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "]\u0011yp7\u0005A\u000b{,-\u0011Q\b0=)\u0019W\rjp$\u0000[Mk7k\u0007[\rz12^Q\fp* \u001eFMI7+\u0014]\u0014]1+\u0004W\rj";
        objectArray[1] = Double.TYPE;
        SplitView.listOfString[1] = "java/lang/Double";
        objectArray[2] = "G%\u0001-d<[?\u0003q~(K<H`z M9\u0012-w9Ay\u0013j8>A9\u0002lag^>\u0003t8\u001eA9\u0002la\u001fA2\u0011";
        objectArray[3] = Void.TYPE;
        SplitView.listOfString[3] = "java/lang/Void";
        objectArray[4] = "j\u0003\u0000^GFv\u0019\u0002\u0002]Rf\u001aI\u0013ZA`_\u0014\u0015AGl\u001f\u0000^fVq\u0005\u000e\u001eR";
        objectArray[5] = Boolean.TYPE;
        SplitView.listOfString[5] = "java/lang/Boolean";
        objectArray[6] = "\be\n:Y!\u0014\u007f\bfC5\u0004|CwG=\u0002y\u0019:J$\u000e9\u0018}\u0005#\u000ey\t{\\z0~\u0003pD#/v\u0003pG1\u0015U\fgN";
        objectArray[7] = "u|uAV*ifw\u001dL>ye<\fH6\u007f`fAE/s g\u0006\n(s`v\u0000Sqlgw\u0018\n\fjb{\u001br6\u007fy";
        objectArray[8] = "a\u0016P%FVa\u0016GyJY{]GgJL|,\u0015>\u001a";
        objectArray[9] = "4LeT\u007f\u001b(Vg\be\u000f8U,\u0019a\u0007>PvTl\u001e2\u0010w\u0013#\u00192Pf\u0015z@\fWl\u001eb\u0019\rWg\rE\u000f5Zn\u001f\u007f,:Mg";
        objectArray[10] = "ZE\u0010o\u0000,QJ\u0001 a\"ZA\u0005z";
        objectArray[11] = "#];B^o?DexL8=t\u0003AH59@y\u0003\u0019$y%";
        objectArray[12] = "|\u0017/\b\u0011\u0006/Q)\u0007z\u0014(\u0013\rV\u0017\u0010\u0005\u00022X\u001a\u0013EV8W\u0002\n?\u0014iFBo\u007f\u00055H\u001c^5T8^z";
        objectArray[13] = "\u0000858w7S~37\u001c%T<\u0017fq!f!%{|^\u0000+)\u007fy$Bz8?\u001cdS&6a-.\u0002+ \u0007";
        objectArray[14] = "\u0006MZ\u007f$QU\u000b\\pOQSY&\"7\u0000\u0005H\u001c>.^?\u000fL&0^\u000eE\u001d+&8";
        objectArray[15] = "Gq\u001bU\u0005O\u00194\u0011\u0001{\u03ac}6MX\t\u000f\u001du\u0016Q\u0010w";
        objectArray[16] = "%\u0011\u0011|\u0016?vW\u0017s}9q\u0015-*\u001b:x\u0004\u0017CA7-\u0004R2L.}\u0017m";
        objectArray[17] = "\u001fL\u0013>oVSCNg\u000e\u0460\"KV&1\u0006K\u0018\u0010 >";
        objectArray[18] = "w>\u000eC\u0005*;1S\u001adxJ>\f\u0018\u0003p{;\n\u001c\r\u0011t?\f@\u0005 q9\bNd";
        objectArray[19] = "9\u0013\u000b>H\u0002u\u001cVg)\u0166\u0004\u0014N&\u0016RmG\b \u0019";
        objectArray[20] = "\u001e\u0007g\u001eQU\u0002\u001e9$C\u0002\u0000/_\u001dG\u000f\u0004\u001a%_\u0016\u001eD\u007f";
        objectArray[21] = "~_+41\\2PvmP\u04fcCXn,o\f*\u000b(*`";
        objectArray[22] = "8\u001b(\fh+$\u0002v6n|&2\u0010\u000f~q\"\u0006jM/`bc)]ui?\u0019k\fd)Z";
        objectArray[23] = "\u001b2,\u0019,o\u0016+|\n\u0013qJ/C\u0015~ag:{\u0018ws]S#\u0018-a\u001e-c\u0016c&'";
        objectArray[24] = "@`.Yd1\u0000n`\u001e]/\u0017j|B0\u0015\u0013j|K'\u0011\u001faom:)\u0002avZ]v\u0006p/M4%@v &d$\u001etu\\&u\u000f4\u0010\u001f6/\u0006ij]g>F\f*L;0\u0018=`\u001d6&~";
        objectArray[25] = "C}\u0019Y\u001d\u001b\u000frD\u0000|\u029a~zO]\u0004E\u00048\u001eLD";
        objectArray[26] = "h(%GBy6m/\u0013<\u01a5RosJN92,(CWAh9/WZp\"h\"A<";
        objectArray[27] = "'e<a\f|;|b[\n+9M\u0004b\u001a&=x~ K7}\u001d=0\u0011> g\u007fa\u0000~E";
        objectArray[28] = "\u00010SNa\u007fRvUA\n\u017a8t\u0015\u0013xnX7N\u001aa\u0016";
        objectArray[29] = ">k4o\u0004Ym-2`o_jo\u00161\u0002OG~)?\u000fL\u0007*#0\u0017U}hr!W0";
        Object[] objectArray2 = objectArray;
        objectArray[30] = ">~=\u001f\u0010-m8;\u0010{+jz\u001fA\u0016;Xg-\\\u001bD>m!X\u001e>|<0\u0018{";
    }

    private static Class calcClass_167(long l, long l2) {
        Class<?> clazz = null;
        int n = SplitView.calcInt_175(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            SplitView.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_501(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_502(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_503(long l, long l2) {
        int n = SplitView.calcInt_175(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = SplitView.calcClass_167(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SplitView.calcClass_167(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SplitView.calcField_501(clazz3, string2, clazz2)) != null) {
                    SplitView.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SplitView.calcField_502(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SplitView.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SplitView.calcClass_167(767196280494920L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_501(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_502(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_503(long l, long l2) {
        int n = SplitView.calcInt_175(l, l2);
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
                clazz3 = SplitView.calcClass_167(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SplitView.calcClass_167(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SplitView.calcMethod_501(clazz, string, clazz2, n2, classArray2)) != null) {
                        SplitView.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SplitView.calcClass_167(767196280494920L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SplitView.calcMethod_502(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SplitView.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SplitView.calcClass_167(767196280494920L, 0L);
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

    private static MethodHandle calcMethodHandle_167(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'p' || c == '\u00b5' || c == '\u00f8' || c == '\u00d5') {
                field = SplitView.calcField_503(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'p' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00b5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f8' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = SplitView.calcMethod_503(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'k' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_200(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SplitView.calcMethodHandle_167(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_205(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SplitView.class, "calcObject_200", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

