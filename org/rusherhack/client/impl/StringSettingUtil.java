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
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.CipherUtil34;
import org.rusherhack.client.impl.ColorUtil;
import org.rusherhack.client.impl.IPanelItemUtil;
import org.rusherhack.client.impl.ListSettingUtil2;
import org.rusherhack.client.impl.TimerUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class StringSettingUtil
extends CipherUtil34<StringSetting> {
    private String string;
    private boolean boolValue;
    private static final long longValue = VectorUtil.calcUtil3_2(-833090894837273532L, -8516682446110108072L, MethodHandles.lookup().lookupClass()).calcLong_10(119496347753938L);
    private static final Object[] listOfObject = new Object[40];
    private static final String[] listOfString = new String[40];

    @Override
    public String getString_2() {
        long l = longValue ^ 0x5CC6B7A21899L;
        boolean bl = ListSettingUtil2.isEnabled_1253();
        StringSettingUtil stringSettingUtil = this;
        if (bl) {
            if (stringSettingUtil.boolValue) {
                return "";
            }
            stringSettingUtil = this;
        }
        return ((StringSetting)stringSettingUtil.setting).getDisplayValue();
    }

    @Override
    public boolean charTyped(char c) {
        long l = longValue ^ 0x59595BC4631L;
        boolean bl = ListSettingUtil2.isEnabled_1253();
        char c2 = c;
        StringSettingUtil stringSettingUtil = this;
        boolean bl2 = stringSettingUtil.boolValue;
        if (bl) {
            if (bl2) {
                stringSettingUtil.string = stringSettingUtil.string + c2;
                return (3 & 5) != 0;
            }
            bl2 = super.charTyped(c2);
        }
        return bl2;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        long l = longValue ^ 0x5DA8DDF56E73L;
        boolean bl = ListSettingUtil2.isEnabled_1252();
        int n4 = n;
        StringSettingUtil stringSettingUtil = this;
        boolean bl2 = stringSettingUtil.boolValue;
        if (!bl) {
            if (bl2) {
                int n5 = n4;
                if (!bl) {
                    switch (n5) {
                        case 256: 
                        case 257: {
                            stringSettingUtil.boolValue = 2 & 5;
                            stringSettingUtil.doVoid_985();
                            return 3 >> 1;
                        }
                        case 259: {
                            boolean bl3 = stringSettingUtil.string.isEmpty();
                            if (!bl) {
                                if (!bl3) {
                                    stringSettingUtil.string = stringSettingUtil.string.substring(3 >> 2, stringSettingUtil.string.length() - (2 ^ 3));
                                }
                                bl3 = true;
                            }
                            return bl3;
                        }
                    }
                    n5 = 1;
                }
                return n5 != 0;
            }
            bl2 = super.keyTyped(n4, n2, n3);
        }
        return bl2;
    }

    public String getString() {
        long l = longValue ^ 0xEB7B375D73BL;
        return this.string;
    }

    @Override
    public boolean isEnabled() {
        return (3 & 4) != 0;
    }

    public StringSettingUtil(PanelBase<?> panelBase, IPanelItemUtil iPanelItemUtil, StringSetting cipherUtil34) {
        long l = longValue ^ 0x42328D2AA3C1L;
        StringSettingUtil stringSettingUtil = cipherUtil342;
        CipherUtil34<Object> cipherUtil342 = cipherUtil34;
        CipherUtil34<Object> cipherUtil343 = cipherUtil34 = stringSettingUtil;
        cipherUtil34(panelBase, iPanelItemUtil, cipherUtil342);
        ((StringSettingUtil)cipherUtil343).boolValue = 3 ^ 3;
        ((StringSettingUtil)cipherUtil343).string = "";
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        long l = longValue ^ 0x393A51C0EC14L;
        StringSettingUtil stringSettingUtil = object2;
        Object object2 = object;
        Object object3 = object = stringSettingUtil;
        ((PanelItemBase)object3).getPanel().getRenderer();
        ((PanelItemBase)object3).getPanel().getFontRenderer();
        ((TimerUtil2)object3).intValue = ((ColorUtil)object3).method(d, d2);
        super.render((RenderContext)object2, d, d2);
    }

    public boolean isEnabled_2051() {
        long l = longValue ^ 0x3B28D2B0E0B6L;
        return this.boolValue;
    }

    private void doVoid_985() {
        long l = longValue ^ 0x4815BD1EDB97L;
        ((StringSetting)this.setting).setValue(this.string);
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        StringSettingUtil stringSettingUtil;
        int n2;
        block10: {
            StringSettingUtil stringSettingUtil2;
            block12: {
                StringSettingUtil stringSettingUtil3;
                block11: {
                    boolean bl;
                    block8: {
                        boolean bl2;
                        block9: {
                            long l = longValue ^ 0x5EE7529C26L;
                            bl2 = ListSettingUtil2.isEnabled_1252();
                            n2 = n;
                            stringSettingUtil2 = this;
                            bl = stringSettingUtil2.calcBool_49(d, d2);
                            if (bl2) break block8;
                            if (!bl) break block9;
                            int n3 = stringSettingUtil2.boolValue;
                            if (!bl2) {
                                n3 = n3 == 0 ? 3 & 5 : 0;
                            }
                            stringSettingUtil2.boolValue = n3;
                            stringSettingUtil = stringSettingUtil2;
                            if (!bl2) {
                                if (stringSettingUtil.boolValue) {
                                    stringSettingUtil2.string = (String)((StringSetting)stringSettingUtil2.setting).getValue();
                                    stringSettingUtil = stringSettingUtil2;
                                } else {
                                    StringSettingUtil stringSettingUtil4 = stringSettingUtil2;
                                    stringSettingUtil = stringSettingUtil4;
                                    stringSettingUtil4.doVoid_985();
                                }
                            }
                            break block10;
                        }
                        stringSettingUtil3 = stringSettingUtil2;
                        if (bl2) break block11;
                        bl = stringSettingUtil3.boolValue;
                    }
                    if (!bl) break block12;
                    stringSettingUtil3 = stringSettingUtil2;
                    stringSettingUtil2.boolValue = 5 >> 3;
                }
                stringSettingUtil3.doVoid_985();
            }
            stringSettingUtil = stringSettingUtil2;
        }
        return super.mouseClicked(d, d2, n2);
    }

    @Override
    public String getString_0() {
        block6: {
            StringSetting stringSetting;
            block5: {
                boolean bl;
                block4: {
                    long l = longValue ^ 0x2E6F5817DA74L;
                    boolean bl2 = ListSettingUtil2.isEnabled_1253();
                    bl = this.boolValue;
                    if (!bl2) break block4;
                    if (bl) {
                        return this.string + "_";
                    }
                    stringSetting = (StringSetting)this.setting;
                    if (!bl2) break block5;
                    bl = stringSetting.isNameVisible();
                }
                if (!bl) break block6;
                stringSetting = (StringSetting)this.setting;
            }
            return stringSetting.getDisplayName();
        }
        return "";
    }

    static {
        StringSettingUtil.doVoid_986();
    }

    private static IdentifierException calcclass_151_469(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1227(long l, long l2) {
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
            case 0 -> 33;
            case 1 -> 0;
            case 2 -> 1;
            case 3 -> 42;
            case 4 -> 56;
            case 5 -> 41;
            case 6 -> 2;
            case 7 -> 37;
            case 8 -> 26;
            case 9 -> 11;
            case 10 -> 10;
            case 11 -> 30;
            case 12 -> 46;
            case 13 -> 4;
            case 14 -> 48;
            case 15 -> 60;
            case 16 -> 9;
            case 17 -> 3;
            case 18 -> 54;
            case 19 -> 29;
            case 20 -> 31;
            case 21 -> 5;
            case 22 -> 20;
            case 23 -> 57;
            case 24 -> 32;
            case 25 -> 21;
            case 26 -> 63;
            case 27 -> 43;
            case 28 -> 6;
            case 29 -> 36;
            case 30 -> 8;
            case 31 -> 52;
            case 32 -> 49;
            case 33 -> 34;
            case 34 -> 58;
            case 35 -> 16;
            case 36 -> 18;
            case 37 -> 15;
            case 38 -> 38;
            case 39 -> 35;
            case 40 -> 14;
            case 41 -> 17;
            case 42 -> 62;
            case 43 -> 23;
            case 44 -> 28;
            case 45 -> 13;
            case 46 -> 12;
            case 47 -> 50;
            case 48 -> 40;
            case 49 -> 7;
            case 50 -> 27;
            case 51 -> 24;
            case 52 -> 39;
            case 53 -> 25;
            case 54 -> 45;
            case 55 -> 55;
            case 56 -> 53;
            case 57 -> 19;
            case 58 -> 44;
            case 59 -> 47;
            case 60 -> 51;
            case 61 -> 59;
            case 62 -> 61;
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
        StringSettingUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_986() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "`\"vr1I|8t.+]l;??/Uj>er*Q\u007f<?\u027f";
        objectArray[1] = Boolean.TYPE;
        StringSettingUtil.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "-y\u0019\u0018%\u001d1c\u001bD?\t!`PU;\u0001'e\n\u0018>\u00052gP\u04d2";
        objectArray[3] = "<f\u0007\u0005Z\u0004<f\u0010YV\u000b&-\u0010GV\u001e!\\B\u001e\u0006";
        objectArray[4] = ";\u0004\u0011}\u000790\u000b\u00002z!#\f\t{";
        objectArray[5] = "\u001d\u0013\rf\u00007\u0001\t\u000f:\u001a#\u0011\nD+\u001e+\u0017\u000f\u001ef\u001b/\u0002\rD\u0549";
        objectArray[6] = "@2\u0011Q$\u0015\\(\u0013\r>\u0001L+X\u001c9\u0012Jn\u0005\u001a\"\u0014F.\u0011Q\u0005\u0005[4\u001f\u00111";
        objectArray[7] = "3BXTdz/XZ\b~n?[\u0011\u0019y}9\u001eL\u001fb{5^XTE{.YQ\u001dEj(DV\u0014q";
        objectArray[8] = Void.TYPE;
        StringSettingUtil.listOfString[8] = "java/lang/Void";
        objectArray[9] = Integer.TYPE;
        StringSettingUtil.listOfString[9] = "java/lang/Integer";
        objectArray[10] = "B\u0006_\u0019=GI\tNV\\IB\u0002J\f";
        objectArray[11] = "))KV\fO53I\n\u0016[%0\u0002\u001b\u0012S#5XV\u0017W67\u0002\u0125";
        objectArray[12] = Double.TYPE;
        StringSettingUtil.listOfString[12] = "java/lang/Double";
        objectArray[13] = "Nga0-,R}cl78B~(}30D{r064Qy(D";
        objectArray[14] = "g\u001735\"t{\r1i8`k\u000ezx<hm\u000b 51qaK!r~qi\u000b1w~Qi\u000b1w\u0019um\b\u0016z#d";
        objectArray[15] = "n\u007fed\bereg8\u0012qbf,)\u0016ydcvd\u001b`h#w#T``cg&T@`cg&8qrh";
        objectArray[16] = ";\fBR4\u001a'\u0016@\u000e.\u000e7\u0015\u000b\u001f*\u00061\u0010QR/\u0002$\u0012\u000b\u025e";
        objectArray[17] = "H\u0003=\u001b\u0016tT\u0019?G\f`D\u001atV\bhB\u001f.\u001b\u0005qN_(P\neB\u0003tS\u000boS_\u0013s\u000boS#?[\u0000dU\u0014(";
        objectArray[18] = "\u000e\u0012\u0013R3?\u0012\b\u0011\u000e)+\u0002\u000bZ\u001f-#\u0004\u000e\u0000R :\bN\u0006\u0019/.\u0004\u0012Z5\u0013/\u000f\u0004\u0011\u000e$8S$";
        objectArray[19] = "\\c(K%\u001f^p9;\u0406aFah[x\u0019]p#;";
        objectArray[20] = "d\u000e@g\u0013\n/\u000bJ,~\u014d]_\u001c1\u0010Mg\u0018^=\u00042";
        objectArray[21] = "\u001fsg5W\u000eVjjw*\u01f4$)3tHF_$7<G";
        objectArray[22] = "@u[}9@\u000bp\u0014=^\u053dq,\u0018}b^\u001a$\u0015d`:An\u00138:QIc\n:^\u0004\u001fg\u001byfS\u0018&\u0001\u0004";
        objectArray[23] = "#_RDhzy\u0010\u000b\u001b\u001av\u007fScJ|tv/RMf(sD\u0004A&\u007f\u0012";
        objectArray[24] = "a}(@i\u001alc3G\u0017\u01ea\u000b\"/Qf\u00183u(\u0010|";
        objectArray[25] = "O4\u0004\u0016\u0004GB0L\u0019>S\u001e!`\u001dZA\u001e]\u0001IAA\u00131\u0002MPQs";
        objectArray[26] = "]\u001bFs\u0016.\u001bXUq-\u033cbWDx\u0011'\t_Ia\u0013CR\u0015O=I(Z\u0018V?->\t]VcU%\u0018\u00166";
        objectArray[27] = "e&s_dgh\";P^s43\u0005\\%d=&8{7y4Or\u0003.d$~uS \u007fY";
        objectArray[28] = "\u0018Er=)\u000fF[$)N\u0012HW\u0003!5\u0005AB>\u001e'\u0019XFO{p\r]V~| \u0003F+";
        objectArray[29] = "n\\k\fp20B=\u0018\u0017!(t?\u0014z\u001e2I7\u001bs-SO=Kw\"+T,\u0000\u0017";
        objectArray[30] = "=-~\u00137\u0018:}p\bJR{yu\u00170H`|\u000eU$Rwn6\u0002#\u0013m\u00130\u00051X{+g\u0002pB\u0006(0\u001b2T7/`\u0015))";
        objectArray[31] = "Lc\b\ng}\u0012}^\u001e\u0000t\u001cqk\u001edr\u001c\r\u000eIpw\f<\t\u0019~lq3\u000e\u001bnpKtL\u0017z\u000f";
        objectArray[32] = "\u0011\u0015\u000f\u001d`;\u0016E\u0001\u0006\u001dnGM\u0010\u0019}\n\u0014E\u0004\u0014`2CBE\u000e\u001d";
        objectArray[33] = "q<\b$nUvl\u0006?\u0013\u00051O\u001d$o\u0015J\u007f\u0013fs\u00062d\u0002-\u0013";
        objectArray[34] = "&iy\u000b\u0004 mls@iq\u001f<rL\u0019%b`lM\u0016\u0018%jcATeytbNi";
        objectArray[35] = "MF\u0018Ag\u0002\u001bJX\u0016\u0006\u0006IT*\u0017`\u0015~E\u0002\u001ck\u0013IRd\u001b:U@S\u001eN<\u0015\u001a(";
        objectArray[36] = "dsF\u0005d42\u007f\u0006R\u00050`a`Yc3`gWN\u00054rpKTfos}\u00054";
        objectArray[37] = ".CtWs),Pe'\u0174W4A4G.//P\u007f'";
        objectArray[38] = "&*\u0011im&m/\u001b\"\u0000\u010e\u001f~H#xc.y\u0018-c";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "r\u0017*\u0016,\u001d9\u0012 ]A\u0485K\u0005&\u0016!G3\u001e7]";
    }

    private static Class calcClass_884(long l, long l2) {
        Class<?> clazz = null;
        int n = StringSettingUtil.calcInt_1227(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringSettingUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2652(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2653(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2654(long l, long l2) {
        int n = StringSettingUtil.calcInt_1227(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringSettingUtil.calcClass_884(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringSettingUtil.calcClass_884(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringSettingUtil.calcField_2652(clazz3, string2, clazz2)) != null) {
                    StringSettingUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringSettingUtil.calcField_2653(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringSettingUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringSettingUtil.calcClass_884(727599252885818L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2652(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2653(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2654(long l, long l2) {
        int n = StringSettingUtil.calcInt_1227(l, l2);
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
                clazz3 = StringSettingUtil.calcClass_884(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringSettingUtil.calcClass_884(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringSettingUtil.calcMethod_2652(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringSettingUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringSettingUtil.calcClass_884(727599252885818L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringSettingUtil.calcMethod_2653(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringSettingUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringSettingUtil.calcClass_884(727599252885818L, 0L);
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

    private static MethodHandle calcMethodHandle_884(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'S' || c == '\u00c2' || c == 'B' || c == 'z') {
                field = StringSettingUtil.calcField_2654(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'S' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'B' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringSettingUtil.calcMethod_2654(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1237(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringSettingUtil.calcMethodHandle_884(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1410(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringSettingUtil.class, "calcObject_1237", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

