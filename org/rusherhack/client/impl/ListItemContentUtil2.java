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
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.impl.ListSettingUtil2;
import org.rusherhack.client.impl.ListViewUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.Vec3class_2350sData;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class ListItemContentUtil2
extends ListItemContent {
    public final /* synthetic */ ListSettingUtil2 listSettingUtil2;
    private final ListViewUtil listViewUtil;
    private final T object;
    private static final long longValue = VectorUtil.calcUtil3_2(-2383579758279165932L, 8217145495487829819L, MethodHandles.lookup().lookupClass()).calcLong_10(49991414180795L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public ListItemContentUtil2(ListSettingUtil2 listSettingUtil2, Object object, ListViewUtil windowContent) {
        ListItemContentUtil2 listItemContentUtil2 = windowContent2;
        WindowContent windowContent2 = windowContent;
        WindowContent windowContent3 = windowContent = listItemContentUtil2;
        ((ListItemContentUtil2)windowContent).listSettingUtil2 = listSettingUtil2;
        super(listSettingUtil2, (ListView<?>)windowContent2);
        ((ListItemContentUtil2)windowContent3).object = object;
        ((ListItemContentUtil2)windowContent3).listViewUtil = windowContent2;
    }

    @Override
    public void onDoubleClick() {
        long l = longValue ^ 0x1345B78DD02AL;
        ((ListSetting)this.listSettingUtil2.listSettingUtil3.getSetting()).remove(this.object);
        this.listSettingUtil2.boolValue = 2 ^ 3;
    }

    @Override
    public String getAsString(ListView$Column listView$Column) {
        String string;
        block4: {
            int n;
            long l = longValue ^ 0x484E109B84C6L;
            boolean bl = ListSettingUtil2.isEnabled_1252();
            ListItemContentUtil2 listItemContentUtil2 = this;
            int n2 = n = 3 ^ 3;
            while (n2 < listItemContentUtil2.listViewUtil.listOfString.length) {
                String[] stringArray = listItemContentUtil2.listViewUtil.listOfString[n];
                string = listView$Column.getName();
                if (!bl) {
                    n2 = string.equalsIgnoreCase((String)stringArray) ? 1 : 0;
                    if (bl) continue;
                    if (n2 != 0) {
                        stringArray = ((ListSetting)listItemContentUtil2.listSettingUtil2.listSettingUtil3.getSetting()).getElementAttributes(listItemContentUtil2.object);
                        n2 = stringArray.length;
                        if (bl) continue;
                        if (n2 > n) {
                            return stringArray[n];
                        }
                    }
                    n2 = ++n;
                    continue;
                }
                break block4;
            }
            string = Vec3class_2350sData.calcString_188(ListItemContentUtil2.string);
        }
        return string;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[29];
        listOfString = new String[29];
        ListItemContentUtil2.doVoid_737();
        long l = longValue ^ 0x5C3EE5D8C287L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00cbn\u001c\u00aaD\u00e5\u009e|".getBytes("ISO-8859-1"));
                string = ListItemContentUtil2.calcString_677(byArray3).intern();
                ListItemContentUtil2.listOfString[3] = "java/lang/Boolean";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_343(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_677(byte[] byArray) {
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

    private static int calcInt_889(long l, long l2) {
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
            case 0 -> 57;
            case 1 -> 24;
            case 2 -> 41;
            case 3 -> 4;
            case 4 -> 11;
            case 5 -> 58;
            case 6 -> 17;
            case 7 -> 10;
            case 8 -> 14;
            case 9 -> 61;
            case 10 -> 63;
            case 11 -> 36;
            case 12 -> 48;
            case 13 -> 16;
            case 14 -> 7;
            case 15 -> 27;
            case 16 -> 49;
            case 17 -> 34;
            case 18 -> 5;
            case 19 -> 42;
            case 20 -> 8;
            case 21 -> 60;
            case 22 -> 3;
            case 23 -> 1;
            case 24 -> 20;
            case 25 -> 59;
            case 26 -> 47;
            case 27 -> 23;
            case 28 -> 0;
            case 29 -> 43;
            case 30 -> 29;
            case 31 -> 25;
            case 32 -> 28;
            case 33 -> 40;
            case 34 -> 35;
            case 35 -> 44;
            case 36 -> 51;
            case 37 -> 38;
            case 38 -> 37;
            case 39 -> 26;
            case 40 -> 9;
            case 41 -> 2;
            case 42 -> 50;
            case 43 -> 52;
            case 44 -> 62;
            case 45 -> 39;
            case 46 -> 13;
            case 47 -> 31;
            case 48 -> 32;
            case 49 -> 30;
            case 50 -> 46;
            case 51 -> 53;
            case 52 -> 45;
            case 53 -> 19;
            case 54 -> 22;
            case 55 -> 12;
            case 56 -> 33;
            case 57 -> 18;
            case 58 -> 15;
            case 59 -> 54;
            case 60 -> 6;
            case 61 -> 21;
            case 62 -> 55;
            default -> 56;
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
        ListItemContentUtil2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_737() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "f%\u0018%7Kz?\u001ay-_j<Qh)Wl9\u000b%,Sy;Q\u02be";
        objectArray[1] = "\u000e\\P#?2\u0005SAl^<\u000eXE6";
        objectArray[2] = "5}'ylw)g%%vc9dn4rk?a4ywo*cn\u0274";
        objectArray[3] = Boolean.TYPE;
        ListItemContentUtil2.listOfString[3] = "java/lang/Boolean";
        objectArray[4] = "S\u001a@HiiO\u0000B\u0014s}_\u0003\t\u0005wuY\u0006SHrqL\u0004\t\u0567";
        objectArray[5] = "\":\u001fE\"#> \u001d\u001987.#V\b?$(f\u000b\u000e$\"$&\u001fE\u000339<\u0011\u00057";
        objectArray[6] = "hk\t_F{tq\u000b\u0003\\odr@\u0012[|b7\u001d\u0014@znw\t_xgtm=\u0014@znw\t";
        objectArray[7] = "_h\u0010|<(Cr\u0012 &<SqY1\"4Ut\u0003|'0@vY\u043d";
        objectArray[8] = "5F\u007f6W\n)\\}jM\u001e9_6{I\u0016?Zl6L\u0012*X6j@\u0011>Qj6\u013c";
        objectArray[9] = "e\r}zj\u007fn\u0002l5\u0017g}\u0005e|";
        objectArray[10] = "%~M=l\u001d9dOav\t)g\u0004pr\u0001/b^=w\u0005:`\u0004i";
        objectArray[11] = "\u0018\u0007oi9\u000em'df(A\u0010?wa!\bx";
        objectArray[12] = "\u0005xM/\u001ckpXF \r$\r@U'\u0004me";
        objectArray[13] = "!92XOM!9%\u0004CB;r%\u001aCW<\u0003wC\u0013";
        objectArray[14] = "\r\u0007\u001b<1J\u0011\u001d\u0019`+^\u0001\u001eRq/V\u0007\u001b\b<\"O\u000b[\t{mH\u000b\u001b\u0018}4\u0011\u0014\u001c\u0019ems\u000b\u0006\bD*Z\u0015Q?}/J\u000f\u001b";
        objectArray[15] = "1N\u001e%,N`JA;\u0011\u04c7\f\n\u0006(lD0X\u001a|+\"2H\u0015:w\u001e`TA}\u0011";
        objectArray[16] = "x@L/[g>B\u0014\u0012\u049dY|[I+Q3=K\rl";
        objectArray[17] = "/7\u0010\t\u0000\"c:CQa2~%>W\f8~?\u000fz\u001d!i8\u0019N\u001d0hYJ_\u001c-#aNO\u0006b\u0013i\u0011]_ax?\u0015^\u001a]";
        objectArray[18] = "=x8\u001f/N{z`\"\u0257p?m{R%H;}a\u001d";
        objectArray[19] = "\u0007c2\u001c\u0004XFsv[4\u026c81kK\n\u000eSgoHO";
        objectArray[20] = "%lr/E\u0019cn*\u0012\u01d1''t.,CKny4r";
        objectArray[21] = "Jx\u0006\u0010\u000bZ\u0018dRWm\u000b\ry\u0000\t\u0016'\u001bb\u000e\u0017\u0000-\u001d\u007f\u0004mS\u001a\u001by\u000fQ\u0001\u0006O>iW\t\u0018\t<\u000fV\u001f\u000f\u001d\u0004";
        objectArray[22] = "$y\u007f!: mte\u007f\u0006\u0550\u001d\"ya{t{#ovo";
        objectArray[23] = "G\u0017\\~\u00074MTZqm\u051f|\u0013H,\n>\u0003TV:\u0010F";
        objectArray[24] = "DQZH\u0010`\b\\\t\u0010qe\u0015Z^\f\u001c\u001fASD\u0002A'EC^Mq%\u001cADJ\u0017$\nVPr";
        objectArray[25] = "?o\u0012!q\u0019ymJ\u001c!'5\u007fIzvMesUbK\u0016msJ!!FaoR\u001c";
        objectArray[26] = "-\ru P?d\u0000o~l\u016b\u0014Vs`\u0011krWew\u0005S";
        objectArray[27] = "~'Jbu 7*P<I\u01adG{\u0011.#r )B0w";
        Object[] objectArray2 = objectArray;
        objectArray[28] = "~(6KSu *5\u0016bq\"-\u000f\u001d\u0007sOo5\u001b\u001fxs=)OX\u001e";
    }

    private static Class calcClass_654(long l, long l2) {
        Class<?> clazz = null;
        int n = ListItemContentUtil2.calcInt_889(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListItemContentUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1962(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1963(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1964(long l, long l2) {
        int n = ListItemContentUtil2.calcInt_889(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ListItemContentUtil2.calcClass_654(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListItemContentUtil2.calcClass_654(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListItemContentUtil2.calcField_1962(clazz3, string2, clazz2)) != null) {
                    ListItemContentUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListItemContentUtil2.calcField_1963(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListItemContentUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListItemContentUtil2.calcClass_654(140657628206455L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1962(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1963(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1964(long l, long l2) {
        int n = ListItemContentUtil2.calcInt_889(l, l2);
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
                clazz3 = ListItemContentUtil2.calcClass_654(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListItemContentUtil2.calcClass_654(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListItemContentUtil2.calcMethod_1962(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListItemContentUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListItemContentUtil2.calcClass_654(140657628206455L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListItemContentUtil2.calcMethod_1963(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListItemContentUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListItemContentUtil2.calcClass_654(140657628206455L, 0L);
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

    private static MethodHandle calcMethodHandle_654(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cc' || c == '\u00fa' || c == 'i' || c == '\u00da') {
                field = ListItemContentUtil2.calcField_1964(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fa' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'i' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListItemContentUtil2.calcMethod_1964(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'I' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_890(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListItemContentUtil2.calcMethodHandle_654(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1006(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListItemContentUtil2.class, "calcObject_890", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

