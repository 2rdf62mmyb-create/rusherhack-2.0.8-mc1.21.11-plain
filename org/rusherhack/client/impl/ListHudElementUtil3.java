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
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.MutableComponent;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.BRACKETSNORMALMode;
import org.rusherhack.client.impl.FeaturelistHudElement;
import org.rusherhack.client.impl.NORMALMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.Vec3Util2;
import org.rusherhack.local.LocalAccess;

public final class ListHudElementUtil3
extends ListHudElement$ListItem {
    private final IModule iModule;
    public final /* synthetic */ FeaturelistHudElement featurelistHudElement;
    private static final long longValue = VectorUtil.calcUtil3_2(-3244502651777948144L, 2702478147567340112L, MethodHandles.lookup().lookupClass()).calcLong_10(205403136518601L);
    private static final Object[] listOfObject = new Object[50];
    private static final String[] listOfString = new String[50];

    @Override
    public boolean shouldRemove() {
        long l = longValue ^ 0x1EBCCFD09429L;
        boolean bl = FeaturelistHudElement.isEnabled_790();
        ListHudElementUtil3 listHudElementUtil3 = this;
        IModule iModule = listHudElementUtil3.iModule;
        FeaturelistHudElement featurelistHudElement = listHudElementUtil3.featurelistHudElement;
        boolean bl2 = featurelistHudElement.calcBool_39(iModule);
        if (bl) {
            if (!bl2) {
                return (3 & 5) != 0;
            }
            bl2 = false;
        }
        return bl2;
    }

    public ListHudElementUtil3(FeaturelistHudElement featurelistHudElement, ListHudElement listHudElement, IModule object) {
        ListHudElementUtil3 listHudElementUtil3 = object2;
        Object object2 = object;
        object = listHudElementUtil3;
        ((ListHudElementUtil3)object).featurelistHudElement = featurelistHudElement;
        ((ListHudElement$ListItem)object)(((ListHudElementUtil3)object).featurelistHudElement, listHudElement);
        ((ListHudElementUtil3)object).iModule = object2;
    }

    private Component getclass_2561_1() {
        Object object;
        ListHudElementUtil3 listHudElementUtil3;
        block13: {
            block14: {
                block12: {
                    boolean bl;
                    block11: {
                        long l = longValue ^ 0x100B482D2D9L;
                        bl = FeaturelistHudElement.isEnabled_789();
                        listHudElementUtil3 = object2;
                        object = object2 = listHudElementUtil3.iModule.getMetadata();
                        if (bl) break block11;
                        if (((String)object).isEmpty()) break block12;
                        object = listHudElementUtil3.featurelistHudElement.enumSetting_1.getValue();
                    }
                    if (bl) break block13;
                    if (object != BRACKETSNORMALMode.OFF) break block14;
                }
                return Component.method_43473();
            }
            object = listHudElementUtil3.featurelistHudElement.enumSetting.getValue();
        }
        Object object2 = switch (((NORMALMode)((Object)object)).ordinal()) {
            case 1 -> ((String)object2).toLowerCase();
            case 2 -> ((String)object2).toUpperCase();
            default -> object2;
        };
        Style class_25832 = Style.EMPTY.method_10977(ChatFormatting.GRAY);
        Style class_25833 = Style.EMPTY.method_36139(listHudElementUtil3.featurelistHudElement.colorSetting.getValueRGB());
        switch (((BRACKETSNORMALMode)((Object)listHudElementUtil3.featurelistHudElement.enumSetting_1.getValue())).ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 0: {
                MutableComponent class_52502 = Component.method_43470((String)Vec3Util2.calcString_208("\u0015"));
                MutableComponent class_52503 = class_52502.method_10852((Component)Component.method_43470((String)"[").method_27696(class_25832));
                MutableComponent class_52504 = class_52502;
                class_52502.method_10852((Component)Component.method_43470((String)object2).method_27696(class_25833));
                class_52504.method_10852((Component)Component.method_43470((String)"]").method_27696(class_25832));
                return class_52504;
            }
            case 1: {
                return Component.method_43470((String)(" " + (String)object2)).method_27696(class_25833);
            }
            case 2: 
        }
        return Component.method_43473();
    }

    @Override
    public Component getText() {
        ListHudElementUtil3 listHudElementUtil3;
        long l = longValue ^ 0x735A16D133CFL;
        ListHudElementUtil3 listHudElementUtil32 = listHudElementUtil3 = object;
        Object object = listHudElementUtil32.iModule.getName();
        object = switch (((NORMALMode)((Object)listHudElementUtil32.featurelistHudElement.enumSetting.getValue())).ordinal()) {
            case 1 -> ((String)object).toLowerCase();
            case 2 -> ((String)object).toUpperCase();
            default -> object;
        };
        return Component.method_43470((String)object).method_10852(listHudElementUtil3.getclass_2561_1());
    }

    static {
        ListHudElementUtil3.doVoid_784();
    }

    private static MatchException calcMatchException_11(MatchException matchException) {
        return matchException;
    }

    private static int calcInt_953(long l, long l2) {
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
            case 0 -> 39;
            case 1 -> 59;
            case 2 -> 52;
            case 3 -> 23;
            case 4 -> 45;
            case 5 -> 28;
            case 6 -> 51;
            case 7 -> 25;
            case 8 -> 60;
            case 9 -> 8;
            case 10 -> 56;
            case 11 -> 54;
            case 12 -> 35;
            case 13 -> 31;
            case 14 -> 33;
            case 15 -> 27;
            case 16 -> 24;
            case 17 -> 22;
            case 18 -> 1;
            case 19 -> 62;
            case 20 -> 63;
            case 21 -> 38;
            case 22 -> 29;
            case 23 -> 58;
            case 24 -> 7;
            case 25 -> 19;
            case 26 -> 30;
            case 27 -> 5;
            case 28 -> 61;
            case 29 -> 46;
            case 30 -> 13;
            case 31 -> 44;
            case 32 -> 53;
            case 33 -> 48;
            case 34 -> 43;
            case 35 -> 50;
            case 36 -> 47;
            case 37 -> 26;
            case 38 -> 2;
            case 39 -> 36;
            case 40 -> 16;
            case 41 -> 10;
            case 42 -> 17;
            case 43 -> 20;
            case 44 -> 34;
            case 45 -> 4;
            case 46 -> 14;
            case 47 -> 21;
            case 48 -> 3;
            case 49 -> 55;
            case 50 -> 12;
            case 51 -> 18;
            case 52 -> 6;
            case 53 -> 42;
            case 54 -> 0;
            case 55 -> 40;
            case 56 -> 15;
            case 57 -> 37;
            case 58 -> 57;
            case 59 -> 41;
            case 60 -> 32;
            case 61 -> 11;
            case 62 -> 49;
            default -> 9;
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
        ListHudElementUtil3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_784() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "=\u0010XGWS!\nZ\u001bMG1\t\u0011\nIO7\fKGLK\"\u000e\u0011\u0167";
        objectArray[1] = "Sd\u0014N\u0001(O~\u0016\u0012\u001b<_}]\u0003\u001c/Y8\u0000\u0005\u0007)Ux\u0014N63I{ \u0005\u0007)Ux\u0014";
        objectArray[2] = "\u0005\u0006u\u001c*c\u0005\u0006b@&l\u001fMb^&y\u0018<3\u0007\u007f9";
        objectArray[3] = "\u0005rzk\u0012\\\u0005rm7\u001eS\u001f9m)\u001eF\u0018H?wK";
        objectArray[4] = "i7\u00006c\u000eu-\u0002jy\u001ae.I{~\tck\u0014}e\u000fo+\u00006B\u001er1\u000evv";
        objectArray[5] = "T*{\u0007l\u001f_%jH\r\u0011T.n\u0012";
        objectArray[6] = "K(,\u0013<bW2.O&vG1e^\"~A4?\u0013'zT6eO+y@?9\u0013\u056f";
        objectArray[7] = "g/U}\bfl D2u~\u007f'M{";
        objectArray[8] = Boolean.TYPE;
        ListHudElementUtil3.listOfString[8] = "java/lang/Boolean";
        objectArray[9] = "+5B\u0014w{7/@Hmo',\u000bYig!)Q\u0014d~-iV_qz-)B\u0014Fa((Wi`z0.K]";
        objectArray[10] = Integer.TYPE;
        ListHudElementUtil3.listOfString[10] = "java/lang/Integer";
        objectArray[11] = "\u000b'FMbx\u0017=D\u0011xl\u0007>\u000f\u0000|d\u0001;UMq}\r{G\u0006qy\u0011'DM}b\u0000 M\u0006>D):E\u0016|h";
        objectArray[12] = "ea9qo@ea.-cO\u007f*.3cZx[xm7\u0019";
        objectArray[13] = "\u0017_I\"\u0001.\u0017_^~\r!\r\u0014^`\r4\ne\u000f9Zv";
        objectArray[14] = "-\nm'k\u001d1\u0010o{q\t!\u0013$ju\u0001'\u0016~'p\u00052\u0014$\u013b";
        objectArray[15] = "VVJ<y~JLH`cjZO\u0003qgb\\JY<bfIH\u0003\u03a1";
        objectArray[16] = "0>\u0019Z\u0002A;1\b\u0015aL.<\u0007~TN?/\u001bRCC";
        objectArray[17] = "hy\u0010Y>:tc\u0012\u0005$.d`Y\u0014#=b%\u0019\u00188&ab\u0014\u00168&heY\u00035?b%9\u00188&ab\u0014\u00168&he";
        objectArray[18] = "\u00169--l\u0000\n#/qv\u0014\u001a d`r\u001c\u001c%>-w\u0018\t'd\u01fb";
        objectArray[19] = ":bX9\u001bB&xZe\u0001V6{\u0011t\u0006E0>Vy\u001dR'v^t\fD{Yqv\u0004R1";
        objectArray[20] = "V+\u0019S\u00031\u0016j\u001dh\u0413H\u001fg\u0001\n\b0\u0002p\b";
        objectArray[21] = "/~R)q\u001c*\"\u00002\u0010B{eQ2|p/!\u0000j/',}V8rJniQ%\u0010\u001eqzM4+\u001b-(VU";
        objectArray[22] = "DBjrlgN\u00037zQ9\u0013@Pi5+\u0013<2:;fC\u0003s8;2~";
        objectArray[23] = "f\\ln(\u001e9[doR\u01ccZ\u001dvho\u001d \u0010qg( g@)joZjG&-R";
        objectArray[24] = "h@p\u000f/\\(\u0001t4\u024e%gC!KbFe\u0018g_^";
        objectArray[25] = "r\u001f'?\n\u0013#S;/h\u000e!R\u001c;\f\u001c!t\r\u0018h^rU.7\u0010\u0019 \u0016|R";
        objectArray[26] = "H\u0007U2ZA\u0012_W81L\u0015F-5MJ\u0014S\u001411\u001e\u0018\u0005UeK\u0013\u001f\n\u0012X";
        objectArray[27] = "C)Z:\u000bHH/V6e\u001d\u001e0]0\t/Is\u0003f[xJ+^+\u0004COw\f0eH\u0016+P9UC\u0010'\\W";
        objectArray[28] = "79\\\u0014fMwxX/\u00f9469\bE|Vla\nO\u0017\n8<J\u0013t\bcz^/";
        objectArray[29] = "K \\y\t\u001b\t4[dk\u0018\u0010)_x<OIt\u0003\u0014Q\u0012\u0016)Yy\u0013\u0006\u00114";
        objectArray[30] = "J\u0014g5\u0010\u0014\nUc\u000e\u0577mE\u00176q]\u000eGLpea";
        objectArray[31] = "dTQv}x>H\u0013i\u0019v8L\tvuDi\u000bU.!\u0013hPV,$ieWYk\u0019#0W\u0004\u007f)(6[\b\u0011";
        objectArray[32] = "|aTcg0qf[$Z6&\\\u0013&70\nh\u00103Zw!>Vc z&1\u0011^";
        objectArray[33] = "\u001d\u0006j\u000ffY\u0018Z8\u0014\u0007\u0007I\u001di\u0014k5\u001f_0H6b\u001b_r\u001fb\u001a\\\r1M\u0007[C\u0002u\u0012<^\u001fPns";
        objectArray[34] = "\u0011\u001d= v5\b@5!\u0006,\u0002H0wo/x\u001bojj.\u0000\\=)8K";
        objectArray[35] = "\rD\u0015\u0016IN\u0005\u0018P\u0016udd\u0012N@\u0012[\u000fHR\u0002\r?";
        objectArray[36] = "Os6\"\u001b\u0001G/s\"'\u0396&%4%\u001c\u0001_eu!";
        objectArray[37] = "W\u001a-[: \\\u001c!WTu\n\u0003*Q8G^Gz\u000bn\u0010V\u001brQ0{\f\u00070NT \u0002\u0018'Xd+\u0004\u0014+6";
        objectArray[38] = "\u0006\u0004Q:'Y\u000b\u0003^}\u001a_\\ \txwYp\r\u0015j\u001a\u001e[[S:`\u0013\\T\u0014\u0007";
        objectArray[39] = "\u0016/_K\u000f\u0015\u0016p_K\u007fC\u00174|\u0012\u001aAzuZDB\u0011\u0000x]K\u0005,";
        objectArray[40] = "bt\u000f&ztj(J&Fl\u000by[-\u007fn5tLw%\u0005axUq-;lo\u000f+F";
        objectArray[41] = "\u001d+x8\u001f\u001e]j|\u0003\u0101gTg`a\u0014\u001fIpi";
        objectArray[42] = "b=45\u001bB{`<4k{EJXmRP:t&t\u000fX;";
        objectArray[43] = ";\u001e\u0007\u0012\u001d\u00063BB\u0012!\u0227RI\u0005AK\u001c0\u0013]CA";
        objectArray[44] = "$@\u000eH*\u0013)G\u0001\u000f\u0017\bbmT\rk\u0018\u0019\u001e\u000fMhUz\u001cT\u000b|i";
        objectArray[45] = "w\t-\u0013\u0011m,\ts\u0016u{\u001c[tSHjfVs\\\u000fW!\u0006+QH-,\u0001$\u0016u";
        objectArray[46] = "\"DxlA\u000b \u00109i}\u00104\u0010 4\u0014\u0013NC\u007f)\u0011\u00126\u0004-jCw";
        objectArray[47] = "\\\\\u001d|l\u0002Y\u0000Og\rW\u0004V\u001alZ\u0003Y\u0000@8\r\u0000\u0002X\u0002a6\u0005^\n\u0019";
        objectArray[48] = "\u0003]?tcgC\u001c;O\u01a4\u001e\fQ3\"pl]\u001d/2";
        Object[] objectArray2 = objectArray;
        objectArray[49] = "\u0012\u00183\\\u000f3H\u0004qCk=N\u0000k\\\u0007\u000f\u001fG7\u0004PX\u0013\u0019lV\u0005h\u0018\u001f`Zk";
    }

    private static Class calcClass_695(long l, long l2) {
        Class<?> clazz = null;
        int n = ListHudElementUtil3.calcInt_953(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListHudElementUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2085(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2086(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2087(long l, long l2) {
        int n = ListHudElementUtil3.calcInt_953(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElementUtil3.calcClass_695(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElementUtil3.calcClass_695(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElementUtil3.calcField_2085(clazz3, string2, clazz2)) != null) {
                    ListHudElementUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElementUtil3.calcField_2086(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElementUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElementUtil3.calcClass_695(412761782040609L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2085(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2086(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2087(long l, long l2) {
        int n = ListHudElementUtil3.calcInt_953(l, l2);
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
                clazz3 = ListHudElementUtil3.calcClass_695(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElementUtil3.calcClass_695(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElementUtil3.calcMethod_2085(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElementUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElementUtil3.calcClass_695(412761782040609L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElementUtil3.calcMethod_2086(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElementUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElementUtil3.calcClass_695(412761782040609L, 0L);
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

    private static MethodHandle calcMethodHandle_695(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'U' || c == '\u00c4' || c == '\u00ed' || c == '\u00f5') {
                field = ListHudElementUtil3.calcField_2087(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'U' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ed' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListHudElementUtil3.calcMethod_2087(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fa' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_955(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListHudElementUtil3.calcMethodHandle_695(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1083(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElementUtil3.class, "calcObject_955", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

