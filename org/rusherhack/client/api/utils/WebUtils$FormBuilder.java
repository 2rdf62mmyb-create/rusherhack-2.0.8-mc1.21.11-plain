/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.net.http.HttpRequest;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class WebUtils$FormBuilder {
    private final LinkedHashMap<String, String> linkedHashMap;
    private static final long longValue = VectorUtil.calcUtil3_2(2911835699488942170L, -1516296101554268970L, MethodHandles.lookup().lookupClass()).calcLong_10(98083060322294L);
    private static final Object[] listOfObject = new Object[37];
    private static final String[] listOfString = new String[37];

    public WebUtils$FormBuilder add(String string, String object) {
        long l = longValue ^ 0x30AF8796299AL;
        WebUtils$FormBuilder webUtils$FormBuilder = object2;
        Object object2 = object;
        Object object3 = object = webUtils$FormBuilder;
        ((WebUtils$FormBuilder)object3).linkedHashMap.put(string, (String)object2);
        return object3;
    }

    public static WebUtils$FormBuilder create() {
        return new WebUtils$FormBuilder();
    }

    public HttpRequest.BodyPublisher buildPublisher() {
        long l = longValue ^ 0x6C4ADF07E39L;
        return HttpRequest.BodyPublishers.ofString(this.build());
    }

    private WebUtils$FormBuilder() {
        WebUtils$FormBuilder webUtils$FormBuilder = this;
        webUtils$FormBuilder.linkedHashMap = new LinkedHashMap();
    }

    public String build() {
        StringBuilder stringBuilder;
        block4: {
            Iterator<Map.Entry<String, String>> iterator;
            long l = longValue ^ 0x4F912210A0BL;
            WebUtils$FormBuilder webUtils$FormBuilder = stringBuilder2;
            StringBuilder stringBuilder2 = new StringBuilder();
            String string = ItemUtils.getString();
            Iterator<Map.Entry<String, String>> iterator2 = iterator = webUtils$FormBuilder.linkedHashMap.entrySet().iterator();
            while (iterator2.hasNext()) {
                Map.Entry<String, String> entry = iterator.next();
                stringBuilder = stringBuilder2;
                if (string == null) {
                    if (string == null) {
                        if (!stringBuilder.isEmpty()) {
                            stringBuilder2.append("&");
                        }
                        stringBuilder2.append(URLEncoder.encode(entry.getKey(), StandardCharsets.UTF_8));
                        stringBuilder2.append("=");
                        stringBuilder = stringBuilder2.append(URLEncoder.encode(entry.getValue(), StandardCharsets.UTF_8));
                    }
                    iterator2 = iterator;
                    continue;
                }
                break block4;
            }
            stringBuilder = stringBuilder2;
        }
        return stringBuilder.toString();
    }

    static {
        WebUtils$FormBuilder.doVoid_182();
    }

    private static IdentifierException calcclass_151_102(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_194(long l, long l2) {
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
            case 0 -> 4;
            case 1 -> 47;
            case 2 -> 59;
            case 3 -> 61;
            case 4 -> 36;
            case 5 -> 43;
            case 6 -> 18;
            case 7 -> 38;
            case 8 -> 0;
            case 9 -> 51;
            case 10 -> 17;
            case 11 -> 6;
            case 12 -> 28;
            case 13 -> 15;
            case 14 -> 9;
            case 15 -> 50;
            case 16 -> 20;
            case 17 -> 33;
            case 18 -> 30;
            case 19 -> 1;
            case 20 -> 16;
            case 21 -> 42;
            case 22 -> 21;
            case 23 -> 14;
            case 24 -> 34;
            case 25 -> 57;
            case 26 -> 3;
            case 27 -> 13;
            case 28 -> 2;
            case 29 -> 52;
            case 30 -> 62;
            case 31 -> 7;
            case 32 -> 53;
            case 33 -> 37;
            case 34 -> 11;
            case 35 -> 48;
            case 36 -> 5;
            case 37 -> 58;
            case 38 -> 46;
            case 39 -> 26;
            case 40 -> 32;
            case 41 -> 12;
            case 42 -> 27;
            case 43 -> 49;
            case 44 -> 19;
            case 45 -> 60;
            case 46 -> 41;
            case 47 -> 35;
            case 48 -> 44;
            case 49 -> 63;
            case 50 -> 54;
            case 51 -> 45;
            case 52 -> 56;
            case 53 -> 25;
            case 54 -> 22;
            case 55 -> 24;
            case 56 -> 8;
            case 57 -> 40;
            case 58 -> 23;
            case 59 -> 10;
            case 60 -> 55;
            case 61 -> 31;
            case 62 -> 29;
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
        WebUtils$FormBuilder.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_182() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Do\"R#1Zg8\u001d@%^*\u0011]y6W";
        objectArray[1] = "G9\tD\u0006\u007fL6\u0018\u000bgqG=\u001cQ";
        objectArray[2] = "I^,\u001fB!BQ=P?9QV4\u0019.8JS>\u001b\u001e";
        objectArray[3] = "FCbqQ*MLs>,2^Kzw";
        objectArray[4] = "\u0019.sb\bG\u00054q>\u0012S\u00157:/\u0016[\u00132`b\u001bB\u001fra8\u0013^\u0005r]8\u001f_#(} \t";
        objectArray[5] = "BPd\u000fE\\\\X~@'@FZw\n#H[Y_\u000f\u001b";
        objectArray[6] = "a -\n\u0018F\u007f(7EeV\u007f";
        objectArray[7] = "n)9ZHOm'aX\u000e@v;*OHrp)!_\u0007S`\u000b'Z\u0014Ra<<";
        objectArray[8] = "\u001fk_w\n5\u001ce\u0007uL:\u0007yLb\n\u0018\u001dk[eA/";
        objectArray[9] = "K\u000b=BY\u0002W\u0011?\u001eC\u0016G\u0012t\u000fG\u001eA\u0017.BJ\u0007MW/\u0018B\u001bWW5\u000eA\u0012G\r)B{\u001bE\u0000?\u001ef\u0012W\n;\u000bN";
        objectArray[10] = "cB\u0003hW{}J\u0019'0zlQ\u0014}\u0016|";
        objectArray[11] = "R5mi5;N/o5//^,$$+'X)~i&>Ti\u007f3.\"Ni]\"%\u001bI.f4c\bR5g\u00052'Q#o5";
        objectArray[12] = "4\u0011OJ0a4\u0011X\u0016<n.ZX\b<{)+\nQl";
        objectArray[13] = "#Yb6-W?C`j7C/@+{3K)Eq6>R%\u0005c}>V9Y`6<M!Fdv;\f-Yb6\u0016V)FW}9G>Nk{:";
        objectArray[14] = Boolean.TYPE;
        WebUtils$FormBuilder.listOfString[14] = "java/lang/Boolean";
        objectArray[15] = "0+?>BH?>g\n>j\u001f$*0\bC(";
        objectArray[16] = "!\u000fbod-.\u001a:f>7;@\\z>3\u0019\u000be{/0?JVa.:\u001b\u001bvb#0#\u000bf}";
        objectArray[17] = "m,P7\u001d0b9\b>G*wcn\"G.U(W#V-sid9W'W8D:Z-o(T";
        objectArray[18] = "\u0013qLsQ\u0010M*N\u001f\u0006\u0002P\u001f@{\u0014\u0002,xBn\u0019\u001d\\}Q{\fo";
        objectArray[19] = "e\u0016f\r?>1V\"QD\";7$\u0012%83lb\u0001-=l\nb\b$7\\";
        objectArray[20] = "6^c-@Ic\u001d(o|\u0490\r_3}\u001f\u0007k_:t\u00157";
        objectArray[21] = "\u0003j aK/Vv9u;<^h*m`<D\u0014l|\u0002a\u0004e v\u000158";
        objectArray[22] = "vL<\u0004wP4\u0007'\n\u0010<\u00178\u0011[\u0010\\1\u000f\"\t{\u001d!\u0017+";
        objectArray[23] = "\f\u0015o\nM\u0019H\u00077\u0013w\u00052Cc\u0019\u0014\u0019TCj\u0010\u001e)\b\u0010c\u0013GO\b\u0019j\u0019w";
        objectArray[24] = "1M\u001co\b!u\u001aC8t~c\u0003ZWMs\u007f\u0003T'H`j\u0016&";
        objectArray[25] = "QjFR)7\u0004v_FY1\u0017h6\u001628\u001afF\u0013!-\u000f\u0014\u000fD(9\u0018d\nW=,j-]^);\u001a(NK<I";
        objectArray[26] = "UM+LF\u0003\u0001\ro\u0010=\n\u0014OxOQcV^|J\r\u0005VWu@=Z\u0016\tpR]\u000eVM,)";
        objectArray[27] = "bn\u0007S'Y5i\u001d\u0013VRRa\fNiC9:\r\u001dk;b \u0011\u001d.P9!B\u001fV";
        objectArray[28] = "\u001d\u00105\u0017_HJ\u0017/W.@PN+\n.\u0010DF,VH\u0010MO&f";
        objectArray[29] = "-X\u001axl\u00185\u001e\\d\\\u001b)<\u0018a=\u001a(g^r5\u001fw\u0001^{<\u0015G\f[a1\u00168\\\u0000t<|";
        objectArray[30] = "9^\u007fV\u0016Kg\u0005}:AYz-wK.\rm\u001fjH^\b~\n\u007f:";
        objectArray[31] = "\tydqN\u007f]61-+.8|h~H2^|awB\u0002\u0002/ht\u001bd\u0002&a~+";
        objectArray[32] = "hv\u0014u7\u0016,!K\"KO>3h ;SW!D*2T-8Qvz/";
        objectArray[33] = "OY9RHs\u0003S:\u0006tc\u000fTz\u000b\be\t9?\\N:\u000f\u0000{\u000b\u0011ms";
        objectArray[34] = "0v57)x)w#|Gw?~6**\u001ac|8%w|cu1/G'#l5$,f3t<F}s0va }z9|Q";
        objectArray[35] = "!\u0003D(\\*v\u0004^h-\u027d\u0011\u0007@)P8oR\\0D";
        Object[] objectArray2 = objectArray;
        objectArray[36] = ",z\fl'Zx:H0\\[nMWq K\u0015iXn%AopM2m:";
    }

    private static Class calcClass_182(long l, long l2) {
        Class<?> clazz = null;
        int n = WebUtils$FormBuilder.calcInt_194(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            WebUtils$FormBuilder.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_546(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_547(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_548(long l, long l2) {
        int n = WebUtils$FormBuilder.calcInt_194(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = WebUtils$FormBuilder.calcClass_182(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WebUtils$FormBuilder.calcClass_182(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WebUtils$FormBuilder.calcField_546(clazz3, string2, clazz2)) != null) {
                    WebUtils$FormBuilder.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WebUtils$FormBuilder.calcField_547(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WebUtils$FormBuilder.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WebUtils$FormBuilder.calcClass_182(138151662917530L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_546(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_547(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_548(long l, long l2) {
        int n = WebUtils$FormBuilder.calcInt_194(l, l2);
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
                clazz3 = WebUtils$FormBuilder.calcClass_182(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WebUtils$FormBuilder.calcClass_182(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WebUtils$FormBuilder.calcMethod_546(clazz, string, clazz2, n2, classArray2)) != null) {
                        WebUtils$FormBuilder.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WebUtils$FormBuilder.calcClass_182(138151662917530L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WebUtils$FormBuilder.calcMethod_547(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WebUtils$FormBuilder.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WebUtils$FormBuilder.calcClass_182(138151662917530L, 0L);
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

    private static MethodHandle calcMethodHandle_182(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'w' || c == '\u00d1' || c == 'g' || c == '\u00f2') {
                field = WebUtils$FormBuilder.calcField_548(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'w' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'g' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = WebUtils$FormBuilder.calcMethod_548(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_217(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = WebUtils$FormBuilder.calcMethodHandle_182(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_224(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WebUtils$FormBuilder.class, "calcObject_217", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

