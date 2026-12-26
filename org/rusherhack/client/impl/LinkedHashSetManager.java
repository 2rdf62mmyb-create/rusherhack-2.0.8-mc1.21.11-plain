/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.client.gui.screens.Screen;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.impl.AltManagerWindow;
import org.rusherhack.client.impl.CipherUtil21;
import org.rusherhack.client.impl.ConfigsWindow;
import org.rusherhack.client.impl.ResizeableWindowUtil;
import org.rusherhack.client.impl.ResizeableWindowUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.WaypointsWindow;
import org.rusherhack.client.impl.WindowUtil;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class LinkedHashSetManager
implements IWindowManager,
JsonSerializable {
    private final Set<Window> set;
    private final JsonConfiguration jsonConfiguration;
    private static int intValue;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public LinkedHashSetManager() {
        long l = longValue ^ 0x66F78F2FEDAFL;
        int n = LinkedHashSetManager.getInt_69();
        LinkedHashSetManager linkedHashSetManager = this;
        long cfr_ignored_0 = 0x32CF0B3408FB0B91L ^ l;
        long cfr_ignored_1 = 0x7F8BFCC4F8942017L ^ l;
        this.jsonConfiguration = JsonConfiguration.createConfiguration(InputBuilder.calcString_104("^]GPFCZ"), "layout");
        linkedHashSetManager.set = Collections.synchronizedSet(new LinkedHashSet());
        LinkedHashSetManager linkedHashSetManager2 = this;
        this.setWindow(new ResizeableWindowUtil2());
        LinkedHashSetManager linkedHashSetManager3 = this;
        linkedHashSetManager.setWindow(new AltManagerWindow());
        LinkedHashSetManager linkedHashSetManager4 = this;
        linkedHashSetManager.setWindow(new WaypointsWindow());
        LinkedHashSetManager linkedHashSetManager5 = this;
        linkedHashSetManager.setWindow(new ResizeableWindowUtil());
        LinkedHashSetManager linkedHashSetManager6 = this;
        linkedHashSetManager.setWindow(new ConfigsWindow());
        int n2 = n;
        LinkedHashSetManager linkedHashSetManager7 = this;
        JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().registerConfig(linkedHashSetManager7.jsonConfiguration, this);
        if (n2 == 0) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    @Override
    public Optional<Window> getFeature(String string) {
        long l = longValue ^ 0x71D30DA32E1DL;
        LinkedHashSetManager linkedHashSetManager = this;
        Iterator<Window> iterator = linkedHashSetManager.set.iterator();
        int n = LinkedHashSetManager.getInt_69();
        block0: while (true) {
            boolean bl = iterator.hasNext();
            block1: while (bl) {
                Window window = iterator.next();
                String[] stringArray = window.getAliases();
                int n2 = stringArray.length;
                int n3 = 3 ^ 3;
                block2: while (true) {
                    int n4;
                    int n5 = n4 = n3;
                    while (true) {
                        if (n5 >= n2) continue block0;
                        n3 = stringArray[n4].equalsIgnoreCase(string) ? 1 : 0;
                        if (n == 0) continue block2;
                        if (n == 0) continue block1;
                        if (n == 0) continue;
                        if (n3 != 0) {
                            return Optional.of(window);
                        }
                        n5 = ++n4;
                    }
                    break;
                }
            }
            break;
        }
        return Optional.empty();
    }

    @Override
    public void popupWindow(Window jsonSerializable) {
        long l = longValue ^ 0x1761581CEA39L;
        int n = LinkedHashSetManager.getInt_70();
        LinkedHashSetManager linkedHashSetManager = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = linkedHashSetManager;
        if (n == 0) {
            if (!(Globals.Minecraft.screen instanceof CipherUtil21)) {
                Globals.Minecraft.method_1507((Screen)new WindowUtil((Window)jsonSerializable2, Globals.Minecraft.screen));
            }
            ((LinkedHashSetManager)jsonSerializable).moveToTop((Window)jsonSerializable2);
        }
    }

    public boolean calcBool_70(JsonElement object) {
        long l = longValue ^ 0x2B0639945E1EL;
        int n = LinkedHashSetManager.getInt_70();
        LinkedHashSetManager linkedHashSetManager = object2;
        Object object2 = object;
        object = linkedHashSetManager;
        boolean bl = object2.isJsonArray();
        if (n == 0) {
            if (bl) {
                boolean bl2;
                block8: {
                    object2 = object2.getAsJsonArray().iterator();
                    block0: while (true) {
                        Object object3 = object2;
                        while (object3.hasNext()) {
                            JsonElement jsonElement;
                            JsonElement jsonElement2 = (JsonElement)object2.next();
                            if (n == 0) {
                                bl2 = jsonElement2.isJsonObject();
                                if (n != 0) break block8;
                                if (!bl2) {
                                    object3 = object2;
                                    continue;
                                }
                                jsonElement2 = jsonElement;
                            }
                            jsonElement = jsonElement2.getAsJsonObject();
                            long cfr_ignored_0 = 0x776555709CC34409L ^ l;
                            Object object4 = jsonElement.get("name").getAsString();
                            object4 = ((LinkedHashSetManager)object).getFeature((String)object4);
                            boolean bl3 = ((Optional)object4).isPresent();
                            if (n == 0) {
                                if (!bl3) continue block0;
                                bl3 = ((Window)((Optional)object4).get()).deserialize(jsonElement);
                            }
                            if (n != 0) break block0;
                            continue block0;
                        }
                        break;
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public WindowHandlerBase getWindowHandler() {
        long l = longValue ^ 0x1FBDC9F4ABEBL;
        return JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getWindowHandler();
    }

    public void setWindow(Window jsonSerializable) {
        long l = longValue ^ 0x30106357D4E1L;
        LinkedHashSetManager linkedHashSetManager = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = linkedHashSetManager;
        ((LinkedHashSetManager)jsonSerializable).set.add((Window)jsonSerializable2);
        JsonConfigurationUtil.jsonConfigurationUtil.getIFeatureConfigurableUtil().register((IReferenceable)((Object)jsonSerializable2));
    }

    @Override
    public void moveToTop(Window jsonSerializable) {
        block6: {
            long l = longValue ^ 0x46CC9BC0102BL;
            int n = LinkedHashSetManager.getInt_69();
            LinkedHashSetManager linkedHashSetManager = jsonSerializable2;
            JsonSerializable jsonSerializable2 = jsonSerializable;
            jsonSerializable = linkedHashSetManager;
            if (n != 0) {
                JsonSerializable jsonSerializable3;
                if (Globals.Minecraft.screen instanceof CipherUtil21) {
                    ((LinkedHashSetManager)jsonSerializable).set.remove(jsonSerializable2);
                    ((LinkedHashSetManager)jsonSerializable).set.add((Window)jsonSerializable2);
                    Iterator<Window> iterator = ((LinkedHashSetManager)jsonSerializable).set.iterator();
                    while (iterator.hasNext()) {
                        jsonSerializable3 = iterator.next();
                        if (n != 0) {
                            Window window;
                            if (n != 0) {
                                Window window2;
                                if (jsonSerializable3 == jsonSerializable2) continue;
                                window = window2;
                            }
                            window.setFocused((2 & 5) != 0);
                            if (n != 0) continue;
                        }
                        break;
                    }
                } else {
                    jsonSerializable3 = jsonSerializable2;
                }
                ((Window)jsonSerializable3).setFocused(5 >> 2);
            }
            if (Setting.isEnabled_2550()) break block6;
            LinkedHashSetManager.setInt_23(++n);
        }
    }

    @Override
    public IFontRenderer getFontRenderer() {
        long l = longValue ^ 0x3BEFE11158FFL;
        return RusherHackAPI.fonts().getWindowFontRenderer();
    }

    @Override
    public Iterable<Window> getFeatures() {
        long l = longValue ^ 0x40F9AB8B5CC8L;
        return this.set;
    }

    @Override
    public List<Window> getVisibleWindows() {
        LinkedHashSetManager linkedHashSetManager;
        block3: {
            Object object;
            block2: {
                long l = longValue ^ 0xF7E92660214L;
                int n = LinkedHashSetManager.getInt_69();
                linkedHashSetManager = linkedHashSetManager2;
                LinkedHashSetManager linkedHashSetManager2 = Globals.Minecraft.screen;
                object = linkedHashSetManager2;
                if (n == 0) break block2;
                if (!(object instanceof WindowUtil)) break block3;
                object = linkedHashSetManager2;
            }
            return List.of(((WindowUtil)((Object)object)).getWindow());
        }
        return IWindowManager.super.getVisibleWindows();
    }

    public JsonElement getJsonElement() {
        long l = longValue ^ 0xC39D7D96B82L;
        LinkedHashSetManager linkedHashSetManager = this;
        JsonArray jsonArray = new JsonArray();
        Object object = this = linkedHashSetManager.set.iterator();
        while (object.hasNext()) {
            Window window = (Window)this.next();
            if (!window.shouldSerialize((3 ^ 3) != 0)) {
                object = this;
                continue;
            }
            jsonArray.add(window.serialize());
            object = this;
        }
        return jsonArray;
    }

    @Override
    public void closePopup(Window window) {
        long l = longValue ^ 0x7FE1E5F831C9L;
        int n = LinkedHashSetManager.getInt_70();
        LinkedHashSetManager linkedHashSetManager = linkedHashSetManager2;
        LinkedHashSetManager linkedHashSetManager2 = Globals.Minecraft.screen;
        boolean bl = linkedHashSetManager2 instanceof WindowUtil;
        if (n == 0) {
            if (bl) {
                ((WindowUtil)((Object)linkedHashSetManager2)).method_25419();
                return;
            }
            bl = linkedHashSetManager.set.remove(window);
        }
    }

    @Override
    public IRenderer2D getRenderer() {
        long l = longValue ^ 0x3069A228730CL;
        return RusherHackAPI.getRenderer2D();
    }

    public static void setInt_23(int n) {
        intValue = n;
    }

    public static int getInt_69() {
        return intValue;
    }

    public static int getInt_70() {
        int n = LinkedHashSetManager.getInt_69();
        if (n == 0) {
            return 10;
        }
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-2395465643996562122L, -8138124404911858332L, MethodHandles.lookup().lookupClass()).calcLong_10(117744482750038L);
        long l = longValue ^ 0x8A958E6F928L;
        listOfObject = new Object[94];
        listOfString_2 = new String[94];
        LinkedHashSetManager.doVoid_587();
        map = new HashMap(13);
        LinkedHashSetManager.setInt_23(122);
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
        String string = "\u00c6\u0094I\u00f7\u0016\u009e;\u00c8\n`\u00c3(4\r_\u00fe\u0010\u008d}\u00cd\u0090\u00ac\u0018\u0096?b\u0097\u0092\u00ed\u0017>TH\u0010\u00ea}*\u0086\u0017\u00e0\u00af\u00e0\u00a5\u0091R^\u0016\u00aa\u0016\u00b6";
        int n2 = "\u00c6\u0094I\u00f7\u0016\u009e;\u00c8\n`\u00c3(4\r_\u00fe\u0010\u008d}\u00cd\u0090\u00ac\u0018\u0096?b\u0097\u0092\u00ed\u0017>TH\u0010\u00ea}*\u0086\u0017\u00e0\u00af\u00e0\u00a5\u0091R^\u0016\u00aa\u0016\u00b6".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = LinkedHashSetManager.calcString_481(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[3];
                LinkedHashSetManager.listOfString[0] = "\u007f1\u00a6\u00c1\u00b3\u00d5G\u00ea";
                LinkedHashSetManager.listOfString_2[2] = "java/lang/Void";
                LinkedHashSetManager.listOfString_2[5] = "java/lang/Boolean";
                LinkedHashSetManager.listOfString_2[11] = "java/lang/Integer";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_271(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_481(byte[] byArray) {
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

    private static String calcString_482(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x570F;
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
            LinkedHashSetManager.listOfString_1[n2] = LinkedHashSetManager.calcString_481(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_686(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = LinkedHashSetManager.calcString_482(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_771(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_689(long l, long l2) {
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
            case 0 -> 13;
            case 1 -> 0;
            case 2 -> 55;
            case 3 -> 58;
            case 4 -> 8;
            case 5 -> 28;
            case 6 -> 4;
            case 7 -> 33;
            case 8 -> 10;
            case 9 -> 39;
            case 10 -> 37;
            case 11 -> 2;
            case 12 -> 22;
            case 13 -> 50;
            case 14 -> 3;
            case 15 -> 21;
            case 16 -> 63;
            case 17 -> 30;
            case 18 -> 52;
            case 19 -> 41;
            case 20 -> 26;
            case 21 -> 53;
            case 22 -> 11;
            case 23 -> 15;
            case 24 -> 61;
            case 25 -> 1;
            case 26 -> 43;
            case 27 -> 48;
            case 28 -> 62;
            case 29 -> 45;
            case 30 -> 36;
            case 31 -> 59;
            case 32 -> 17;
            case 33 -> 27;
            case 34 -> 18;
            case 35 -> 31;
            case 36 -> 56;
            case 37 -> 29;
            case 38 -> 42;
            case 39 -> 51;
            case 40 -> 47;
            case 41 -> 49;
            case 42 -> 57;
            case 43 -> 12;
            case 44 -> 35;
            case 45 -> 46;
            case 46 -> 32;
            case 47 -> 54;
            case 48 -> 9;
            case 49 -> 38;
            case 50 -> 20;
            case 51 -> 25;
            case 52 -> 24;
            case 53 -> 6;
            case 54 -> 7;
            case 55 -> 40;
            case 56 -> 14;
            case 57 -> 23;
            case 58 -> 34;
            case 59 -> 60;
            case 60 -> 44;
            case 61 -> 5;
            case 62 -> 16;
            default -> 19;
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
        LinkedHashSetManager.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_587() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "_~]q#PCd_-9DSg\u0014<=LUbNq8H@`\u0014\u01ae";
        objectArray[1] = "9T]z\t%%N_&\u001315M\u00147\u001793HNz\u001a ?\b\\1\u001a$#T_z\f98BU#U\u0007?H^;\f";
        objectArray[2] = Void.TYPE;
        LinkedHashSetManager.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "2k\u0012KJ<2k\u0005\u0017F3( \u0005\tF&/QWP\u0016";
        objectArray[4] = "\u001e\u0007;\u0014>&\u0015\b*[C>\u0006\u000f#\u0012";
        objectArray[5] = Boolean.TYPE;
        LinkedHashSetManager.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "@\u0013\u001b6\u0018\u0013^\u001b\u0001y\u007f\u0012O\u0000\f#Y\u0014";
        objectArray[7] = "4\t2(f\b?\u0006#g\u0007\u00064\r'=";
        objectArray[8] = "r0T,/+l8NcR;l";
        objectArray[9] = "\b\u0011\byP|\u0014\u000b\n%Jh\u0004\bA4M{\u0002M\u00069Vl\u0015\u0005\u000e4GzI*!6Ol\u0003";
        objectArray[10] = "wmTz<c\u0002M_u-,\u007fULr$e\u0017";
        objectArray[11] = Integer.TYPE;
        LinkedHashSetManager.listOfString_2[11] = "java/lang/Integer";
        objectArray[12] = "s\u000bLl\u0000>m\u0003V#a;m\u0003UcO'";
        objectArray[13] = "!u%^\u00037=o'\u0002\u0019#-ll\u0013\u001d++i6^\u042e";
        objectArray[14] = "fa/j>\u000fz{-6$\u001bjxf' \u0013l}<j%\u0017y\u007ff\u04e4";
        objectArray[15] = "\u001fH3&@\u0003\u0003R1zZ\u0017\u0013Qzk^\u001f\u0015T &S\u0006\u0019\u0014!a\u001c\u0001\u0019T0gEX'S:l]\u00018[:l^\u0013\u0002x5{W";
        objectArray[16] = "h,\u007fGBlt6}\u001bXxd56\n\\pb0lGQinpk\u0010Cmb36/_ws-";
        objectArray[17] = ")\u0001\u00193@55\u001b\u001boZ!%\u0018P~^)#\u001d\n3S0/]\fx\\$#\u0001P{].2]7[].2!\u001bsV%4\u0016\f";
        objectArray[18] = "\u001d\u00114\\m^\u0001\u000b6\u0000wJ\u0011\b}\u0011sB\u0017\r'\\~[\u001bM\u0001\u0007lC\u0017\u0011\u001b\u0013|@33\u001a";
        objectArray[19] = "R(\u0005]H`^ \u0004\u0016\u0001hB(\u0006]e|^)-\u001fJbT)\u001c";
        objectArray[20] = "*\u0003i\t\u000eh6\u0019kU\u0014|&\u001a D\u0010t \u001fz\t\u001dm,_{S\u0015q6_GI\fh13{N\u0010y \u0003";
        objectArray[21] = "\u000f'\u0011\u0012\u001a\u001a\u0003/\u0010YS\u0012\u001f'\u0012\u00127\u0006\u0003&=N\u000f\u0014\u0015";
        objectArray[22] = "Bqn0w\u0000Nyo{>\bRqm0Z\u001cNpL|z\nBj";
        objectArray[23] = "\u000e\u001f.5XB\u000e\u001f9iTM\u0014T9wTX\u0013%i*\u0005";
        objectArray[24] = "d\u0011\u0018\u0005< d\u0011\u000fY0/~Z\u000fG0:y+X\u0018f";
        objectArray[25] = "\u0003H\b\u001e/T\u001fR\nB5@\u000fQAS1H\tT\u001b\u001e<Q\u0005\u0014(\\2C\rV\u001c";
        objectArray[26] = "Ex{GRjYby\u001bH~Ia2\nOmO$o\fTkCd{Gsz^~u\u0007G";
        objectArray[27] = "\u0000#\u0005`\u0005\u001f\u001c9\u0007<\u001f\u000b\f:L-\u001b\u0003\n?\u0016`\u001e\u0007\u001f=L<";
        objectArray[28] = "\u0002\u0019y^\u0007N\u001e\u0003{\u0002\u001dZ\u000e\u00000\u0013\u0019R\b\u0005j^\u001cV\u001d\u00070\u026c";
        objectArray[29] = "dsX\rLhxiZQV|hj\u0011@Qon/VMJxyg^@[n%HmFXxydQ@[|imZ";
        objectArray[30] = "K_\u0014~\u00109UW\u000e1}#MR\u0007|J%NP\u0011";
        objectArray[31] = "\u0018xm\u0017~\u0016\u0004boKd\u0002\u0014a$Z`\n\u0012d~\u0017e\u000e\u0007f$\u00c2";
        objectArray[32] = "\u0014\\\u001dr\u0003q\bF\u001f.\u0019e\u0018ET?\u001dm\u001e@\u000er\u0010t\u0012\u0000\u00193\u001fb\u0012IT\u0016\u0002k\u0015m\u00152\u0017m\u001c[\b=\u0005m\u0014@";
        objectArray[33] = "2\"*x\u0010D.8($\nP>;c5\rC8~( \u0007_)~>#\u0000B>\"$4\u0007\u001f\u000e%/%\u0001C42($ P.5";
        objectArray[34] = "00\u007f+EK,*}w__<)6f[W:,l+VN6l{jYX6%6FXP9+\u007fpE_++wk";
        objectArray[35] = "!L\u0014O\u0000\u0013=V\u0016\u0013\u001a\u0007-U]\u0002\u001d\u0014+\u0010\u0000\u0004\u0000\u000f/R\u001a\u001b\u0017H\u0007m\u0016\u0013\u001b\u0007\"W\t\u0000\u0010\n+";
        objectArray[36] = "\u0006Q`krn\u0018Yz$\u0010r\u001fD";
        objectArray[37] = "\u001bbp\t0y\u0007xrU*m\u0017{9D.e\u0011~c\t#|\u001d>eB,h\u0011b9n\u0010i\u001atrU'~FT";
        objectArray[38] = "\u000e%\u000e\u00010\u000f\u001a%Q{6\u0018\u001cv2\u001c\u000f\u0018\u001a\u001b\u001c\u001b>\u0004] ^D-\u007f[z\u0015C7\u0013\u001ay\u0017\u0007S";
        objectArray[39] = "b*ai\u000fi4tmhd\u0534S}ykXb04~t\u0006\u000b";
        objectArray[40] = "\u0001k5c\u0010\u0003\u0017d}'v\u0015\u0000uM4F\u001fWp( G\u001f\b\u0019t9\rD\bu5:\u000f\u0000l";
        objectArray[41] = "jW+\u0014\u0017%<\u001fpD+!mI<MG\u0001`T @O;\u007fCA\u0015\u0011f0L%KKef.}\u0013\u0017goJ#I\u00141\r";
        objectArray[42] = "C9,\u0014Ho\n>3J!c\u001f=\u0011IG`\u0015>\u000eAG`\u0016,4(H~\u0000#+NX2B\u007fN";
        objectArray[43] = "R{@azYFz@>\u0013SS7j!QGY-d0qQU7#4|\u0007\u0000{E\"-\\LK";
        objectArray[44] = "5@\u0012(\u0010\tl\u0017G}u\u0017~tW~\u000e\u001bcP-/OJ8NIq\u0015In,";
        objectArray[45] = "s\\\u0018TIvg\\G.\u04d3\u0006/\bGQ\u0015?~\u000bIH*";
        objectArray[46] = "G2!o5R\u001eet:PB\u001a\"\u001eimI\u001c?p.=DK^";
        objectArray[47] = "\u001at*DYtC#\u007f\u0011<fO`i\u000e<;F'.\u001aCb\u0011r{\u007f";
        objectArray[48] = "\\yb \u0000 \u0004p%ta\u01fe=!&y\\xY\u007f|z\n\u001a\u0004|g}\u0005vE\u007fe9a";
        objectArray[49] = "R\u0019X\f.B\u000bN\rYKZ\fuZ\n/V\u0003\u001b\u001dZ\"\u0001bE\u000b\bpX\u001d\u001c\\]%=";
        objectArray[50] = "'\u0005P*\u000563\u0005\u000fP\u02e8F.XV<\u0000 4PN>";
        objectArray[51] = "n\u001cj(\n9z\u001c5R\u0003I8C;1\u0011q`\u001e1jisc\u0013i*Q+>\u00192R";
        objectArray[52] = "2\u0006\u0003\u001c /j\u000fDHA\u03ceS^GE|w7\u0000\u001dF*\u0015";
        objectArray[53] = "W-\u0013A\\CC,\u0013\u001e5G@_\u000b\u001dSaQ\u007f\u001d\u0011I&\u0007'LGWBY}O\u00115";
        objectArray[54] = "C\u001f\u0014yY8W\u001e\u0014&02BS>9r&HI>8J4^/\u001a0HfIP\f?\u0000\"/";
        objectArray[55] = "3\u000fQk\u0014F'\u000f\u000e\u0011\u012f6o[\u000enH\u000f>X\u0000ww";
        objectArray[56] = "\u000b!r&Ti\u001f!-\\\u0145\u0019\u000b/qg^|\u001f.q87";
        objectArray[57] = "bO\u0007hn\u001avOX\u0012\u00eej>\u001bXm2So\u0018Vt\rSo\n_va\u0012l\b\u001b\u0012";
        objectArray[58] = "TZ\u0006#6n\\\rPbRrV\u0016\ft>@\u0002WT,RxGVP-3vIZU\u0013kv@R\b\u007f*uB\u0016l";
        objectArray[59] = "Q-\u0017\u00018IE-H{\u03e19Q#\u0014@2\\E\"\u0014\u001f[\u0005\u0007/J\u0019?[],\u001c{";
        objectArray[60] = "\u0017ApX*TA\u001f|YA\u03fe&\u0016vX!]D@(T ";
        objectArray[61] = "vi\n\u0012Vl-k\b\u0015m!\u0010l\u0016N\u000f3,5[\u0014]\r*&^\u0014S1sk\u0004Fm";
        objectArray[62] = "SYh]\u00105\u0011\u0006{&Tc[XlBN|L9i\u0016L5H\\}\u0017Lj!";
        objectArray[63] = "2MJra\u000b2\rAs\n\u0016'\u0016[qp\n0\u0011B|f6;\f0/6\u0015*\u000bAcp\u0011=p\u000e-r\u0011-\u0001Bkv\u0006V";
        objectArray[64] = "'\tM\u000fq63\bMP\u0018<&EgOC/1XH[\u0018i;\u0001L\n$0v[\u001e4";
        objectArray[65] = "\"#?7 Rt}36K\u011c\u0013':l'Pn/c.10";
        objectArray[66] = "LT4\"i\b\u001fP4'QZ!U9\u007f3H\u001d\ft%av\u001b\u001fq%oJBR+wQ";
        objectArray[67] = "N`*\u000e$=Z`ut\u04ceMP>'\u000fxv\u0012a4t~,Yf.\u0018?/[\"J";
        objectArray[68] = "\u0003\u000fH'N\u0013ZB\u0012upB@\u0002\u0019!\u000bnV\u0019\u0017?\u001ddP\u0004\u001dEJ_\u0001\u001dNy\u0013\u0012[OpyJ\u0013\u0004\u001d\u0014'\u0010\u0010R\u007f";
        objectArray[69] = "-?g\u0000*;9?8z&&=Oj\u001356;l\u0007@9s#?;\u0019t)q\u00017\u0016vp$~nA#%A";
        objectArray[70] = "lV\"Q+4iK3U@o=F&5}44];[:d9\nZ";
        objectArray[71] = "5\u00065&\u0006X!\u00075yo\\\"t-z\tt#L?lo\u0001c\nk\u007f\u000b_9\t=\u001d";
        objectArray[72] = "n@Q\u0003y1xO\u0019G\u001f/\u007f_SQc)y2\u0015Xg*h\u000f\u0010Ev.\u0003";
        objectArray[73] = "\u0011\u001ap0|\"\u001f\u001c>f\u0018,\u0016\u0003\u0011m~/\u001c\u0000\u0000k~?!\u0012(`u9\u0016\u0005Nfiy\u001dC#bj}\u000b\u007f";
        objectArray[74] = "\u0002\u001c\u00068 ,@C\u0015Csz\u000b\u0011\u0011\"vs\u0011\u000e\u0006Cs'\u0013G\u0002&g&\u0013\u0018k\u007f%+M\u001e\u000f!\u007f(\u001b|";
        objectArray[75] = "\u0004)\u000fOsTRw\u0003N\u0018\u02925+\u001f\u0012w\u000f\u000e7\u0003Ch6";
        objectArray[76] = "A77\u0014D=Inu\u0002$:N=m\u0003X-YRo\u001dU>\u00195o\u001dI{#km\u0003\u001c$O*n\u0001X@";
        objectArray[77] = "c%k\u0013+bf8z\u0017@?6>U\u001a0#_y)K}=;'sH+_";
        objectArray[78] = "VCL\u0003_n\u001a\u0005H\u0014$~\u0014\u0012N\u0016Xx\u0012\u007f\b\u001f\\{\u0003B\r\u0002M\u007fh";
        objectArray[79] = "\u0004MPw4\u0011\f\u001a\u00066P\u0006\n\u0010^+\u0007QT@\u0007G?\u0014WA\u0004&1\u001a[D";
        objectArray[80] = "&3Q7tWdlBL0\u0001(\u001d['6\u00179?<pqPi1X.+S?S\u0005-0T0?D.2\u0010T";
        objectArray[81] = ">]J'ot5XN-\t\u00f4\\\u0012C#r$gP\u001c0\t";
        objectArray[82] = "0$\rg.V;!\tmH\\?e\u0004i$nh$X7y9kx\u001f6,U*{\u001drH";
        objectArray[83] = "_j\u007fn>b\u0013,{yEz\r:\u0007/xw\n7ih(z]V;(y.\u00032erzxa";
        objectArray[84] = "-T:{\u0019X;\u0005a7)Q.G\u0001\u007fY\u0006!\u0005=&\u0014\\s;muJ\u0005*^ytJZC";
        objectArray[85] = "\u001bVU\u0015)\r\u000fV\no\u0261}ITM\u00131\f\u0005\u0012I\u0004";
        objectArray[86] = "[[s\u0003wFL\u0006q\r\u000fV]D\u0014\u0010iU]B#\u00075u0Aq\u00190VS\t#\u0002w9";
        objectArray[87] = ">O<?]wrCnk,sm_\u0019fMu{N+\u0002\u0013r1Y/8\u0014v1ZP";
        objectArray[88] = "b \r;j2ht\t:Z/t\u001dNm>#{s\t=3t\u001aeN.1x`o\u001a*0H";
        objectArray[89] = "l\u0005\u0012O\r\u001c C\u0016Xv\u0017?\\\rM\u001bmo\u0004\u000eX\u0017\u0003(T\u0003\u000fvQh\u0005WQ\u0012\u000f2\u0006\u00013";
        objectArray[90] = "\u0006$tEWW\u001c,lG1Z\u0019*{U\\z\u0004!|H^L\u0019.nHVWc}b\u0011S\u000f_$/K\u00011Y7*K\u000f\r\u0000zp\u00191T\u0000!~OWN\b9|)";
        objectArray[91] = "\tf\"Y\f\\\u0017i)\u00004Z\u0002\n$R^\u000f\rs,\u0005\bN";
        objectArray[92] = "@B\u0013t:ZW\u001f\u0011zBKLGRqBON\u001f\u0012n#AHQD\n";
        Object[] objectArray2 = objectArray;
        objectArray[93] = "Z\u0015~\u0011Q\u0006F\t/\u000ehGS\n\"\u0005\u0014PD.$\u0018\u0006\\Qe%\u0007\r\u0005R\u000e;\u0013\u0019P>\u0002:\u0014U\u0001ATrO\u0005=\u0007\u00048F\fQF\u0007:\u0002h";
    }

    private static Class calcClass_517(long l, long l2) {
        Class<?> clazz = null;
        int n = LinkedHashSetManager.calcInt_689(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            LinkedHashSetManager.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1551(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1552(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1553(long l, long l2) {
        int n = LinkedHashSetManager.calcInt_689(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = LinkedHashSetManager.calcClass_517(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LinkedHashSetManager.calcClass_517(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LinkedHashSetManager.calcField_1551(clazz3, string2, clazz2)) != null) {
                    LinkedHashSetManager.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LinkedHashSetManager.calcField_1552(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LinkedHashSetManager.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LinkedHashSetManager.calcClass_517(523578216577036L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1551(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1552(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1553(long l, long l2) {
        int n = LinkedHashSetManager.calcInt_689(l, l2);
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
                clazz3 = LinkedHashSetManager.calcClass_517(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LinkedHashSetManager.calcClass_517(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LinkedHashSetManager.calcMethod_1551(clazz, string, clazz2, n2, classArray2)) != null) {
                        LinkedHashSetManager.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LinkedHashSetManager.calcClass_517(523578216577036L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LinkedHashSetManager.calcMethod_1552(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LinkedHashSetManager.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LinkedHashSetManager.calcClass_517(523578216577036L, 0L);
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

    private static MethodHandle calcMethodHandle_517(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'U' || c == '\u00ea' || c == 'P' || c == 'L') {
                field = LinkedHashSetManager.calcField_1553(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'U' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ea' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'P' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = LinkedHashSetManager.calcMethod_1553(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'v' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_687(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = LinkedHashSetManager.calcMethodHandle_517(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_772(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LinkedHashSetManager.class, "calcObject_686", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LinkedHashSetManager.class, "calcObject_687", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

