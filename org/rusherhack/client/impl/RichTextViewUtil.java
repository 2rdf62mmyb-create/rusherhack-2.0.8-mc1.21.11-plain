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
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.view.RichTextView;
import org.rusherhack.client.impl.ResizeableWindowUtil2;
import org.rusherhack.client.impl.Timestamps;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.local.LocalAccess;

public final class RichTextViewUtil
extends RichTextView {
    public final /* synthetic */ ResizeableWindowUtil2 resizeableWindowUtil2;
    private static final SimpleDateFormat simpleDateFormat;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public void add(String string, int n) {
        long l = longValue ^ 0x80D823E5B27L;
        int n2 = n;
        RichTextViewUtil richTextViewUtil = this;
        richTextViewUtil.add((Component)Component.method_43470((String)string), n2);
    }

    public RichTextViewUtil(ResizeableWindowUtil2 resizeableWindowUtil2, String string, Window iScrollable) {
        RichTextViewUtil richTextViewUtil = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = richTextViewUtil;
        ((RichTextViewUtil)iScrollable).resizeableWindowUtil2 = resizeableWindowUtil2;
        super(string, (Window)iScrollable2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(7969316233566422501L, 4701141780719142150L, MethodHandles.lookup().lookupClass()).calcLong_10(31282398314669L);
        long l = longValue ^ 0x6C6113ECC20FL;
        listOfObject = new Object[33];
        listOfString_2 = new String[33];
        RichTextViewUtil.doVoid_989();
        map = new HashMap(13);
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00c6\u00a4\u00a3\u00ac\u00e41\u0004\u00f7\u001a\u00bb\u00b8\u00b4\u00ab$\u00e6\u009e8/\u0093\u00efp6\u0006f\u00b7\u0092\u00eb]&?82\u00d2\u00cfo\u00a1\u00da!,\u0012\u00eflT\u0015\u008b`\u00e2\u0089\u0004Z\u0095V\u00b1\f\u00c8\u0092y:%\u0002\rNh\u00fbp\u0017\u0006\u00ef\nL*\u00a6\u00ba \u00fe)\u0080\u00b04\u0012Z7\u00e8\u00e8\u00b5\u0099z\u009f\u00adO\u00a8Rf\u00cd\u000f\u0006Co\u00f7\u0081\u0004\u0093K\u00a3\u0094)";
        int n2 = "\u00c6\u00a4\u00a3\u00ac\u00e41\u0004\u00f7\u001a\u00bb\u00b8\u00b4\u00ab$\u00e6\u009e8/\u0093\u00efp6\u0006f\u00b7\u0092\u00eb]&?82\u00d2\u00cfo\u00a1\u00da!,\u0012\u00eflT\u0015\u008b`\u00e2\u0089\u0004Z\u0095V\u00b1\f\u00c8\u0092y:%\u0002\rNh\u00fbp\u0017\u0006\u00ef\nL*\u00a6\u00ba \u00fe)\u0080\u00b04\u0012Z7\u00e8\u00e8\u00b5\u0099z\u009f\u00adO\u00a8Rf\u00cd\u000f\u0006Co\u00f7\u0081\u0004\u0093K\u00a3\u0094)".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = RichTextViewUtil.calcString_1003(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[3];
                long cfr_ignored_0 = 0x6E03364E92B0497FL ^ l;
                simpleDateFormat = new SimpleDateFormat("HH:mm:ss.SSS");
                RichTextViewUtil.listOfString[0] = "D\u00fc\"W'\u00e7PO";
                RichTextViewUtil.listOfString_2[3] = "java/lang/Boolean";
                RichTextViewUtil.listOfString_2[15] = "java/lang/Integer";
                RichTextViewUtil.listOfString_2[16] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public RichTextViewUtil(ResizeableWindowUtil2 resizeableWindowUtil2, Window iScrollable) {
        RichTextViewUtil richTextViewUtil = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = richTextViewUtil;
        ((RichTextViewUtil)iScrollable).resizeableWindowUtil2 = resizeableWindowUtil2;
        super((Window)iScrollable2);
    }

    @Override
    public void add(Component object, int n) {
        Object object2;
        block8: {
            boolean bl;
            RichTextViewUtil richTextViewUtil;
            block7: {
                long l = longValue ^ 0x739201E4A4CCL;
                boolean bl2 = ResizeableWindowUtil2.isEnabled_1680();
                RichTextViewUtil richTextViewUtil2 = richTextViewUtil;
                richTextViewUtil = object;
                object = richTextViewUtil2;
                bl = ((RichTextViewUtil)object).resizeableWindowUtil2.boolValue;
                if (bl2) {
                    if (bl) {
                        return;
                    }
                    long cfr_ignored_0 = 0x45B0D7FEE11D1425L ^ l;
                    bl = richTextViewUtil.getString().contains("\\u0000");
                }
                if (!bl2) break block7;
                if (bl) {
                    long cfr_ignored_1 = 0x5B2345D09F6A57B1L ^ l;
                    richTextViewUtil = Component.method_43470((String)"<unable to render this string>");
                }
                object2 = object;
                if (!bl2) break block8;
                bl = (Boolean)((RichTextViewUtil)object2).resizeableWindowUtil2.booleanSetting.getValue();
            }
            if (bl) {
                richTextViewUtil = Timestamps.timestamps.getclass_5250().method_10852((Component)richTextViewUtil);
            }
            object2 = object;
        }
        super.add((Component)richTextViewUtil, n);
    }

    private static IdentifierException calcclass_151_470(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1003(byte[] byArray) {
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

    private static String calcString_1004(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5526;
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
            RichTextViewUtil.listOfString_1[n2] = RichTextViewUtil.calcString_1003(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1240(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RichTextViewUtil.calcString_1004(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1413(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1230(long l, long l2) {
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
            case 0 -> 20;
            case 1 -> 28;
            case 2 -> 21;
            case 3 -> 18;
            case 4 -> 59;
            case 5 -> 6;
            case 6 -> 26;
            case 7 -> 34;
            case 8 -> 62;
            case 9 -> 10;
            case 10 -> 60;
            case 11 -> 39;
            case 12 -> 25;
            case 13 -> 58;
            case 14 -> 5;
            case 15 -> 41;
            case 16 -> 51;
            case 17 -> 56;
            case 18 -> 63;
            case 19 -> 14;
            case 20 -> 31;
            case 21 -> 50;
            case 22 -> 30;
            case 23 -> 57;
            case 24 -> 44;
            case 25 -> 53;
            case 26 -> 47;
            case 27 -> 61;
            case 28 -> 15;
            case 29 -> 54;
            case 30 -> 11;
            case 31 -> 29;
            case 32 -> 55;
            case 33 -> 36;
            case 34 -> 22;
            case 35 -> 40;
            case 36 -> 9;
            case 37 -> 2;
            case 38 -> 0;
            case 39 -> 33;
            case 40 -> 13;
            case 41 -> 16;
            case 42 -> 42;
            case 43 -> 37;
            case 44 -> 17;
            case 45 -> 19;
            case 46 -> 43;
            case 47 -> 38;
            case 48 -> 23;
            case 49 -> 49;
            case 50 -> 45;
            case 51 -> 8;
            case 52 -> 32;
            case 53 -> 7;
            case 54 -> 12;
            case 55 -> 1;
            case 56 -> 35;
            case 57 -> 27;
            case 58 -> 46;
            case 59 -> 48;
            case 60 -> 24;
            case 61 -> 4;
            case 62 -> 52;
            default -> 3;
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
        RichTextViewUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_989() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "w,Q(\u001b\u001ak6St\u0001\u000e{5\u0018e\u0005\u0006}0B(\u0000\u0002h2\u0018\u0455";
        objectArray[1] = "\u00110\u000e'[P\u00110\u0019{W_\u000b{\u0019eWJ\f\nO;\u0003\t";
        objectArray[2] = "\u001b\\ yZJ\u0007F\"%@^\u0017Ei4DV\u0011@3yAR\u0004Bi\u0384";
        objectArray[3] = Boolean.TYPE;
        RichTextViewUtil.listOfString_2[3] = "java/lang/Boolean";
        objectArray[4] = "\\{ni,h@al56|Pb'$1oV'z\"*iZgni\rxG}`)9";
        objectArray[5] = "t)\u0004<,x\u007f&\u0015sMvt-\u0011)";
        objectArray[6] = "w7\u0000v *w7\u0017*,%m|\u00174,0j\rFm{r";
        objectArray[7] = "7\u001c\b\t\u001dT+\u0006\nU\u0007@;\u0005AD\u0003H=\u0000\u001b\t\u0006L(\u0002A\u04cf";
        objectArray[8] = "F|T\rJfF|CQFi\\7COF|[F\u0011\u0016\u0016";
        objectArray[9] = "14N69=-.Lj#)=-\u0007{$:;h\\l\"$-hdy? \u000b2@t8";
        objectArray[10] = "kc.w\u0005G`l?8x_sk6q";
        objectArray[11] = "\u0007\u001c%\n[5\u001b\u0006'VA!\u000b\u0005lGF2\r@1A]4\u0001\u0000%\nk/\u0007\u0002'EG\u0013\r\u001a6MG'";
        objectArray[12] = "x\f\\\rD\u001fs\u0003MB(\u001c}\u0001O\r\u0004";
        objectArray[13] = "H/\".M\u007fC 3a {C<\u0007*\u0012fG 7*";
        objectArray[14] = "FN=B3ZZT?\u001e)NJWt\u000f-FLR.B _@\u0012(\t/KLNt(3N^q5\b$";
        objectArray[15] = Integer.TYPE;
        RichTextViewUtil.listOfString_2[15] = "java/lang/Integer";
        objectArray[16] = Void.TYPE;
        RichTextViewUtil.listOfString_2[16] = "java/lang/Void";
        objectArray[17] = "|\u0002%\u001d^<\u007f\u0001*}\u0315S`@&\u000f\u001bcpAq}";
        objectArray[18] = "D:-NA\bC~\u007fS'\u00df}~!\u0014[R\u0017y+\u0017E";
        objectArray[19] = "\\5z\u007f!M\u0004rth\u0018\u0014\f&K1c\u0017\u001b/wu#\u000f\u0001J\"kd\u0005\u0019q%jf\u001d` th)G]293e}";
        objectArray[20] = "6\u0018^_0`q\u000f\f\u0011\u000ei`\r8Hj{`q]\\5ak\u001d]\u001b?}\r";
        objectArray[21] = "\u0006Z\u000fha\b\u0001\u001e]u\u0007\u03c9?\u001e\u00032{RU\u0019\t1eb";
        objectArray[22] = "\u0004RY(x*\u0014S\u000eZfw\u0003NQ6T#G\u001e\u000b`\u0003&\u0004DM??bD\\WZxf\u0010\\MjhgG.";
        objectArray[23] = "qT\u000f/\u0019D)\u0013\u00018 \u0019M\u0016D\"F\u000e/R\u00017XtpQA;Z\u00164\u0014T% ";
        objectArray[24] = "b$7\fd|f!+\\\n,\\y \\7j-'t\u000bu\u0000c)#\r`q=}tO\n";
        objectArray[25] = "_\u0017#+\trXSq6o\u041efYp&Si\u0018\u00079 \r";
        objectArray[26] = "ni zS6*)8`6o?n*fZ]n)v>\u000e\nm}&<\\{3)q~6q.}8z\u0006a/*J";
        objectArray[27] = "\u0011{PDdJ\u0019$\u0000\u0014\u0002\u001fF}U\u0010k\u0013\u007fsU\u0000ou\u001b}\t\u00012\u001f\u001cw\n\u001f\u0002";
        objectArray[28] = "0O\u001d<8\u0018h\b\u0013+\u0001\u04df\f\tR%cNf\u000e\u0016w~";
        objectArray[29] = ")Z\u0003=\u001bhw\u000eT\u007fqrqS\u0013i\u0010\u007fm5^k\u0018toX\u0013|H~\u0016\u000f\b8\r)|\b\u0002;\u0013\u0019";
        objectArray[30] = "5\nHd\b-6\tG\u0004\u007fB5\nHd\b-6\tG";
        objectArray[31] = "\n\b>>%\u0017NH&$@D[\u000f\u000f9:JP\u001cTz/G\u000b\u0019%${\u0010Is";
        Object[] objectArray2 = objectArray;
        objectArray[32] = "t\u000b\u0018c\u001a\u001af@Dc \b\u001d\rN?\u001dNlS\u001ah_$\"]MnJU|\t\u001a, ";
    }

    private static Class calcClass_887(long l, long l2) {
        Class<?> clazz = null;
        int n = RichTextViewUtil.calcInt_1230(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            RichTextViewUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2661(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2662(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2663(long l, long l2) {
        int n = RichTextViewUtil.calcInt_1230(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = RichTextViewUtil.calcClass_887(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RichTextViewUtil.calcClass_887(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RichTextViewUtil.calcField_2661(clazz3, string2, clazz2)) != null) {
                    RichTextViewUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RichTextViewUtil.calcField_2662(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RichTextViewUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RichTextViewUtil.calcClass_887(389601915197248L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2661(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2662(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2663(long l, long l2) {
        int n = RichTextViewUtil.calcInt_1230(l, l2);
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
                clazz3 = RichTextViewUtil.calcClass_887(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RichTextViewUtil.calcClass_887(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RichTextViewUtil.calcMethod_2661(clazz, string, clazz2, n2, classArray2)) != null) {
                        RichTextViewUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RichTextViewUtil.calcClass_887(389601915197248L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RichTextViewUtil.calcMethod_2662(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RichTextViewUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RichTextViewUtil.calcClass_887(389601915197248L, 0L);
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

    private static MethodHandle calcMethodHandle_887(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e0' || c == '\u00c6' || c == 'b' || c == '\u00fe') {
                field = RichTextViewUtil.calcField_2663(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'b' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = RichTextViewUtil.calcMethod_2663(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'j' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1241(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RichTextViewUtil.calcMethodHandle_887(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1414(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RichTextViewUtil.class, "calcObject_1240", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RichTextViewUtil.class, "calcObject_1241", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

