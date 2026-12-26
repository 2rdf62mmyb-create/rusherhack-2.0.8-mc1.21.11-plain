/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.IdentifierException;
import net.minecraft.client.gui.screens.Screen;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.impl.ElementBaseUtil;
import org.rusherhack.client.impl.ScreenUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil10;
import org.rusherhack.local.LocalAccess;

public final class VoidUtil
extends ElementBaseUtil {
    private final ScreenUtil screenUtil;
    private static final long longValue = VectorUtil.calcUtil3_2(-2141236420928009683L, 670431375187960869L, MethodHandles.lookup().lookupClass()).calcLong_10(26798742914307L);
    private static final Object[] listOfObject = new Object[44];
    private static final String[] listOfString = new String[44];

    @Override
    public boolean isEnabled_3() {
        long l = longValue ^ 0x76381F977D83L;
        if (Globals.Minecraft.screen == this.screenUtil) {
            return (3 & 5) != 0;
        }
        return false;
    }

    public VoidUtil(VoidUtil10 voidUtil10, ScreenUtil object) {
        VoidUtil voidUtil = object2;
        Object object2 = object;
        object = voidUtil;
        ((ElementBaseUtil)object)(voidUtil10);
        ((VoidUtil)object).screenUtil = object2;
    }

    @Override
    public double getWidth() {
        long l = longValue ^ 0x6977876FAF24L;
        return this.getHeight();
    }

    @Override
    public double getHeight() {
        long l = longValue ^ 0x7739FB331ACEL;
        int[] nArray = VoidUtil10.getIntArray_24();
        VoidUtil voidUtil = this;
        if (nArray != null) {
            if (voidUtil.screenUtil.getIGraphic() != null) {
                return 30.0 + this.getFontRenderer().getFontHeight() / 2.0;
            }
            voidUtil = this;
        }
        return voidUtil.getFontRenderer().getFontHeight() + 2.0;
    }

    @Override
    public void method() {
        long l = longValue ^ 0x371555E2EB14L;
        VoidUtil voidUtil = screenUtil;
        Screen class_4372 = Globals.Minecraft.screen;
        if (class_4372 != voidUtil.screenUtil) {
            ScreenUtil screenUtil = voidUtil.screenUtil;
            screenUtil.setclass_437(class_4372);
            Globals.Minecraft.method_1507((Screen)screenUtil);
        }
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        long l = longValue ^ 0x5752D16572C8L;
        VoidUtil voidUtil = object2;
        Object object2 = object;
        Object object3 = object = voidUtil;
        IRenderer2D iRenderer2D = ((ElementBaseUtil)object3).getRenderer();
        IFontRenderer iFontRenderer = ((ElementBaseUtil)object3).getFontRenderer();
        object2 = ((RenderContext)object2).pose();
        IGraphic iGraphic = ((VoidUtil)object3).screenUtil.getIGraphic();
        String string = ((VoidUtil)object3).screenUtil.getDisplayName();
        int[] nArray = VoidUtil10.getIntArray_24();
        if (nArray != null) {
            if (iGraphic != null) {
                double d3;
                double d4 = d3 = ((VoidUtil)object).getHeight() / 2.0 - 12.0;
                iRenderer2D.drawGraphicRectangle(iGraphic, d4, d4 - 3.0, 24.0, 24.0);
                d3 = iFontRenderer.getStringWidth(string) * 0.6;
                d3 = 0.5 + ((VoidUtil)object).getWidth() / 2.0 - d3 / 2.0;
                object2.pushMatrix();
                object2.translate((float)d3, 28.0f);
                object2.scale(0.6f, 0.6f);
                iFontRenderer.drawString(string, 0.0, 0.0, -1, (3 & 5) != 0);
                object2.popMatrix();
                return;
            }
            iFontRenderer.drawString(string, 1.0, 1.0, -1, 3 >> 1);
        }
    }

    static {
        VoidUtil.doVoid_393();
    }

    private static IdentifierException calcclass_151_184(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_417(long l, long l2) {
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
            case 0 -> 34;
            case 1 -> 42;
            case 2 -> 55;
            case 3 -> 52;
            case 4 -> 18;
            case 5 -> 59;
            case 6 -> 41;
            case 7 -> 13;
            case 8 -> 2;
            case 9 -> 57;
            case 10 -> 43;
            case 11 -> 61;
            case 12 -> 3;
            case 13 -> 37;
            case 14 -> 15;
            case 15 -> 25;
            case 16 -> 53;
            case 17 -> 31;
            case 18 -> 46;
            case 19 -> 16;
            case 20 -> 6;
            case 21 -> 54;
            case 22 -> 4;
            case 23 -> 48;
            case 24 -> 39;
            case 25 -> 8;
            case 26 -> 10;
            case 27 -> 32;
            case 28 -> 24;
            case 29 -> 30;
            case 30 -> 23;
            case 31 -> 11;
            case 32 -> 22;
            case 33 -> 35;
            case 34 -> 1;
            case 35 -> 50;
            case 36 -> 29;
            case 37 -> 38;
            case 38 -> 47;
            case 39 -> 20;
            case 40 -> 27;
            case 41 -> 40;
            case 42 -> 63;
            case 43 -> 60;
            case 44 -> 14;
            case 45 -> 21;
            case 46 -> 0;
            case 47 -> 12;
            case 48 -> 56;
            case 49 -> 19;
            case 50 -> 26;
            case 51 -> 36;
            case 52 -> 5;
            case 53 -> 33;
            case 54 -> 51;
            case 55 -> 44;
            case 56 -> 17;
            case 57 -> 49;
            case 58 -> 28;
            case 59 -> 62;
            case 60 -> 58;
            case 61 -> 7;
            case 62 -> 45;
            default -> 9;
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
        VoidUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_393() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "8<?\u0018\u0010u:\"v{\u001bn%' \u0005\u0002(1\u001d,W\u0019q";
        objectArray[1] = "xopfb\u0012dur:x\u0006tv9+|\u000erscfy\ngq9\u00bb";
        objectArray[2] = "*=@5cq6'Biye&$\tx}m !S5pt,aU~\u007f` =\t}~j1an]~j1\u001dBuua7*U";
        objectArray[3] = "A51;\u001ck]/3g\u0006\u007fM,xv\u0002wK)\";\u0007s^+x\u00e7";
        objectArray[4] = Double.TYPE;
        VoidUtil.listOfString[4] = "java/lang/Double";
        objectArray[5] = "\t\u0018U\baG\u0015\u0002WT{S\u0005\u0001\u001cE\u007f[\u0003\u0004F\brB\u000fD@C}V\u0003\u0018\u001coAW\b\u000eWTv@T.";
        objectArray[6] = "7g\r|Z\\+}\u000f @H;~D1D@={\u001e|IY1;\u00187FM=gD\u0000MG<p\u0018\u0011GG,p\u0012&";
        objectArray[7] = "W\u00186c\u00154\\\u0017',h,O\u0010.e";
        objectArray[8] = Float.TYPE;
        VoidUtil.listOfString[8] = "java/lang/Float";
        objectArray[9] = "{\u0012\u000ei`'y\fG\nk<f\t\u0011trzr";
        objectArray[10] = "b_ZIYHb_M\u0015UGx\u0014M\u000bUR\u007fe\u001fR\u0005";
        objectArray[11] = "(\u0016N2t\u001d4\fLnn\t$\u000f\u0007\u007fj\u0001\"\n]2o\u00057\b\u0007\u010f";
        objectArray[12] = Integer.TYPE;
        VoidUtil.listOfString[12] = "java/lang/Integer";
        objectArray[13] = Boolean.TYPE;
        VoidUtil.listOfString[13] = "java/lang/Boolean";
        objectArray[14] = "VU\u0018-}XJO\u001aqgLZLQ`cD\\I\u000b-n]P\t\rfaI\\UQd}LIO\u0016`!d~U\u001esgDZ";
        objectArray[15] = "IP_;\u001f\u0018UJ]g\u0005\fEI\u0016v\u0001\u0004CLL;\u0004\u0000VN\u0016\u047d";
        objectArray[16] = "#h";
        objectArray[17] = Void.TYPE;
        VoidUtil.listOfString[17] = "java/lang/Void";
        objectArray[18] = "\u001bY-^\u0002\u001c\u001bY:\u0002\u000e\u0013\u0001\u0012:\u001c\u000e\u0006\u0006cmCX";
        objectArray[19] = "F|}_^`F|j\u0003Ro\\7j\u001dRz[F:@\u0003";
        objectArray[20] = "t\u001a\u000b\u0007<*h\u0000\t[&>x\u0003BJ\"6~\u0006\u0018\u0007//rF+E!=z\u0004\u001f";
        objectArray[21] = "L\u0004_$$2G\u000bNkE<L\u0000J1";
        objectArray[22] = "d\u0012.AZY}\b:~G\u000f{--\u0002E\tsh#\u0004UWfY:\u001eAh";
        objectArray[23] = "?\t81-[(B.^~\u000e>|;8m9/T03k\u000e82e:{\u00192_31)\u0013B";
        objectArray[24] = "*F\"\u0018[0iI1Ca!}\u000b\u001aL\u0000!p\u000bZ\u001a\u000eujH%H\u001d6iw";
        objectArray[25] = "\u0017\u0010\u007f=\u0010\u0018\u0000[iRCM\u0016qv4@M\u0010FaR\u0017@SPe(FJTU\u001b";
        objectArray[26] = "K \u000bG\"\u0014G \u0010\u0007\u0018Q\u00106\u00148\u007fS\u001dr\u001c\tfI\tM";
        objectArray[27] = "j\u0003\u0018\\@\u0014<\bJV0\u0016>\u001b)ZJ\u00185\b-G\\\u00053gO\u0017B\u0010l^IF\t\u001dS\\\u001d\u001dJF,\u000e\u000e^Iy";
        objectArray[28] = "y]:\u000bpS`G.4n\twC=4(\u0013\"\u0017=_i\u000e!YP\td^.J;Hy]`'nSz\u0002xZ=D~\u0003\u001e";
        objectArray[29] = "oPr\u0017c#,_aLY4U^:W'1/\u001ekC%]jQsP5'*\u0000gRY";
        objectArray[30] = "-=x;^Jcg%5%OppQ0^Xyel\u0017LEp\f `WI\"5&1\u001cD\u001d";
        objectArray[31] = "|$!\u0004{82~|\n\u0000\u02eaL~$Rdk&$.\u0016fR&e6P0lwg*\n\u0000";
        objectArray[32] = "<lN\u001c%X%vZ#<\u00132p_G)\u00156\u0016\u0019R|Y6}XO\u007f\u0017[+U\u001fp\u00040jH\u001c>ieqKC&\u00146fOB@";
        objectArray[33] = "Fte\u0018,W\u0005{vC\u0016\u03d5|u,D|R\u0016;v\u0019r";
        objectArray[34] = "L&%?$\u0007\u00193`yA\u0019M#?\"-+\u0019bgzA\u0017@c;|+MJ'9E+\fRao{z\u000eN;_";
        objectArray[35] = "G|?-t6\u0011wm'\u00047\u0004q*\fx!\u001f~:W9j\fqjn?;G|Ulk`\u0004'*>x#\u0007\u0018n8?!Ag<+|\"~(>iae\u0004);n\u007f[O}?%h9\u0002ei%\u0004`\u0011#/h{2\u0002`,W";
        objectArray[36] = "Y6G8yH\f#\u0002~\u001c]T\"Y.K\n\nr\u0000BwS\t+\u0004(-YM)";
        objectArray[37] = "P]m/W$IGy\u0010JhLGByNoVW\u0007wH\u007f\bB6nRk7";
        objectArray[38] = "\rzx_\u0019@C %Qb\u021f=zgJ\b\u0017W)q^\r*";
        objectArray[39] = "Rb?kT\rBq4)9\u0002;y'3E\u0019Yo2kCf";
        objectArray[40] = ";GO\u007fQJ2\u0013I!oC=z\u0019?\u0015\\3\u0001L*P\u001a";
        objectArray[41] = "N\u001e`zA\u0013\u0018\u00152p1\u0011\u001a\u0006DgW\u00027\u0017koQ\u0002wAe;KA\b\u0013vxH~";
        objectArray[42] = "A\r2!\u0010\u0007\u0010\u00075$n\u0011\u0000\u0004t\u0015\u0014\u0014\u0002\rj14\u0010\u0011\u0011b<\u0001\u0019\u0017m: \u0011\u0017G\u0007i6\u0005\u0012zVda\u0014B\u0005\u0004w\"\u0017}A\u00020 Q\u0002\u0013\u0011s#nF\u0015Vqe\u0011\u0014\u0006\u0015rZU\u0012A\u00174%\u0007\u0001\u0002\u0014\u000b0\u001e\u000fD]5a\u001c\u0013\u001em";
        Object[] objectArray2 = objectArray;
        objectArray[43] = "\u000e%@H\u0013LM*S\u0013)]Yhg\u0010ENT\u0014\u0003\u001e\u0012H\u000bkQ\rQK4";
    }

    private static Class calcClass_350(long l, long l2) {
        Class<?> clazz = null;
        int n = VoidUtil.calcInt_417(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            VoidUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1050(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1051(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1052(long l, long l2) {
        int n = VoidUtil.calcInt_417(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = VoidUtil.calcClass_350(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VoidUtil.calcClass_350(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VoidUtil.calcField_1050(clazz3, string2, clazz2)) != null) {
                    VoidUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VoidUtil.calcField_1051(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VoidUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VoidUtil.calcClass_350(1541445644652789L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1050(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1051(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1052(long l, long l2) {
        int n = VoidUtil.calcInt_417(l, l2);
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
                clazz3 = VoidUtil.calcClass_350(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VoidUtil.calcClass_350(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VoidUtil.calcMethod_1050(clazz, string, clazz2, n2, classArray2)) != null) {
                        VoidUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VoidUtil.calcClass_350(1541445644652789L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VoidUtil.calcMethod_1051(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VoidUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VoidUtil.calcClass_350(1541445644652789L, 0L);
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

    private static MethodHandle calcMethodHandle_350(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c1' || c == '$' || c == '\u00d2' || c == '\u00d5') {
                field = VoidUtil.calcField_1052(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '$' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = VoidUtil.calcMethod_1052(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 's' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_438(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = VoidUtil.calcMethodHandle_350(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_469(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VoidUtil.class, "calcObject_438", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

