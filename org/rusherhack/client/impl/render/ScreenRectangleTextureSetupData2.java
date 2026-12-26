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
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import net.minecraft.IdentifierException;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.IllegalStateExceptionUtil2;
import org.rusherhack.client.impl.render.ListObjectsData;
import org.rusherhack.client.impl.render.ObjectsData;
import org.rusherhack.client.impl.render.ObjectsData3;
import org.rusherhack.local.LocalAccess;

public final class ScreenRectangleTextureSetupData2
extends Record
implements GuiElementRenderState {
    private final ScreenRectangle ScreenRectangle;
    private final TextureSetup TextureSetup;
    private final float floatValue;
    private final float floatValue_1;
    private final ScreenRectangle class_8030_1;
    private final int intValue;
    private final RenderPipeline renderPipeline;
    private final float floatValue_2;
    private final ListObjectsData listObjectsData;
    private final float floatValue_3;
    private final boolean boolValue;
    private final int intValue_1;
    private final int intValue_2;
    private final Matrix3x2f matrix3x2f;
    private final int intValue_3;
    private static final long longValue = VectorUtil.calcUtil3_2(8851800417588114870L, 8609458227311753088L, MethodHandles.lookup().lookupClass()).calcLong_10(214233397028282L);
    private static final Object[] listOfObject = new Object[56];
    private static final String[] listOfString = new String[56];

    public ListObjectsData getListObjectsData() {
        long l = longValue ^ 0x1DFE8B64001DL;
        return this.listObjectsData;
    }

    public ScreenRectangle scissorArea() {
        long l = longValue ^ 0x30EC82C62629L;
        return this.ScreenRectangle;
    }

    private ScreenRectangleTextureSetupData2(RenderPipeline renderPipeline, TextureSetup class_112312, ScreenRectangle class_80302, ScreenRectangle class_80303, Matrix3x2f matrix3x2f, ListObjectsData listObjectsData, float f, float f2, int n, boolean bl, float f3, float f4, int n2, int n3, int n4) {
        ScreenRectangleTextureSetupData2 screenRectangleTextureSetupData2;
        int n5 = n4;
        ScreenRectangleTextureSetupData2 screenRectangleTextureSetupData22 = screenRectangleTextureSetupData2 = this;
        ScreenRectangleTextureSetupData2 screenRectangleTextureSetupData23 = screenRectangleTextureSetupData2;
        ScreenRectangleTextureSetupData2 screenRectangleTextureSetupData24 = screenRectangleTextureSetupData2;
        ScreenRectangleTextureSetupData2 screenRectangleTextureSetupData25 = screenRectangleTextureSetupData2;
        ScreenRectangleTextureSetupData2 screenRectangleTextureSetupData26 = screenRectangleTextureSetupData2;
        ScreenRectangleTextureSetupData2 screenRectangleTextureSetupData27 = screenRectangleTextureSetupData2;
        ScreenRectangleTextureSetupData2 screenRectangleTextureSetupData28 = screenRectangleTextureSetupData2;
        screenRectangleTextureSetupData2.renderPipeline = renderPipeline;
        screenRectangleTextureSetupData28.TextureSetup = class_112312;
        screenRectangleTextureSetupData28.ScreenRectangle = class_80302;
        screenRectangleTextureSetupData27.class_8030_1 = class_80303;
        screenRectangleTextureSetupData27.matrix3x2f = matrix3x2f;
        screenRectangleTextureSetupData26.listObjectsData = listObjectsData;
        screenRectangleTextureSetupData26.floatValue_3 = f;
        screenRectangleTextureSetupData25.floatValue_1 = f2;
        screenRectangleTextureSetupData25.intValue_3 = n;
        screenRectangleTextureSetupData24.boolValue = bl;
        screenRectangleTextureSetupData24.floatValue = f3;
        screenRectangleTextureSetupData23.floatValue_2 = f4;
        screenRectangleTextureSetupData23.intValue_2 = n2;
        screenRectangleTextureSetupData22.intValue = n3;
        screenRectangleTextureSetupData22.intValue_1 = n5;
    }

    public Matrix3x2f getMatrix3x2f() {
        long l = longValue ^ 0x12158AB97973L;
        return this.matrix3x2f;
    }

    public int getInt_44() {
        long l = longValue ^ 0x3051BBE4E5F3L;
        return this.intValue;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ScreenRectangleTextureSetupData2.class, "\u0198;\u03c9;\u01f0;\u018b;\u03f7;\u0370;\u0235;\u026d;\u054f;\u0269;\u00ea;\u010d;\u013f;\u024b;\u0281", "renderPipeline", "TextureSetup", "ScreenRectangle", "class_8030_1", "matrix3x2f", "listObjectsData", "floatValue_3", "floatValue_1", "intValue_3", "boolValue", "floatValue", "floatValue_2", "intValue_2", "intValue", "intValue_1"}, this);
    }

    public float getFloat_22() {
        long l = longValue ^ 0x26E7308E967EL;
        return this.floatValue_1;
    }

    public float getFloat_23() {
        long l = longValue ^ 0x6A9C60FFD44L;
        return this.floatValue;
    }

    public boolean isEnabled_553() {
        long l = longValue ^ 0x52E03C44AAC0L;
        return this.boolValue;
    }

    public ScreenRectangle bounds() {
        long l = longValue ^ 0x3D0FD23E668DL;
        return this.class_8030_1;
    }

    public float getFloat_24() {
        long l = longValue ^ 0x7B44C5613E69L;
        return this.floatValue_3;
    }

    public void method_70917(VertexConsumer object) {
        long l = longValue ^ 0xB57B49E9983L;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        ScreenRectangleTextureSetupData2 screenRectangleTextureSetupData2 = screenRectangleTextureSetupData22;
        ScreenRectangleTextureSetupData2 screenRectangleTextureSetupData22 = object;
        Object object2 = object = screenRectangleTextureSetupData2;
        if (stringArray != null) {
            if (((ScreenRectangleTextureSetupData2)object2).boolValue) {
                Object object3 = object;
                Object object4 = object;
                super.doclass_4588((VertexConsumer)screenRectangleTextureSetupData22, ((ScreenRectangleTextureSetupData2)object).floatValue_3 + ((ScreenRectangleTextureSetupData2)object3).floatValue, ((ScreenRectangleTextureSetupData2)object4).floatValue_1 + ((ScreenRectangleTextureSetupData2)object4).floatValue_2, ((ScreenRectangleTextureSetupData2)object).intValue_2);
            }
            object2 = object;
        }
        Object object5 = object;
        super.doclass_4588((VertexConsumer)screenRectangleTextureSetupData22, ((ScreenRectangleTextureSetupData2)object5).floatValue_3, ((ScreenRectangleTextureSetupData2)object5).floatValue_1, ((ScreenRectangleTextureSetupData2)object).intValue_3);
    }

    public int getInt_45() {
        long l = longValue ^ 0x56D835092A19L;
        return this.intValue_1;
    }

    public int getInt_46() {
        long l = longValue ^ 0x70DA135CDC46L;
        return this.intValue_2;
    }

    public float getFloat_25() {
        long l = longValue ^ 0x3253CF7C2299L;
        return this.floatValue_2;
    }

    public int getInt_47() {
        long l = longValue ^ 0x735705972D5DL;
        return this.intValue_3;
    }

    @Override
    public final boolean equals(Object object) {
        ScreenRectangleTextureSetupData2 screenRectangleTextureSetupData2 = object2;
        Object object2 = object;
        object = screenRectangleTextureSetupData2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ScreenRectangleTextureSetupData2.class, "\u0198;\u03c9;\u01f0;\u018b;\u03f7;\u0370;\u0235;\u026d;\u054f;\u0269;\u00ea;\u010d;\u013f;\u024b;\u0281", "renderPipeline", "TextureSetup", "ScreenRectangle", "class_8030_1", "matrix3x2f", "listObjectsData", "floatValue_3", "floatValue_1", "intValue_3", "boolValue", "floatValue", "floatValue_2", "intValue_2", "intValue", "intValue_1"}, object, object2);
    }

    public TextureSetup textureSetup() {
        long l = longValue ^ 0x7EA42D644F5FL;
        return this.TextureSetup;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ScreenRectangleTextureSetupData2.class, "\u0198;\u03c9;\u01f0;\u018b;\u03f7;\u0370;\u0235;\u026d;\u054f;\u0269;\u00ea;\u010d;\u013f;\u024b;\u0281", "renderPipeline", "TextureSetup", "ScreenRectangle", "class_8030_1", "matrix3x2f", "listObjectsData", "floatValue_3", "floatValue_1", "intValue_3", "boolValue", "floatValue", "floatValue_2", "intValue_2", "intValue", "intValue_1"}, this);
    }

    public RenderPipeline pipeline() {
        long l = longValue ^ 0xB8BD403347FL;
        return this.renderPipeline;
    }

    private void doclass_4588(VertexConsumer class_45882, float f, float f2, int n) {
        Iterator<ObjectsData3> iterator;
        long l = longValue ^ 0x4BC40B00F29BL;
        ScreenRectangleTextureSetupData2 screenRectangleTextureSetupData2 = record;
        Iterator<ObjectsData3> iterator2 = iterator = screenRectangleTextureSetupData2.listObjectsData.getList().iterator();
        while (iterator2.hasNext()) {
            ObjectsData3 objectsData3 = iterator.next();
            Record record = objectsData3.getObjectsData();
            float f3 = (float)((double)f + objectsData3.getDouble_21() + ((ObjectsData)record).getDouble_13());
            float f4 = (float)((double)f2 + ((ObjectsData)record).getDouble_11());
            float f5 = (float)((double)f3 + ((ObjectsData)record).getDouble_15());
            float f6 = (float)((double)f4 + ((ObjectsData)record).getDouble_12());
            iterator2 = iterator;
            Record record2 = record;
            float f7 = ((float)((ObjectsData)record2).getInt_41() + 0.5f) / (float)screenRectangleTextureSetupData2.intValue;
            float f8 = ((float)((ObjectsData)record2).getInt_42() + 0.5f) / (float)screenRectangleTextureSetupData2.intValue_1;
            float f9 = ((float)(((ObjectsData)record2).getInt_41() + ((ObjectsData)record).getInt_43()) - 0.5f) / (float)screenRectangleTextureSetupData2.intValue;
            float f10 = ((float)(((ObjectsData)record2).getInt_42() + ((ObjectsData)record).getInt_40()) - 0.5f) / (float)screenRectangleTextureSetupData2.intValue_1;
            class_45882.method_70815((Matrix3x2fc)screenRectangleTextureSetupData2.matrix3x2f, f3, f4).method_22913(f7, f8).method_39415(n);
            class_45882.method_70815((Matrix3x2fc)screenRectangleTextureSetupData2.matrix3x2f, f3, f6).method_22913(f7, f10).method_39415(n);
            class_45882.method_70815((Matrix3x2fc)screenRectangleTextureSetupData2.matrix3x2f, f5, f6).method_22913(f9, f10).method_39415(n);
            class_45882.method_70815((Matrix3x2fc)screenRectangleTextureSetupData2.matrix3x2f, f5, f4).method_22913(f9, f8).method_39415(n);
        }
    }

    static {
        ScreenRectangleTextureSetupData2.doVoid_324();
    }

    private static IdentifierException calcclass_151_151(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_338(long l, long l2) {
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
            case 0 -> 27;
            case 1 -> 32;
            case 2 -> 51;
            case 3 -> 8;
            case 4 -> 39;
            case 5 -> 31;
            case 6 -> 0;
            case 7 -> 38;
            case 8 -> 9;
            case 9 -> 52;
            case 10 -> 53;
            case 11 -> 59;
            case 12 -> 28;
            case 13 -> 47;
            case 14 -> 57;
            case 15 -> 18;
            case 16 -> 34;
            case 17 -> 42;
            case 18 -> 11;
            case 19 -> 54;
            case 20 -> 61;
            case 21 -> 36;
            case 22 -> 48;
            case 23 -> 56;
            case 24 -> 29;
            case 25 -> 63;
            case 26 -> 21;
            case 27 -> 55;
            case 28 -> 60;
            case 29 -> 5;
            case 30 -> 7;
            case 31 -> 15;
            case 32 -> 46;
            case 33 -> 43;
            case 34 -> 16;
            case 35 -> 10;
            case 36 -> 30;
            case 37 -> 25;
            case 38 -> 45;
            case 39 -> 40;
            case 40 -> 50;
            case 41 -> 24;
            case 42 -> 12;
            case 43 -> 19;
            case 44 -> 41;
            case 45 -> 6;
            case 46 -> 3;
            case 47 -> 2;
            case 48 -> 58;
            case 49 -> 33;
            case 50 -> 44;
            case 51 -> 23;
            case 52 -> 14;
            case 53 -> 22;
            case 54 -> 13;
            case 55 -> 1;
            case 56 -> 35;
            case 57 -> 37;
            case 58 -> 62;
            case 59 -> 49;
            case 60 -> 4;
            case 61 -> 26;
            case 62 -> 17;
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
        ScreenRectangleTextureSetupData2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_324() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "~`QO{JbzS\u0013a^ry\u0018\u0002eVt|BO`Ra~\u0018\u0013lQuwDO\u039a";
        objectArray[1] = Float.TYPE;
        ScreenRectangleTextureSetupData2.listOfString[1] = "java/lang/Float";
        objectArray[2] = Integer.TYPE;
        ScreenRectangleTextureSetupData2.listOfString[2] = "java/lang/Integer";
        objectArray[3] = "DomHLOXuo\u0014V[Hv$\u0005RSNs~HWW[q$\u0014[TOxxH\u04be";
        objectArray[4] = "Q\u0001\u0015x\bbM\u001b\u0017$\u0012v]\u0018\\5\u0016~[\u001d\u0006x\u0013zN\u001f\\$\u001fyZ\u0016\u0000x\u0245";
        objectArray[5] = Double.TYPE;
        ScreenRectangleTextureSetupData2.listOfString[5] = "java/lang/Double";
        objectArray[6] = "@\u000f#\u000bl:B\u0011jhg!]\u0014<\u0016~gI";
        objectArray[7] = "\u0015;59pw\u000b3/v\u0017v\u001a(\",1p";
        objectArray[8] = "\u0018\u0017\u0012\u007f\u00143\u0013\u0018\u00030u=\u0018\u0013\u0007j";
        objectArray[9] = "*\bok\u001cp*\bx7\u0010\u007f0Cx)\u0010j72/pI!";
        objectArray[10] = "\u001b,kRUW\u00192\"1^L\u00067tOG\n\u0012=";
        objectArray[11] = "\u0015\u001fB\u001cr\u0011\u000b\u0017XS\u0010\r\f\n";
        objectArray[12] = "\u000btQ3[\u0011\u0017nSoA\u0005\u0007m\u0018~E\r\u0001hB3@\t\u0014j\u0018oL\n\u0000cD3\u01d6";
        objectArray[13] = Boolean.TYPE;
        ScreenRectangleTextureSetupData2.listOfString[13] = "java/lang/Boolean";
        objectArray[14] = "\t:p8\u0000K\t:gd\fD\u0013qgz\fQ\u0014\u0000<&^\u0012";
        objectArray[15] = "\u0018@=QPu\u0011N>\u0018\u0013x\u0017N*\u001a\u000e~U_9\u000fXv\u0012A5Qo\u007f\u0015K5\rms\u000bJ<\u0016S\u007f";
        objectArray[16] = "=!U\u0000/Y=!B\\#V'jBB#C \u001b\u0010\u001fp\u0003b";
        objectArray[17] = "\rq~!,;\rqi} 4\u0017:ic !\u0010K;:p";
        objectArray[18] = "j2:8\u000eOv(8d\u0014[f+su\u0010S`.)8\u0015Wu,sd\u0019Ta%/8\u0266";
        objectArray[19] = "adK-sF\u0014D@\"b\ti\\S%k@\u0001";
        objectArray[20] = Void.TYPE;
        ScreenRectangleTextureSetupData2.listOfString[20] = "java/lang/Void";
        objectArray[21] = "f,\u0019\u0000\\O?.$\t\"E5xD\u001cF\u001f4)^`I\u001f?#X\u0004\u0013\u001en9$";
        objectArray[22] = "Ek0J\u0018\u000b\u0006d9\u000by\u0176~:*^C\u000f\u0013>bLIn";
        objectArray[23] = "ow=;0\u0011u0c;B\u0417\u0004cg4z\u0002bknirr";
        objectArray[24] = "\u0002-D[f}[/y\u03c4\u0018 \r)B\u0004&`\u0006?G";
        objectArray[25] = "[rs\tp\"\u0001w(\u001c\u0014 \u000bmjv) ZqsG{>\u0002p\u0016";
        objectArray[26] = "y\u001ce\u0015VW \u001eX\u03b4(\\{Cd\u0016\u0018Yp\u0012#";
        objectArray[27] = "\u0010:\u001d+57\u0017+\u0000?PhC:\u001b5<Z\u0011~Kkm\r\u0011/\u0017?.l\u0015+JlP4E9\u00054hk\u0017z\tRifQ8\u001dj64\u00124{l,kW#Ak=vCF";
        objectArray[28] = "\u0004@glzE\u0003Qzx\u001f\u001aW@ars(\u0000\u00060,$\u007f\u0003W~kyG\\\u0005=g\u001fFQC\u007fs'\u0019\u0003\u0000s\u0015!\u0003\\Ed/&\u0012AQ\u0001";
        objectArray[29] = ",-SC0G$pS@\u0000\u001e`zQT|\u0018f\u0017\u0016Re\u0000xsLW>\u0015\u001c";
        objectArray[30] = "5\u0013\u000bVM#l\u00116\u02573so\u0015\u0007\f\u000b'-\u0003N";
        objectArray[31] = "{e!|zC!`zi\u001eG/q\u0002nn[F;|j/\u001d~o>|f'";
        objectArray[32] = "(^43\f-q\\\t\u026eru!Nw5J*s\r{";
        objectArray[33] = "'w~\u000b\u0011j~uC\u01e8o:;)=\u0002\u0016j#h$";
        objectArray[34] = "zP\u001fMD\u001c#R\"\u01bd:\u0014iR]N\u0001\u0012u]C";
        objectArray[35] = "6\u000e\nX\u0000*lT\u001b\bk\u02d4\f_\u001d\rQ9a[U\u001f[X";
        objectArray[36] = "q1\u0014~Q](3)\u0297/\u0005b EsR\u0002(7@";
        objectArray[37] = "*|'+\u0015_p&6{~\u0406\u0010-#w\u0000Lun,~A-";
        objectArray[38] = "\u001ezP4=\"Gxm\u0163Cz\rk\u00019>}G|\u0004";
        objectArray[39] = "I\u0018%MtY\n\u0017,\f\u0015\u0451rK7MyQ\u000fL}Z|<";
        objectArray[40] = "\u0001Y\u001c\u0000\u0001oBV\u0015A`\u00c7:\b\u0006\u0014ZkW\fN\u0006P\n";
        objectArray[41] = "<\n$\u001a\u0016@e\b\u0019\u017fh\u00185\u001ag\u001cPGgYk";
        objectArray[42] = "-m\u0005 <!to8\u0203By>|T-?~tkQ";
        objectArray[43] = "<\u0019;F\bw\u007f\u00162\u0007i\u00e1\u0007J)F\u0005\u007fzMcQ\u0000\u0012";
        objectArray[44] = "*>\u001fuLCi1\u00164-\u04da\u0011m\ruAKljGbD&";
        objectArray[45] = "]9#te2\u001e6*5\u0004\u0384fh9`>6\u000blqr4W";
        objectArray[46] = "\f*\u001ct1\r\u000b;\u0001`TR_*\u001aj8`\tgF4i7\u000b'\u0004a9J\fm\u0013dT\tN0\u0003hn\u000e_-\u0017\r";
        objectArray[47] = "|p\u0003Wq\u0014%r>\u01cf\u000fD`.@^v\u0014xoY";
        objectArray[48] = "\u0006\u0011THGJ_\u0013i\u056f9\u0012\u0015\u0000\u0005ED\u0015_\u0017\u0000";
        objectArray[49] = "O`/9X|\u0014z727\u00f3\u007f(s!I\"G .!J\u0012";
        objectArray[50] = "P!OUN\u0013\t#r\u023f0LN(\u000bP\nK_5\u001f5\t\u0019M0\u0014\rVK\u000e<r\f[\rL(JS\tN@NKDN\u001e_3L\u000eY\u001b2#KZJ\tU3C[^r";
        objectArray[51] = "Y\u0018Vy_a\u001a\u0017_8>\u01d5bILm\u0004e\u000fM\u0004\u007f\u000e\u0004";
        objectArray[52] = "H4q\u0010w\u0017\u000b;xQ\u0016\u055fsgc\u0010z\u001f\u000e`)\u0007\u007fr";
        objectArray[53] = "oCpP%Q6AM\u00d2[\tfS3VcV4\u0010?";
        objectArray[54] = "N\u00118.\fv\u0017\u0013\u0005\u0336r'T\u0018e!\u001c|N\u0000n";
        Object[] objectArray2 = objectArray;
        objectArray[55] = ":j0F]\u001ech\r\u0243#F3zs@\u001b\u0019a9\u007f";
    }

    private static Class calcClass_292(long l, long l2) {
        Class<?> clazz = null;
        int n = ScreenRectangleTextureSetupData2.calcInt_338(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ScreenRectangleTextureSetupData2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_876(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_877(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_878(long l, long l2) {
        int n = ScreenRectangleTextureSetupData2.calcInt_338(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ScreenRectangleTextureSetupData2.calcClass_292(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ScreenRectangleTextureSetupData2.calcClass_292(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ScreenRectangleTextureSetupData2.calcField_876(clazz3, string2, clazz2)) != null) {
                    ScreenRectangleTextureSetupData2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ScreenRectangleTextureSetupData2.calcField_877(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ScreenRectangleTextureSetupData2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ScreenRectangleTextureSetupData2.calcClass_292(573028412192402L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_876(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_877(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_878(long l, long l2) {
        int n = ScreenRectangleTextureSetupData2.calcInt_338(l, l2);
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
                clazz3 = ScreenRectangleTextureSetupData2.calcClass_292(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ScreenRectangleTextureSetupData2.calcClass_292(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ScreenRectangleTextureSetupData2.calcMethod_876(clazz, string, clazz2, n2, classArray2)) != null) {
                        ScreenRectangleTextureSetupData2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ScreenRectangleTextureSetupData2.calcClass_292(573028412192402L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ScreenRectangleTextureSetupData2.calcMethod_877(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ScreenRectangleTextureSetupData2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ScreenRectangleTextureSetupData2.calcClass_292(573028412192402L, 0L);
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

    private static MethodHandle calcMethodHandle_292(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'c' || c == '\u00fd' || c == 'S' || c == '\u00c2') {
                field = ScreenRectangleTextureSetupData2.calcField_878(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'c' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fd' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'S' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ScreenRectangleTextureSetupData2.calcMethod_878(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_360(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ScreenRectangleTextureSetupData2.calcMethodHandle_292(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_382(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ScreenRectangleTextureSetupData2.class, "calcObject_360", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

