/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils.objects;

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
import java.util.function.Consumer;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.IdentifierException;
import net.minecraft.util.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class TextField
implements ITypeable {
    private int intValue;
    private final int intValue_1;
    private Predicate<Character> predicate;
    private boolean boolValue;
    private int intValue_2;
    @Nullable
    private Consumer<String> consumer;
    private String string;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public String getHighlighted() {
        TextField textField;
        long l = longValue ^ 0xDD488F04822L;
        TextField textField2 = textField = this;
        TextField textField3 = textField;
        int n = Math.min(textField2.intValue, textField3.intValue_2);
        int n2 = Math.max(textField2.intValue, textField.intValue_2);
        return textField3.string.substring(n, n2);
    }

    public int getHighlightEndPos() {
        long l = longValue ^ 0x26C3D6D55513L;
        TextField textField = this;
        return Math.max(textField.intValue, textField.intValue_2);
    }

    private void doclass_11908(KeyEvent class_119082, int n) {
        long l = longValue ^ 0x6F9ACCD01305L;
        String string = PlayerInput.getString();
        int n2 = n;
        TextField textField = this;
        if (string == null) {
            if (class_119082.method_74240()) {
                textField.deleteWords(n2);
                return;
            }
            textField.deleteChars(n2);
        }
    }

    public void setCursorPosition(int n) {
        long l = longValue ^ 0x1B24115C6000L;
        int n2 = n;
        TextField textField = this;
        textField.intValue = Mth.method_15340((int)n2, (int)(3 >> 2), (int)textField.string.length());
    }

    /*
     * Unable to fully structure code
     */
    private int calcInt_205(int var1_2, int var2_3, boolean var3_5) {
        block14: {
            var4_6 = TextField.longValue ^ 108251469709376L;
            var0_1 = var2_3;
            var2_4 = this;
            var7_7 = var2_4.string.length();
            var6_8 = PlayerInput.getString();
            var0_1 = Mth.method_15340((int)var0_1, (int)(2 & 5), (int)var7_7);
            v0 = var8_9 = 3 ^ 3;
            block0: while (true) {
                v1 = Math.abs(var1_2);
                block1: while (v0 < v1) {
                    v0 = var1_2;
                    if (var6_8 != null) break block14;
                    if (var6_8 != null) ** GOTO lbl45
                    if (v0 > 0) {
                        block15: {
                            v2 = var0_1;
                            while (v2 < var7_7) {
                                v3 = Character.isWhitespace(var2_4.string.charAt(var0_1));
                                if (var6_8 == null) {
                                    if (var6_8 != null) continue;
                                    if (v3) break;
                                    v2 = ++var0_1;
                                    continue;
                                }
                                break block15;
                            }
                            v3 = var3_5;
                        }
                        while (v3) {
                            v0 = var0_1;
                            if (var6_8 != null) continue block0;
                            v1 = var7_7;
                            if (var6_8 != null) continue block1;
                            if (v0 >= v1) break;
                            v0 = (int)Character.isWhitespace(var2_4.string.charAt(var0_1));
                            if (var6_8 != null) continue block0;
                            if (v0 != 0) {
                                v3 = var3_5;
                                ++var0_1;
                                continue;
                            }
                            break;
                        }
                    } else {
                        v0 = var1_2;
lbl45:
                        // 2 sources

                        if (var6_8 != null) continue block0;
                        if (v0 < 0) {
                            block17: {
                                v4 = var3_5;
                                while (v4) {
                                    v5 = var0_1;
                                    if (var6_8 == null) {
                                        if (var6_8 == null) {
                                            if (v5 <= 0) break;
                                            v4 = Character.isWhitespace(var2_4.string.charAt(var0_1 - (3 >> 1)));
                                        }
                                        if (var6_8 != null) continue;
                                        if (!v4) break;
                                        v4 = var3_5;
                                        --var0_1;
                                        continue;
                                    }
                                    break block17;
                                }
                                v5 = var0_1;
                            }
                            while (v5 > 0) {
                                v0 = (int)Character.isWhitespace(var2_4.string.charAt(var0_1 - (3 & 5)));
                                if (var6_8 != null || var6_8 != null) continue block0;
                                if (v0 == 0) {
                                    v5 = --var0_1;
                                    continue;
                                }
                                break;
                            }
                        }
                    }
                    v0 = ++var8_9;
                    continue block0;
                }
                break;
            }
            v0 = var0_1;
        }
        return v0;
    }

    public void insertText(String object) {
        block2: {
            long l = longValue ^ 0x5F3BF68AAAC4L;
            TextField textField = object2;
            Object object2 = object;
            Object object3 = object = textField;
            Object object4 = object;
            int n = Math.min(((TextField)object4).intValue, ((TextField)object4).intValue_2);
            int n2 = Math.max(((TextField)object3).intValue, ((TextField)object).intValue_2);
            int n3 = ((TextField)object3).intValue_1 - ((TextField)object).string.length() - (n - n2);
            object2 = super.calcString_119((String)object2);
            int n4 = ((String)object2).length();
            String string = PlayerInput.getString();
            if (string == null) {
                if (n3 < n4) {
                    object2 = ((String)object2).substring(3 >> 2, n3);
                    n4 = n3;
                }
                Object object5 = object;
                ((TextField)object).string = new StringBuilder(((TextField)object).string).replace(n, n2, (String)object2).toString();
                ((TextField)object5).setCursorPosition(n + n4);
                ((TextField)object5).setHighlightPos(((TextField)object).intValue);
                super.setString_3(((TextField)object5).string);
            }
            if (Setting.isEnabled_2550()) break block2;
            PlayerInput.setString_2("jeJlu");
        }
    }

    public void deleteWords(int n) {
        block6: {
            TextField textField;
            TextField textField2;
            int n2;
            String string;
            block5: {
                long l = longValue ^ 0x3422A5D26425L;
                string = PlayerInput.getString();
                n2 = n;
                textField = textField2 = this;
                if (string != null) break block5;
                if (textField.string.isEmpty()) break block6;
                textField = textField2;
            }
            TextField textField3 = textField;
            int n3 = textField.intValue_2;
            if (string == null) {
                if (n3 != textField3.intValue) {
                    textField2.insertText("");
                    return;
                }
                TextField textField4 = textField2;
                textField3 = textField4;
                n3 = textField4.getWordPosition(n2) - textField2.intValue;
            }
            textField3.deleteChars(n3);
        }
    }

    public void moveCursor(int n) {
        TextField textField;
        long l = longValue ^ 0x4ABBE2D47BE1L;
        int n2 = n;
        TextField textField2 = textField = this;
        textField2.moveCursorTo(textField2.calcInt_207(n2));
    }

    public void setCharacterFilter(Predicate<Character> object) {
        long l = longValue ^ 0x87303BA2E16L;
        TextField textField = object2;
        Object object2 = object;
        object = textField;
        ((TextField)object).predicate = object2;
    }

    public int getCursorPosition() {
        long l = longValue ^ 0x14791120C6CBL;
        return this.intValue;
    }

    private String calcString_119(@NotNull String object) {
        int n;
        long l = longValue ^ 0x5A6D4580316BL;
        TextField textField = this;
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = ((String)object).toCharArray();
        object = cArray;
        int n2 = cArray.length;
        String string = PlayerInput.getString();
        int n3 = n = 3 & 4;
        while (n3 < n2) {
            Object object2 = object[n];
            n3 = textField.calcBool((char)object2) ? 1 : 0;
            if (string != null) continue;
            if (n3 != 0) {
                stringBuilder.append((char)object2);
            }
            n3 = ++n;
        }
        return stringBuilder.toString();
    }

    @Override
    public boolean charTyped(char c) {
        long l = longValue ^ 0x381B63591756L;
        String string = PlayerInput.getString();
        char c2 = c;
        TextField textField = this;
        boolean bl = textField.calcBool(c2);
        if (string == null) {
            if (bl) {
                textField.insertText(Character.toString(c2));
                return (3 & 5) != 0;
            }
            bl = false;
        }
        return bl;
    }

    private int calcInt_206(int n, int n2) {
        long l = longValue ^ 0x16C19CF81B3DL;
        int n3 = n2;
        TextField textField = this;
        return textField.calcInt_205(n, n3, (3 & 5) != 0);
    }

    private int calcInt_207(int n) {
        TextField textField;
        long l = longValue ^ 0x7119CA497675L;
        int n2 = n;
        TextField textField2 = textField = this;
        return Util.method_27761((String)textField2.string, (int)textField2.intValue, (int)n2);
    }

    public int getWordPosition(int n) {
        TextField textField;
        long l = longValue ^ 0x40B9ED83F12AL;
        int n2 = n;
        TextField textField2 = textField = this;
        return textField2.calcInt_206(n2, textField2.getCursorPosition());
    }

    private boolean calcBool(char c) {
        boolean bl;
        block4: {
            block5: {
                block3: {
                    Predicate<Character> predicate;
                    char c2;
                    String string;
                    block2: {
                        long l = longValue ^ 0x373630C90955L;
                        string = PlayerInput.getString();
                        c2 = c;
                        TextField textField = this;
                        predicate = textField.predicate;
                        if (string != null) break block2;
                        if (predicate == null) break block3;
                        predicate = textField.predicate;
                    }
                    bl = predicate.test(Character.valueOf(c2));
                    if (string != null) break block4;
                    if (!bl) break block5;
                }
                return true;
            }
            bl = false;
        }
        return bl;
    }

    public void moveCursorToEnd() {
        long l = longValue ^ 0x69E709ED34DAL;
        TextField textField = this;
        textField.moveCursorTo(textField.string.length());
    }

    public void setHighlightPos(int n) {
        long l = longValue ^ 0x6A6049887894L;
        TextField textField = this;
        int n2 = textField.string.length();
        textField.intValue_2 = Mth.method_15340((int)n, (int)(3 & 4), (int)n2);
    }

    public void moveCursorToStart() {
        long l = longValue ^ 0x7991F0763750L;
        this.moveCursorTo(3 & 4);
    }

    public void reset() {
        long l = longValue ^ 0x4AB6F41BA44L;
        TextField textField = this;
        this.string = "";
        textField.intValue = 3 ^ 3;
        textField.intValue_2 = 5 >> 3;
    }

    public void deleteChars(int n) {
        block6: {
            int n2;
            int n3;
            TextField textField;
            int n4;
            block7: {
                TextField textField2;
                String string;
                block5: {
                    long l = longValue ^ 0x4ADE753DD73BL;
                    string = PlayerInput.getString();
                    n4 = n;
                    textField2 = textField = this;
                    if (string != null) break block5;
                    if (textField2.string.isEmpty()) break block6;
                    textField2 = textField;
                }
                int n5 = textField2.intValue_2;
                int n6 = textField2.intValue;
                if (string == null) {
                    if (n5 != n6) {
                        textField.insertText("");
                        return;
                    }
                    n5 = n4 = textField.calcInt_207(n4);
                    n6 = textField.intValue;
                }
                n3 = Math.min(n5, n6);
                n4 = Math.max(n4, textField.intValue);
                n2 = n3;
                if (string != null) break block7;
                if (n2 == n4) break block6;
                n2 = n3;
            }
            TextField textField3 = textField;
            textField.string = new StringBuilder(textField.string).delete(n3, n4).toString();
            textField.moveCursorTo(n2);
        }
    }

    public TextField() {
        this(null);
    }

    public TextField(Consumer<String> object) {
        long l = longValue ^ 0x7F11B4A4D8EEL;
        TextField textField = object2;
        Object object2 = object;
        object = textField;
        long cfr_ignored_0 = 0x1373822959635777L ^ l;
        ((TextField)object)((Consumer<String>)object2, 128);
    }

    public void moveCursorTo(int n) {
        TextField textField;
        long l = longValue ^ 0x378EA4A35C96L;
        String string = PlayerInput.getString();
        int n2 = n;
        TextField textField2 = textField = this;
        TextField textField3 = textField2;
        textField2.setCursorPosition(n2);
        if (string == null) {
            if (!textField3.boolValue) {
                TextField textField4 = textField;
                textField4.setHighlightPos(textField4.intValue);
            }
            textField3 = textField;
        }
        textField3.setString_3(textField3.string);
    }

    public String getDisplayText() {
        long l = longValue ^ 0x5A191D308A33L;
        return this.string;
    }

    private void setString_3(String object) {
        block3: {
            Consumer<String> consumer;
            block2: {
                long l = longValue ^ 0xEA265D81D0EL;
                String string = PlayerInput.getString();
                TextField textField = object2;
                Object object2 = object;
                object = textField;
                consumer = ((TextField)object).consumer;
                if (string != null) break block2;
                if (consumer == null) break block3;
                consumer = ((TextField)object).consumer;
            }
            consumer.accept((String)object2);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        long l = longValue ^ 0x60262B103F14L;
        int n4 = n2;
        TextField textField = this;
        KeyEvent class_119082 = new KeyEvent(n, n4, n3);
        String string = PlayerInput.getString();
        KeyEvent class_119083 = class_119082;
        textField.boolValue = class_119083.method_74239();
        int n5 = class_119083.method_74241();
        if (string == null) {
            if (n5 != 0) {
                TextField textField2 = textField;
                textField2.moveCursorToEnd();
                textField2.setHighlightPos(3 & 4);
                return (2 ^ 3) != 0;
            }
            n5 = class_119082.method_74242();
        }
        if (string == null) {
            if (n5 != 0) {
                Minecraft.method_1551().keyboardHandler.method_1455(textField.getHighlighted());
                return 3 >> 1;
            }
            n5 = class_119082.method_74243();
        }
        if (string == null) {
            if (n5 != 0) {
                textField.insertText(Minecraft.method_1551().keyboardHandler.method_1460());
                return 3 >> 1;
            }
            n5 = class_119082.method_74244();
        }
        if (string == null) {
            if (n5 != 0) {
                Minecraft.method_1551().keyboardHandler.method_1455(textField.getHighlighted());
                textField.insertText("");
                return 5 >> 2;
            }
            n5 = n;
        }
        if (string != null) return n5 != 0;
        switch (n5) {
            case 259: {
                KeyEvent class_119084 = class_119082;
                textField.boolValue = 3 & 4;
                textField.doclass_11908(class_119084, -1);
                textField.boolValue = class_119084.method_74239();
                return (3 & 5) != 0;
            }
            case 261: {
                KeyEvent class_119085 = class_119082;
                textField.boolValue = 5 >> 3;
                textField.doclass_11908(class_119085, 4 ^ 5);
                textField.boolValue = class_119085.method_74239();
                return (3 & 5) != 0;
            }
            case 262: {
                int n6 = class_119082.method_74240();
                TextField textField3 = textField;
                if (string == null) {
                    if (n6 != 0) {
                        textField3.moveCursorTo(textField.getWordPosition(2 ^ 3));
                        return true;
                    }
                    n6 = 1;
                }
                textField3.moveCursor(n6);
                return true;
            }
            case 263: {
                int n7 = class_119082.method_74240();
                TextField textField4 = textField;
                if (string == null) {
                    if (n7 != 0) {
                        textField4.moveCursorTo(textField.getWordPosition(-1));
                        return true;
                    }
                    n7 = -1;
                }
                textField4.moveCursor(n7);
                return true;
            }
            case 268: {
                textField.moveCursorToStart();
                return (4 ^ 5) != 0;
            }
            case 269: {
                textField.moveCursorToEnd();
                return (4 ^ 5) != 0;
            }
        }
        return 0 != 0;
    }

    public int getHighlightStartPos() {
        long l = longValue ^ 0x175DD87B453AL;
        TextField textField = this;
        return Math.min(textField.intValue, textField.intValue_2);
    }

    public void setConsumer(Consumer<String> object) {
        long l = longValue ^ 0x2D662ABCC7A2L;
        TextField textField = object2;
        Object object2 = object;
        object = textField;
        ((TextField)object).consumer = object2;
    }

    public TextField(Consumer<String> consumer, int n) {
        TextField textField;
        long l = longValue ^ 0x47CD7840EF3BL;
        int n2 = n;
        TextField textField2 = textField = this;
        textField2.string = "";
        textField2.intValue = 5 >> 3;
        textField2.predicate = c -> {
            long l = longValue ^ 0x3D444FB054CEL;
            String string = PlayerInput.getString();
            int n = c.charValue();
            long cfr_ignored_0 = 0x6BAB1E0794716ED5L ^ l;
            int n2 = 167;
            if (string != null) return n != 0;
            if (n == n2) return 0 != 0;
            n = c.charValue();
            long cfr_ignored_1 = 0x68670CC5104DB65EL ^ l;
            n2 = 32;
            if (string != null) return n != 0;
            if (n < n2) return 0 != 0;
            n = c.charValue();
            long cfr_ignored_2 = 0x270776FE6291912AL ^ l;
            n2 = 127;
            if (string != null) return n != 0;
            if (n == n2) return 0 != 0;
            return (3 & 5) != 0;
        };
        TextField textField3 = textField;
        textField3.consumer = consumer;
        textField3.intValue_1 = n2;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                TextField.longValue = VectorUtil.calcUtil3_2(-3786978354015935753L, 3981196728039226284L, MethodHandles.lookup().lookupClass()).calcLong_10(85737050360185L);
                TextField.listOfObject = new Object[81];
                TextField.listOfString = new String[81];
                TextField.doVoid_193();
                TextField.map = new HashMap<K, V>(13);
                var0 = TextField.longValue ^ 107931474982291L;
                var2_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var8_3 = new long[4];
                var5_4 = 0;
                var6_5 = "b;\u00ce\u001a\u00cd\f\u001dg\u00a6ey\u00e7\u00d9\u00c3\u00e4M";
                var7_6 = "b;\u00ce\u001a\u00cd\f\u001dg\u00a6ey\u00e7\u00d9\u00c3\u00e4M".length();
                var4_7 = 0;
                while (true) {
                    var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                    v3 = var8_3;
                    v4 = var5_4++;
                    v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "\u00ba\u00ae\u00deOS\u00a3\u00c8\u00b0\u0003\u00e9\u00f26n!\u00f2W";
                    var7_6 = "\u00ba\u00ae\u00deOS\u00a3\u00c8\u00b0\u0003\u00e9\u00f26n!\u00f2W".length();
                    var4_7 = 0;
                    while (true) {
                        var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                        v3 = var8_3;
                        v4 = var5_4++;
                        v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    break block9;
                    break;
                }
            }
            var10_9 = v5;
            var12_10 = var2_1.doFinal(new byte[]{(byte)(var10_9 >>> 56), (byte)(var10_9 >>> 48), (byte)(var10_9 >>> 40), (byte)(var10_9 >>> 32), (byte)(var10_9 >>> 24), (byte)(var10_9 >>> 16), (byte)(var10_9 >>> 8), (byte)var10_9});
            v7 = ((long)var12_10[0] & 255L) << 56 | ((long)var12_10[1] & 255L) << 48 | ((long)var12_10[2] & 255L) << 40 | ((long)var12_10[3] & 255L) << 32 | ((long)var12_10[4] & 255L) << 24 | ((long)var12_10[5] & 255L) << 16 | ((long)var12_10[6] & 255L) << 8 | (long)var12_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        TextField.listOfLong = var8_3;
        TextField.listOfInteger = new Integer[4];
        TextField.listOfString[2] = "java/lang/Integer";
        TextField.listOfString[3] = "java/lang/Void";
        TextField.listOfString[5] = "java/lang/Character";
        TextField.listOfString[6] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_110(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_208(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6E8B;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            TextField.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_209(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = TextField.calcInt_208(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_238(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_210(long l, long l2) {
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
            case 0 -> 58;
            case 1 -> 52;
            case 2 -> 4;
            case 3 -> 48;
            case 4 -> 59;
            case 5 -> 24;
            case 6 -> 21;
            case 7 -> 3;
            case 8 -> 43;
            case 9 -> 29;
            case 10 -> 27;
            case 11 -> 8;
            case 12 -> 34;
            case 13 -> 47;
            case 14 -> 37;
            case 15 -> 28;
            case 16 -> 57;
            case 17 -> 19;
            case 18 -> 38;
            case 19 -> 1;
            case 20 -> 30;
            case 21 -> 20;
            case 22 -> 26;
            case 23 -> 63;
            case 24 -> 50;
            case 25 -> 12;
            case 26 -> 56;
            case 27 -> 55;
            case 28 -> 9;
            case 29 -> 10;
            case 30 -> 49;
            case 31 -> 31;
            case 32 -> 44;
            case 33 -> 39;
            case 34 -> 45;
            case 35 -> 60;
            case 36 -> 25;
            case 37 -> 7;
            case 38 -> 61;
            case 39 -> 33;
            case 40 -> 22;
            case 41 -> 54;
            case 42 -> 15;
            case 43 -> 51;
            case 44 -> 35;
            case 45 -> 41;
            case 46 -> 6;
            case 47 -> 18;
            case 48 -> 36;
            case 49 -> 53;
            case 50 -> 2;
            case 51 -> 40;
            case 52 -> 32;
            case 53 -> 17;
            case 54 -> 5;
            case 55 -> 62;
            case 56 -> 46;
            case 57 -> 42;
            case 58 -> 13;
            case 59 -> 11;
            case 60 -> 14;
            case 61 -> 0;
            case 62 -> 23;
            default -> 16;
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
        TextField.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_193() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "I-d\u001ccyU7f@ymE4-Q}eC1w\u001cp|OqvFx`UqlP{iE+p\u001cEi^+E[t`B";
        objectArray[1] = "*\u0014\u001blA\u001d!\u001b\n#<\u00052\u001c\u0003j";
        objectArray[2] = Integer.TYPE;
        TextField.listOfString[2] = "java/lang/Integer";
        objectArray[3] = Void.TYPE;
        TextField.listOfString[3] = "java/lang/Void";
        objectArray[4] = "4o8(5\u00034o/t9\f.$/j9\u0019)U}3i";
        objectArray[5] = Character.TYPE;
        TextField.listOfString[5] = "java/lang/Character";
        objectArray[6] = Boolean.TYPE;
        TextField.listOfString[6] = "java/lang/Boolean";
        objectArray[7] = "\u0014\u001b)p6!\u001f\u00148?K9\f\u00131vZ8\u0017\u0016;tj";
        objectArray[8] = "ji\u0006a\fovs\u0004=\u0016{fpO,\u0012s`u\u0015a\u001fjl5\u0014;\u0017vv5\u000e-\u0014\u007ffo\u0012a.vdb\u0004=7tun\u0015";
        objectArray[9] = "%z";
        objectArray[10] = "JFJ&D\u0000AI[i)\u0004AU]$\u001e\tR";
        objectArray[11] = "s=CP=\u007fm5Y\u001fu\u007fw?AX|d7\fGTwcz=AT";
        objectArray[12] = "h'}%\u0017Xc(ljvVh#h0";
        objectArray[13] = "\u0010\u00114\u001bI-\u001b\u001e%T* \u000e\u0018";
        objectArray[14] = "6=\br4S(5\u0012=|S2?\nzuHr\u001f\u0011}iS19\f";
        objectArray[15] = "<\u001dx0{! \u0007zla50\u00041}f&6Al{} :\u0001x0Z1'\u001bvpn";
        objectArray[16] = "\t\u001fUh\u0003V\t\u001fB4\u000fY\u0013TB*\u000fL\u0014%\u0012s]\r";
        objectArray[17] = "*;g)\to*;pu\u0005`0ppk\u0005u7\u0001\"2R";
        objectArray[18] = "$<Ef4G$<R:8H>wR$8]9\u0006\u0000y`\u001er";
        objectArray[19] = "[\u007f$Hy\u001e[\u007f3\u0014u\u0011A43\nu\u0004FEcV-";
        objectArray[20] = "\u0012\u001d8+e(\u0012\u001d/wi'\bV/ii2\u000f'\u007f48";
        objectArray[21] = "9\u00067$)-z@dC\u000bC=\u001a{).sm\u001b:-Mza\u000fa }*`NeCq&|\u0010m~<%|\u0005\u000bz(3n\u001c;*)rj\u007f";
        objectArray[22] = "x~Kv3:;8\u0018\u0011>T\u007fxN|g%$m\n/Wn:>\u001a!&5/zI\u0011";
        objectArray[23] = "Ink.oS\n(8Ij[\u000fz-5WP\u0004kWp2P\f,/(pFL\u0017m+gQ\u000f,9;y\u0004t";
        objectArray[24] = "X4\n\u001a.{\u0000v\u001cZ\u0015h\u0001d\u001d+i\u0003Xh\u0017\bv3\biV\f\u00158\u00101\u0019Rsa\u00040\u001db";
        objectArray[25] = "LA6\u0017\u007fT\u0014\r!\u001a\u001eO\u001bT'\u0010Y_r\u000b+A`\u0001\u0014R?@d1LA6\u0017\u007fT\u0014\r!\u001a\u001e";
        objectArray[26] = "S\u0017N\nNC\u000bUXJu@\u0017DX\u000e\u000fZ\fA#K\u0010K\u0000M\u0013\u001b\u0011\n\u0004.\u001a\u0017\u0005Q\t\u001eJ\u0016DUj\u0017\u001a\u001f\r\u0000\u0012OX\tM;";
        objectArray[27] = "g;\u0012e\u0003}0 \u001c6\u007f|`8\u001d2\u0013N7{BkF\u00194}\u0010-Dal?\u0006m\u007f h4\u00176Opiu\u0013UF|}.\u001ee\u0016}<*}l\u001aig'M<\u001b(cD";
        objectArray[28] = "D\u0004sra\u0016MD{y\f\u0017EBut`%\u0017\u0002//0r\u0014[m|jOYXmi\f";
        objectArray[29] = "2j\u0010P\u0007\u000bq,C7\u000f\bk~PZ<\u0002u\u007fW7Z\u0000\u007fyO\u0007\n\u0001>},\r\u0001\tch\u0017Y\u0011\u00176\u0013";
        objectArray[30] = "!sF4\u0011\tb5\u0015S\u0010\u0000bg1.\u000f\u001c{p&48\u0001p\n@1\u0019\u000bg1\u0014!\u0007^\u001c";
        objectArray[31] = "Q9X8)q\u0012\u007f\u000b_\"r\u0010\u0000\u00050-{\r/\u0004# sly]25$\u0014!\u001f$u\u001f";
        objectArray[32] = "t\u007f\f#*\u001e79_D\u0146py?\u0000z2\u001f'6N#";
        objectArray[33] = "vM\u0001uXK.\u0001\u0016x9E(U\u0017APJ5Qm$H\u00126\f\u000b}\\\u00132<";
        objectArray[34] = "?\u0004O\u0007\"(2VS\u001f\u001d&oY5Lx3d\\\u0005\u001cyr`?\f\u0010m)m\u000f\\\u0011,-\u000e\u0006P\u0005w >VQDsC";
        objectArray[35] = "\u0019ov}+ Z)%\u001a*)Z{\u0001g55Cl\u0016}\u00142Ml6\u001au,Hz1!!<V/J";
        objectArray[36] = "Wx+k3c\u0014>x\f\u0252\r\u0006;qm:i\u000f{yfW4\u000fq}ogd\u000e0y\fmo\u0006ml79\u007f\u00188\u0017";
        objectArray[37] = "\n%HU<W\u0003>\u001eKM[\u000b!G\\!i_a\u001a\u0006M\u0007_0_\u00005_\u001d&\u001f;w\\\n1\\\u0000#L\u0014d'";
        objectArray[38] = "T;|\u001a;\b]{t\u0011V\tU}z\u001c:;\u0007= Gnl\u0004db\u00140QIgb\u0001V";
        objectArray[39] = "6B\u00107L?8[E2);;_L\"~le\r\u0014NE-5\\Y'L6cB";
        objectArray[40] = "\u0016tQ\u0001+\u0018V2\rXE\u0575+2\rU=\u0013SjOC}(";
        objectArray[41] = "\u001e\u0003`%vD\u0012\u0012w'\u000b\u03e7w^o2dZJ\u0013l2q<";
        objectArray[42] = "jP!S@U)\u0016r4\u0247;nLm^G\u000b>M,Z";
        objectArray[43] = "U$X(,\u0002\\dP#A\u0003Tb^.-1\u0006\"\u0004uzf\u0005{F&'[HxF3A";
        objectArray[44] = "\u00025s/\u0007\f\u000fgo78\u000eYu\td]\u0017Ym94\\V]\u000e08H\rP>`9\t\t3";
        objectArray[45] = ";i>d$<x/m\u0003\u0081R?)o{{*gky;";
        objectArray[46] = "4%Xu\u001dvwc\u000b\u0012\u023d\u001809\u0014x\u001a(`8U|";
        objectArray[47] = "\u0005\u001ex6\u0013\u000bFX+Q\u02f2e\u0001\u00024;\u0014UQ\u0003u?w\\]\u0017.2G\f\\V*Q";
        objectArray[48] = "\u001dx\u000eYVy^>]>\u0132\u0017\u0019dBTQ'Ie\u0003P2.EqX]\u0002~D0\\>\u000brPkQ\u000e[s\u0011o2";
        objectArray[49] = "\u0004)\u0015'\rC\\k\u0003g6GZ[\u00186LrGj\u0011.6\u0005T!\u001b$PTS{\u0017_";
        objectArray[50] = "p\u000143te(C\"sOy$^67/\u001dp])!,- \\h%O";
        objectArray[51] = "^.*\"M\b\u0006l<bv\u0011\u001cZ\"\"\n\u0001g+\"\"\u0019\u0016Zf!\"\fp";
        objectArray[52] = "'>'G>Py7i\u001eBCz|kyrOrz{\u0006 \u0003-g\u0017E'Gxa*\b$Gm\u0007";
        objectArray[53] = "\u0005 cKoS]ltF\u000eJ\\\ns[oPTQ4P2H\u000b7mD3L;h6Lv\rC0tZ66";
        objectArray[54] = "\u001aI@yD\u0015\\\u0007\u0007a)\u000eJ\r\u001cyB\u0019'L\u001d`C\u0017\u0017\u001c\u001c!Gt\u001e\u0010\bzJDN\u0011I~)M\u001e\u0018\u0000+Q\u0015\\\u000e@\u0010\u0014H\u001f\u001c\u0015qR\u0006X\u0004x";
        objectArray[55] = "e\u007f\"\u0010\u0015\u0018&9qw\u001d\u001b<kb\u001a:\u00161|ewH\u0013(l}G\u0018\u0012ih\u001eM\u0013\u001a4}%\u0019\u0003\u0004a\u0006";
        objectArray[56] = "GxYpU\u0001\u0004>\n\u0017^\u0002\u0006J\u0018mJ\b\u0000Y\u0002lP\u0013\u001bf\u0003\u0017\b\n\nk\u0006'X\u000bKoe";
        objectArray[57] = "$ /2DFgf|U\u02a4(\"(/+\u0010N{<./ \u0014|!|3\u001dY\u007f!iU";
        objectArray[58] = "akM4|_l9Q,CQ9 7\u007f&D:3\u0007/'\u0005>P\u000e#3^3`^\"rZPiR6)W`9Sw-4";
        objectArray[59] = "|5\u0003\u001fz|?sPxq\u007f=\u0013X\u0002rJ&7^\u0004\u007fu'L\u0006\u001dnx\"|V\u001c/|AuZ\btqq%[Ip\u0012";
        objectArray[60] = "\u0005\f\u0018L\u000bp\u000b\u0015MIn\u007f\u0004\u0000@R\u0002MPA\u001d\fnv\u0019DYP\u0004x\u0000\u0011\\5";
        objectArray[61] = "fT&E8\f%\u0012u\"'\u000f'fgX'\u0005!u}Y=\u001e:J|\"e\u0007+Gy\u00125\u0006jC\u001a\u0018>\u000e7V!L.\u0010b-";
        objectArray[62] = "@~onM~\u00038<\t\u05a4\u0010Ab+fO-\fa+s";
        objectArray[63] = "\u0014M\fpho\u001dVZn\u0019c\u0015I\u0003yuQA\t]&\u0019?AX\u001b%ag\u0003N[\u001e";
        objectArray[64] = "\nx$qO\u001eI>w\u0016\u017fp^0z{O\u001f\u000b>)l";
        objectArray[65] = "(,N@(\"hj\u0012\u0019F}\u0015j\u0012\u0014>)m2P\u0002~\u0012/1G\u0015=){!Y@F";
        objectArray[66] = "\u000eviQ\u001e\u0001[x:Fz\u0007\f,fD\u0006nW7nA\u0016\u0011\u0005{1\\zT\u0005+gGA\u0000\u001552<";
        objectArray[67] = "9O\u0015\b\u0016\u0004z\tFo\u0017\rz[b\u0012\b\u0011cLu\brSaFC\fB\u0003`\u0007GoH\bhZRT\u001c\u0018v\u000f)";
        objectArray[68] = "Nr\u0018Xp\u001aG2\u0010S\u001d\u001bO4\u001e^q)\u001dtD\u0005'~\u001e-\u0006V{CS.\u0006C\u001d";
        objectArray[69] = "\u000eY\u0001<5?H\u0017F$X2^\u0001T)5^\n\u0000I?;nZ\u0001\b;XgV\u0015S6h7WTWUeb\u000b\fT4#,L\u00149";
        objectArray[70] = "&=\tQ\u000bV/}\u0001ZfW'{\u000fW\neu;U\f_2vb\u0017_\u0000\u000f;a\u0017Jf";
        objectArray[71] = "\u0012QyX\u0006\u000bT\u001f>@k\u0016H6=K\n\f@mx\b\u0006\u0012\u0014\u0015 J\u0010R/";
        objectArray[72] = "\u0007\u000fO\bVf_CX\u00057bB!C\u0003KnB\u0006J\tZ\u0003\u0002\u000f\u001f\u001c\u0007e[\u001b\u001e\u00187?\\\u0006L\u0004\nr_\u0006Yb";
        objectArray[73] = "iU\nz4-*\u0013Y\u001d,Cm\u0015[ek;5WM%Py6@Zfk-&^\u000f\u001d";
        objectArray[74] = "\u0002\u000b)T#E\f\u001b/TS\u0010\u0005\u000e(I?\"QOs\u0012kuQ\u00178D0E\u0001\u0016y@SL\r\u0002\"Mc\u001c\fC&.j\u0010\u0018\u0018+\u001e:\u0011Y\u001cH\u00176\u0005\u0002\u0011xG7D\u0006r";
        objectArray[75] = "1\u0012\u001c\u0004 \"8R\u0014\u000fM#0T\u001a\u0002!\u0011b\u0014@^|FaM\u0002\n+{,N\u0002\u001fM";
        objectArray[76] = "GBF?\u0004.\u0004\u0004\u0015X\u013c@C^\n2\u0003p\u0013_K6";
        objectArray[77] = "?M\f7GN|\u000b_P\u0483 ;\r](\u0018XcOKh#\u0019;YHk[AyO\bP";
        objectArray[78] = "h\u0015qR\u0014;+S\"5\u00152+\u0001\u0006H\n.2\u0016M\f\u0015%?\u000f}\\\u0014d;lwW\u001c9.W#G\u0002lU";
        objectArray[79] = "Q[u\u0017\"]\u0017\u00152\u000fOU\u0014\u001f \u0018#<W\u0016q\u0000\u007fZ\u000e\u0002p\u0004O\u0001P_$\u0013.G\u001e\u0018<~";
        Object[] objectArray2 = objectArray;
        objectArray[80] = "l\u0012~T<V/T-3#U-+#\\8\\0\u0004\"O\u0000_*k{V(R2[+WiVQQ _4Cj\u00050Aa8";
    }

    private static Class calcClass_193(long l, long l2) {
        Class<?> clazz = null;
        int n = TextField.calcInt_210(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            TextField.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_579(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_580(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_581(long l, long l2) {
        int n = TextField.calcInt_210(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = TextField.calcClass_193(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextField.calcClass_193(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextField.calcField_579(clazz3, string2, clazz2)) != null) {
                    TextField.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextField.calcField_580(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextField.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextField.calcClass_193(907366436073305L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_579(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_580(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_581(long l, long l2) {
        int n = TextField.calcInt_210(l, l2);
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
                clazz3 = TextField.calcClass_193(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextField.calcClass_193(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextField.calcMethod_579(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextField.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextField.calcClass_193(907366436073305L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextField.calcMethod_580(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextField.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextField.calcClass_193(907366436073305L, 0L);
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

    private static MethodHandle calcMethodHandle_193(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'x' || c == 'N' || c == '\u00a4' || c == '\u00a5') {
                field = TextField.calcField_581(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'x' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'N' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = TextField.calcMethod_581(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_231(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TextField.calcMethodHandle_193(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_239(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TextField.class, "calcInt_209", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(TextField.class, "calcObject_231", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

