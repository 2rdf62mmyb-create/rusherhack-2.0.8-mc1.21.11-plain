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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class StringJoinerUtil4
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Exception decompiling
     */
    @Override
    @CommandExecutor
    private String getString() {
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

    public StringJoinerUtil4() {
        long l = longValue ^ 0x3A5D2B8BC483L;
        StringJoinerUtil4 stringJoinerUtil4 = this;
        long cfr_ignored_0 = 0x5DC10ED02F58B1E4L ^ l;
        long cfr_ignored_1 = 0x5BEFDB43FC4E01EDL ^ l;
        super("modules", "Gets a list of modules");
        String[] stringArray = new String[2];
        long cfr_ignored_2 = 0x4A12CEB469F53250L ^ l;
        stringArray[3 & 4] = "modulelist";
        long cfr_ignored_3 = 0x6F21952FE5F099FEL ^ l;
        stringArray[3 >> 1] = "module";
        stringJoinerUtil4.addAliases(stringArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                StringJoinerUtil4.longValue = VectorUtil.calcUtil3_2(6595368370700321505L, -1912978912184120167L, MethodHandles.lookup().lookupClass()).calcLong_10(22419160466643L);
                StringJoinerUtil4.listOfObject = new Object[50];
                StringJoinerUtil4.listOfString_2 = new String[50];
                StringJoinerUtil4.doVoid_927();
                StringJoinerUtil4.map = new HashMap<K, V>(13);
                var0 = StringJoinerUtil4.longValue ^ 69451497052165L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[7];
                var7_4 = 0;
                var6_5 = "\u00cc\u00e0\u00a7L\u00ff\u000f\u00af\u000f\u00ca\u00c5\u00d6\u00a1\u00ff\u008eP\u00eb\u00f1j\u00b59\u00b5\u0089T\u0003)'\u00f6\u00eac\u009c\u00d8YN\u00ce\u00df\u00c9\t\u00fe\u00fd.(=\u0081BJMZ\u008f_)-yR\u0004\u00a6\u0094\u00f6$\u00f0Pu\u0084\u0088\u00e5.\u0001\u0081Z\u0001\u00db\u00cd\u0013\u00da\u0000\n\u00ac\u009dE#\u001bA \u00c6r\u00bd\u001ew\u00df\u00fd_\u000b\u00c3\u00a7\u00de\u00f6\u00b5$\u00f9\u001a\u0081\u001aR\u00f0\u000e-\u0019\u00e4\u0005\u00a6\u0080\u00a8!\u0099e\u0010\u001fP\u00ec\u000bX\u0083X\u00ae\u00b6\u00e0B\u00ffb\u00e7d\u00fe\u0010\u0097\u00e1\u00f5Ri\u00e2^\u00be\u00fdA?\u0014b\u00e2\u0003\u0096";
                var8_6 = "\u00cc\u00e0\u00a7L\u00ff\u000f\u00af\u000f\u00ca\u00c5\u00d6\u00a1\u00ff\u008eP\u00eb\u00f1j\u00b59\u00b5\u0089T\u0003)'\u00f6\u00eac\u009c\u00d8YN\u00ce\u00df\u00c9\t\u00fe\u00fd.(=\u0081BJMZ\u008f_)-yR\u0004\u00a6\u0094\u00f6$\u00f0Pu\u0084\u0088\u00e5.\u0001\u0081Z\u0001\u00db\u00cd\u0013\u00da\u0000\n\u00ac\u009dE#\u001bA \u00c6r\u00bd\u001ew\u00df\u00fd_\u000b\u00c3\u00a7\u00de\u00f6\u00b5$\u00f9\u001a\u0081\u001aR\u00f0\u000e-\u0019\u00e4\u0005\u00a6\u0080\u00a8!\u0099e\u0010\u001fP\u00ec\u000bX\u0083X\u00ae\u00b6\u00e0B\u00ffb\u00e7d\u00fe\u0010\u0097\u00e1\u00f5Ri\u00e2^\u00be\u00fdA?\u0014b\u00e2\u0003\u0096".length();
                var5_7 = 40;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = StringJoinerUtil4.calcString_925(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0015PX\u009f'\u00d7\u0082A-\u00a8Dm\u001d\u00bb\nq\u0010\u008c\u00ba\u00b5\"\u00fc\u000fr\u00b7w\u00c0yY\u0010\u0010{\u00ca";
                    var8_6 = "\u0015PX\u009f'\u00d7\u0082A-\u00a8Dm\u001d\u00bb\nq\u0010\u008c\u00ba\u00b5\"\u00fc\u000fr\u00b7w\u00c0yY\u0010\u0010{\u00ca".length();
                    var5_7 = 16;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = StringJoinerUtil4.calcString_925(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl54:
                // 1 sources

                ** continue;
            }
        }
        StringJoinerUtil4.listOfString = var9_3;
        StringJoinerUtil4.listOfString_1 = new String[7];
        StringJoinerUtil4.listOfString[2] = "\u00a6\u00e9\u00a2\u00ba\u00d6\u00fa\u00a3\u00bf\u00a4\u00b1?L\u00d5\u00bdP\u00b7";
        StringJoinerUtil4.listOfString[3] = "\u00a1\u008a\u0081:zxp\u008b";
        StringJoinerUtil4.listOfString[6] = "\u00ce8Ki\u00af9u\r";
        StringJoinerUtil4.listOfString_2[2] = "java/lang/Void";
        StringJoinerUtil4.listOfString_2[9] = "java/lang/Integer";
        StringJoinerUtil4.listOfString_2[19] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_438(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_925(byte[] byArray) {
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

    private static String calcString_926(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x150A;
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
            StringJoinerUtil4.listOfString_1[n2] = StringJoinerUtil4.calcString_925(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1153(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = StringJoinerUtil4.calcString_926(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1314(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1147(long l, long l2) {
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
            case 0 -> 56;
            case 1 -> 24;
            case 2 -> 22;
            case 3 -> 57;
            case 4 -> 44;
            case 5 -> 17;
            case 6 -> 28;
            case 7 -> 43;
            case 8 -> 23;
            case 9 -> 41;
            case 10 -> 8;
            case 11 -> 26;
            case 12 -> 33;
            case 13 -> 15;
            case 14 -> 27;
            case 15 -> 61;
            case 16 -> 1;
            case 17 -> 49;
            case 18 -> 54;
            case 19 -> 9;
            case 20 -> 31;
            case 21 -> 40;
            case 22 -> 18;
            case 23 -> 20;
            case 24 -> 45;
            case 25 -> 37;
            case 26 -> 35;
            case 27 -> 36;
            case 28 -> 6;
            case 29 -> 25;
            case 30 -> 46;
            case 31 -> 47;
            case 32 -> 53;
            case 33 -> 62;
            case 34 -> 14;
            case 35 -> 2;
            case 36 -> 12;
            case 37 -> 60;
            case 38 -> 42;
            case 39 -> 50;
            case 40 -> 58;
            case 41 -> 48;
            case 42 -> 38;
            case 43 -> 55;
            case 44 -> 63;
            case 45 -> 7;
            case 46 -> 39;
            case 47 -> 16;
            case 48 -> 30;
            case 49 -> 5;
            case 50 -> 4;
            case 51 -> 32;
            case 52 -> 34;
            case 53 -> 52;
            case 54 -> 10;
            case 55 -> 21;
            case 56 -> 3;
            case 57 -> 29;
            case 58 -> 59;
            case 59 -> 13;
            case 60 -> 0;
            case 61 -> 11;
            case 62 -> 19;
            default -> 51;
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
        StringJoinerUtil4.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_927() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "(;GU\r-4!E\t\u00179$\"\u000e\u0018\u0010*\"gC\u0014\u00125&'DU>:4=R\u001a\u001c,\u0004&M\u0016\u001e6#";
        objectArray[1] = "eG\u0018\\($\u0010g\u0013S9km\u007f\u0000T0\"\u0005";
        objectArray[2] = Void.TYPE;
        StringJoinerUtil4.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "\\\u0019r4\u0003T@\u0003ph\u0019@P\u0000;y\u001dHV\u0005a4\u0018LC\u0007;\u00db";
        objectArray[4] = "dt0-gmo{!b\u001au||(+";
        objectArray[5] = "w\u0013ahi\u000bk\tc4s\u001f{\n(%w\u0017}\u000frhr\u0013h\r(\u013a";
        objectArray[6] = "=\u0006_@S`!\u001c]\u001cIt1\u001f\u0016\rM|7\u001aL@@e;Z^\u000b@a'\u0006]@Lz6\u0001T\u000b\u000fX=\u0010M\u0002DV3\u0000]\tNg+";
        objectArray[7] = "\u000fAe?\u007f\\\u0004Ntp\u001eR\u000fEp*";
        objectArray[8] = "_]IPVsTRX\u001f1qAYXT\n";
        objectArray[9] = Integer.TYPE;
        StringJoinerUtil4.listOfString_2[9] = "java/lang/Integer";
        objectArray[10] = "f^}R\u000f\u0005f^j\u000e\u0003\n|\u0015j\u0010\u0003\u001f{d8NV";
        objectArray[11] = "i^\u0006Fg\ruD\u0004\u001a}\u0019eGO\u000by\u0011cB\u0015F|\u0015v@O\u00d2";
        objectArray[12] = "\u00039-?{\u001f\u001f#/ca\u000b\u000f dre\u0003\t%>?`\u0007\u001c'd\u046a";
        objectArray[13] = "XR=9\u000e=XR*e\u00022B\u0019*{\u0002'Ehx\"R";
        objectArray[14] = "k\u001fi\u0018\u0011Kw\u0005kD\u000b_g\u0006 U\u000fWa\u0003z\u0018\nSt\u0001 \u02b7";
        objectArray[15] = "Nq\u0006h\t\u0015Py\u001c'k\tWd";
        objectArray[16] = "\u0003\rOid9\u001d\u0005U&\u00038\f\u001eX|%>";
        objectArray[17] = "T\u0010\u0002\u0010:%H\n\u0000L 1X\tK]'\"^L\fP<5I\u0004\u0004]-#\u0015++_%5_";
        objectArray[18] = "sCOHp\foYM\u0014j\u0018\u007fZ\u0006\u0005n\u0010y_\\Hc\tu\u001fN\u0003c\riCMHo\u0016xDD\u0003,0Q^L\u0013n\u001c";
        objectArray[19] = Boolean.TYPE;
        StringJoinerUtil4.listOfString_2[19] = "java/lang/Boolean";
        objectArray[20] = "\u001avE\u0013\u0013*\u0006lGO\t>\u0016o\f^\r6\u0010jV\u0013\u0000/\u001c*DX\u0000+\u0000vG\u0013\f0\u0011qNXO\u000b\u001acEQ\u0004>\u0017hGp\u000e;\u0000hG";
        objectArray[21] = "P=r8~\u0004L'pdd\u0010\\$;u`\u0018Z!a8\u0453";
        objectArray[22] = "#Q*.q=Vq!!`r7\u007f**d(C";
        objectArray[23] = "=g,LlL#o6\u0003\u0011M%o4J\bV>h?_";
        objectArray[24] = "OO\n[>'D@\u001b\u0014S#D\\/_a>@@\u001f_";
        objectArray[25] = "$OJ\"7A'NJfP\u000fvA\rr\u0017\u001f\u001f\u0018\u0010`:@#\u0019\u000eb*q$OJ\"7A'NJfP";
        objectArray[26] = "\u0014\u0017Enw\u0000L[\u0002n\u001e\u0001@\u0001FqY\u0011)[^$p\u0011\u0017\u0000R{l\u007f\u0014\u0017Enw\u0000L[\u0002n\u001e";
        objectArray[27] = "\u0001&L\u001b,1F:NB\u0015\u020b>`Y\u001b(2\u000ecX\u001blU";
        objectArray[28] = "~\u00100N:{(\u0018sKPxy\u00071pm~k\u001d|Ll`i\rM";
        objectArray[29] = "|#4c\u001b\u0013>:9!t\u04d4F`?#IEvc>#\r\"}1o$\u0013\u0012~0o`t";
        objectArray[30] = "NVfN`BN\u0001i\u0012\u001bF[VmAg@];}Of\u0019M^+G%\u001c'";
        objectArray[31] = "7\u0011wnL7;Rc 6, fhyI+[Ftk\u000e#8HwrNM";
        objectArray[32] = "d\u0012O\u0018B)<IL\u001c|x:\u001b\u0017\u001f+/cILsCrg\u001dML\u001b)d\u0019";
        objectArray[33] = "\b\u0012s1\u001cw^\u001a04vr\u000b\u000eHb\u0006nb\u0019htN|\u0001\u0017km\u000e\u0012";
        objectArray[34] = ",\u001eHz]^rFEw/~T:u\rs5,\u001eHz]^rFEw";
        objectArray[35] = "\u0015s?. &M(<*\u001ewKzg)I \u0012):E!}\u0016|=zy&\u0015x";
        objectArray[36] = "\"p<YN6,d,L..\u0012:bSJ#,1b@WG#7&OJy(75R.";
        objectArray[37] = "\u0019nlF\u0015\u0018\u0005%3*\u0015\n\u0013\u001e1K\u0015\u001d\u0012,U\u0013\u0017]O*>\u0014\u001b\u0001\u001dWlK\u0018\u001e\u0013,,\u0011\u0006^\u007f";
        objectArray[38] = "nUl=uxl\u0011p9\u0019\u04a0\u0007\u0006o3\u007fnb\u00068<#\u0015";
        objectArray[39] = "hn\u0006wlo>n\u001c{Vrn~+r3p\u00039\u0007!kz3:\u0006!/\u001d";
        objectArray[40] = "or vS\u00197)#rmH1{xq:\u001fh($\u001dRBl}\"\"\n\u0019oy";
        objectArray[41] = "L\u0001\r$!\u001eQ\u0000Z2\u001fDZl[6pAL\\<5y^\u0019^_;zGY0";
        objectArray[42] = "XN6d\u0013b\\G44)\u0170c\u0011 d\u0014>S\u0012!dPYX@pcNi[Ap')";
        objectArray[43] = "lkNTo\u0004`(Z\u001a\u0015\u0011m,`Ci\u0013o7Q[\u0015Be \u001aX~\u001c=-\u0017*";
        objectArray[44] = "=\u0011^ \u001b3!\u0000\bc`\u013dP\n^7\u001f3=\b\u001a+\u001b_";
        objectArray[45] = "}T<&pQ%\u000f?\"N\u0000#]d!\u0019Wz\u000f8Mq\n~[>r)Q}_";
        objectArray[46] = "o\u001bXTZ\u0004l\u001aX\u0010=Z3\u000b\u0007\u0000A4o\u001bXTZ\u0004l\u001aX\u0010=Ze\u001b\u000e\u000bS\r?I\u0002i\u0006^nL\u0005Y\u0005_n\bb";
        objectArray[47] = "\u000ehBY1s\u0012y\u0014\u001aJ\u03d7cw\n\u001a3d\u000fk\u001bLp";
        objectArray[48] = "\u0004\u0002\u0012e<\\RAT!RJ\u0007Uo=n@\t\u0000U&i\u0013\u000f9\u0000f/\u001b\u0005FV%i_k";
        Object[] objectArray2 = objectArray;
        objectArray[49] = "`gO\u0015{\u007f8<L\u0011E.>n\u0017\u0012\u0012yg<B~z$chMA\"\u007f`l";
    }

    private static Class calcClass_829(long l, long l2) {
        Class<?> clazz = null;
        int n = StringJoinerUtil4.calcInt_1147(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringJoinerUtil4.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2487(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2488(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2489(long l, long l2) {
        int n = StringJoinerUtil4.calcInt_1147(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = StringJoinerUtil4.calcClass_829(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringJoinerUtil4.calcClass_829(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringJoinerUtil4.calcField_2487(clazz3, string2, clazz2)) != null) {
                    StringJoinerUtil4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringJoinerUtil4.calcField_2488(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringJoinerUtil4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringJoinerUtil4.calcClass_829(558290800767555L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2487(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2488(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2489(long l, long l2) {
        int n = StringJoinerUtil4.calcInt_1147(l, l2);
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
                clazz3 = StringJoinerUtil4.calcClass_829(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringJoinerUtil4.calcClass_829(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringJoinerUtil4.calcMethod_2487(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringJoinerUtil4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringJoinerUtil4.calcClass_829(558290800767555L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringJoinerUtil4.calcMethod_2488(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringJoinerUtil4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringJoinerUtil4.calcClass_829(558290800767555L, 0L);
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

    private static MethodHandle calcMethodHandle_829(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cd' || c == 'u' || c == '\u00e7' || c == '\u00de') {
                field = StringJoinerUtil4.calcField_2489(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'u' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e7' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringJoinerUtil4.calcMethod_2489(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00aa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1154(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringJoinerUtil4.calcMethodHandle_829(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1315(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringJoinerUtil4.class, "calcObject_1153", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(StringJoinerUtil4.class, "calcObject_1154", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

