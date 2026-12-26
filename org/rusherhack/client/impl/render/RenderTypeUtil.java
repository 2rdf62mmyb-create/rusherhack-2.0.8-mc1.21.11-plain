/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.function.BiFunction;
import java.util.function.Function;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.IdentifierException;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.OutlineBufferSource;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.render.IMixinRenderType;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.SubmitNodeCollectionUtil;
import org.rusherhack.client.impl.render.VertexConsumerStringData;
import org.rusherhack.local.LocalAccess;

public final class RenderTypeUtil
extends OutlineBufferSource {
    private final HashMap<RenderType, RenderType> hashMap;
    private final BiFunction<Identifier, Boolean, RenderType> biFunction;
    private static final long longValue = VectorUtil.calcUtil3_2(-6070674003805648777L, 3631882766201725573L, MethodHandles.lookup().lookupClass()).calcLong_10(199333762514535L);
    private static final Object[] listOfObject = new Object[51];
    private static final String[] listOfString = new String[51];

    public RenderTypeUtil() {
        long l = longValue ^ 0x8CC4750B6C8L;
        this(SubmitNodeCollectionUtil.CONST_790);
    }

    private /* synthetic */ RenderType lambda$getOutlineRenderType$0(RenderType class_19212, RenderSetup.class_12338 object) {
        long l = longValue ^ 0x76A1FFD81E98L;
        RenderTypeUtil renderTypeUtil = renderTypeUtil2;
        RenderTypeUtil renderTypeUtil2 = object;
        object = renderTypeUtil;
        return object.biFunction.apply(renderTypeUtil2.location(), class_19212.method_73243().isCull());
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private RenderType calcclass_1921_3(RenderType var1_1) {
        block8: {
            block7: {
                var2_2 = RenderTypeUtil.longValue ^ 136803832970833L;
                var4_3 = VertexConsumerStringData.getString();
                v0 = this;
                this = var1_1 /* !! */ ;
                var1_1 /* !! */  = v0;
                v1 /* !! */  = var5_4 = var1_1 /* !! */ .hashMap.get((Object)this);
                if (var4_3 != null) {
                    if (v1 /* !! */  != null) {
                        return var5_4;
                    }
                    v1 /* !! */  = this;
                }
                if (var4_3 == null) ** GOTO lbl16
                if (v1 /* !! */ .method_24295()) {
                    v2 /* !! */  = this;
                } else {
                    v1 /* !! */  = this.method_23289().orElse(this);
lbl16:
                    // 2 sources

                    v2 /* !! */  = v1 /* !! */ ;
                }
                var6_5 = v2 /* !! */ ;
                var6_5 = ((IMixinRenderType)var6_5).getRenderSetup().textures.values().stream().findFirst().map((Function<RenderSetup.class_12338, RenderType>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$getOutlineRenderType$0(net.minecraft.client.renderer.rendertype.RenderType net.minecraft.client.renderer.rendertype.RenderSetup$TextureBinding ), (Lnet/minecraft/RenderSetup$TextureBinding;)Lnet/minecraft/RenderType;)((RenderTypeUtil)var1_1 /* !! */ , (RenderType)var6_5));
                v3 /* !! */  = var6_5;
                if (var4_3 == null) break block7;
                if (!v3 /* !! */ .isPresent()) break block8;
                v3 /* !! */  = var6_5.get();
            }
            v4 = var5_4 = (RenderType)v3 /* !! */ ;
            var1_1 /* !! */ .hashMap.put((RenderType)this, v4);
            return v4;
        }
        return null;
    }

    public VertexConsumer method_73477(RenderType object) {
        block3: {
            Object object2;
            RenderTypeUtil renderTypeUtil;
            block2: {
                long l = longValue ^ 0x43624DB3DEE3L;
                String string = VertexConsumerStringData.getString();
                RenderTypeUtil renderTypeUtil2 = renderTypeUtil;
                renderTypeUtil = object;
                object2 = object = renderTypeUtil2;
                if (string == null) break block2;
                if ((renderTypeUtil = super.calcclass_1921_3((RenderType)renderTypeUtil)) == null) break block3;
                object2 = object;
            }
            renderTypeUtil = ((OutlineBufferSource)object2).outlineBufferSource.method_73477((RenderType)renderTypeUtil);
            return new VertexConsumerStringData((VertexConsumer)renderTypeUtil, ((OutlineBufferSource)object).outlineColor);
        }
        return new VertexConsumerStringData(null, ((OutlineBufferSource)object).outlineColor);
    }

    public RenderTypeUtil(BiFunction<Identifier, Boolean, RenderType> object) {
        RenderTypeUtil renderTypeUtil = object2;
        Object object2 = object;
        object = renderTypeUtil;
        Object object3 = object;
        ((RenderTypeUtil)((Object)object)).hashMap = new HashMap();
        ((RenderTypeUtil)((Object)object)).biFunction = object2;
    }

    static {
        RenderTypeUtil.doVoid_338();
    }

    private static IdentifierException calcclass_151_157(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_351(long l, long l2) {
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
            case 0 -> 22;
            case 1 -> 13;
            case 2 -> 3;
            case 3 -> 57;
            case 4 -> 26;
            case 5 -> 18;
            case 6 -> 23;
            case 7 -> 43;
            case 8 -> 60;
            case 9 -> 6;
            case 10 -> 39;
            case 11 -> 25;
            case 12 -> 51;
            case 13 -> 50;
            case 14 -> 34;
            case 15 -> 62;
            case 16 -> 7;
            case 17 -> 20;
            case 18 -> 31;
            case 19 -> 46;
            case 20 -> 56;
            case 21 -> 0;
            case 22 -> 59;
            case 23 -> 32;
            case 24 -> 30;
            case 25 -> 12;
            case 26 -> 58;
            case 27 -> 2;
            case 28 -> 48;
            case 29 -> 5;
            case 30 -> 38;
            case 31 -> 11;
            case 32 -> 33;
            case 33 -> 14;
            case 34 -> 41;
            case 35 -> 36;
            case 36 -> 53;
            case 37 -> 8;
            case 38 -> 42;
            case 39 -> 9;
            case 40 -> 28;
            case 41 -> 1;
            case 42 -> 52;
            case 43 -> 35;
            case 44 -> 19;
            case 45 -> 37;
            case 46 -> 44;
            case 47 -> 61;
            case 48 -> 27;
            case 49 -> 29;
            case 50 -> 63;
            case 51 -> 24;
            case 52 -> 16;
            case 53 -> 55;
            case 54 -> 17;
            case 55 -> 40;
            case 56 -> 10;
            case 57 -> 54;
            case 58 -> 21;
            case 59 -> 47;
            case 60 -> 49;
            case 61 -> 45;
            case 62 -> 4;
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
        RenderTypeUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_338() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "!J\u0004N[\\=P\u0006\u0012AH-SM\u0003E@+V\u0017N@D>TM\u0012LG*]\u0011N\u04f9";
        objectArray[1] = "\u0014_8(){\u0014_/t%t\u000e\u0014/j%a\te}?v#";
        objectArray[2] = "\n?:W!=\n?-\u000b-2\u0010t-\u0015-'\u0017\u0005zLuc@9\"\u0018?';n{@t";
        objectArray[3] = "d<7wH~d< +Dq~w 5Ddy\u0006wl\u001d/";
        objectArray[4] = "\u0007\tc\u0015\n5\u001b\u0013aI\u0010!\u000b\u0010*X\u0014)\r\u0015p\u0015\u0011-\u0018\u0017*I\u001d.\f\u001ev\u0015\u0151";
        objectArray[5] = "fo5oU,m`$ (4~g-i";
        objectArray[6] = Integer.TYPE;
        RenderTypeUtil.listOfString[6] = "java/lang/Integer";
        objectArray[7] = "\u0003\u0010\u0006;3*\n\u001e\u0005rp'\f\u001e\u0011pm!N\u000f\u0002e;)\t\u0011\u000e;\f \u000e\u001b\u000eg\u000e,\u0010\u001a\u0007|0 ";
        objectArray[8] = Boolean.TYPE;
        RenderTypeUtil.listOfString[8] = "java/lang/Boolean";
        objectArray[9] = ">c=\u000b\u0004_ k'DL_:a?\u0003EDz@\",_D7v\"\u0005D";
        objectArray[10] = "Kp\u0015}pm@\u007f\u00042\u0011cKt\u0000h";
        objectArray[11] = "\u001dz\n>61\u0016u\u001bqZ2\u0018w\u0019>v";
        objectArray[12] = ":v'\nbk:v0Vnd =0Hnq'Lb\u0016=6c70Hnq'Lb\u0016<1l";
        objectArray[13] = ">7x\f\"u>7oP.z$|oN.o#\r>\u001by,";
        objectArray[14] = "V-1L,\u007fJ73\u00106kZ4x\u00012c\\1\"L7gI3x\u0010;d]:$L\u0170";
        objectArray[15] = "\u0006\u0012T/gA\u0006\u0012CskN\u001cYCmk[\u001b(\u001138\u001c_";
        objectArray[16] = "e\u0002`T\rm{\nz\u001bny\u007f";
        objectArray[17] = "K5\u0003 !EU=\u0019o|DS1\u0014,!cU&\u0010 b";
        objectArray[18] = "\u0004\u000b-R1L\u001a\u00037\u001dPI\u001a\u00034]~U";
        objectArray[19] = "/u\"2%\u00141}8}H\u000e)x10\u007f\b*z";
        objectArray[20] = "\u0016'_Q;o\b/E\u001e]{\u000f.dQe";
        objectArray[21] = "\u001da2\u000f\u0012\u007f\u001da%S\u001ep\u0007*%M\u001ee\u0000[w\u0014N";
        objectArray[22] = "\u0004(YX<p\u001a C\u0017tp\u0000*[P}k@\u000fZWqq\u0007&A";
        objectArray[23] = "*y6UPZ6c4\tJN&`\u007f\u0018NF e%UC_,%0\u0018AJ6x>\tQ\u00017n?\u001fG]kB\u001c\u0012ZF+Y4\u0015FJ7_(\u000bG";
        objectArray[24] = "fm:w{\u0015bkb-\u000bJl17\\j^v+[yzOfnfyqT=W";
        objectArray[25] = "3>\u001b6ivc;\u001d)\u0007 u?\u0018;\u0007v=9F7{6m|\u0011J8ys}\u00016x)6*|u777:\u00005gr`G";
        objectArray[26] = "\u001d*9OW!\u001fln,\u04beGJ(:NR!L-j\u00126~K.fHPxN~:,";
        objectArray[27] = "*n-4qY*e6oH\u0003;R\"$%d~/8e5\u0018>\u007f}2H[qa|\"4\u001b!$+_";
        objectArray[28] = "l%(\u0007oY%9:\u0017S\u00048?%\u001d?6jxyElal{{\u00187\u0007j~+DS[>\"8\u0006l\f8(\"z";
        objectArray[29] = "?\u000499\b.?\u000f\"b1r/-(?J~2\tRl\u0001}>\u00155+\f.%u";
        objectArray[30] = "\f\u001cuHR0\n\u0019%\u001463XX+MZ\u0001\n\u001fq\u0016\rV\b\u001c2WD9\u000eC.\u00176";
        objectArray[31] = "~*U}*\u0013~!N&\u0013Ax'>)#P/&Bis\u0015x[";
        objectArray[32] = "\u000eaT+ZE\f'\u0003HR#\r)\u0004x]R]&R-;N\u00126Y.J\u001e\u001d`\fH";
        objectArray[33] = "\u0010Y%S\u0005*\u0018\u0003 \u0017i:\u0000\u001csB\fA\u0017\\\u007fN\u0019p\u0013Z'\u0014i";
        objectArray[34] = "\b))K>5\no~(12\u000bwx\u007fajY/,(cl\u0001ol\u0014`n\u001f\u007f";
        objectArray[35] = "pL\u0014!,=vID}H>$\bJ$$\fsO\u0010sy[\"\u0005A(qf\"\u000eZsH";
        objectArray[36] = "\u000e\u0013\u001awly\fUM\u0014c~\rMKC7&X\u0014\u0016\u00144y\rT\u001b,}e\u001fD";
        objectArray[37] = "_;>wo8\t,=k\u00103W1(wGc\rm|$\u00107\u0006:/\u007fkbI`u";
        objectArray[38] = "M(\u001f\u0002\u001f\u0018\u001b%\u0018Mn\u027a${_T\u0012M\u001b+ZR\r";
        objectArray[39] = "+\u0004Fjho~K\u001c0\fj(P]dw\u0014-\u000b\u001bq`\u007f%Q\u001e5\f";
        objectArray[40] = "VPU/b\u001fPU\u0005s\u0006\u001c\u0002\u0014\u000b*j.UTQ|;yQX\u0005'f\u001e\u0016UV<\u0006";
        objectArray[41] = "GPG\u0001\bZA\u000f[AzT\u0001#C\u0018\u001e5DXP\u0016\u001aR\u0003U\u0003\rz";
        objectArray[42] = "|\u0011m2S\u000es\u0012rv)\u001d%Ma$n\rL\u0017,'C\u0003+P!tXc|\u0011m2S\u000es\u0012rv)";
        objectArray[43] = "*\u0006\u000fq\u0016~$]T`oh*B0!_y}CLa\u000f<*>\u000f.\u0011=:BO~TjG";
        objectArray[44] = "+\u000fgNk_\"\u0013fSVI|\u000b`{k\u0018!^\u0018\u001d2A`\u000f$F;Bgn";
        objectArray[45] = "\u0015\u0012cx\"=\u0017T4\u001b\u01e1[EQ9g-d\u0015T?x";
        objectArray[46] = ";G\u0015aPH;L\u000e:i\u00109N~dY\u00049F\u0017`\u0000\b=6\u0015{\u0002\u001ei\u000b\u0015p\u0019EP";
        objectArray[47] = "g<K\bJ[11S_6\u057a]{D\rHY2\u007fEU[b";
        objectArray[48] = "\u0018fe3N8\u001f| -t-\u001bkA=\u0012.\u001bm@=\b?\u000e\u0017r7\u0006.\tr$ \u00052v";
        objectArray[49] = "\u0016\u0018X\f_$\u0014^\u000fo\u0173B\u0015\u001aZ\u0000G;\u001bA\u0001\u0011";
        Object[] objectArray2 = objectArray;
        objectArray[50] = "mY\u0018c|Zc\u0002Cr\u0005[}\u001d'35]:\u001c[se\u0018ma\u0018<{\u0019}\u001dXl>N\u0000^\u0017r?^|\u001eG7h#";
    }

    private static Class calcClass_305(long l, long l2) {
        Class<?> clazz = null;
        int n = RenderTypeUtil.calcInt_351(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            RenderTypeUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_915(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_916(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_917(long l, long l2) {
        int n = RenderTypeUtil.calcInt_351(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = RenderTypeUtil.calcClass_305(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RenderTypeUtil.calcClass_305(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RenderTypeUtil.calcField_915(clazz3, string2, clazz2)) != null) {
                    RenderTypeUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RenderTypeUtil.calcField_916(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RenderTypeUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RenderTypeUtil.calcClass_305(735924082799498L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_915(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_916(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_917(long l, long l2) {
        int n = RenderTypeUtil.calcInt_351(l, l2);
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
                clazz3 = RenderTypeUtil.calcClass_305(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RenderTypeUtil.calcClass_305(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RenderTypeUtil.calcMethod_915(clazz, string, clazz2, n2, classArray2)) != null) {
                        RenderTypeUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RenderTypeUtil.calcClass_305(735924082799498L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RenderTypeUtil.calcMethod_916(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RenderTypeUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RenderTypeUtil.calcClass_305(735924082799498L, 0L);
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

    private static MethodHandle calcMethodHandle_305(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00db' || c == 's' || c == '\u00df' || c == '\u00da') {
                field = RenderTypeUtil.calcField_917(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 's' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00df' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = RenderTypeUtil.calcMethod_917(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_375(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RenderTypeUtil.calcMethodHandle_305(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_397(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RenderTypeUtil.class, "calcObject_375", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

