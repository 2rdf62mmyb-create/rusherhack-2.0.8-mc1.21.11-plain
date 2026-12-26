/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Iterator;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.Item;
import net.minecraft.resources.Identifier;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.impl.BlockStringsData;
import org.rusherhack.client.impl.ItemStringData;
import org.rusherhack.client.impl.JsonArrayUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class HolderUtil3
extends JsonArrayUtil2<ItemStringData> {
    private static final long longValue = VectorUtil.calcUtil3_2(-4202252272910306053L, 8688159954465054929L, MethodHandles.lookup().lookupClass()).calcLong_10(38499225044283L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public boolean calcBool_129(Item class_17922) {
        long l = longValue ^ 0x11755FF54968L;
        HolderUtil3 holderUtil3 = iterator;
        Iterator iterator = holderUtil3.getList().iterator();
        String[] stringArray = BlockStringsData.getStringArray_19();
        block0: while (iterator.hasNext()) {
            ItemStringData itemStringData;
            Object object = iterator.next();
            do {
                ItemStringData itemStringData2 = itemStringData = (ItemStringData)object;
                if (itemStringData2.Item != class_17922) continue block0;
                object = holderUtil3.getList();
            } while (stringArray == null);
            return object.remove(itemStringData);
        }
        return false;
    }

    public boolean calcBool_130(Item class_17922) {
        long l = longValue ^ 0x4DABF7D837EL;
        HolderUtil3 holderUtil3 = this;
        for (ItemStringData itemStringData : holderUtil3.getList()) {
            if (itemStringData.Item != class_17922) continue;
            return 3 >> 1;
        }
        return false;
    }

    public void setclass_1792(Item object) {
        long l = longValue ^ 0x4B4D26EAE1E6L;
        HolderUtil3 holderUtil3 = holderUtil32;
        HolderUtil3 holderUtil32 = object;
        object = holderUtil3;
        HolderUtil3 holderUtil33 = holderUtil32;
        Object object2 = object;
        ((HolderUtil3)object2).calcBool_129((Item)holderUtil33);
        ((JsonArrayUtil2)object).getList().add(new ItemStringData((Item)holderUtil32));
    }

    public ItemStringData calcItemStringData(JsonElement object) {
        long l = longValue ^ 0x4F346F4AE6DBL;
        HolderUtil3 holderUtil3 = object2;
        Object object2 = object;
        object = holderUtil3;
        object2 = object2.getAsJsonObject().get(BlockReference.calcString_20(string)).getAsString();
        String[] stringArray = BlockStringsData.getStringArray_19();
        object2 = BuiltInRegistries.ITEM.method_10223(Identifier.method_12829((String)object2));
        ItemStringData itemStringData = new ItemStringData((Item)((Holder.class_6883)((Optional)object2).get()).value());
        if (stringArray == null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
        return itemStringData;
    }

    public HolderUtil3(String string, File jsonArrayUtil2) {
        HolderUtil3 holderUtil3 = jsonArrayUtil22;
        JsonArrayUtil2 jsonArrayUtil22 = jsonArrayUtil2;
        jsonArrayUtil2 = holderUtil3;
        jsonArrayUtil2(string, (File)((Object)jsonArrayUtil22));
    }

    public HolderUtil3(String string, String jsonArrayUtil2) {
        HolderUtil3 holderUtil3 = jsonArrayUtil22;
        JsonArrayUtil2 jsonArrayUtil22 = jsonArrayUtil2;
        jsonArrayUtil2 = holderUtil3;
        jsonArrayUtil2(string, (String)((Object)jsonArrayUtil22));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[44];
        listOfString = new String[44];
        HolderUtil3.doVoid_923();
        long l = longValue ^ 0x400B58FD0B54L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal(">\b\u00c3\u0089\u0088;\u00dc\u00d2".getBytes("ISO-8859-1"));
                string = HolderUtil3.calcString_922(byArray3).intern();
                HolderUtil3.listOfString[6] = "java/lang/Boolean";
                HolderUtil3.listOfString[20] = "java/lang/Void";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_436(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_922(byte[] byArray) {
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

    private static int calcInt_1143(long l, long l2) {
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
            case 2 -> 24;
            case 3 -> 3;
            case 4 -> 14;
            case 5 -> 2;
            case 6 -> 42;
            case 7 -> 30;
            case 8 -> 57;
            case 9 -> 37;
            case 10 -> 1;
            case 11 -> 8;
            case 12 -> 61;
            case 13 -> 9;
            case 14 -> 12;
            case 15 -> 25;
            case 16 -> 40;
            case 17 -> 15;
            case 18 -> 21;
            case 19 -> 60;
            case 20 -> 54;
            case 21 -> 47;
            case 22 -> 10;
            case 23 -> 49;
            case 24 -> 27;
            case 25 -> 35;
            case 26 -> 13;
            case 27 -> 44;
            case 28 -> 29;
            case 29 -> 53;
            case 30 -> 46;
            case 31 -> 31;
            case 32 -> 17;
            case 33 -> 18;
            case 34 -> 51;
            case 35 -> 19;
            case 36 -> 32;
            case 37 -> 16;
            case 38 -> 34;
            case 39 -> 50;
            case 40 -> 43;
            case 41 -> 6;
            case 42 -> 33;
            case 43 -> 62;
            case 44 -> 22;
            case 45 -> 38;
            case 46 -> 20;
            case 47 -> 36;
            case 48 -> 63;
            case 49 -> 39;
            case 50 -> 28;
            case 51 -> 48;
            case 52 -> 41;
            case 53 -> 56;
            case 54 -> 45;
            case 55 -> 11;
            case 56 -> 55;
            case 57 -> 58;
            case 58 -> 26;
            case 59 -> 23;
            case 60 -> 52;
            case 61 -> 4;
            case 62 -> 59;
            default -> 0;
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
        HolderUtil3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_923() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "CQa\u0011P-_KcMJ9OH(\\N1IMr\u0011K5\\O(\u01a1";
        objectArray[1] = "\u0014S\\VL9\u0014SK\n@6\u000e\u0018K\u0014@#\ti\u0019O\u0018b";
        objectArray[2] = "\u001bPKuKK\u0005XQ:,J\u0014C\\`\nL";
        objectArray[3] = "(Im3}[#F||\u001cU(Mx&";
        objectArray[4] = "(\u0014\u0019<GL4\u000e\u001b`]X$\rPqYP\"\b\n<\\T7\nP\u0292";
        objectArray[5] = "!L\u0006rm%?D\u001c=\u000f98Y";
        objectArray[6] = Boolean.TYPE;
        HolderUtil3.listOfString[6] = "java/lang/Boolean";
        objectArray[7] = "MCck\\\\QYa7FHAZ*&B@G_pkGDR]*\u0431";
        objectArray[8] = "\u0015\r2\u0001A|\u0019\u00053J\bt\u0005\r1\u0001l`\u0019\f\u001aCC~\u0013\f+";
        objectArray[9] = "\u0007>5\u001c(d\u001b$7@2p\u000b'|Q5c\rb!W.e\u0001\"5\u001c\tt\u001c8;\\=";
        objectArray[10] = "yjcc\u0018irer,eqab{e";
        objectArray[11] = ",Dd*CA,DsvON6\u000fshO[1~'=\u001c\u001a";
        objectArray[12] = "?&\u0000C\u001en?&\u0017\u001f\u0012a%m\u0017\u0001\u0012t\"\u001cFTE7";
        objectArray[13] = "\u0011S7\u0002@E\u000f[-M!@\u000f[.\r\u000f\\";
        objectArray[14] = ";LUV\u0017#'VW\n\r77U\u001c\u001b\t?1PFV\u0004&=\u0010T\u001d\u0004\"!LWV\u000699SS\u0016\u0001x5LUV':;]Y*\u000001LW\u0016\u00063";
        objectArray[15] = "Dj@#b6XpB\u007fx\"Hs\tn|*NvS#y.[t\t\u03c7";
        objectArray[16] = "v\u0001gh\u0005B\u0003!lg\u0014\r~9\u007f`\u001dD\u0016";
        objectArray[17] = "8\u001f\u001e**64\u0017\u001fac>(\u001f\u001d*\u0007*4\u001e<f'<8\u0004";
        objectArray[18] = "J3xUb\u001eJ3o\tn\u0011Pxo\u0017n\u0004W\t:C7G\u00005`\u001a|\u0004{`4C<";
        objectArray[19] = "[%.\f\b\u0004[%9P\u0004\u000bAn9N\u0004\u001eF\u001fk\u0017T";
        objectArray[20] = Void.TYPE;
        HolderUtil3.listOfString[20] = "java/lang/Void";
        objectArray[21] = "1&K?I-1&\\cE\"+m\\}E7,\u001c\b(\u0016w";
        objectArray[22] = "+>S\u001fo\u0012q:\u0005I\u001f\u0569\u0015gUDd\u0018e2ZZeh";
        objectArray[23] = "s\u0018\u0002\\<,r\u001bP\u001eM& Y&^\u001657D\tJMv,H\u000f\u001d0t|C\u0011%";
        objectArray[24] = "r`.|\u001a\u007fq:m\"c}\"4Vx\u0005e%'?)_t(Xj#\u0001o>(?,\u001fnN";
        objectArray[25] = "v\u001e;?n}v\u000b-;\tj$\u001b=3eXp_gn2\u000fy\u001abeqax\u0003?d\t>y\u0004/0{`0^'T";
        objectArray[26] = "G2x}/1F+%|W:\u001a3'+;\bNuwvf_H.*,o\"J~!2Wo\npv49n\u0013-wL";
        objectArray[27] = ".P^p\u0018F0\u0017H\u000f\u05044w\u0014Gs\u0015L*\u0016[>";
        objectArray[28] = ";<\\($,>l]|N1R=\r*.%/?]!0\u001dmc\u0001'v`o3\n9N";
        objectArray[29] = "\u0016dN3\u0010\u0001\u001e$M%|\u0004BjWZF\u0004^qT3\u0017^O|+";
        objectArray[30] = "B\u007f\u001eW\\q\u001a(L\u0016g\u024fy{IQYh\u0012x\u0013\u0012\u0007\u0011";
        objectArray[31] = "O5!OC\u0015\u001e\u007f+X(\u0171r4wPT\u001d\niuL\u0019|Nl*[X\f\u001bc4Z(";
        objectArray[32] = "%\u001aV\b\u0018 /\u001f\u000f_{\u050aL\u0017T\u000f\u001a1<\u001cSM\u001c@";
        objectArray[33] = ",\b{3^\u000e\"\u0011%0=\u0002+\u000fAs\\\u0000&K<q\f\u000b8s\u007fqP\u00147\u0016~r\u0002VF";
        objectArray[34] = "x\u0006d&b?y\u00056d\u00135+G@$Q!!]N5q7-G\t5h`9Xj;q>:;";
        objectArray[35] = "WWW*\u007fnJR\u0007aNj\\\nB\u0007u=\no\u00006?jD\u0006Ql.g;";
        objectArray[36] = "O\n\u000fu,$LPL+U.\u000f_\r\")(\t2N50&\u001fQFu30s";
        objectArray[37] = "&\u00024L:,xKnD^1zNW\u00048/|M>Ub>q2";
        objectArray[38] = "YA\u001e\u0004[\u0000\b\u000b\u0014\u00130\u0522dGJ\u0006I\u0018\u0001FIT\u000bi\u0004\u0002\u001e\u0014\\\u001b\u001aE\bk";
        objectArray[39] = "tuJ\u00048\u0003%?@\u0013S\u0003I!C\u000e6\u00136<^\u0017oj%-F\u000e*\u001580_WS";
        objectArray[40] = "t&. bh.\"xv\u0012\u01f6J\u007f({ib:*'eh\u0012'~2)`w3x7 \u0012";
        objectArray[41] = "ua}\u001ez]}!~\b\u0016^%d^\u001afBL#y\u0015mN<vv\u000bl>";
        objectArray[42] = "4\t\\0\u001cf;LO~pk;YDc'9c\r\u001f?p:#RKh\u0002:6DO";
        Object[] objectArray2 = objectArray;
        objectArray[43] = "\u0005{~cu\u0002\u0006!==\f\u0013T&a#ai\u0003%w6s\u0000R\u007ff;\fUX!}-|\u0000W?|]";
    }

    private static Class calcClass_825(long l, long l2) {
        Class<?> clazz = null;
        int n = HolderUtil3.calcInt_1143(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            HolderUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2475(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2476(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2477(long l, long l2) {
        int n = HolderUtil3.calcInt_1143(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = HolderUtil3.calcClass_825(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HolderUtil3.calcClass_825(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HolderUtil3.calcField_2475(clazz3, string2, clazz2)) != null) {
                    HolderUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HolderUtil3.calcField_2476(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HolderUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HolderUtil3.calcClass_825(270697896455099L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2475(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2476(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2477(long l, long l2) {
        int n = HolderUtil3.calcInt_1143(l, l2);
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
                clazz3 = HolderUtil3.calcClass_825(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HolderUtil3.calcClass_825(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HolderUtil3.calcMethod_2475(clazz, string, clazz2, n2, classArray2)) != null) {
                        HolderUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HolderUtil3.calcClass_825(270697896455099L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HolderUtil3.calcMethod_2476(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HolderUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HolderUtil3.calcClass_825(270697896455099L, 0L);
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

    private static MethodHandle calcMethodHandle_825(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d3' || c == 'O' || c == 'T' || c == 'C') {
                field = HolderUtil3.calcField_2477(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'O' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = HolderUtil3.calcMethod_2477(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'J' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1149(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = HolderUtil3.calcMethodHandle_825(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1310(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HolderUtil3.class, "calcObject_1149", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

