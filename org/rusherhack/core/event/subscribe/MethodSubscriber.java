/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event.subscribe;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.Key;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.BigIntegerUtil;
import org.rusherhack.client.impl.CharacterUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.MethodSubscriber$LegacyLookupHandler;
import org.rusherhack.core.event.subscribe.MethodSubscriber$LookupHandler;
import org.rusherhack.core.event.subscribe.MethodSubscriber$ModernLookupHandler;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class MethodSubscriber
extends SubscriberBase {
    private static MethodSubscriber$LookupHandler methodSubscriberLookupHandler;
    private final Consumer<Object> consumer;
    private static final long longValue;
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public void invoke(Event object) {
        long l = longValue ^ 0x377CC387007EL;
        MethodSubscriber methodSubscriber = object2;
        Object object2 = object;
        object = methodSubscriber;
        ((MethodSubscriber)object).consumer.accept(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        longValue = VectorUtil.calcUtil3_2(8929372788005788183L, -5646904010926901999L, MethodHandles.lookup().lookupClass()).calcLong_10(197920317956260L);
        long l = longValue ^ 0x4978282ED770L;
        listOfObject = new Object[44];
        listOfString = new String[44];
        MethodSubscriber.doVoid_1171();
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        byte[] byArray3 = cipher.doFinal("\u00f5\u0007.\u00ac\u0012\u00c8\u00c0\u00c2".getBytes("ISO-8859-1"));
        string = MethodSubscriber.calcString_1209(byArray3).intern();
        try {
            methodSubscriberLookupHandler = new MethodSubscriber$ModernLookupHandler();
            return;
        }
        catch (Exception exception) {
            methodSubscriberLookupHandler = new MethodSubscriber$LegacyLookupHandler();
            MethodSubscriber.listOfString[1] = "java/lang/Boolean";
            MethodSubscriber.listOfString[2] = "java.lang.invoke.LambdaMetafactory";
            MethodSubscriber.listOfString[3] = "java.lang.invoke.MethodHandles$Lookup";
            MethodSubscriber.listOfString[4] = "java.lang.String";
            MethodSubscriber.listOfString[5] = "java.lang.invoke.MethodType";
            MethodSubscriber.listOfString[6] = "java.lang.invoke.MethodHandle";
            MethodSubscriber.listOfString[7] = "java.lang.invoke.CallSite";
            MethodSubscriber.listOfString[9] = "java/lang/Integer";
            MethodSubscriber.listOfString[11] = "java.lang.Class";
            MethodSubscriber.listOfString[14] = "java/lang/Void";
            MethodSubscriber.listOfString[20] = "java.lang.Object";
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public MethodSubscriber(Object var1_1, Subscribe var2_2, Method var3_3) {
        var4_4 = MethodSubscriber.longValue ^ 34139845212090L;
        var6_5 = SubscriberBase.getSettingArray_30();
        v0 = this /* !! */ ;
        this /* !! */  = var2_2;
        var2_2 = v0;
        v1 = var1_1;
        var2_2(v1, (Subscribe)this /* !! */ );
        v2 = var8_6 = v1;
        if (var6_5 != null) ** GOTO lbl14
        if (v2 instanceof Class) {
            v3 = var7_7 = (Class)var8_6;
        } else {
            v2 = var1_1;
lbl14:
            // 2 sources

            v3 = v2.getClass();
        }
        this /* !! */  = v3;
        var7_8 = Modifier.isStatic(var3_3.getModifiers());
        var8_6 = MethodSubscriber.methodSubscriberLookupHandler.lookup(this /* !! */ );
        var9_9 = (MethodType)LocalAccess.invoke(MethodSubscriber.calcMethod_3158(-6870809164717677751L, var4_4), null, MethodSubscriber.calcObjectArray_1(Void.TYPE, var3_3.getParameterTypes()[3 ^ 3]));
        if (var7_8) {
            v4 = var9_9;
            v5 = this /* !! */ ;
            v6 = (MethodHandle)LocalAccess.invoke(MethodSubscriber.calcMethod_3158(-6870360986922514153L, var4_4), var8_6, MethodSubscriber.calcObjectArray(v5, BigIntegerUtil.calcString_159(var3_3.getName(), v5, v4.parameterArray()), v4));
        } else {
            v7 = var9_9;
            v8 = this /* !! */ ;
            v6 = (MethodHandle)LocalAccess.invoke(MethodSubscriber.calcMethod_3158(-6869651841705088972L, var4_4), var8_6, MethodSubscriber.calcObjectArray(v8, BigIntegerUtil.calcString_159(var3_3.getName(), v8, v7.parameterArray()), v7));
        }
        var10_10 = v6;
        var3_3 = var7_8 != false ? (MethodType)LocalAccess.invoke(MethodSubscriber.calcMethod_3158(-6869460086421451433L, var4_4), null, MethodSubscriber.calcObjectArray_3(Consumer.class)) : (MethodType)LocalAccess.invoke(MethodSubscriber.calcMethod_3158(-6870809164717677751L, var4_4), null, MethodSubscriber.calcObjectArray_1(Consumer.class, this /* !! */ ));
        v9 /* !! */  = this /* !! */  = (MethodHandle)LocalAccess.invoke(MethodSubscriber.calcMethod_3158(-6869121145518568975L, var4_4), LocalAccess.invoke(MethodSubscriber.calcMethod_3158(-6869269555975282793L, var4_4), null, MethodSubscriber.calcObjectArray_2(var8_6, CharacterUtil.calcString_379(MethodSubscriber.string), var3_3, LocalAccess.invoke(MethodSubscriber.calcMethod_3158(-6870809164717677751L, var4_4), null, MethodSubscriber.calcObjectArray_1(Void.TYPE, Object.class)), var10_10, var9_9)), MethodSubscriber.getObjectArray());
        v10 = var7_8 ? v9 /* !! */ .invokeExact() : (var2_2.consumer = ((MethodHandle)LocalAccess.invoke(MethodSubscriber.calcMethod_3158(-6871167528725367428L, var4_4), v9 /* !! */ , MethodSubscriber.calcObjectArray_3(var1_1))).invokeExact());
        if (var6_5 != null) {
            Setting.setBool_49(Setting.isEnabled_2549() == false);
        }
    }

    private static IdentifierException calcclass_151_562(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1209(byte[] byArray) {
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

    private static int calcInt_1462(long l, long l2) {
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
            case 1 -> 38;
            case 2 -> 31;
            case 3 -> 7;
            case 4 -> 26;
            case 5 -> 25;
            case 6 -> 1;
            case 7 -> 52;
            case 8 -> 57;
            case 9 -> 3;
            case 10 -> 48;
            case 11 -> 24;
            case 12 -> 35;
            case 13 -> 17;
            case 14 -> 5;
            case 15 -> 51;
            case 16 -> 49;
            case 17 -> 53;
            case 18 -> 62;
            case 19 -> 29;
            case 20 -> 2;
            case 21 -> 18;
            case 22 -> 0;
            case 23 -> 42;
            case 24 -> 15;
            case 25 -> 32;
            case 26 -> 36;
            case 27 -> 19;
            case 28 -> 8;
            case 29 -> 39;
            case 30 -> 37;
            case 31 -> 16;
            case 32 -> 63;
            case 33 -> 60;
            case 34 -> 43;
            case 35 -> 20;
            case 36 -> 30;
            case 37 -> 46;
            case 38 -> 50;
            case 39 -> 21;
            case 40 -> 11;
            case 41 -> 40;
            case 42 -> 12;
            case 43 -> 47;
            case 44 -> 14;
            case 45 -> 54;
            case 46 -> 61;
            case 47 -> 4;
            case 48 -> 10;
            case 49 -> 6;
            case 50 -> 13;
            case 51 -> 33;
            case 52 -> 9;
            case 53 -> 41;
            case 54 -> 55;
            case 55 -> 23;
            case 56 -> 45;
            case 57 -> 56;
            case 58 -> 22;
            case 59 -> 44;
            case 60 -> 28;
            case 61 -> 58;
            case 62 -> 59;
            default -> 27;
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
        MethodSubscriber.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1171() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "2|l-D\b.fnq^\u001c>e%`Y\u000f8 xfB\t4`l-e\u0018)zbmQ";
        objectArray[1] = Boolean.TYPE;
        MethodSubscriber.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "pD\u0013x|_{K\u00027;]lJ\u000e||\u007f{H\u0007}3~\u007fQ\u0004\u007f3PnJ\u0017`";
        objectArray[3] = "\u001bl{\u0006\n)\u0010cjIM+\u0007bf\u0002\n\b\u0014ye\b@\r\u0010ci\u000bA6UAb\bO0\u0001";
        objectArray[4] = "d X\u000fKLo/I@6T|(@\t";
        objectArray[5] = "X\u0010%\u0006g^S\u001f4I \\D\u001e8\u0002g\u007fW\u0005;\b-fK\u00016";
        objectArray[6] = ";\u001a`.c-0\u0015qa$/'\u0014}*c\f4\u000f~ )\t0\u0015r#(";
        objectArray[7] = "\u0018mn#vh\u0013b\u007fl1j\u0004cs'vG\u0013`t\u00111p\u0017";
        objectArray[8] = "&\u0007\u000bWN+-\b\u001a\u0018\u0012\"*\n\u0018U\u0014i\u0001\t\u0019_\u0006.)\u0014";
        objectArray[9] = Integer.TYPE;
        MethodSubscriber.listOfString[9] = "java/lang/Integer";
        objectArray[10] = "d \u0007k?\u001dx:\u00057%\th9N&\"\u001an|\u00053(\u0006\u007f|\u00130/\u001bh \t'(FF7\u0014-\"\fX'\u00026.\u001ab0\u00057i$d=\u000b0= j<\u0004)(\u001a";
        objectArray[11] = "?g\u007f\u0006l\u00044hnI\u0001\u00044uz";
        objectArray[12] = "\u001d\tt)NQ\u0016\u0006ef\u0012X\u0011\u0004g+\u0014\u0013:\rv \u000fY";
        objectArray[13] = "\n\u001b\u000bM\bD\u007f;\u0000B\u0019\u000b\u0012;\u0000_\r\u001e";
        objectArray[14] = Void.TYPE;
        MethodSubscriber.listOfString[14] = "java/lang/Void";
        objectArray[15] = "\rD?\u001fD\u001d\u0011^=C^\t\u0001]vRZ\u0001\u0007X,\u001f_\u0005\u0012Zv\u014d";
        objectArray[16] = "\u001atPi\u001bt\u0006nR5\u0001`\u0016m\u0019$\u0006s\u0010(R1\fo\u0001(D2\u000br\u0016t^%\f/8cC/\u0006e&sU4\ns\u001cdR5";
        objectArray[17] = "\u0007W\f\u0004\u0012\u0014\u0007W\u001bX\u001e\u001b\u001d\u001c\u001bF\u001e\u000e\u001amI\u001fN";
        objectArray[18] = "49=V\u0006x(#?\n\u001cl8 t\u001b\u001b\u007f>e?\u000e\u0011c/e)\r\u0016~893\u001a\u0011#\b>8\u000b\u0017\u007f2)?\n6l(.";
        objectArray[19] = "\u000fZOk|\u0014&cSq~H<wCr5Y;dE7h_ bIw|\u0014\u0007sTmrT3-";
        objectArray[20] = "yWVdzkrXG+\u001beySCq";
        objectArray[21] = "\u001d\u00110Fxv\u0016\u001e!\t\u0000u\u001e\u0014";
        objectArray[22] = "6uP$\u0000:(}JkH:2wR,A!rWI+]:1qT";
        objectArray[23] = "kwM-\u0004Rwd\u0014\u001c\u053dh<4\u0015$@\u0015i3\u0016$<";
        objectArray[24] = "\u0014\f_B\u001f[MQEOsZCHM\u0011\u001aTRS^\u000es\u0005GVVE\u0018\u0003I\u000e\u001a\u007fI@VLFC\u0003YIR$CH[UEM@C\u0000T4\u0018D\u0017D_]\u001bOLE.\b\u001b\u0013\u000e\u000f\u0012\b\u001b\u0000\u001f?\u0012\u000f@\u0004\u0002V\u0011\u0004\u001b\u0005s\u0002AFD\u0000\u0003\u000fWQ\u001b\u007f";
        objectArray[25] = "!X\u000f\fO\u0016&\u0010NM.\u0016g{C\u001aR\u0016w \u0001\u001fUI!\u001cP\u0011MF\u001c\u0019\u0006\u0016\u0016\u000baL\u0001\u0015\u0016w";
        objectArray[26] = "l_~vTUaIi)+J<LP\u007fQJ<L\f*\u0014I,\u00000*\u0014Z=0";
        objectArray[27] = "PM\u0000\\?wY\u0013\u0015\\R\u0554:\u001f\u001d]69G\u0000\u0016P\"";
        objectArray[28] = "`C)1eB?H|p\u001cE9U!sd!aN8`b\u001f?\n%n\u001c\u001b7P04w\u001d9\b|\u000e";
        objectArray[29] = "pDC\u0010F\u001fvJ\u001b\\|\u001a+KM<\u001d\u000e6PH\u0006|K6WO\u001cB\u0015rJAbF\u000b2UC^\f\u0012-K!^G\u00101\\H]LK0-\u001d]\u0010\tz\u0011\u001d]\u0003\u0018J";
        objectArray[30] = "F?YoD=E4\u0002n51\u0017x]sY\b\u000b|P\u0014\n(\u0000jC*Tl\u001dd=(\u000e0\u0001uT+\u0005k\u0000\u0004";
        objectArray[31] = "t_\n*YF(\u0010\ty3P)]*}IV!L\u000eyIc5Y\u001fo3\u000e\"C\u0013xOS:@\u0013\u0014";
        objectArray[32] = "u[SwXo)\u0014P$2y(Yn.^w+DF3I\u0016{IPw\u000f**GHx2";
        objectArray[33] = "Y\n\"h\n\u007fE\u0019{Y\u01d6E\u000eIzaN8[Nya2tI\u000ezi\b&I\u0019~Y";
        objectArray[34] = "5|S|!T6w\b}PXd;W`<ax?Z\u0007oAs)I91\u0005n'78,Gg9\tfhZiG\u000b<4Fx.\b7oG\t";
        objectArray[35] = "&\u0007L\r#Ar\r[\u001f_\u0111O\\M\u0017'Zs\u0016T\b98u\u0019J\u0017=\u0004?\u0000U\t_";
        objectArray[36] = "\u0003?\u00051 e\na\u00101MrihJ%'dQc\u001co&\u001b\u0002>\u0005=2#\thO<M";
        objectArray[37] = ".y*|\"O''?|O\u0404D{)qpH'$\"$1";
        objectArray[38] = "Yv|\"w\u0001Khh~\u001a\u04c92gjs!\\]m{~xl";
        objectArray[39] = "v\\\"xF\u0010v\\1ivF+\u0005\"Y\u0011,&\u0012*{\u000fJ3\u0000-`v\u0010u\u000f35J\u0010u\u001c\"\u0005";
        objectArray[40] = "9\b\f\u001c\u0004J0\u0010^\u0012v'\u0005/-rI\u0007.\u0019\u001eL\u0017C3\u0017";
        objectArray[41] = "'_[{T%{\u0010X(>3z]e,[1\u0017\u001b\\=F>+QE\"X\\";
        objectArray[42] = "^Z\u001d`)UAQ\u0010t\u0019A[^\u0017|e(\\D\u001ez`NIV\u0019a\u0019\u0019NK\u001f4#KN\\\u001b\u0004";
        Object[] objectArray2 = objectArray;
        objectArray[43] = "\u00041<n\u007fW\u0002?d\"ER_>2G9UB95\u001cz@D6 \"$\u0004Y8^&:DF:bl#[XXb'!GO1a,zF>dap8\f\u0002dac)<";
    }

    private static Class calcClass_1052(long l, long l2) {
        Class<?> clazz = null;
        int n = MethodSubscriber.calcInt_1462(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            MethodSubscriber.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3156(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3157(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3158(long l, long l2) {
        int n = MethodSubscriber.calcInt_1462(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = MethodSubscriber.calcClass_1052(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MethodSubscriber.calcClass_1052(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MethodSubscriber.calcField_3156(clazz3, string2, clazz2)) != null) {
                    MethodSubscriber.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MethodSubscriber.calcField_3157(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MethodSubscriber.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MethodSubscriber.calcClass_1052(1417911913232806L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3156(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3157(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3158(long l, long l2) {
        int n = MethodSubscriber.calcInt_1462(l, l2);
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
                clazz3 = MethodSubscriber.calcClass_1052(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MethodSubscriber.calcClass_1052(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MethodSubscriber.calcMethod_3156(clazz, string, clazz2, n2, classArray2)) != null) {
                        MethodSubscriber.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MethodSubscriber.calcClass_1052(1417911913232806L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MethodSubscriber.calcMethod_3157(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MethodSubscriber.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MethodSubscriber.calcClass_1052(1417911913232806L, 0L);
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

    private static MethodHandle calcMethodHandle_1052(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'r' || c == '\u00f0' || c == '\u00d2' || c == 'T') {
                field = MethodSubscriber.calcField_3158(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f0' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = MethodSubscriber.calcMethod_3158(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1474(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = MethodSubscriber.calcMethodHandle_1052(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1680(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static Object[] getObjectArray() {
        return new Object[0];
    }

    private static Object[] calcObjectArray(Object object, Object object2, Object object3) {
        return new Object[]{object, object2, object3};
    }

    private static Object[] calcObjectArray_1(Object object, Object object2) {
        return new Object[]{object, object2};
    }

    private static Object[] calcObjectArray_2(Object object, Object object2, Object object3, Object object4, Object object5, Object object6) {
        return new Object[]{object, object2, object3, object4, object5, object6};
    }

    private static Object[] calcObjectArray_3(Object object) {
        return new Object[]{object};
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MethodSubscriber.class, "calcObject_1474", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

