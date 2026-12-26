/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.phys.Vec3;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class Vec3Util3
implements Globals {
    private static final long longValue = VectorUtil.calcUtil3_2(-8071049016256669147L, 6772501470932695199L, MethodHandles.lookup().lookupClass()).calcLong_10(188579451214939L);
    private static final Object[] listOfObject = new Object[51];
    private static final String[] listOfString = new String[51];

    /*
     * Exception decompiling
     */
    public static Vec3 calcclass_243_1(Vec3 var0, Vec3 var1_1, LivingEntity var2_2, int var3_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:722)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static Vec3 calcclass_243_2(Vec3 VanillaChestLoot, LivingEntity class_13092, int n) {
        long l = longValue ^ 0x55876830BD13L;
        Vec3 PlayerWallHeadBlock = VanillaChestLoot;
        VanillaChestLoot = class_13092;
        class_13092 = PlayerWallHeadBlock;
        Vec3 VanillaEntityLoot = VanillaChestLoot;
        int n2 = n;
        Vec3 PlayerHeadBlock = VanillaChestLoot;
        Vec3 PoweredBlock = ((Entity)VanillaEntityLoot).method_18798();
        LivingEntity class_13093 = class_13092;
        return Vec3Util3.calcclass_243_1((Vec3)class_13093, PoweredBlock, (LivingEntity)PlayerHeadBlock, n2);
    }

    public static Vec3 calcclass_243_3(LivingEntity class_13092, int n) {
        LivingEntity class_13093;
        long l = longValue ^ 0x7621AF4DAE6FL;
        int n2 = n;
        LivingEntity class_13094 = class_13093 = class_13092;
        int n3 = n2;
        LivingEntity class_13095 = class_13093;
        Vec3 VanillaChestLoot = ((Entity)class_13094).method_73189();
        return Vec3Util3.calcclass_243_2(VanillaChestLoot, class_13095, n3);
    }

    static {
        Vec3Util3.doVoid_1127();
    }

    private static IdentifierException calcclass_151_541(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1412(long l, long l2) {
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
            case 0 -> 7;
            case 1 -> 5;
            case 2 -> 49;
            case 3 -> 19;
            case 4 -> 35;
            case 5 -> 14;
            case 6 -> 23;
            case 7 -> 30;
            case 8 -> 48;
            case 9 -> 29;
            case 10 -> 42;
            case 11 -> 9;
            case 12 -> 22;
            case 13 -> 60;
            case 14 -> 56;
            case 15 -> 20;
            case 16 -> 47;
            case 17 -> 55;
            case 18 -> 34;
            case 19 -> 58;
            case 20 -> 10;
            case 21 -> 24;
            case 22 -> 13;
            case 23 -> 45;
            case 24 -> 43;
            case 25 -> 28;
            case 26 -> 16;
            case 27 -> 51;
            case 28 -> 26;
            case 29 -> 59;
            case 30 -> 8;
            case 31 -> 1;
            case 32 -> 38;
            case 33 -> 37;
            case 34 -> 15;
            case 35 -> 3;
            case 36 -> 4;
            case 37 -> 36;
            case 38 -> 33;
            case 39 -> 27;
            case 40 -> 11;
            case 41 -> 63;
            case 42 -> 6;
            case 43 -> 53;
            case 44 -> 18;
            case 45 -> 2;
            case 46 -> 12;
            case 47 -> 31;
            case 48 -> 44;
            case 49 -> 21;
            case 50 -> 41;
            case 51 -> 50;
            case 52 -> 46;
            case 53 -> 52;
            case 54 -> 25;
            case 55 -> 57;
            case 56 -> 62;
            case 57 -> 54;
            case 58 -> 17;
            case 59 -> 61;
            case 60 -> 32;
            case 61 -> 40;
            case 62 -> 0;
            default -> 39;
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
        Vec3Util3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1127() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0010fR/\u001e<\u0010fEs\u00123\n-Em\u0012&\r\\\u00172Cl";
        objectArray[1] = "r\u0006u%-Vr\u0006by!YhMbg!Lo<3?s";
        objectArray[2] = "\u001f#S4\u001dn\u00039Qh\u0007z\u0013:\u001ay\u0003r\u0015?@4\u0479";
        objectArray[3] = Integer.TYPE;
        Vec3Util3.listOfString[3] = "java/lang/Integer";
        objectArray[4] = Double.TYPE;
        Vec3Util3.listOfString[4] = "java/lang/Double";
        objectArray[5] = "p0Q\u001bCFp0FGOIj{FYO\\m\n\u0013\u0006\u0016";
        objectArray[6] = "O\u001f\u0016Y{AO\u001f\u0001\u0005wNUT\u0001\u001bw[R%PD%\u0010";
        objectArray[7] = "\u001c\u0007]NI+\u001c\u0007J\u0012E$\u0006LJ\fE1\u0001=\u001aV\u0015r";
        objectArray[8] = "\u0019Kr\u007f\u0016\b\u0019Ke#\u001a\u0007\u0003\u0000e=\u001a\u0012\u0004q4gCQ";
        objectArray[9] = "\u0003$7\u001eWc\u0003$ B[l\u0019o \\[y\u001e\u001eq\u0002\u000e2";
        objectArray[10] = "7c\u0007\u0014\u001c6+y\u0005H\u0006\";zNY\u0002*=\u007f\u0014\u0014\u000f31?\u0001Y\r&+b\u000fH\u001dm=\u007f\u0014S\u001a:vX-S\u0016*6T\u000eN\u00077!";
        objectArray[11] = "v1$%FKv13yJDlz3gJQk\u000bb9\u001f\u0014";
        objectArray[12] = "`(\u001ahyb`(\r4umzc\r*ux}\u0012]w$";
        objectArray[13] = "%\u0013>\u0016Ds%\u0013)JH|?X)THi8)x\u000b\u0011";
        objectArray[14] = Void.TYPE;
        Vec3Util3.listOfString[14] = "java/lang/Void";
        objectArray[15] = Boolean.TYPE;
        Vec3Util3.listOfString[15] = "java/lang/Boolean";
        objectArray[16] = "J;i=vmV!kalyF\" phq@'z=F";
        objectArray[17] = Float.TYPE;
        Vec3Util3.listOfString[17] = "java/lang/Float";
        objectArray[18] = ";9Q6\u0002?06@ya2%0";
        objectArray[19] = "Pt\u000e@69Pt\u0019\u001c:6J?\u0019\u0002:#MNK[j";
        objectArray[20] = "\u001cj5<\u0012:\u0000p7`\b.\u0010s|q\f&\u0016v&<\u055e";
        objectArray[21] = "seEg\u001c]o\u007fG;\u0006I\u007f|\f*\u0002AyyVg\u000fXu9e%\u0001J}{Q";
        objectArray[22] = "k0ThL\\`?E'-Rk4A}";
        objectArray[23] = "HZMx\u000b\u0016\u000eU\u0010 k\u0012\u001c\u0019\u0017&\u0007 H]M~kM\f\u0015\u00171\t\u000b\u0011^KA";
        objectArray[24] = "onNC@)e-\u0010[qs9kJ_\u001dAd,\u0013\u0006q*0n\u0017CI-0([8Lw=q\u0012\b\fm$**";
        objectArray[25] = "Ydfbw\u0012\u0002yf$\u001c\u0005\tgg;p7^%=d `Z+z1|\u0000]vf<\u001c";
        objectArray[26] = "Z.\u001c\u000b\u0000\b^qVU=\u0018\fv\u0003%Z\u0017\u0001s\u000b\u0003=JZ(^\u000e\\\fUu\u0006n\u0004L_+\u0007\u000fBC\u0002sg";
        objectArray[27] = "JEe]3]\u0019N6WA\u03e7s\u001a5\u0006xB\u0012\\:[ \"O]uQ:[C]a<{Z\u0016\u001beC/CO\\\n\u0005~\u0018JCkCqE\u0012#";
        objectArray[28] = "^\u0019\u0014'\u007fS\u0011\f\u00120\u0016F\u0000\nK-A\u0011Y\\\u0013z\u0016\u0016Q\u001aB!v\u0011\f\u0006O";
        objectArray[29] = "6mOjdYed\u0016#\u000eKgn\u0014wY\u001c83O\u001b5\\bxA$?\u001f<`";
        objectArray[30] = ">\u000f\u0017\"72m\u0018JpQ,b\u001eI*=\u001e>S\u0016Mhv5[I,.yh\u0003)|<w`\u0004R/+*2b";
        objectArray[31] = "F\u000f%\u001c\u0003CJ\u000f1q\u001dW\u0006\u0011=\u001d/\u0007JKkqIWD\u001e<\n\u001a@\u0019LZ";
        objectArray[32] = "\u001f:::\td\u0013:.W\u0017p_$\";% \u0013yzWCp\u001d+#,\u0010g@yEf\b$E'uhK\"JD";
        objectArray[33] = "nuqo\u0014&(z,7t)6'/:#~lwrVN:'*;4\b'lv";
        objectArray[34] = "6\u001et\u001d!ym\u0003t[Jnf\u001duD&\\1^%\u001ep\u000b5QhN*k2\ftCJbi\u0000mDtz4\u0006g#";
        objectArray[35] = "lSM#+M*\\\u0010{KB4\u0001\u0013v\u001c\u0015nQO\u001aqQ%\f\u0007x7LnP";
        objectArray[36] = "#O\u0017AESt[M\t}\u014eI\u000fQ\\EA6[H\u0005\u0002.";
        objectArray[37] = "\u0005pr _gC\u007f/x?cQ3(~SQ\u0005wr!??\u0003uqy^y\f()\u0019\u00069\u0006v(x@6[.H";
        objectArray[38] = "4PSJ:>gG\u000e\u0018\\+dP\tI\u000b|>\u0007W%f8u]\u001dG %>\u0001";
        objectArray[39] = "\u001d\u007fO\u0001*.\u0011\u007f[l4:]aW\u0000\u0006n\u0011>\u0001\\Qn\u001e;\t\f0(\u0011fQl";
        objectArray[40] = "l\u0018\u001c\u001eF~k\u0018ZR=#=\u0000\u0005DQ\u0011lM[\u0018\u0002Fj\u0001\u0015CM$,\u001c^\u001f=|-\f\u0005S_:0GY#\u0007; \u001c\u0015AA&k@e\u001fY?m\u0007]\u0018Yy!|";
        objectArray[41] = " `U\u0011\u001a\u0000sk\u0006\u001bh\u01c6\u0019?\u0005JQ\u001fxy\n\u0017\t\u007f 9\u0000I\b\u001ef6]\u0011hCgyW\u000b\u0011Ogm:J\u0010\u001a!iE\u001e\tCf\u0006\u0003ORFygE@\u000f\u001e\u0019";
        objectArray[42] = ",O=x3>j@` S1t\u001dc-\u0004f.M=Ai\"e\u0010w#/?.L";
        objectArray[43] = "H^,OZ\u0017\bD5\u0014bB\u0018C%N\u000epL\u0002z\u0017S'\u001c]$Q\u0005\u0019\u0004\u0000\"[b";
        objectArray[44] = "x\u0006JK@c\u007f[VF f+JWALTw\n\u0006\u0017 i;\r\u000b\u001e]z<TW&";
        objectArray[45] = "\u0010(a\u0000W_\u0000`b@hF\u0005jbyR@\fpn\u001b\u0014]G,\u001eC\u0015M\u001c`|\u0005\b\u0006@\u0010";
        objectArray[46] = "&\u0003\u00008N\u0002*\u0003\u0014UP\u0016f\u001d\u00189bD!DOd5B%GF5T\u0004*\u001a\u001eU";
        objectArray[47] = "LW]\u0011\u0015e\u001f\\\u000e\u001bgsu]X\u0002Z\u007f\r\t\r\u001d\u001e\u001a\u0019[@M\u0002bM\u000e_\tg";
        objectArray[48] = "N\\\u0007q;BMW[oZ\u01b3\"\u0012\u0006kgP\u001a\u0015\u0006-++\u001fQ\u0003,1YDL\u0003jZ";
        objectArray[49] = "\u0001x XP,Gw}\u00000(U;z\u0006\\\u001a\u0001\u007f#P0t\u0007}#\u0001Q2\b {a\tr\u0002~z\u0000O}_&\u001a";
        Object[] objectArray2 = objectArray;
        objectArray[50] = "\u0006YMtN\u0001\t\u0010Kp1\u0018\u0000!\u001fc\u000e\f\u0001]LjWE";
    }

    private static Class calcClass_1011(long l, long l2) {
        Class<?> clazz = null;
        int n = Vec3Util3.calcInt_1412(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Vec3Util3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3033(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3034(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3035(long l, long l2) {
        int n = Vec3Util3.calcInt_1412(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Vec3Util3.calcClass_1011(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Vec3Util3.calcClass_1011(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Vec3Util3.calcField_3033(clazz3, string2, clazz2)) != null) {
                    Vec3Util3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Vec3Util3.calcField_3034(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Vec3Util3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Vec3Util3.calcClass_1011(1605412411601458L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3033(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3034(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3035(long l, long l2) {
        int n = Vec3Util3.calcInt_1412(l, l2);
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
                clazz3 = Vec3Util3.calcClass_1011(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Vec3Util3.calcClass_1011(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Vec3Util3.calcMethod_3033(clazz, string, clazz2, n2, classArray2)) != null) {
                        Vec3Util3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Vec3Util3.calcClass_1011(1605412411601458L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Vec3Util3.calcMethod_3034(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Vec3Util3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Vec3Util3.calcClass_1011(1605412411601458L, 0L);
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

    private static MethodHandle calcMethodHandle_1011(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'Z' || c == '\u00ce' || c == 'C' || c == '\u00d5') {
                field = Vec3Util3.calcField_3035(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Z' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ce' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'C' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Vec3Util3.calcMethod_3035(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'F' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1423(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Vec3Util3.calcMethodHandle_1011(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1624(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Vec3Util3.class, "calcObject_1423", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

