/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.EntityType;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.MutableComponent;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.setting.EntityTypeListSetting;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class EntityTypeListSetting$3
extends AbstractCommand {
    public final /* synthetic */ EntityTypeListSetting this$0;
    private static final long longValue = VectorUtil.calcUtil3_2(-6361626464170834087L, 7025720474553909800L, MethodHandles.lookup().lookupClass()).calcLong_10(193102220153274L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @CommandExecutor
    private Component getclass_2561() {
        int n;
        long l = longValue ^ 0x182295040D79L;
        EntityTypeListSetting$3 entityTypeListSetting$3 = entityTypeListSetting$32;
        long cfr_ignored_0 = 0x60EE693EDEBA4E6CL ^ l;
        MutableComponent class_52502 = Component.method_43470((String)", ");
        ArrayList arrayList = new ArrayList(entityTypeListSetting$3.this$0.getList());
        arrayList.sort(Comparator.comparing(entityTypeListSetting$3.this$0::getElementDisplayName));
        long cfr_ignored_1 = 0x3C888259CF968471L ^ l;
        Object[] objectArray = new Object[2];
        objectArray[3 & 4] = entityTypeListSetting$3.this$0.getDisplayString();
        objectArray[2 ^ 3] = arrayList.size();
        MutableComponent class_52503 = Component.method_43470((String)String.format("%s {%s}: ", objectArray));
        int n2 = n = 2 & 5;
        while (n2 < arrayList.size()) {
            HoverEvent.class_10613 class_106132;
            EntityTypeListSetting$3 entityTypeListSetting$32 = (EntityType)arrayList.get(n);
            if (n != 0) {
                class_52503.method_10852((Component)class_52502);
            }
            EntityTypeListSetting$3 entityTypeListSetting$33 = entityTypeListSetting$32;
            HoverEvent.class_10613 class_106133 = class_106132 = new HoverEvent.class_10613((Component)Component.method_43470((String)((EntityType)entityTypeListSetting$33).method_5882()));
            Style class_25832 = Style.EMPTY;
            class_106132 = class_25832.method_10949((HoverEvent)class_106133).method_10977(ChatFormatting.GREEN);
            EntityTypeListSetting$3 entityTypeListSetting$34 = entityTypeListSetting$32;
            EntityTypeListSetting entityTypeListSetting = entityTypeListSetting$3.this$0;
            entityTypeListSetting$32 = Component.method_43470((String)entityTypeListSetting.getElementDisplayName((EntityType)entityTypeListSetting$34)).method_27696((Style)class_106132);
            class_52503.method_10852((Component)entityTypeListSetting$32);
            n2 = ++n;
        }
        return class_52503;
    }

    public EntityTypeListSetting$3(EntityTypeListSetting entityTypeListSetting, AbstractCommand abstractCommand, String string, String object) {
        EntityTypeListSetting$3 entityTypeListSetting$3 = object2;
        Object object2 = object;
        object = entityTypeListSetting$3;
        ((EntityTypeListSetting$3)object).this$0 = entityTypeListSetting;
        ((AbstractCommand)object)(abstractCommand, string, (String)object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[43];
        listOfString_2 = new String[43];
        EntityTypeListSetting$3.doVoid_117();
        map = new HashMap(13);
        long l = longValue ^ 0x77D5D9889F5L;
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
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00ba\u0007\u00f6\u0007\u00ac\u001e\u00b7:3'Qf5\u00bd\u00e1\u008a&\u009f\u00b2S\u00ff\u008c\u0087\u00dcm\u008fh&u\u00f5\u00cf\t\u0010\u00f8/VI\u00eeY\u0083zB\u00fch\u00e5\u0086V\u00a8\u00bd";
        int n2 = "\u00ba\u0007\u00f6\u0007\u00ac\u001e\u00b7:3'Qf5\u00bd\u00e1\u008a&\u009f\u00b2S\u00ff\u008c\u0087\u00dcm\u008fh&u\u00f5\u00cf\t\u0010\u00f8/VI\u00eeY\u0083zB\u00fch\u00e5\u0086V\u00a8\u00bd".length();
        int n3 = 32;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = EntityTypeListSetting$3.calcString_68(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                EntityTypeListSetting$3.listOfString[0] = "J\u0089y\u00c9\u00ed\u009b\u00f5sG%\u00ac\u00d1KE\u00d9o";
                EntityTypeListSetting$3.listOfString_2[4] = "java/lang/Integer";
                EntityTypeListSetting$3.listOfString_2[20] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_56(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_68(byte[] byArray) {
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

    private static String calcString_69(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x433A;
        if (listOfString_1[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l2, objectArray);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = listOfString[n2].getBytes("ISO-8859-1");
            EntityTypeListSetting$3.listOfString_1[n2] = EntityTypeListSetting$3.calcString_68(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_141(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityTypeListSetting$3.calcString_69(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_144(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_123(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_2[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 19;
            case 1 -> 34;
            case 2 -> 35;
            case 3 -> 5;
            case 4 -> 59;
            case 5 -> 22;
            case 6 -> 17;
            case 7 -> 36;
            case 8 -> 52;
            case 9 -> 4;
            case 10 -> 13;
            case 11 -> 27;
            case 12 -> 11;
            case 13 -> 39;
            case 14 -> 12;
            case 15 -> 0;
            case 16 -> 23;
            case 17 -> 63;
            case 18 -> 1;
            case 19 -> 45;
            case 20 -> 49;
            case 21 -> 62;
            case 22 -> 28;
            case 23 -> 15;
            case 24 -> 7;
            case 25 -> 40;
            case 26 -> 50;
            case 27 -> 10;
            case 28 -> 2;
            case 29 -> 47;
            case 30 -> 3;
            case 31 -> 14;
            case 32 -> 38;
            case 33 -> 32;
            case 34 -> 48;
            case 35 -> 8;
            case 36 -> 18;
            case 37 -> 46;
            case 38 -> 24;
            case 39 -> 57;
            case 40 -> 31;
            case 41 -> 26;
            case 42 -> 42;
            case 43 -> 54;
            case 44 -> 61;
            case 45 -> 25;
            case 46 -> 29;
            case 47 -> 20;
            case 48 -> 51;
            case 49 -> 37;
            case 50 -> 16;
            case 51 -> 30;
            case 52 -> 56;
            case 53 -> 55;
            case 54 -> 33;
            case 55 -> 21;
            case 56 -> 60;
            case 57 -> 43;
            case 58 -> 58;
            case 59 -> 6;
            case 60 -> 9;
            case 61 -> 44;
            case 62 -> 53;
            default -> 41;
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
        EntityTypeListSetting$3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_117() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001b\u0004k]\u000bU\u001b\u0004|\u0001\u0007Z\u0001O|\u001f\u0007O\u0006>-F^\u000f";
        objectArray[1] = "?\u0006X\u0013+/?\u0006OO' %MOQ'5\"<\u001d\u000fr";
        objectArray[2] = "]?i\u000bwD]?~W{KGt~I{^@\u0005/\u0010,\u0015";
        objectArray[3] = "r8\b\"\u00079y7\u0019m`;l<\u0019&[";
        objectArray[4] = Integer.TYPE;
        EntityTypeListSetting$3.listOfString_2[4] = "java/lang/Integer";
        objectArray[5] = "<5\u0004p\u0003W\"=\u001e?lP$5\u000b]DQ\"";
        objectArray[6] = "5\u000eF\u0015|\u0018>\u0001WZ\u001d\u00165\nS\u0000";
        objectArray[7] = "1.[GNX1.L\u001bBW+eL\u0005BB,\u0014\u001a[\u0016\u0001";
        objectArray[8] = "d8\u0018k 3d8\u000f7,<~s\u000f),)y\u0002^p{k";
        objectArray[9] = "\u00194\u001c@\u0006\u0000\u00194\u000b\u001c\n\u000f\u0003\u007f\u000b\u0002\n\u001a\u0004\u000eY\\RP";
        objectArray[10] = "(h\u0006\r\u001aO#g\u0017BgW0`\u001e\u000b";
        objectArray[11] = "IcB`fxUy@<|lEz\u000b-xdC\u007fQ`u}O?V+`yO\u007fB`QcRxQ7@tVti'gyutQ:}cA5\u0016";
        objectArray[12] = "\ro\b9W\u007f\u0011u\neMk\u0001vAtIc\u0007s\u001b9Dz\u000b3\u001crQ~\u000bs\b9`d\u0016t\u001bnqs\u0012x#~V~1x\u001bcLd\u0005";
        objectArray[13] = "s:9v>\u0019o ;*$\r\u007f#p;#\u001eyf+,%\u0000of\r,>\u0005r/\u000b,%\u0000o";
        objectArray[14] = "E@{#-eYZy\u007f7qIY2n0bO\u001coh+dC\\{#\u0013yYFOh+dC\\{";
        objectArray[15] = "uw3@z`k\u007f)\u000f\u0017zsz B |px";
        objectArray[16] = "2\u0007\u0012l\u0004r2\u0007\u00050\b}(L\u0005.\bh/=WwX";
        objectArray[17] = "\u0001\u0015CIykt5HFh$\u0015;CMl~a";
        objectArray[18] = "2^:;'%,V tJ?5O-(h$7M";
        objectArray[19] = "E\u0002r!\n[[\nhnB[A\u0000p)K@\u0001%q.GZF\fj";
        objectArray[20] = Void.TYPE;
        EntityTypeListSetting$3.listOfString_2[20] = "java/lang/Void";
        objectArray[21] = "~\u0001E\u0013@\u0016b\u001bGOZ\u0002r\u0018\f^^\nt\u001dV\u0013S\u0013x]DXS\u0017d\u0001G\u0013Q\f|\u001eCSVMp\u0001E\u0013b\u000fp\nGO`\u0006w\u0016PX\\\u0000t";
        objectArray[22] = "2Y' {OmB;B%OqI=.\u0017\u001b5\u0018e}@\\2D&#}]}KZ}0_o\u00127\"+C\r";
        objectArray[23] = "qY_\u0007%}.BCe{}2IE\tI)v\u0018\u001eT\u001e)7\u0015\u0012Yu}rGKe!`3K\u0019\b~{/)";
        objectArray[24] = "\u000bz8jKs[/f q|X *=6l1\u007f<aJ?\u0001{10\b\u0002\u000bz8jKs[/f q";
        objectArray[25] = "\u0002y+&3nOys!I>S=J\"\"`\u0005|z&/1GAvb; X1vr8`>";
        objectArray[26] = "\u001a$ss\"\u0012Cspf[HJ6+q7z\u001er{+a-\u001a02j`WG42q[\u0010Ir.odI\u001eq;\u0016";
        objectArray[27] = "Opr$d\u001f\u0016'q1\u001dE\u001fb*&qwH!tp# Mn7#&M\u0012u+A NJ{3~y\u0019InJ";
        objectArray[28] = "0t\n\u0018+Vd>Q\u0011\u0010\u0003cs\r\u001c|13?]A\u0010Ycd\u0002\n \rai\r{";
        objectArray[29] = "ff}Yl';b}BW86`dB;\ng'8\u001ao]dqoJ&m0sbEW`5$a\\h9b't%";
        objectArray[30] = "'\u000b:e_ug\u0003rhojw\u00038%W\u0016'\u0019rqP(/[.g";
        objectArray[31] = "Y~\u0016E\u0017>\u0014~NBmz\u00044\u001azVjT}JJRg\u0005?w";
        objectArray[32] = "|np{/)}!\u007f\u0007 uo5qPw,<i\u001dyqy~0 x>v";
        objectArray[33] = "E\u0017*<Na\nWi! (t\u0015::OuDA87@\u0004KG<>Q4\u001fE11 ";
        objectArray[34] = "\u001b<JP\u001d\u0015\f4\u0005Tl\u0018\u001f*qI\u0017\u000br?GC\u0005M\u0013kSI]w";
        objectArray[35] = "\u0019+\u0017\nV(Y#_\u0007f\")(\u0014\u0003\\u\u00103\r\nYKC8\u000b\\XrX!\u0002Yf";
        objectArray[36] = "\u00125[J:hF7VEK6J\"UL7X\u00125[J:hF7VEK3C`ZB'4@\"@%t5F7A\u0015 7K80";
        objectArray[37] = ";_sJB6<O|K.&7KaOT,6A\u0019JT'h\u0015pBE\").rWD!<UuGK P";
        objectArray[38] = "r`\u0007\u0006+g-{\u001bd~k t\u00163*6v.Bd/z0rA\tpa,";
        objectArray[39] = "r\u0004:E-{e\fuA\\vv\u0012\t\\'a\u007f\u00074f cz\b*=ctp\u00014\r7v}\u000eE";
        objectArray[40] = "`D#\u007fv\u0010-D{x\fT;\u0006>@g^6\u0010.;`N9\u0011B,rDd\u001f~z|H1|";
        objectArray[41] = "\u0010k\u0013\u0010\u0012P\u0018)O\u0006-\u0001Mlo\f@\u000bMv^$L\u0015XtK\u0019k\u0007E}\"VV\tC+\u0012\u0002\u001cRJ\u0010\u001d\u0005F\u0001Q I\u0007K\u000e ";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "\u00077!'F0\u0017f3dxai42r\u0017<Y`0\u007f\u0018MVf4v\t}\u0002d9yx";
    }

    private static Class calcClass_117(long l, long l2) {
        Class<?> clazz = null;
        int n = EntityTypeListSetting$3.calcInt_123(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EntityTypeListSetting$3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_351(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_352(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_353(long l, long l2) {
        int n = EntityTypeListSetting$3.calcInt_123(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityTypeListSetting$3.calcClass_117(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityTypeListSetting$3.calcClass_117(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityTypeListSetting$3.calcField_351(clazz3, string2, clazz2)) != null) {
                    EntityTypeListSetting$3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityTypeListSetting$3.calcField_352(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityTypeListSetting$3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityTypeListSetting$3.calcClass_117(488049106778001L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_351(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_352(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_353(long l, long l2) {
        int n = EntityTypeListSetting$3.calcInt_123(l, l2);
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
                String string2 = listOfString_2[n];
                int n3 = string2.indexOf(8);
                clazz3 = EntityTypeListSetting$3.calcClass_117(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityTypeListSetting$3.calcClass_117(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityTypeListSetting$3.calcMethod_351(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityTypeListSetting$3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityTypeListSetting$3.calcClass_117(488049106778001L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityTypeListSetting$3.calcMethod_352(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityTypeListSetting$3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityTypeListSetting$3.calcClass_117(488049106778001L, 0L);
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

    private static MethodHandle calcMethodHandle_117(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'O' || c == '\u00cb' || c == 'R' || c == 'P') {
                field = EntityTypeListSetting$3.calcField_353(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00cb' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'R' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EntityTypeListSetting$3.calcMethod_353(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_142(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntityTypeListSetting$3.calcMethodHandle_117(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_145(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityTypeListSetting$3.class, "calcObject_141", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(EntityTypeListSetting$3.class, "calcObject_142", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

