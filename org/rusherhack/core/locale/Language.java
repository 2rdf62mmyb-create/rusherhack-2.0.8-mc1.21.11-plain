/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.locale;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Language
implements INamed {
    private final Locale locale;
    private final HashMap<String, String> hashMap;
    private final String string;
    private String string_1;
    private static String string_2;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public String getName() {
        long l = longValue ^ 0x50C4F0DBC733L;
        return this.string;
    }

    public Language(String string, String string2, Locale object) {
        long l = longValue ^ 0x27811CA93F41L;
        Language language = object2;
        Object object2 = object;
        Object object3 = object = language;
        object();
        Object object4 = object;
        ((Language)object).hashMap = new HashMap();
        ((Language)object).string = string;
        ((Language)object3).string_1 = string2;
        ((Language)object3).locale = object2;
        String string3 = Language.getString();
        if (string3 == null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    public String translate(String object) {
        long l = longValue ^ 0x1F9B0C56A4AAL;
        Language language = object2;
        Object object2 = object;
        object = language;
        return ((Language)object).hashMap.get(object2);
    }

    public Map<String, String> getMap() {
        long l = longValue ^ 0x606E0BB9EF03L;
        return this.hashMap;
    }

    /*
     * Unable to fully structure code
     */
    public boolean equals(Object var1_1) {
        block5: {
            block3: {
                block4: {
                    var2_2 = Language.longValue ^ 2008272751572L;
                    var4_3 = Language.getString();
                    v0 = this;
                    this = var1_1;
                    var1_1 = v0;
                    v1 = this instanceof Language;
                    if (var4_3 == null) break block3;
                    if (!v1) break block4;
                    this = (Language)this;
                    v1 = var1_1.string.equals(this.string);
                    if (var4_3 == null) break block3;
                    if (v1) {
                        v1 = var1_1.locale.equals(this.locale);
                        if (var4_3 != null) {
                            if (v1) {
                                return 5 >> 2;
                            } else {
                                ** GOTO lbl21
                            }
                        } else {
                            ** GOTO lbl20
                        }
                    }
                    break block4;
lbl20:
                    // 2 sources

                    break block3;
                }
                v1 = false;
            }
            if (!Setting.isEnabled_2549()) break block5;
            Language.setString("WtDWBb");
        }
        return v1;
    }

    public Language(String string, String object) {
        Language language = object2;
        Object object2 = object;
        object = language;
        String string2 = string;
        ((Language)object)(string2, (String)object2, Locale.forLanguageTag(string2));
    }

    public void add(String string, String object) {
        long l = longValue ^ 0x1910EFC48372L;
        Language language = object2;
        Object object2 = object;
        object = language;
        ((Language)object).hashMap.put(string, (String)object2);
    }

    public static Language getDefaultLanguage() {
        long l = longValue ^ 0x40BA6E3068FAL;
        return new Language(Locale.getDefault());
    }

    @Override
    public String getDisplayName() {
        long l = longValue ^ 0x2C4AE4C1A173L;
        return this.string_1;
    }

    public int hashCode() {
        long l = longValue ^ 0x67A7A53A78A8L;
        return this.string.hashCode() ^ this.locale.hashCode();
    }

    public Language(String string, Locale object) {
        Language language = object2;
        Object object2 = object;
        object = language;
        ((Language)object)(string, ((Locale)object2).getDisplayLanguage(), (Locale)object2);
    }

    public void setDisplayName(String object) {
        long l = longValue ^ 0x3EEE75B83546L;
        Language language = object2;
        Object object2 = object;
        object = language;
        ((Language)object).string_1 = object2;
    }

    public Language(Locale object) {
        Language language = object2;
        Object object2 = object;
        object = language;
        ((Language)object)(((Locale)object2).toLanguageTag(), ((Locale)object2).getDisplayLanguage(), (Locale)object2);
    }

    public String translate(String string, String object) {
        long l = longValue ^ 0x452ED8627601L;
        Language language = object2;
        Object object2 = object;
        object = language;
        return ((Language)object).hashMap.getOrDefault(string, (String)object2);
    }

    public Locale getLocale() {
        long l = longValue ^ 0x5C9D8967BBDAL;
        return this.locale;
    }

    public static void setString(String string) {
        string_2 = string;
    }

    public static String getString() {
        return string_2;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-4176225930053034308L, 7659273182305997274L, MethodHandles.lookup().lookupClass()).calcLong_10(119220217197076L);
        long l = longValue ^ 0x4B8298E511D7L;
        listOfObject = new Object[27];
        listOfString = new String[27];
        Language.doVoid_1180();
        if (Language.getString() == null) {
            Language.setString("oCDAbc");
        }
    }

    private static IdentifierException calcclass_151_567(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1471(long l, long l2) {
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
            case 0 -> 13;
            case 1 -> 54;
            case 2 -> 49;
            case 3 -> 26;
            case 4 -> 45;
            case 5 -> 19;
            case 6 -> 15;
            case 7 -> 1;
            case 8 -> 25;
            case 9 -> 7;
            case 10 -> 5;
            case 11 -> 12;
            case 12 -> 2;
            case 13 -> 31;
            case 14 -> 42;
            case 15 -> 48;
            case 16 -> 6;
            case 17 -> 52;
            case 18 -> 21;
            case 19 -> 28;
            case 20 -> 41;
            case 21 -> 27;
            case 22 -> 46;
            case 23 -> 10;
            case 24 -> 36;
            case 25 -> 8;
            case 26 -> 11;
            case 27 -> 53;
            case 28 -> 17;
            case 29 -> 35;
            case 30 -> 32;
            case 31 -> 44;
            case 32 -> 24;
            case 33 -> 9;
            case 34 -> 61;
            case 35 -> 60;
            case 36 -> 3;
            case 37 -> 0;
            case 38 -> 20;
            case 39 -> 50;
            case 40 -> 16;
            case 41 -> 4;
            case 42 -> 62;
            case 43 -> 18;
            case 44 -> 57;
            case 45 -> 51;
            case 46 -> 47;
            case 47 -> 23;
            case 48 -> 38;
            case 49 -> 63;
            case 50 -> 59;
            case 51 -> 43;
            case 52 -> 30;
            case 53 -> 55;
            case 54 -> 56;
            case 55 -> 34;
            case 56 -> 29;
            case 57 -> 33;
            case 58 -> 14;
            case 59 -> 58;
            case 60 -> 40;
            case 61 -> 37;
            case 62 -> 39;
            default -> 22;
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
        Language.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1180() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "0`\b|vw,z\n lc<yA1kp:<\u0003=gc3wA\u001eel8g\u000e5a";
        objectArray[1] = "5&\u001e.P\b>)\u000fa-\u0010-.\u0006(";
        objectArray[2] = Void.TYPE;
        Language.listOfString[2] = "java/lang/Void";
        objectArray[3] = "\u0016w?\u0007?C\nm=[%W\u001anvJ\"D\u001c++L9B\u0010k?\u0007\u001eS\rq1G*";
        objectArray[4] = Boolean.TYPE;
        Language.listOfString[4] = "java/lang/Boolean";
        objectArray[5] = "b,/wg[b,8+kTxg85kA\u007f\u0016jl;";
        objectArray[6] = "\u001el<\u0007r\n\u0000d&H\u0010\u0010\u0017l&\u0003";
        objectArray[7] = Integer.TYPE;
        Language.listOfString[7] = "java/lang/Integer";
        objectArray[8] = "c\u0018b~MJ}\u0010x1+^z\u0011Y~\u0013";
        objectArray[9] = ":{7V\\N1t&\u0019=@:\u007f\"C";
        objectArray[10] = "k\"\"\u001a\u001bM<>#K&\u057cQxx\b\u001f\u0013o~8IK}";
        objectArray[11] = "ilP\u0016/\u0012,h\u0010\u0013HB9rk\u0002\u0004@:gQ\u001c4-jvT\u001buNo~A\u0016H\u0013,vOE+\u0016$cBxvU,m\u0011\u001bs]9`,";
        objectArray[12] = "\u0000\u0019qN`a\u0004\u0017 1\u04a0\u001b[X Pyj[\f!M\u0000\"\u0019\u001d+Nr'\u0004\nz1";
        objectArray[13] = "\u001ae>g]\u001a\u001eko\u0018\u0287`A$oyD\u0011Apnd";
        objectArray[14] = "!6\u00145Ym'>\u0004.glp{4$\tj`c\u0004I[2q{F']:a`x";
        objectArray[15] = ".C0L\u000fG*Ma3\u041e=q^v]\b\u00024Z6X";
        objectArray[16] = "4D\n\u0019v\u00030J[f\u007fymIK\rgE&\u0003W\u0014\u0016B$@[\u0017*\tn\\Bf";
        objectArray[17] = "\u0002g\n_~/GcJZ\u0019\u007fRyv\u000fah\\8\u0015\ni}Q\u0005HIas\u0002fMAt~?";
        objectArray[18] = ",\\F\u001d\u001b-(R\u0017b\u0183Ww\u001d\u0017\u0003\u0002&wI\u0016\u001e{";
        objectArray[19] = "N+cst}H#shJs\u001baoD-\u007f\u001f\u001a25$x\u0000!~3*jr";
        objectArray[20] = "[*6\\xo[~7A\u0001s\u001bi4Yz\u001e\\l%^<}Yd0S\u0001%YodS?#\u0019.0=";
        objectArray[21] = "\u0007-1+\u0012g\u0001%!0,dBa43W\t\u0005d%4\u0011j\u0000l09,2\u0000gd9\u00124@&0W";
        objectArray[22] = "Lz\u007fP{\u0015\u001bf~\u0001F\u01c1v %B\u007fKH&e\u0003+%O`eY9WJ}r\bF";
        objectArray[23] = "R\u0016\u001e;g\u007fV\u0018OD\u04aa\u0005\tWO%~t\t\u0003N8";
        objectArray[24] = "\u0018DE\u0010Br\u0018\u0010D\r;cH\u0001N:\\oLz\u0013KUhSA_M[z!";
        objectArray[25] = "\u0002\r7\u000e,3\u0006\u0003fq\u013dI\\Ca\rr'ZKq\u0016";
        Object[] objectArray2 = objectArray;
        objectArray[26] = "<\u0000aB:5y\u0004!G]r|\u001e\u001d\u0012%rb_~\u0017-gob#T%i<\u0001&\\0d\u0001\\eT>7bYmA3\n";
    }

    private static Class calcClass_1061(long l, long l2) {
        Class<?> clazz = null;
        int n = Language.calcInt_1471(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Language.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3183(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3184(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3185(long l, long l2) {
        int n = Language.calcInt_1471(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Language.calcClass_1061(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Language.calcClass_1061(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Language.calcField_3183(clazz3, string2, clazz2)) != null) {
                    Language.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Language.calcField_3184(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Language.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Language.calcClass_1061(681890463552471L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3183(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3184(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3185(long l, long l2) {
        int n = Language.calcInt_1471(l, l2);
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
                clazz3 = Language.calcClass_1061(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Language.calcClass_1061(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Language.calcMethod_3183(clazz, string, clazz2, n2, classArray2)) != null) {
                        Language.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Language.calcClass_1061(681890463552471L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Language.calcMethod_3184(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Language.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Language.calcClass_1061(681890463552471L, 0L);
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

    private static MethodHandle calcMethodHandle_1061(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d4' || c == 'A' || c == '\u00f3' || c == '\u00f9') {
                field = Language.calcField_3185(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'A' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Language.calcMethod_3185(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'm' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1484(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Language.calcMethodHandle_1061(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1690(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Language.class, "calcObject_1484", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

