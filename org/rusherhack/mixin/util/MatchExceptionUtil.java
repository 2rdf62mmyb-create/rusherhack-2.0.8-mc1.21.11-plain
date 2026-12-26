/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.util;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.gui.font.TextRenderable;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Matrix4f;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;
import org.rusherhack.mixin.util.StringBufferUtil;

public final class MatchExceptionUtil
implements TextRenderable.class_12238 {
    private final float floatValue;
    private final Style Style;
    private static final RenderType CONST_4359;
    private static final RenderType CONST_4360;
    private final float floatValue_1;
    private static final Identifier CONST_4362;
    private final float floatValue_2;
    private static final RenderType CONST_4364;
    private static int intValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public RenderPipeline method_73400() {
        long l = longValue ^ 0x627CDABBFB1L;
        return RenderPipelines.GUI_TEXT;
    }

    public MatchExceptionUtil(float f, float f2, float f3, Style object) {
        long l = longValue ^ 0x70EC28A52BD0L;
        MatchExceptionUtil matchExceptionUtil = matchExceptionUtil2;
        MatchExceptionUtil matchExceptionUtil2 = object;
        object = matchExceptionUtil;
        int n = MatchExceptionUtil.getInt_112();
        Object object2 = object;
        Object object3 = object;
        object3.floatValue_1 = f;
        object3.floatValue = f2;
        object2.floatValue_2 = f3;
        object2.Style = matchExceptionUtil2;
        int n2 = n;
        if (n2 != 0) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    public Style style() {
        long l = longValue ^ 0x2ED1CFAAF66EL;
        return this.Style;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-1368222593209438414L, -508501946974209511L, MethodHandles.lookup().lookupClass()).calcLong_10(74107704097358L);
        long l = longValue ^ 0xD54B0B2D590L;
        listOfObject = new Object[46];
        listOfString = new String[46];
        MatchExceptionUtil.doVoid_1216();
        CONST_4362 = MissingTextureAtlasSprite.method_4539();
        CONST_4360 = RenderTypes.method_76022((Identifier)CONST_4362);
        MatchExceptionUtil.setInt_42(89);
        CONST_4359 = RenderTypes.method_76028((Identifier)CONST_4362);
        CONST_4364 = RenderTypes.method_76026((Identifier)CONST_4362);
    }

    public float method_71831() {
        long l = longValue ^ 0x4E9F91E25366L;
        MatchExceptionUtil matchExceptionUtil = this;
        return matchExceptionUtil.floatValue_1 + matchExceptionUtil.floatValue_2;
    }

    public float method_71832() {
        long l = longValue ^ 0x1774ECF3569BL;
        return this.floatValue + 9.0f;
    }

    public float method_71830() {
        long l = longValue ^ 0x127D34005D78L;
        return this.floatValue;
    }

    public void method_73403(Matrix4f matrix4f, VertexConsumer class_45882, int n, boolean bl) {
        boolean bl2 = bl;
        MatchExceptionUtil matchExceptionUtil = this;
    }

    public GpuTextureView textureView() {
        long l = longValue ^ 0x69357406D54EL;
        return Minecraft.method_1551().method_1531().method_4619(CONST_4362).method_71659();
    }

    public float method_71829() {
        long l = longValue ^ 0x619A9251C556L;
        return this.floatValue_1;
    }

    public RenderType method_73401(Font.class_6415 object) {
        long l = longValue ^ 0x5AE8B77EC7D2L;
        MatchExceptionUtil matchExceptionUtil = matchExceptionUtil2;
        MatchExceptionUtil matchExceptionUtil2 = object;
        object = matchExceptionUtil;
        switch (StringBufferUtil.listOfInt[((Enum)((Object)matchExceptionUtil2)).ordinal()]) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: {
                return CONST_4360;
            }
            case 2: {
                return CONST_4359;
            }
            case 3: 
        }
        return CONST_4364;
    }

    public static void setInt_42(int n) {
        intValue = n;
    }

    public static int getInt_111() {
        return intValue;
    }

    public static int getInt_112() {
        int n = MatchExceptionUtil.getInt_111();
        if (n == 0) {
            return 35;
        }
        return 0;
    }

    private static MatchException calcMatchException_21(MatchException matchException) {
        return matchException;
    }

    private static int calcInt_1511(long l, long l2) {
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
            case 0 -> 61;
            case 1 -> 59;
            case 2 -> 23;
            case 3 -> 7;
            case 4 -> 50;
            case 5 -> 22;
            case 6 -> 56;
            case 7 -> 47;
            case 8 -> 58;
            case 9 -> 44;
            case 10 -> 32;
            case 11 -> 8;
            case 12 -> 20;
            case 13 -> 53;
            case 14 -> 15;
            case 15 -> 28;
            case 16 -> 10;
            case 17 -> 19;
            case 18 -> 24;
            case 19 -> 39;
            case 20 -> 42;
            case 21 -> 30;
            case 22 -> 57;
            case 23 -> 36;
            case 24 -> 49;
            case 25 -> 11;
            case 26 -> 26;
            case 27 -> 55;
            case 28 -> 29;
            case 29 -> 27;
            case 30 -> 51;
            case 31 -> 62;
            case 32 -> 54;
            case 33 -> 14;
            case 34 -> 4;
            case 35 -> 31;
            case 36 -> 63;
            case 37 -> 43;
            case 38 -> 9;
            case 39 -> 48;
            case 40 -> 3;
            case 41 -> 40;
            case 42 -> 52;
            case 43 -> 21;
            case 44 -> 60;
            case 45 -> 16;
            case 46 -> 12;
            case 47 -> 13;
            case 48 -> 5;
            case 49 -> 46;
            case 50 -> 35;
            case 51 -> 17;
            case 52 -> 2;
            case 53 -> 38;
            case 54 -> 33;
            case 55 -> 37;
            case 56 -> 18;
            case 57 -> 6;
            case 58 -> 34;
            case 59 -> 41;
            case 60 -> 45;
            case 61 -> 0;
            case 62 -> 1;
            default -> 25;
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
        MatchExceptionUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1216() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "B6|b:WB6k>6XX}k 6M_\f9|`\u0007\u0015";
        objectArray[1] = "Dl-\u0007\u000b8Mb.NH5Kb:LU3\ts)Y\u0003;Nm%\u000742Ig%[6>Wf,@\b2";
        objectArray[2] = "7o\u0000kK\"7o\u00177G--$\u0017)G8*UEu\u0010{";
        objectArray[3] = "8sg( m8spt,b\"8pj,w%I!?{4";
        objectArray[4] = "q3=\u0010\u0011\u001dq3*L\u001d\u0012kx*R\u001d\u0007l\tx\u000eH@";
        objectArray[5] = "g=K wP{'I|mDk$\u0002cl]a!\u0002{qLda\u0233";
        objectArray[6] = ":\u0002 \u000fQ6:\u00027S]9 I7M],'8g\u0010\f";
        objectArray[7] = "u3Efk\u0014|=F/(\u0019z=R-5\u001f8(M0r\u000ed9[fA\u000bc\bM0r\u000ed9~!c\f";
        objectArray[8] = Float.TYPE;
        MatchExceptionUtil.listOfString[8] = "java/lang/Float";
        objectArray[9] = "_KTExe_KC\u0019tjE\u0000C\u0007t\u007fBq\u0012^-?";
        objectArray[10] = "\u0012[1\u0017.b\u000eA3K4v\u001eBxZ3e\u0018\u0007%\\(c\u0014G1\u0017\u000fr\t]?W;";
        objectArray[11] = Boolean.TYPE;
        MatchExceptionUtil.listOfString[11] = "java/lang/Boolean";
        objectArray[12] = Integer.TYPE;
        MatchExceptionUtil.listOfString[12] = "java/lang/Integer";
        objectArray[13] = "fu\\x\r5mzM7n8xwB\\[:id^pL7";
        objectArray[14] = Void.TYPE;
        MatchExceptionUtil.listOfString[14] = "java/lang/Void";
        objectArray[15] = "~N-*\u0002|~N:v\u000esd\u0005:h\u000efcth6]!)";
        objectArray[16] = "\u0019\u0019v\u0001\u0018s\u0019\u0019a]\u0014|\u0003RaC\u0014i\u0004#3\u0016G+";
        objectArray[17] = "N\u0014\u0016`U\u001aN\u0014\u0001<Y\u0015T_\u0001\"Y\u0000S.S~\fD";
        objectArray[18] = "iD9\u000e^Lu^;RDXe]pMEAoXpUXPj\u0018\u03e2";
        objectArray[19] = "j\u000e";
        objectArray[20] = "8d]C\u001aT8dJ\u001f\u0016[\"/J\u0001\u0016N%^\u001a_@\u00195mH\u001e\u0004b`5\u0018X";
        objectArray[21] = "g8E4O8l7T{.6g<P!";
        objectArray[22] = "8\u0014i{%gzK>\u007fE\u012f\u0004\u0012%/$ou\u0010:d}";
        objectArray[23] = "\u0005\u0001'\\\u0001(G^pXa\u03e99\u0004s\rY*R\u0003*\u000eP";
        objectArray[24] = "8\\GS(f?M\u0010\u0003A\u0505\u0006\u0012\u001aT8y}\u0017\u001cR3\u0004";
        objectArray[25] = "~0<z\"\u0014%r$,Y+\u0015\"%pc\u0018y/>$d";
        objectArray[26] = "!3\u0015P!S$1\r@H\u000bu0\bI$9$rQ\u001fHT#<\u0017K\"\u0001tu\f.sU}=\u0013V\"\u0004!\"h";
        objectArray[27] = "vOY\u001cJ&4\u0010\u000e\u0018*\u0440JI\u0015HK.;K\n\u0003\u0012";
        objectArray[28] = "\u007f\u0016TIFo=I\u0003M&\u0252CG\u0004WW*&]\u001a\u001dK";
        objectArray[29] = "\u000ei\f\u00159E\u0001v\u0019_IZ\nm\u0014\u0002%hX/L_s?]*\u0004\u001a,U\b}M\u0001IU\u0006`\u0005X,O\u0018*\u0019e";
        objectArray[30] = "}\u0016^z:zr\tK0Jey\u0012Fm&W+P\u001e0t\u0000.UVu/j{\u0002\u001fnJju\u001fW7/pkUK\n";
        objectArray[31] = "\u007f_\u0014\u0001UH=\u0000C\u00055\u0272CYXUT@2[G\u001e\r";
        objectArray[32] = "ni ?E\u001d,6w;%\u03f8Rh* Z\u00008=}iA";
        objectArray[33] = "\u00017d=-\u000eCh39M\u053a=<,.5\u001cGi30/v";
        objectArray[34] = "0N=\u0000`\u000b?Q(J\u0010\u00144J%\u0017|&f\b}J qc\r5\u000fu\u001b6Z|\u0014\u0010\u001b8G4Mu\u0001&\r(p";
        objectArray[35] = "HIp|\u000f.\n\u0016'xo\u02f6t\u0018 b\u001ek\u0011\u0002>(\u0002";
        objectArray[36] = "}j?q\"5?5huB$A`4!\"t/aw|=Mpk1~{#q(laB";
        objectArray[37] = "7m\u007fbI\bn,\u007fm3\u0004fl/a_62-t?3Xtm1o\u000e]vu!\u0006";
        objectArray[38] = "\u0007D$q%*V\u0015xn^7Q\u0003!g2\u0005\u0003F\u007f=oR\u0000\u000e/`f<ED;q^";
        objectArray[39] = "v%Cv6L/dCyL@'$\u0013u rseN+L\u00197h\u0017h%@vh\u0018\u0012";
        objectArray[40] = "Hx,\u000e\u0019rOi{^p\u01f4v6q\t\tm\r3w\u000f\u0002\u0010Grw\u0007\u0013p\fud_p";
        objectArray[41] = "4|kbf\u0019,fq_vA;xx\b&\u0019i -_b\u001f2{dngJ+";
        objectArray[42] = "\u0013kB\u001f?fQ4\u0015\u001b_\u0450/:\u0012\u0001.#J \fK2";
        objectArray[43] = "W|!B\u001eYS\u007f,Iq^P{\"N\u001dl\u0001:y\u0018q\u0001\u0006w=L\u001bTQ>&)";
        objectArray[44] = "\u0016\u0013f\u0003\u0001\u0010TL1\u0007a\u0257*\u0018.\u0010\u0019\u0002PM1\u000e\u0003h\u001bS6\b\u0002\bPT%Pa";
        Object[] objectArray2 = objectArray;
        objectArray[45] = "v\u000bK\u0006PC\"\u0004\r\u0006)U`\u0019\u0011\u0011@V\u001aE\t\u000bQX`\u0010\u0016\u0015K2";
    }

    private static Class calcClass_1097(long l, long l2) {
        Class<?> clazz = null;
        int n = MatchExceptionUtil.calcInt_1511(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            MatchExceptionUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3291(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3292(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3293(long l, long l2) {
        int n = MatchExceptionUtil.calcInt_1511(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = MatchExceptionUtil.calcClass_1097(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MatchExceptionUtil.calcClass_1097(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MatchExceptionUtil.calcField_3291(clazz3, string2, clazz2)) != null) {
                    MatchExceptionUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MatchExceptionUtil.calcField_3292(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MatchExceptionUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MatchExceptionUtil.calcClass_1097(1497226601809406L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3291(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3292(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3293(long l, long l2) {
        int n = MatchExceptionUtil.calcInt_1511(l, l2);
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
                clazz3 = MatchExceptionUtil.calcClass_1097(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MatchExceptionUtil.calcClass_1097(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MatchExceptionUtil.calcMethod_3291(clazz, string, clazz2, n2, classArray2)) != null) {
                        MatchExceptionUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MatchExceptionUtil.calcClass_1097(1497226601809406L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MatchExceptionUtil.calcMethod_3292(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MatchExceptionUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MatchExceptionUtil.calcClass_1097(1497226601809406L, 0L);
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

    private static MethodHandle calcMethodHandle_1097(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e7' || c == 'g' || c == '\u00e2' || c == 'U') {
                field = MatchExceptionUtil.calcField_3293(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e7' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'g' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = MatchExceptionUtil.calcMethod_3293(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'a' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'W' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1529(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = MatchExceptionUtil.calcMethodHandle_1097(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1738(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MatchExceptionUtil.class, "calcObject_1529", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

