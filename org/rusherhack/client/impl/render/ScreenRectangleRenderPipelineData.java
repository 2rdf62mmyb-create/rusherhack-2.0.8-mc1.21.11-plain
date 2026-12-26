/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.ObjectsData;
import org.rusherhack.client.impl.render.ObjectsData2;
import org.rusherhack.local.LocalAccess;

public final class ScreenRectangleRenderPipelineData
extends Record
implements GuiElementRenderState {
    private final ScreenRectangle ScreenRectangle;
    private final RenderPipeline renderPipeline;
    private final ScreenRectangle class_8030_1;
    private final TextureSetup TextureSetup;
    private final int intValue;
    private final List<ObjectsData2> list;
    private final Matrix3x2f matrix3x2f;
    private final int intValue_1;
    private static final long longValue = VectorUtil.calcUtil3_2(-3178943731848862131L, -26877300796055706L, MethodHandles.lookup().lookupClass()).calcLong_10(214549679234285L);
    private static final Object[] listOfObject = new Object[42];
    private static final String[] listOfString = new String[42];

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ScreenRectangleRenderPipelineData.class, "\u040e;\u0266;\u01a1;\u049f;\u01cf;\u04b1;\u03b7;\u0392", "renderPipeline", "TextureSetup", "ScreenRectangle", "class_8030_1", "matrix3x2f", "intValue_1", "intValue", "list"}, this);
    }

    public int getInt_51() {
        long l = longValue ^ 0x13C7FA01AF4AL;
        return this.intValue_1;
    }

    @Override
    public final boolean equals(Object object) {
        ScreenRectangleRenderPipelineData screenRectangleRenderPipelineData = object2;
        Object object2 = object;
        object = screenRectangleRenderPipelineData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ScreenRectangleRenderPipelineData.class, "\u040e;\u0266;\u01a1;\u049f;\u01cf;\u04b1;\u03b7;\u0392", "renderPipeline", "TextureSetup", "ScreenRectangle", "class_8030_1", "matrix3x2f", "intValue_1", "intValue", "list"}, object, object2);
    }

    public ScreenRectangle bounds() {
        long l = longValue ^ 0x1927A33921E0L;
        return this.class_8030_1;
    }

    public ScreenRectangle scissorArea() {
        long l = longValue ^ 0x563253E38832L;
        return this.ScreenRectangle;
    }

    private ScreenRectangleRenderPipelineData(RenderPipeline renderPipeline, TextureSetup class_112312, ScreenRectangle class_80302, ScreenRectangle class_80303, Matrix3x2f matrix3x2f, int n, int n2, List<ObjectsData2> object) {
        ScreenRectangleRenderPipelineData screenRectangleRenderPipelineData = object2;
        Object object2 = object;
        Object object3 = object = screenRectangleRenderPipelineData;
        Object object4 = object;
        Object object5 = object;
        Object object6 = object;
        ((Record)object)();
        ((ScreenRectangleRenderPipelineData)object6).renderPipeline = renderPipeline;
        ((ScreenRectangleRenderPipelineData)object6).TextureSetup = class_112312;
        ((ScreenRectangleRenderPipelineData)object5).ScreenRectangle = class_80302;
        ((ScreenRectangleRenderPipelineData)object5).class_8030_1 = class_80303;
        ((ScreenRectangleRenderPipelineData)object4).matrix3x2f = matrix3x2f;
        ((ScreenRectangleRenderPipelineData)object4).intValue_1 = n;
        ((ScreenRectangleRenderPipelineData)object3).intValue = n2;
        ((ScreenRectangleRenderPipelineData)object3).list = object2;
    }

    public void method_70917(VertexConsumer class_45882) {
        Iterator<ObjectsData2> iterator;
        long l = longValue ^ 0x5C053174F612L;
        ScreenRectangleRenderPipelineData screenRectangleRenderPipelineData = record;
        Iterator<ObjectsData2> iterator2 = iterator = screenRectangleRenderPipelineData.list.iterator();
        while (iterator2.hasNext()) {
            ObjectsData2 objectsData2 = iterator.next();
            Record record = objectsData2.getObjectsData();
            float f = (float)(objectsData2.getDouble_16() + ((ObjectsData)record).getDouble_13());
            float f2 = (float)(objectsData2.getDouble_17() + ((ObjectsData)record).getDouble_11());
            float f3 = (float)((double)f + ((ObjectsData)record).getDouble_15());
            float f4 = (float)((double)f2 + ((ObjectsData)record).getDouble_12());
            iterator2 = iterator;
            Record record2 = record;
            float f5 = ((float)((ObjectsData)record2).getInt_41() + 0.5f) / (float)screenRectangleRenderPipelineData.intValue_1;
            float f6 = ((float)((ObjectsData)record2).getInt_42() + 0.5f) / (float)screenRectangleRenderPipelineData.intValue;
            float f7 = ((float)(((ObjectsData)record2).getInt_41() + ((ObjectsData)record).getInt_43()) - 0.5f) / (float)screenRectangleRenderPipelineData.intValue_1;
            float f8 = ((float)(((ObjectsData)record2).getInt_42() + ((ObjectsData)record).getInt_40()) - 0.5f) / (float)screenRectangleRenderPipelineData.intValue;
            class_45882.method_70815((Matrix3x2fc)screenRectangleRenderPipelineData.matrix3x2f, f, f2).method_22913(f5, f6).method_39415(objectsData2.getInt_48());
            class_45882.method_70815((Matrix3x2fc)screenRectangleRenderPipelineData.matrix3x2f, f, f4).method_22913(f5, f8).method_39415(objectsData2.getInt_48());
            class_45882.method_70815((Matrix3x2fc)screenRectangleRenderPipelineData.matrix3x2f, f3, f4).method_22913(f7, f8).method_39415(objectsData2.getInt_48());
            class_45882.method_70815((Matrix3x2fc)screenRectangleRenderPipelineData.matrix3x2f, f3, f2).method_22913(f7, f6).method_39415(objectsData2.getInt_48());
        }
    }

    public Matrix3x2f getMatrix3x2f() {
        long l = longValue ^ 0x733827CF1195L;
        return this.matrix3x2f;
    }

    public int getInt_52() {
        long l = longValue ^ 0x5BADD6F6FED6L;
        return this.intValue;
    }

    public RenderPipeline pipeline() {
        long l = longValue ^ 0x2F6D43CEF4BBL;
        return this.renderPipeline;
    }

    public TextureSetup textureSetup() {
        long l = longValue ^ 0x4746982CF9EDL;
        return this.TextureSetup;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ScreenRectangleRenderPipelineData.class, "\u040e;\u0266;\u01a1;\u049f;\u01cf;\u04b1;\u03b7;\u0392", "renderPipeline", "TextureSetup", "ScreenRectangle", "class_8030_1", "matrix3x2f", "intValue_1", "intValue", "list"}, this);
    }

    public List<ObjectsData2> getList() {
        long l = longValue ^ 0x284B764F1A8BL;
        return this.list;
    }

    static {
        ScreenRectangleRenderPipelineData.doVoid_329();
    }

    private static int calcInt_343(long l, long l2) {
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
            case 0 -> 11;
            case 1 -> 52;
            case 2 -> 39;
            case 3 -> 1;
            case 4 -> 8;
            case 5 -> 51;
            case 6 -> 38;
            case 7 -> 28;
            case 8 -> 2;
            case 9 -> 62;
            case 10 -> 13;
            case 11 -> 40;
            case 12 -> 5;
            case 13 -> 24;
            case 14 -> 61;
            case 15 -> 18;
            case 16 -> 60;
            case 17 -> 26;
            case 18 -> 57;
            case 19 -> 41;
            case 20 -> 21;
            case 21 -> 20;
            case 22 -> 30;
            case 23 -> 29;
            case 24 -> 22;
            case 25 -> 10;
            case 26 -> 53;
            case 27 -> 19;
            case 28 -> 9;
            case 29 -> 49;
            case 30 -> 54;
            case 31 -> 50;
            case 32 -> 27;
            case 33 -> 25;
            case 34 -> 58;
            case 35 -> 3;
            case 36 -> 34;
            case 37 -> 45;
            case 38 -> 47;
            case 39 -> 16;
            case 40 -> 35;
            case 41 -> 6;
            case 42 -> 42;
            case 43 -> 43;
            case 44 -> 46;
            case 45 -> 31;
            case 46 -> 7;
            case 47 -> 4;
            case 48 -> 17;
            case 49 -> 12;
            case 50 -> 33;
            case 51 -> 48;
            case 52 -> 59;
            case 53 -> 36;
            case 54 -> 32;
            case 55 -> 56;
            case 56 -> 14;
            case 57 -> 63;
            case 58 -> 37;
            case 59 -> 44;
            case 60 -> 0;
            case 61 -> 55;
            case 62 -> 23;
            default -> 15;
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
        ScreenRectangleRenderPipelineData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_329() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "I~\u000b\u007fF\\Ud\t#\\HEgB2X@Cb\u0018\u007f]DV`B#QGBi\u001e\u007f\u0427";
        objectArray[1] = Integer.TYPE;
        ScreenRectangleRenderPipelineData.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "\bQ\u000fsk\b\u0016Y\u0015<\t\u0014\u0011D";
        objectArray[3] = "&\\1A`?&\\&\u001dl0<\u0017&\u0003l%;f}_>f";
        objectArray[4] = "\u007f\n!:]@v\u0004\"s\u001eMp\u00046q\u0003K2\u0015%dUCu\u000b):bJr\u0001)f`Fl\u0000 }^J";
        objectArray[5] = "y\u0006\u0001\u0006$\u0011{\u0018He/\nd\u001d\u001e\u001b6Lp";
        objectArray[6] = "A\u0018nKKCA\u0018y\u0017GL[Sy\tGY\\\"+T\u0014\u0019\u001e";
        objectArray[7] = "\\+HphO@1J,r[P2\u0001=vSV7[psWC5\u0001,\u007fTW<]p\u0225";
        objectArray[8] = Double.TYPE;
        ScreenRectangleRenderPipelineData.listOfString[8] = "java/lang/Double";
        objectArray[9] = "~\u001fN\u0011gKb\u0005LM}_r\u0006\u0007\\yWt\u0003]\u0011|Sa\u0001\u0007MpPu\b[\u0011\u041d";
        objectArray[10] = ",)WW0i2!M\u0018Wh#:@Bqn";
        objectArray[11] = "[HXI\buPGI\u0006i{[LM\\";
        objectArray[12] = "\u000ej\u001eM\u0011D\u000ej\t\u0011\u001dK\u0014!\t\u000f\u001d^\u0013P^VD\u0015";
        objectArray[13] = "y?SE\u0014\u0011{!\u001a&\u001f\nd$LX\u0006Lp.";
        objectArray[14] = Float.TYPE;
        ScreenRectangleRenderPipelineData.listOfString[14] = "java/lang/Float";
        objectArray[15] = Boolean.TYPE;
        ScreenRectangleRenderPipelineData.listOfString[15] = "java/lang/Boolean";
        objectArray[16] = ")d\u0019w\u0015e8$@\u0014\u04c5\u0019\u007f7\u0007jL|+!\u000f,";
        objectArray[17] = "\t\u0001\u0010%{4\u0005@\b\u007f\u0005\u01454\u0004\u0001(e=\r^\u0019{j]";
        objectArray[18] = "2G{4K\f5L}l&\u0273\f\u001ftfF\u001d5El5I}";
        objectArray[19] = "{B]En`j\u0002\u0004&\u03b8\u001c-\u0011CX7yy\u0007K\u001e";
        objectArray[20] = "\fR\u000fu\u007f\u007fBQ\f \u0018(^HLN'7R\u0004O?%\u007fBI0";
        objectArray[21] = "*/\u0000^\u0003q;oY=\u03f0\r|lY@Uc#wWO";
        objectArray[22] = "\u0010Q\u0006q\u000ba\u001eY\f-1xM]\\.]J\u001f\u0019\fp\f\u001d\u0011EQ2\\eNGB;1,]OS3RbR\\RI\u0000`NNF*No]O<yA'\u0018\u001b@wI-D!";
        objectArray[23] = "\u0014d3\\H\u0013\u001al9\u0000r\nIhi\u0003\u001e8\u001e.8]Io\u0015ig\u000b\b\f[ft\nr^Yzf\u001e\u0011\u0010VigdB\u001f\u001e,3\u0018L\u0017\u0014p\t";
        objectArray[24] = ";(r5\u0000dd3|:?k~96!CmxTs\"\u00001ee=!\u0003d\u0002";
        objectArray[25] = "x\u0006\u0018F'c6\u0005\u001b\u0013@2.\u0017a\u00100.G\u0005X\u0003$jw\u0013KCxR";
        objectArray[26] = "sy\u0010\u001c\r@b9I\u007f\u04f3<&)\u001c\u0002\u0002[|>H\u0018";
        objectArray[27] = "[\u0013{\u001b>\u000bWRcA@\u040ff\u0012w\u0006>R\u0003Fa\u000exb";
        objectArray[28] = "Do\u0016p!$H.\u000e*_\u0080yj\u0007}?-@0\u001f.0M";
        objectArray[29] = "s]1L\u0005l\u007f\u001c)\u0016{\u00f6N\\=Q\u00055+\b+YC\u0005";
        objectArray[30] = "n\u001b\u0000_X\rbZ\u0018\u0005&\u0498S\u001a\fBXT6N\u001aJ\u001ed";
        objectArray[31] = "/<?-.p>|fN\u01ee\fzl33!k {g)";
        objectArray[32] = "-\u0001\t\u000e,\u001b!@\u0011TR\u03a1\u0010\u0004\u0018\u00032\u0012)^\u0000P=r";
        objectArray[33] = "H~\u0010aM_Ou\u00169 \u01a0v\"\u0002#^\u001e\u0013v\u0014+\u0018.";
        objectArray[34] = "l<8\u0017T-}|at\u01faQ8c'\u0006\u0007?zbc\u001d";
        objectArray[35] = "\u0010%CL\u0016#\u001e-I\u0010,:M)\u0019\u0013@\b\u001bdEM\u0011_\u00199\u0000\n\u001c:M/\bL,oPoANPaXe\u001dt";
        objectArray[36] = "Pz\u0019\u007f>\u0011A:@\u001c\u0239m\u0003(\u001dl<PT/\u0010v";
        objectArray[37] = ">?\u0016\u000eEk94\u0010V(\u03f2\u0000g\u0019\\Hz9=\u0001\u000fG\u001a";
        objectArray[38] = "\u0010R\u001bv<5\u0001\u0012B\u0015\u0453IDR\u0002u5 \u0001\u0003\u0018r";
        objectArray[39] = "|%e$;\u0012{.c|V\u04e0B}#\u007f2\u001d+qbghc";
        objectArray[40] = "\u0013k=\u000f\u0016\u0011\u001f*%Uh\u01a9.n,\u0002\b\u0018\u001744Q\u0007x";
        Object[] objectArray2 = objectArray;
        objectArray[41] = "\u0000\u001c\n,\u0006x\f]\u0012vx\u053c=\u001d\u00061\u0006!XI\u00109@\u0011";
    }

    private static Class calcClass_297(long l, long l2) {
        Class<?> clazz = null;
        int n = ScreenRectangleRenderPipelineData.calcInt_343(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ScreenRectangleRenderPipelineData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_891(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_892(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_893(long l, long l2) {
        int n = ScreenRectangleRenderPipelineData.calcInt_343(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ScreenRectangleRenderPipelineData.calcClass_297(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ScreenRectangleRenderPipelineData.calcClass_297(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ScreenRectangleRenderPipelineData.calcField_891(clazz3, string2, clazz2)) != null) {
                    ScreenRectangleRenderPipelineData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ScreenRectangleRenderPipelineData.calcField_892(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ScreenRectangleRenderPipelineData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ScreenRectangleRenderPipelineData.calcClass_297(785689808626618L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_891(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_892(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_893(long l, long l2) {
        int n = ScreenRectangleRenderPipelineData.calcInt_343(l, l2);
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
                clazz3 = ScreenRectangleRenderPipelineData.calcClass_297(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ScreenRectangleRenderPipelineData.calcClass_297(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ScreenRectangleRenderPipelineData.calcMethod_891(clazz, string, clazz2, n2, classArray2)) != null) {
                        ScreenRectangleRenderPipelineData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ScreenRectangleRenderPipelineData.calcClass_297(785689808626618L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ScreenRectangleRenderPipelineData.calcMethod_892(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ScreenRectangleRenderPipelineData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ScreenRectangleRenderPipelineData.calcClass_297(785689808626618L, 0L);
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

    private static MethodHandle calcMethodHandle_297(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'p' || c == '\u00e1' || c == '\u00e4' || c == 'h') {
                field = ScreenRectangleRenderPipelineData.calcField_893(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'p' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ScreenRectangleRenderPipelineData.calcMethod_893(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_366(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ScreenRectangleRenderPipelineData.calcMethodHandle_297(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_388(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ScreenRectangleRenderPipelineData.class, "calcObject_366", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

