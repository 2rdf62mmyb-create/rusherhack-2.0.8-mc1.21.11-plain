/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.ListSetting$1;
import org.rusherhack.core.setting.ListSetting$2;
import org.rusherhack.core.setting.ListSetting$3;
import org.rusherhack.core.setting.ListSetting$4;
import org.rusherhack.core.setting.ListSetting$5;
import org.rusherhack.core.setting.ListSetting$6;
import org.rusherhack.core.setting.ListSetting$ListHolder;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ListSetting<T>
extends Setting<ListSetting$ListHolder<T>>
implements Iterable<T> {
    private final boolean boolValue;
    private static String[] listOfString;
    private static final long longValue;
    private static final String[] listOfString_1;
    private static final String[] listOfString_2;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_3;

    public AbstractCommand createClearCommand(AbstractCommand iHideable) {
        long l = longValue ^ 0x51669A737CB4L;
        ListSetting listSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = listSetting;
        long cfr_ignored_0 = 0x12B621D364019956L ^ l;
        long cfr_ignored_1 = 0x42103B45B02EFEBL ^ l;
        return new ListSetting$6((ListSetting)iHideable, (AbstractCommand)iFeature, "clear", "Clears the list");
    }

    public Collection<T> getList() {
        long l = longValue ^ 0x5DEBF3D69A44L;
        return ((ListSetting$ListHolder)this.getValue()).collection;
    }

    @Override
    public ListSetting<T> setDescription(String object) {
        ListSetting listSetting = object2;
        Object object2 = object;
        object = listSetting;
        return (ListSetting)super.setDescription((String)object2);
    }

    public ListSetting(String string, T ... TArray) {
        T[] TArray2 = TArray3;
        T[] TArray3 = TArray;
        TArray = TArray2;
        super(string, "", (Collection<T>)new ArrayList<T>(List.of(TArray3)));
    }

    @Override
    public AbstractCommand createCommand(AbstractCommand abstractCommand) {
        block8: {
            ListSetting listSetting;
            long l = longValue ^ 0x18EED4A3263AL;
            boolean bl = BooleanSetting.getBool_12();
            ListSetting listSetting2 = this;
            if (listSetting2.boolValue) {
                ListSetting listSetting3 = listSetting2;
                this = new ListSetting$1(listSetting3, abstractCommand, listSetting3);
                listSetting = listSetting2;
            } else {
                ListSetting listSetting4 = listSetting2;
                this = new ListSetting$2(listSetting4, abstractCommand, listSetting4);
                listSetting = listSetting2;
            }
            AbstractCommand abstractCommand2 = abstractCommand = listSetting.createAddCommand((AbstractCommand)this);
            if (bl) {
                if (abstractCommand2 != null) {
                    ((AbstractCommand)this).registerSubCommand(abstractCommand);
                }
                abstractCommand2 = abstractCommand = listSetting2.createRemoveCommand((AbstractCommand)this);
            }
            if (bl) {
                if (abstractCommand2 != null) {
                    ((AbstractCommand)this).registerSubCommand(abstractCommand);
                }
                abstractCommand2 = abstractCommand = listSetting2.createListCommand((AbstractCommand)this);
            }
            if (bl) {
                if (abstractCommand2 != null) {
                    ((AbstractCommand)this).registerSubCommand(abstractCommand);
                }
                abstractCommand2 = abstractCommand = listSetting2.createClearCommand((AbstractCommand)this);
            }
            if (abstractCommand2 == null) break block8;
            ((AbstractCommand)this).registerSubCommand(abstractCommand);
        }
        return this;
    }

    public boolean add(T object) {
        boolean bl;
        block2: {
            boolean bl2;
            block3: {
                Consumer<ListSetting$ListHolder> consumer;
                block4: {
                    long l = longValue ^ 0x37D96AFFE771L;
                    boolean bl3 = BooleanSetting.getBool_12();
                    ListSetting listSetting = listSetting2;
                    ListSetting<T> listSetting2 = object;
                    object = listSetting;
                    bl = bl2 = ((ListSetting)object).getList().add(listSetting2);
                    if (!bl3) break block2;
                    if (!bl) break block3;
                    consumer = ((Setting)object).consumer;
                    if (!bl3) break block4;
                    if (consumer == null) break block3;
                    consumer = ((Setting)object).consumer;
                }
                consumer.accept((ListSetting$ListHolder)((Setting)object).getValue());
            }
            bl = bl2;
        }
        return bl;
    }

    public AbstractCommand createRemoveCommand(AbstractCommand iHideable) {
        long l = longValue ^ 0x54C04045F185L;
        ListSetting listSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = listSetting;
        boolean bl = BooleanSetting.getBool_12();
        long cfr_ignored_0 = 0x6E5E0E307D81B1CCL ^ l;
        long cfr_ignored_1 = 0x4625569B7C535AF8L ^ l;
        iFeature = new ListSetting$4((ListSetting)iHideable, (AbstractCommand)iFeature, "remove", "Removes from the list");
        String[] stringArray = new String[3];
        long cfr_ignored_2 = 0xBD3D14725F85423L ^ l;
        stringArray[3 & 4] = "rm";
        long cfr_ignored_3 = 0x46744F90BC24C500L ^ l;
        stringArray[3 & 5] = "delete";
        long cfr_ignored_4 = 0x57AC9518A3E7EC63L ^ l;
        stringArray[2] = "del";
        ((AbstractCommand)iFeature).addAliases(stringArray);
        boolean bl2 = bl;
        if (!bl2) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
        return iFeature;
    }

    @Override
    public ListSetting<T> setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        ListSetting listSetting = this;
        return (ListSetting)super.setShouldSerialize(bl2);
    }

    public boolean contains(T object) {
        long l = longValue ^ 0xF2F3D9E8042L;
        ListSetting listSetting = listSetting2;
        ListSetting<T> listSetting2 = object;
        object = listSetting;
        return ((ListSetting)object).getList().contains(listSetting2);
    }

    public boolean removeAll(T ... TArray) {
        boolean bl;
        block2: {
            boolean bl2;
            block3: {
                Consumer<ListSetting$ListHolder> consumer;
                block4: {
                    long l = longValue ^ 0x11E181AC5865L;
                    boolean bl3 = BooleanSetting.isEnabled_2530();
                    T[] TArray2 = TArray3;
                    T[] TArray3 = TArray;
                    TArray = TArray2;
                    bl = bl2 = TArray.getList().removeAll(Arrays.asList(TArray3));
                    if (bl3) break block2;
                    if (!bl) break block3;
                    consumer = TArray.consumer;
                    if (bl3) break block4;
                    if (consumer == null) break block3;
                    consumer = TArray.consumer;
                }
                consumer.accept((ListSetting$ListHolder)TArray.getValue());
            }
            bl = bl2;
        }
        return bl;
    }

    public abstract JsonElement serializeElement(T var1);

    public ListSetting(String string, String string2, boolean bl, Collection<T> iterable) {
        long l = longValue ^ 0x68BDBC60CFA2L;
        ListSetting listSetting = iterable2;
        Iterable<T> iterable2 = iterable;
        iterable = listSetting;
        boolean bl2 = BooleanSetting.getBool_12();
        super(string, string2, new ListSetting$ListHolder(new AtomicBoolean((4 ^ 5) != 0), iterable2));
        ((ListSetting)iterable).boolValue = bl;
        Iterable<Object> iterable3 = iterable;
        ((Setting)((Object)iterable)).defaultValue = new ListSetting$ListHolder(new AtomicBoolean((2 ^ 3) != 0), List.copyOf(iterable2));
        boolean bl3 = bl2;
        if (Setting.isEnabled_2549()) {
            BooleanSetting.setBool_48(!bl3);
        }
    }

    public boolean addAll(T ... TArray) {
        boolean bl;
        block2: {
            boolean bl2;
            block3: {
                Consumer<ListSetting$ListHolder> consumer;
                block4: {
                    long l = longValue ^ 0x44F0CE37E279L;
                    boolean bl3 = BooleanSetting.isEnabled_2530();
                    T[] TArray2 = TArray3;
                    T[] TArray3 = TArray;
                    TArray = TArray2;
                    bl = bl2 = TArray.getList().addAll(Arrays.asList(TArray3));
                    if (bl3) break block2;
                    if (!bl) break block3;
                    consumer = TArray.consumer;
                    if (bl3) break block4;
                    if (consumer == null) break block3;
                    consumer = TArray.consumer;
                }
                consumer.accept((ListSetting$ListHolder)TArray.getValue());
            }
            bl = bl2;
        }
        return bl;
    }

    @Override
    public ListSetting$ListHolder<T> parseValue(String object, boolean bl) {
        ArrayList<String> arrayList;
        block9: {
            int n;
            Object object2;
            boolean bl2;
            block11: {
                int n2;
                block12: {
                    block10: {
                        long l = longValue ^ 0x2D5D454415C0L;
                        bl2 = BooleanSetting.isEnabled_2530();
                        ListSetting listSetting = object2;
                        object2 = object;
                        object = listSetting;
                        n2 = ((String)object2).startsWith("[");
                        if (bl2) break block10;
                        if (n2 == 0) break block11;
                        n2 = ((String)object2).endsWith("]");
                    }
                    if (bl2) break block12;
                    if (n2 == 0) break block11;
                    n2 = 3 & 5;
                }
                object2 = ((String)object2).substring(n2, ((String)object2).length() - (3 & 5));
            }
            arrayList = new ArrayList<String>();
            object2 = ((String)object2).split(",");
            int n3 = ((String[])object2).length;
            int n4 = n = 3 & 4;
            while (n4 < n3) {
                String string = object2[n];
                if (!bl2) {
                    if ((string = ((ListSetting)object).parseElement(string)) != null || bl2) {
                        arrayList.add(string);
                    }
                    n4 = ++n;
                    continue;
                }
                break block9;
            }
            if (bl) {
                Object object3 = object2 = arrayList.iterator();
                while (object3.hasNext()) {
                    Object object3 = object2;
                    object3 = object3;
                    Object e = object4.next();
                    ((ListSetting)object).add(e);
                }
            }
        }
        return new ListSetting$ListHolder(((ListSetting$ListHolder)((Setting)object).getValue()).atomicBoolean, arrayList);
    }

    public ListSetting(String string, String string2, T ... TArray) {
        T[] TArray2 = TArray3;
        T[] TArray3 = TArray;
        TArray = TArray2;
        super(string, string2, (Collection<T>)new ArrayList<T>(List.of(TArray3)));
    }

    @Override
    public JsonElement serializeValue() {
        long l = longValue ^ 0x12B98B433BBCL;
        ListSetting listSetting = this;
        JsonObject jsonObject = new JsonObject();
        long cfr_ignored_0 = 0x2D117CB2A80F273CL ^ l;
        jsonObject.addProperty("toggled", Boolean.valueOf(((ListSetting$ListHolder)listSetting.getValue()).atomicBoolean.get()));
        JsonArray jsonArray = new JsonArray();
        Object object = this = listSetting.getList().iterator();
        while (object.hasNext()) {
            Object object2 = this.next();
            if ((object2 = listSetting.serializeElement(object2)) == null) {
                object = this;
                continue;
            }
            jsonArray.add(object2);
            object = this;
        }
        JsonObject jsonObject2 = jsonObject;
        long cfr_ignored_1 = 0x5B5DBB241F7C5CA9L ^ l;
        jsonObject2.add("list", (JsonElement)jsonArray);
        return jsonObject2;
    }

    public String[] getElementAttributes(T object) {
        long l = longValue ^ 0x3C8D92390321L;
        ListSetting listSetting = listSetting2;
        ListSetting<T> listSetting2 = object;
        object = listSetting;
        if (listSetting2 == null) {
            String[] stringArray = new String[4 ^ 5];
            long cfr_ignored_0 = 0x38F2582FD65A5D4CL ^ l;
            stringArray[5 >> 3] = "Name";
            return stringArray;
        }
        String[] stringArray = new String[1];
        stringArray[2 & 5] = ((ListSetting)object).getElementDisplayName((ListSetting)listSetting2);
        return stringArray;
    }

    public boolean remove(T object) {
        boolean bl;
        block2: {
            boolean bl2;
            block3: {
                Consumer<ListSetting$ListHolder> consumer;
                block4: {
                    long l = longValue ^ 0x4DC082CBF642L;
                    boolean bl3 = BooleanSetting.isEnabled_2530();
                    ListSetting listSetting = listSetting2;
                    ListSetting<T> listSetting2 = object;
                    object = listSetting;
                    bl = bl2 = ((ListSetting)object).getList().remove(listSetting2);
                    if (bl3) break block2;
                    if (!bl) break block3;
                    consumer = ((Setting)object).consumer;
                    if (bl3) break block4;
                    if (consumer == null) break block3;
                    consumer = ((Setting)object).consumer;
                }
                consumer.accept((ListSetting$ListHolder)((Setting)object).getValue());
            }
            bl = bl2;
        }
        return bl;
    }

    @Override
    public ListSetting<T> onChange(Consumer<ListSetting$ListHolder<T>> object) {
        ListSetting listSetting = object2;
        Object object2 = object;
        object = listSetting;
        return (ListSetting)super.onChange(object2);
    }

    public ListSetting(String string, String string2, boolean bl, T ... TArray) {
        T[] TArray2 = TArray3;
        T[] TArray3 = TArray;
        TArray = TArray2;
        super(string, string2, bl, (Collection<T>)new ArrayList<T>(List.of(TArray3)));
    }

    public AbstractCommand createListCommand(AbstractCommand iHideable) {
        long l = longValue ^ 0x647A53FE53EBL;
        ListSetting listSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = listSetting;
        long cfr_ignored_0 = 0x609E47C0B27A4A27L ^ l;
        long cfr_ignored_1 = 0x1D39E094FF785453L ^ l;
        return new ListSetting$5((ListSetting)iHideable, (AbstractCommand)iFeature, "list", "Lists the elements of the list");
    }

    public void clear() {
        block3: {
            Consumer<ListSetting$ListHolder> consumer;
            block2: {
                long l = longValue ^ 0x5C8286B405EDL;
                boolean bl = BooleanSetting.isEnabled_2530();
                ListSetting listSetting = this;
                listSetting.getList().clear();
                consumer = listSetting.consumer;
                if (bl) break block2;
                if (consumer == null) break block3;
                consumer = this.consumer;
            }
            consumer.accept((ListSetting$ListHolder)this.getValue());
        }
    }

    public String getDisplayString() {
        long l = longValue ^ 0x6459F8C87912L;
        boolean bl = BooleanSetting.isEnabled_2530();
        ListSetting listSetting = this;
        if (!bl) {
            if (listSetting.attachedFeature != null) {
                return this.attachedFeature.getDisplayName() + " " + this.getDisplayName();
            }
            listSetting = this;
        }
        return listSetting.getDisplayName();
    }

    @Override
    public boolean deserializeValue(JsonElement object) {
        boolean bl;
        block11: {
            block8: {
                boolean bl2;
                block9: {
                    block10: {
                        Object object2;
                        Object object3;
                        boolean bl3;
                        long l;
                        block6: {
                            block7: {
                                l = longValue ^ 0x31F8770915C3L;
                                bl3 = BooleanSetting.getBool_12();
                                ListSetting listSetting = object3;
                                object3 = object;
                                object = listSetting;
                                bl2 = object3 instanceof JsonPrimitive;
                                if (!bl3) break block6;
                                if (!bl2) break block7;
                                object2 = (JsonPrimitive)object3;
                                bl2 = object2.isBoolean();
                                if (!bl3) break block6;
                                if (!bl2) break block7;
                                ((ListSetting)object).setToggled(object2.getAsBoolean());
                                if (bl3) break block8;
                            }
                            bl2 = object3 instanceof JsonObject;
                        }
                        if (!bl3) break block9;
                        if (!bl2) break block10;
                        object3 = (JsonObject)object3;
                        long cfr_ignored_0 = 0x3A5047BA4A67D8C1L ^ l;
                        bl = object3.has("toggled");
                        if (bl3) {
                            if (bl) {
                                long cfr_ignored_1 = 0x3E884AEA5287526AL ^ l;
                                ((ListSetting)object).setToggled(object3.get("toggled").getAsBoolean());
                            }
                            long cfr_ignored_2 = 0x5A54D715EA3DC02CL ^ l;
                            bl = object3.has("list");
                        }
                        if (!bl3) break block11;
                        if (bl) {
                            long cfr_ignored_3 = 0x41F38ADEBACA37BDL ^ l;
                            ((ListSetting)object).clear();
                            Object object4 = object3 = object3.getAsJsonArray(StringCapture.calcString_1186("#&<;")).iterator();
                            while (object4.hasNext()) {
                                object2 = (JsonElement)object3.next();
                                Object object5 = object;
                                JsonPrimitive jsonPrimitive = object2;
                                if (bl3) {
                                    object2 = ((ListSetting)object5).deserializeElement((JsonElement)jsonPrimitive);
                                    if (object2 == null) {
                                        object4 = object3;
                                        continue;
                                    }
                                    object5 = object;
                                    jsonPrimitive = object2;
                                }
                                ((ListSetting)object5).add(jsonPrimitive);
                                object4 = object3;
                            }
                        }
                        break block8;
                    }
                    bl2 = false;
                }
                return bl2;
            }
            bl = true;
        }
        return bl;
    }

    @Override
    public ListSetting<T> setHidden(boolean bl) {
        boolean bl2 = bl;
        ListSetting listSetting = this;
        return (ListSetting)super.setHidden(bl2);
    }

    @Override
    public ListSetting<T> onChange(Runnable object) {
        ListSetting listSetting = object2;
        Object object2 = object;
        object = listSetting;
        return (ListSetting)super.onChange((Runnable)object2);
    }

    public AbstractCommand createAddCommand(AbstractCommand iHideable) {
        long l = longValue ^ 0x6DA85AC48007L;
        ListSetting listSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = listSetting;
        long cfr_ignored_0 = 0x57F97D94BB01F22EL ^ l;
        long cfr_ignored_1 = 0x57CAF5B412E9E70EL ^ l;
        return new ListSetting$3((ListSetting)iHideable, (AbstractCommand)iFeature, "add", "Adds to the list");
    }

    @Override
    public String getDisplayValue() {
        long l = longValue ^ 0x3249B00A6809L;
        return ((ListSetting$ListHolder)this.getValue()).atomicBoolean.toString();
    }

    @Override
    public void reset(boolean bl) {
        block4: {
            Iterator<Setting<?>> iterator;
            ListSetting listSetting;
            block3: {
                long l = longValue ^ 0x3926CFD41C23L;
                boolean bl2 = bl;
                ListSetting listSetting2 = this;
                boolean bl3 = BooleanSetting.getBool_12();
                ListSetting listSetting3 = listSetting2;
                listSetting3.setToggled(((ListSetting$ListHolder)listSetting3.getDefaultValue()).atomicBoolean.get());
                boolean bl4 = bl3;
                ListSetting listSetting4 = listSetting2;
                listSetting = listSetting4;
                listSetting4.getList().clear();
                if (!bl4) break block3;
                listSetting.getList().addAll(((ListSetting$ListHolder)listSetting2.getDefaultValue()).list());
                if (!bl2) break block4;
                listSetting = listSetting2;
            }
            Iterator<Setting<?>> iterator2 = iterator = listSetting.subSettings.iterator();
            while (iterator2.hasNext()) {
                iterator.next().reset((4 ^ 5) != 0);
                iterator2 = iterator;
            }
        }
    }

    public Collection<T> getPossibleElements() {
        return null;
    }

    public abstract String getElementDisplayName(T var1);

    public ListSetting(String string, String string2, Collection<T> iterable) {
        ListSetting listSetting = iterable2;
        Iterable<T> iterable2 = iterable;
        iterable = listSetting;
        super(string, string2, 5 >> 3, (Collection<T>)iterable2);
    }

    public void setToggled(boolean bl) {
        long l = longValue ^ 0x7B28CFC7570AL;
        boolean bl2 = bl;
        ListSetting listSetting = this;
        ((ListSetting$ListHolder)listSetting.getValue()).atomicBoolean.set(bl2);
    }

    public boolean isToggleable() {
        long l = longValue ^ 0x278D516CC09DL;
        return this.boolValue;
    }

    public abstract T parseElement(String var1);

    @Override
    public Iterator<T> iterator() {
        long l = longValue ^ 0x5E13C4B58BC4L;
        return this.getList().iterator();
    }

    public boolean isToggled() {
        boolean bl;
        block4: {
            block5: {
                boolean bl2;
                block2: {
                    block3: {
                        long l = longValue ^ 0x4A16CC7DF0C0L;
                        boolean bl3 = BooleanSetting.getBool_12();
                        bl2 = this.boolValue;
                        if (!bl3) break block2;
                        if (!bl2) break block3;
                        bl = ((ListSetting$ListHolder)this.getValue()).atomicBoolean.get();
                        if (!bl3) break block4;
                        if (!bl) break block5;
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
    public ListSetting<T> setVisibility(BooleanSupplier object) {
        ListSetting listSetting = object2;
        Object object2 = object;
        object = listSetting;
        return (ListSetting)super.setVisibility((BooleanSupplier)object2);
    }

    public abstract T deserializeElement(JsonElement var1);

    public static void setStringArray_28(String[] stringArray) {
        listOfString = stringArray;
    }

    public static String[] getStringArray_27() {
        return listOfString;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ListSetting.longValue = VectorUtil.calcUtil3_2(-3240450930157683956L, 7360448880117293902L, MethodHandles.lookup().lookupClass()).calcLong_10(232259583782754L);
                var9 = ListSetting.longValue ^ 129030437946332L;
                ListSetting.listOfObject = new Object[111];
                ListSetting.listOfString_3 = new String[111];
                ListSetting.doVoid_1192();
                ListSetting.map = new HashMap<K, V>(13);
                ListSetting.setStringArray_28(null);
                var0_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[18];
                var5_4 = 0;
                var4_5 = "p\u007f\u00e9Z+\u00e3\u000b\u00e0\u0019\u0007\u0086D\u0011\u001a\u00f2\u0088\u0010\u00e2\u00e3\u0011s!:\u0097Y\u00a6 \u00cd\u009e,\u008b\u00bf\u00ce(\u00d6s\u0089\u0096\u00ce\u0098\u00f8\u00da\u00e3\u0089\u00e1R\u00d2GL&'\u00ec\u0096\u00fe\u0097\u00f7\t'\u00bf\u00f4\fk)\u00e8a\u00a3\u00d4o\u009bC\u0080X\u00f5\u00f7\u0010n)9\u009e\u0013\u0095\u00ab\u0014x\u00a6\u00e3\u00e4\u00e4\u00a6S\u0086\u0010P\u0018\u00cb\u0011\u00ce\u00bc\u00c3\u00beAA\u00a5ro\u00b6$\u0096\u0010kEiH\u00c1\u00ca\u00cd|\u009f\u009b\u00e5f\\\u00ce\u007f\u00a4\u0010K\u00cf\u008f@kWx\u0097\u009f\u0088\u00e0\u00c4\u00bbT7\u00c4\u0010\u0012\u0096yG\u00f6!\u00f9\u009b\u00b7\u000e\u001ed\u00bb\u00b1Fx\u0010\u0014\u007f\f\u00f0\u0011\u00f8~W8\u0085\u00c2Q\u00ee\u00e2\u00c8\u008d\u0010\u00c7y\u00f3\u00f1\u0087\u008b\u00f2Y\u0085\u00d6\u0000\u000e\u0083\t\u00f0\u0003\u0010\u009e\u00e5\u009f\u0094w\u00f0\u00ed\u00ea\u00e1\u001fwK\u0010?\u00b6\u00cd8\u00f2r\u00d8\u009c\u009b\u00d8\u00de\u00bc\u00ab3\u008f\u00ebP\u00a7\u00ee\u00c0\u00ad\u0083I\u00c4\u00bd-\u00d6\u00f1()D$\u008b\u001aY\u009ep~\u007f\u008f\u0013rn\u008d!\u0093\u0014\u00b8Vs\u001eV-\u0015U\u0093\u00d5\u00b1\u00e8\u00f3(\u00cdN\u0084i\u00fb.\u00da\u0096r`\u00b8\u00acv\"eQ\u0096\u0011\u00d2\u009f\u00d3\u008a\u00a5T\u00c3\u00a7\u00a3o\u00d0u|\u001e\u00c6@\u0091\u00e7A\u00f9\u0001t\u0010_\u00b6a\u0084\b\u009dT+\u00e7\u00ce\u00cbUt\u00b8.\u009a\u0010\u0000\u00cb\r\u00b0\u0091\u00a3\u00b3+\u00fa\u00cb\u00e5R\u00e4\u0085\u001e\u000f\u0018\u00f8\u00a5\t4\u0002>\u00c6\u00c1\u00e4\u00d9\u00a34J~\u0012\b\u00d2\u00db\u00f8->\u0016\u0006\u00bd";
                var6_6 = "p\u007f\u00e9Z+\u00e3\u000b\u00e0\u0019\u0007\u0086D\u0011\u001a\u00f2\u0088\u0010\u00e2\u00e3\u0011s!:\u0097Y\u00a6 \u00cd\u009e,\u008b\u00bf\u00ce(\u00d6s\u0089\u0096\u00ce\u0098\u00f8\u00da\u00e3\u0089\u00e1R\u00d2GL&'\u00ec\u0096\u00fe\u0097\u00f7\t'\u00bf\u00f4\fk)\u00e8a\u00a3\u00d4o\u009bC\u0080X\u00f5\u00f7\u0010n)9\u009e\u0013\u0095\u00ab\u0014x\u00a6\u00e3\u00e4\u00e4\u00a6S\u0086\u0010P\u0018\u00cb\u0011\u00ce\u00bc\u00c3\u00beAA\u00a5ro\u00b6$\u0096\u0010kEiH\u00c1\u00ca\u00cd|\u009f\u009b\u00e5f\\\u00ce\u007f\u00a4\u0010K\u00cf\u008f@kWx\u0097\u009f\u0088\u00e0\u00c4\u00bbT7\u00c4\u0010\u0012\u0096yG\u00f6!\u00f9\u009b\u00b7\u000e\u001ed\u00bb\u00b1Fx\u0010\u0014\u007f\f\u00f0\u0011\u00f8~W8\u0085\u00c2Q\u00ee\u00e2\u00c8\u008d\u0010\u00c7y\u00f3\u00f1\u0087\u008b\u00f2Y\u0085\u00d6\u0000\u000e\u0083\t\u00f0\u0003\u0010\u009e\u00e5\u009f\u0094w\u00f0\u00ed\u00ea\u00e1\u001fwK\u0010?\u00b6\u00cd8\u00f2r\u00d8\u009c\u009b\u00d8\u00de\u00bc\u00ab3\u008f\u00ebP\u00a7\u00ee\u00c0\u00ad\u0083I\u00c4\u00bd-\u00d6\u00f1()D$\u008b\u001aY\u009ep~\u007f\u008f\u0013rn\u008d!\u0093\u0014\u00b8Vs\u001eV-\u0015U\u0093\u00d5\u00b1\u00e8\u00f3(\u00cdN\u0084i\u00fb.\u00da\u0096r`\u00b8\u00acv\"eQ\u0096\u0011\u00d2\u009f\u00d3\u008a\u00a5T\u00c3\u00a7\u00a3o\u00d0u|\u001e\u00c6@\u0091\u00e7A\u00f9\u0001t\u0010_\u00b6a\u0084\b\u009dT+\u00e7\u00ce\u00cbUt\u00b8.\u009a\u0010\u0000\u00cb\r\u00b0\u0091\u00a3\u00b3+\u00fa\u00cb\u00e5R\u00e4\u0085\u001e\u000f\u0018\u00f8\u00a5\t4\u0002>\u00c6\u00c1\u00e4\u00d9\u00a34J~\u0012\b\u00d2\u00db\u00f8->\u0016\u0006\u00bd".length();
                var3_7 = 16;
                var2_8 = -1;
lbl24:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = ListSetting.calcString_1229(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u000f\u0010dW\u00f0\u0094\u008a}\u00e9\u00be\u00a24^\u009b\u0098\u009f\u0010>1\u00feC\u0085\u0012r{\n,4\u000bY]u\u00ac";
                    var6_6 = "\u000f\u0010dW\u00f0\u0094\u008a}\u00e9\u00be\u00a24^\u009b\u0098\u009f\u0010>1\u00feC\u0085\u0012r{\n,4\u000bY]u\u00ac".length();
                    var3_7 = 16;
                    var2_8 = -1;
lbl38:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_8;
                        v4 = var4_5.substring(v6, v6 + var3_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl43:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = ListSetting.calcString_1229(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        ListSetting.listOfString_1 = var7_3;
        ListSetting.listOfString_2 = new String[18];
        ListSetting.listOfString_1[9] = "\u009a{\u00ae\u00a6a\u00b0\u0090q";
        ListSetting.listOfString_1[13] = "x\u00aa\u00ca\u00d3[\u00bd\u00a4\u008c";
        ListSetting.listOfString_1[14] = "\u00f4\u00f3\u0086p\u00e8X9I";
        ListSetting.listOfString_3[7] = "java/lang/Void";
        ListSetting.listOfString_3[8] = "java/lang/Boolean";
        ListSetting.listOfString_3[30] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_577(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1229(byte[] byArray) {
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

    private static String calcString_1230(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7C63;
        if (listOfString_2[n2] == null) {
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
            byte[] byArray2 = listOfString_1[n2].getBytes("ISO-8859-1");
            ListSetting.listOfString_2[n2] = ListSetting.calcString_1229(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_2[n2];
    }

    private static Object calcObject_1499(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListSetting.calcString_1230(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1705(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1483(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_3[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 29;
            case 1 -> 32;
            case 2 -> 11;
            case 3 -> 27;
            case 4 -> 21;
            case 5 -> 45;
            case 6 -> 0;
            case 7 -> 41;
            case 8 -> 37;
            case 9 -> 59;
            case 10 -> 6;
            case 11 -> 8;
            case 12 -> 19;
            case 13 -> 17;
            case 14 -> 20;
            case 15 -> 57;
            case 16 -> 46;
            case 17 -> 30;
            case 18 -> 35;
            case 19 -> 58;
            case 20 -> 3;
            case 21 -> 50;
            case 22 -> 36;
            case 23 -> 48;
            case 24 -> 26;
            case 25 -> 53;
            case 26 -> 7;
            case 27 -> 18;
            case 28 -> 15;
            case 29 -> 62;
            case 30 -> 9;
            case 31 -> 60;
            case 32 -> 39;
            case 33 -> 61;
            case 34 -> 16;
            case 35 -> 49;
            case 36 -> 24;
            case 37 -> 43;
            case 38 -> 52;
            case 39 -> 33;
            case 40 -> 40;
            case 41 -> 34;
            case 42 -> 23;
            case 43 -> 63;
            case 44 -> 44;
            case 45 -> 1;
            case 46 -> 51;
            case 47 -> 28;
            case 48 -> 12;
            case 49 -> 2;
            case 50 -> 31;
            case 51 -> 38;
            case 52 -> 55;
            case 53 -> 14;
            case 54 -> 5;
            case 55 -> 42;
            case 56 -> 10;
            case 57 -> 4;
            case 58 -> 13;
            case 59 -> 47;
            case 60 -> 25;
            case 61 -> 22;
            case 62 -> 56;
            default -> 54;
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
        ListSetting.listOfString_3[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1192() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\r~?{\u001bp\u0013v%4Vj\t|<hG`\tkg{Aj\nv*4tq\br ywj\bs,{[";
        objectArray[1] = "yo&\u0016l\\r`7Y\u0011Dag>\u0010";
        objectArray[2] = "FL\u0014\u000e2,ZV\u0016R(8JU]C/+L\u0010\u0000E4-@P\u0014\u000e\u0013<]J\u001aN'";
        objectArray[3] = "^YNO*CUV_\u0000KM^][Z";
        objectArray[4] = "M a\f=fQ:cP'rA9(A aG|uG;gK<a\f\u0003zQ&UG;gK<a\u0006\u0003zQ&NM#wG ";
        objectArray[5] = "WE-]goK_/\u0001}{[\\d\u0010zh]\u00199\u0016anQY-]YsKC\u0019\u0016anQY-";
        objectArray[6] = "\u0011&b4+zd\u0006i;:5\u0019\u001ez<3|q";
        objectArray[7] = Void.TYPE;
        ListSetting.listOfString_3[7] = "java/lang/Void";
        objectArray[8] = Boolean.TYPE;
        ListSetting.listOfString_3[8] = "java/lang/Boolean";
        objectArray[9] = "<67\u0007@v ,5[Zb0/~J]q6j3F_n2*4\u0007sa 0\"HQw\u0010+=DSm7";
        objectArray[10] = "-5\u0012\u001ap%1/\u0010Fj1!,[Wm\"'i\u0006Qv$+)\u0012\u001a@?-+\u0010Ul\u0003'3\u0001]l7";
        objectArray[11] = "f=4\fX\u0003f=#PT\f|v#NT\u0019{\u0007q\u0017\u0004";
        objectArray[12] = "z\u001eX$0\u001dv\u0016Yoy\u0015j\u001e[$\u001d\u0001v\u001ftx%\u0013`";
        objectArray[13] = "aTb\u0000a\"m\\cK(*qTa\u0000L>mUJBc gU{";
        objectArray[14] = "W>jf\u0019\u0017\\1{)u\u0014R3yfY";
        objectArray[15] = "\rQ\u0010N\u001fr\u0011K\u0012\u0012\u0005f\u0001HY\u0003\u0001n\u0007M\u0003N\fw\u000b\r\u0002\tCp\u000bM\u0013\u000f\u001a)5J\u0019\u0004\u0002p4J\u0012\u0017%f\fG\u001b\u0005\u001fE\u0003P\u0012";
        objectArray[16] = "KFI/'\u0013UNS`@\u0012DU^:f\u0014";
        objectArray[17] = "Z%\u001c&T=V-\u001dm\u001d5J%\u001f&y!V$>jY7Z>";
        objectArray[18] = "\u000f9m\u001f+K\u00111wPFQ\t4~\u001dqW\n6";
        objectArray[19] = "yGO\u00050se]MY*gu^\u0006H-ts\u001bKD/kw[L\u0005#tq@EN,r8f\\Y+hqvI[6sdP";
        objectArray[20] = "sQ\u0005\u0016\u0002/mY\u001fYJ/wS\u0007\u001eC47s\u001c\u0019_/tU\u0001";
        objectArray[21] = "K\u000f\u001f7\u0002ZU\u0007\u0005xm]S\u000f\u0010%";
        objectArray[22] = "5\"$|?t@\u0002/s.;!\f$x*aU";
        objectArray[23] = "a=k\br,\u007f5qG\u00100x(";
        objectArray[24] = "! ?\u0006KVT\u00004\tZ\u0019)\u0018'\u000eSPA";
        objectArray[25] = "9eT}\u0018D5mU6QL)eW}5X5di!\u0016F3~P%\u001a";
        objectArray[26] = "{x\u0019\u0002vggb\u001b^lswaPOk`q$\u0017Bpwfl\u001fOaa:C0Miwp";
        objectArray[27] = "I8F&?5U\"Dz%!E!\u000fk\"2CdGm,4S8D&\u0004\u0006C+U}?%";
        objectArray[28] = "8}6@x\u007fM]=Oi00E.H`yX";
        objectArray[29] = "W|\u0018A8\u000fIt\u0002\u000eW\bO|\u0017l\u007f\tI";
        objectArray[30] = Integer.TYPE;
        ListSetting.listOfString_3[30] = "java/lang/Integer";
        objectArray[31] = "5\u0003/\u0001\f@+\u000b5ND@1\u0001-\tM[q 6\u000fNP>\f\n\u0015RE3\u000b<\u0012";
        objectArray[32] = "\"#\u000eEZ\\),\u001f\n&E&,\u0019F\u0018U";
        objectArray[33] = "\bV6B!c]\u0001o\u001bQ{IXk\u0007Q9[\u00003\u000b2l\fYj{3~XZa\u0014>rC\f\n";
        objectArray[34] = "\u0017\u001c\u001d0_\u0011\u001b\u0018DJFB\n}\u001d/\u0001V\u0015\u0014\\4YMv@\u0019)\u0000\u0017\u0019\u000fG-Y/";
        objectArray[35] = "\u0005(\u0016\u0011\t6\u0004:U\u001bkg[5\u0010]\u000eaFS\u0006K\u0005bG5\u000bP\u0006u";
        objectArray[36] = "s1# *ir#`*H?'$7l,/\u0014#:l%Spq;.*lvz's";
        objectArray[37] = "\u001enA (R\u0019m\u0018(SX\u0011='bhTB3\u0018dcH\u001fQ\u001a=oH\u001e8[&7S}";
        objectArray[38] = "\bV\u001a[Q\u0012\u0004J\u0001\n1B\u0013q\u0018\u0001UN\u0001]\u007f[T\u001f\u0011X\u0016\u001aOG\n;";
        objectArray[39] = "v'5Ju7c~vK\u001e8q,GL%4\"\"xJ.(\u007f@z\u0013\"(~);\bz3\u001d";
        objectArray[40] = "c\f\f\u00113!a\r\u000fHT+>:SB2#5qVHe<1A\u000f@:\"XJN\u0014n+5HO\u00177L";
        objectArray[41] = "yGz\u0004\u0000W'\u0019*T;X%JF^Y\u000f5\u001a+\u000fCJ2&{VX\fqI4\b\\UI";
        objectArray[42] = "r7\u0017sy_ybG~DL~w`~?[wb]Y-F~\u000b\u0015ux\u001ach@\"!C\u0013";
        objectArray[43] = "\u0017\b\"V!\u0012\u0016\u001aa\\CGC\u000f\u0001\u000e'UCse\\&\u0017LLcW:J.";
        objectArray[44] = "4\ty`8\u00175\u001b:jZB`\u000eH<4Dp\u0016x\u000f3Ip\u001f\u0004kaH2\u0010;mjTor";
        objectArray[45] = "\u001d\u0007sp\u001fq\u0011\u0003*\n\u0012\"\u0000fsoA6\u001f\u000f2t\u0019-|";
        objectArray[46] = "SdG\u001bI?Xa\u0000\u00105r:>UM\f.Yk\u0002\u0014U^\u0003m\u0003HE=V:Z\u00115";
        objectArray[47] = "}\n@JsW(]\u0019\u0013\u0003Y\"\f\u0007,bH$`E\u0019?\r4\u0003\u0010NfTD]\u0019OzW-\u001c\u0002\u0017a4";
        objectArray[48] = "\u000b'i\u0012/W\u001e~*\u0013DK\r%|P)1Z{~\u0011&\u000e\\pbLD\f\u0005|bM-M\u001e$y.";
        objectArray[49] = "-?\b!8a8fK Sn*43y7\u0007-?\b!8a8fK S:#d\u0003~:{8<\u0018\u001d";
        objectArray[50] = "VFQ,\u0015\u000b\u0003\u0011\bue\u0013\u0012F\u0016i\u001f\t\tCmq[\u000f\u0001M\u0001e^R\u0017,\t+\u0002\u0006\u000e@\u001d._\u0010o\u0015\u0007)\\\u0018\f@Pp\u0005h";
        objectArray[51] = "g<\u001a'x\u0019reY&\u0013\u0014k=\u0014rr\u0019w[R v@ndT+j\u001d\ff\r'j\u001ce'\u0016\u007fq\u007f";
        objectArray[52] = "\\'?\u001e\u001e\u0017Z j\u0015g\fZ4VH\rY\u000f(5\u001dZ\u0000VXg\u0013Y\u0019\n56\t\u001c\u001e6eo\u0012Z]Y*1\u0016\u0003e";
        objectArray[53] = "\u001f\u001fB~1bMR^eNy\fNAk2\u007f\n#Q2/v\u000e\\\u000bk\u007fdp";
        objectArray[54] = "U=u\u001fq<W<vF\u0016>\u0003<\u000eDm-n+-W*:\b>t\u0014+Q";
        objectArray[55] = "m\u0006kZ_7$\u00137\u0011d\u0569V\r6\u0016\u001e0h\u00012O";
        objectArray[56] = "Y;:!/a[:9xHebyud(0\u0001?ckp\f]6z{to\u001b u#H";
        objectArray[57] = "\u0006S\u0003\u001fm7\u001aY\fJ\u0013yj\u0007W\u0019*%\tR\u0000@sUST\u0001\u001cc6\u0006\u0003XE\u0013";
        objectArray[58] = "{$\u0015Q5\\&%UZD\u0289D)@\t=V-h[Q&5";
        objectArray[59] = "Bl9\u001bz\\C~z\u0011\u0018\u0182{*!\u0016a\u0005\u0012k:NzfF.'\u0017 \t\tp#N\u0018";
        objectArray[60] = "f<?\fk\u000ed=<U\f\u00180=L[w\b' xJm\u0004;A9\\0Z-\"l\u000bi\u0003]z}\t6\u00040x|\noc";
        objectArray[61] = "\u0016B~t\u000bg_W\"?0fLS>\u0005[e_\u0014)cN<\u001c\u0015B";
        objectArray[62] = "g\u0005\u0012|=ce\u0004\u0011%Ze&\u0015D:7T1\u001dJ87E;\u001dH/<b\\FV7!s0\u001cL7\"\u000eb\u0003\\='b8\u0019\\>Z";
        objectArray[63] = "\u0016d#Cw\n\u0017v`I\u0015\u0531/\";NlSFc \u0016w0";
        objectArray[64] = "~Lw!}\"\u007f^4+\u001fb*Lgl\u001f%\"\u000bssvd9Sh\u0010\"!$\n2\u007fm\u007f S\n";
        objectArray[65] = "\u0012]U#uK\u0010\\Vz\u0012^@Z\u0011tLOM]\u0007\u0019+L\u0015\u0019\u001az~\u001bL@j$w\u001aPC\u0003elBK Qs.W\u0012E\u0018fr\u001c)";
        objectArray[66] = "\u001a\rIM\u0016\u0003\u001b\u001f\nGt\u03e2#KQ@\rZJ\nJ\u0018\u00169";
        objectArray[67] = "RK|\u0006\u001aXT\u0011n\u001b\u007f@RDl\u000b8P;\u001dtZ\u0006]R\\o\u0002\u001d>RK|\u0006\u001aXT\u0011n\u001b\u007f";
        objectArray[68] = "o\f\u0018\u0013\u0013-m\r\u001bJt/9\rjM\u0019%9\u0017[e\u0015;,\u0015NX2)1\u001c'\u0013O%k\u0013\u0018\u0015D96q\u001eCHy$\u0012K\u0014\u0011 T";
        objectArray[69] = "0i:\u0006\u0000B2h9_gCfohF\u0006FouwQ*KfqhZ\u001b/:v;@[Bkl~Gg\u00150q:^X\u0013;mg<";
        objectArray[70] = "o`N.\u0011%ig\u001b%h8hcn:*,byn;\u0012>t\u001f\u001e+Tnu|K|\r7\u0005/F}\u0003lcq\u0018-SW";
        objectArray[71] = "=M\u0002esd?L\u0001<\u0014qoJF2YmkUP9h\t?Z\u0001fdjj\rX?\u00143=U\u0002=+56I__";
        objectArray[72] = "-&RNv\u0000x6S\u001b\nX;\u0012\u000b\u0004v1.:\u0004\u0016fX/lQ\u0007\n^|/\u0016\u0000p\f13\r\u007f";
        objectArray[73] = "-\tGA\u0005i/\bD\u0018b\u007f{\b$\u001c\rkr\u0019\u0014{_a*\r\u001b\u0012\u001ezr\u0016xF[g+L\u0017\t\u0005crt";
        objectArray[74] = "\f\u0016U&giYA\f\u007f\u0017nX\u001a\u0006cw\nQB\u000eqvfEGSg\u0017";
        objectArray[75] = "{x\u00046yu2mX}B\u04d2@y_5~{&l\u0006v\u007f";
        objectArray[76] = "By\u0006W2\u0003W EVY\u001fD{\u0013\u00154,Mzt\u0000>\u0017\u0015u\u0012\u0015gT\u0014\u001eI\u000ee\u001cJw\b\u0015=\u0007)";
        objectArray[77] = "X0\n\u001d\u0006w\rgSDvo\u001d3LX\rK\u0000&V$O~]cFG\u001a)\u0004:6\u0019\u0013(\u00189_X\bp\u0003Z";
        objectArray[78] = "@K;f]G\u0012\u0006'}\"VH\u000f3]L=D\u00100&I[QIs'\"R\u0013\u000e>eX\u0000^\u0012%\u001a";
        objectArray[79] = "\u001b\"j[xP\u0019#i\u0002\u001fFM%4\b{\\R2\u0018\u0005rXM9)a%\u0006E`7^#\rY=UP}\u0003\\c8\u0001gF[_";
        objectArray[80] = "s\u001f\u0001!Fpq\u001e\u0002x!f%\u001e`zZ|\"\u0003Zz]lH\u0006ZiFm.\u0007\u0000rC\u001ds\u001f\u0001!Fpq\u001e\u0002x!";
        objectArray[81] = "?{\bm,E=z\u000b4K\u00f5\u0004dI>-CkiE%{(9?TjsGvaP3K";
        objectArray[82] = "\u0017\r2Nd\u0000\u001b\tk4zY-\u0010uU`QvUe\b?N\u0015\u00002Qf>";
        objectArray[83] = "fv?1I~;w\u007f:8\u0362Y{jiAt0:q1Z\u0017d\u007flh\u0000x+!h18";
        objectArray[84] = "\u001bltL^PAvtO#FHxdL_Q_Lx]h[@rlQO<\u001bltL^PAvtO#\u0001\u001ct8\u000fLNBpa7";
        objectArray[85] = "P0V\u001bPeEi\u0015\u001a;h_:M];>\u00024\u0019\u001fTq\\0@'";
        objectArray[86] = "<\u0015-\u001c\u0000v>\u0014.Eg\u01a5\u0007Uw\u001a\u001exn\u0014lB\u0005";
        objectArray[87] = "7V-gkU6Dnm\t\u0006rQ9=i\u0002bc=?u\u0012t@P7wTgI03s\rg";
        objectArray[88] = "I2.?\n\u0013\u0013k~-t\nNr3QNWF=-nH\\Z`O";
        objectArray[89] = "BY\u0003:B*\u001c\u0007Sjy-\u000eUE8\u0005+\b8Ua\u0018\"\fG\u000f8H0r";
        objectArray[90] = "|(a\nb2~)bS\u0005$*)\u0005Pb\"#9\u0005]\u007f>.1?Bh_z0bIf6;+:R\u0005d:jdWhf;i=0";
        objectArray[91] = "\u001cQ\u0017\u001e-\u0002\t\bT\u001fF\u0005\u000b[\u001fK:\u0003\r6\u000f\u0012'\n\tIUKw\u0018w";
        objectArray[92] = "\"\r\n\u001d\u0016h \f\tDqb\u007f;UN\u0017jtpXL\u001fkb\u0016UW\u001c|\u0019KH\u0018KbtII\u001b\u0012\u0005";
        objectArray[93] = "xz%\u0019\r9\"#u\u000bs&{1\u0002\u001a\u0003:\u0012w!K\n%{6:\u0013\u0011F";
        objectArray[94] = "\u0016#Kqv6\u0014\"H(\u00110W3\u001d7|\u0010I3\u001d1Z<H;\u001d-}[\u0013%\u00050l7I?\u00053\u0011eV/\u000f6}?L/\fK";
        objectArray[95] = "\u0018\r\u000b\u001cO\u007f\u0015\u0016\b\u000b4p\u001e\r\b\nH\u0019O]\u0000MV&IV\u001c\u00104$L\u0005XJ[k\u0012\u0001\u0001r";
        objectArray[96] = "d]\u0001nM\nf\\\u00027*\u000e3L>n\u0011\u0002`B\u0001h\u001a\u001e= \u00031\u0016\u001e<IB*N\u0005_";
        objectArray[97] = "N\u0005fLTuI\u0006?D/wQWz]SqW:j\u0004NxSE0]\u001ej-";
        objectArray[98] = "\u001e\f\r\"xI\u001c\r\u000e{\u001fO_\u001c[drmI\u001dy\u007fzAL\u0017^\u0018!_T\nOt{ET\t2&dU^\f^|~U]q";
        objectArray[99] = "\u0007\u0003U_N_\u0006\u0011\u0016U,\nS\u0004d\u000fW\u001dZ\u0011Y(E\u0000Sx\u0011\u0004\u0010\\N\u001bDSI\u0005>";
        objectArray[100] = "fT<\u001afW<N<\u0019\u001bR4C\u0004\u0005zR#B6ayE1I&\u000etI*\u001fM\\\"Xe\u0017\"\u0013|\\</";
        objectArray[101] = "B[j\u001d\fxNGqLl&OJF[&.ERbI\nI\u001fS3Y\u000f ^HkBl";
        objectArray[102] = "G]\u0017M0QAZBFIL@^~\u001b#\u001f\u0014R\u001dNtFM\"O@w_\u0011O\u001eZ2X-";
        objectArray[103] = "\u001eH|Cc|CI<H\u0012t!E)\u001bkvH\u00042Cp\u0015";
        objectArray[104] = "=^\f-@\u001b?_\u000ft'\rk_svK\u001akE3*BJ\u007f@ZkY\u0012d#\bj\u0018LaN\nk\u001b\u0015\u0006";
        objectArray[105] = "t4'`\u0001%v5$9f#+$q fuv*%b\t:(.|Z";
        objectArray[106] = "'\u0010$iH#!\u0017qb11$\u0014M?[mt\u001f.j\f4-opc\r(.\u00061xU3M";
        objectArray[107] = "\u001b5?]\u001f%J/zZ#'G+HZi/M3lHEH\u00172=X@!V)eC#";
        objectArray[108] = "\u0000R9\u007fQ\u0004\u0001@zu3EDC\u001f#OBXO+53Q\u0005P81I\u0003HL#";
        objectArray[109] = "^\b\u000b3\u007fA\\\t\bj\u0018G\u001f\u0018]uuh\u0004\u000eHB\u007fI\u0000\u001cRe\u0018\u0012\u001e\u0004OttH\u0004\u0004L\t&W\u0014\u000eIe|M\u0014\r4";
        Object[] objectArray2 = objectArray;
        objectArray[110] = "\u000f\u0007zs\u0003\u0019\t\u0000/xz\u0002\t\u0014Kf\u001d\u0013\b\u0002omzR\u000fD*l\u0019\u0007X\u001ds\u001c\u0013\u0000\b\u0018vz\u0015Z\u001a\u0005\u0013!C\bX@|n\u001d\f\u0001x";
    }

    private static Class calcClass_1073(long l, long l2) {
        Class<?> clazz = null;
        int n = ListSetting.calcInt_1483(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListSetting.listOfObject[n] = clazz = RenameBridge.forName(listOfString_3[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3219(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3220(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3221(long l, long l2) {
        int n = ListSetting.calcInt_1483(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_3[n];
            int n2 = string.indexOf(8);
            Class clazz = ListSetting.calcClass_1073(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListSetting.calcClass_1073(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListSetting.calcField_3219(clazz3, string2, clazz2)) != null) {
                    ListSetting.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListSetting.calcField_3220(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListSetting.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListSetting.calcClass_1073(213323652958267L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3219(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3220(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3221(long l, long l2) {
        int n = ListSetting.calcInt_1483(l, l2);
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
                String string2 = listOfString_3[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListSetting.calcClass_1073(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListSetting.calcClass_1073(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListSetting.calcMethod_3219(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListSetting.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListSetting.calcClass_1073(213323652958267L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListSetting.calcMethod_3220(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListSetting.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListSetting.calcClass_1073(213323652958267L, 0L);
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

    private static MethodHandle calcMethodHandle_1073(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cc' || c == 'G' || c == 'a' || c == '\u00d2') {
                field = ListSetting.calcField_3221(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'G' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'a' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListSetting.calcMethod_3221(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'X' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1500(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListSetting.calcMethodHandle_1073(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1706(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListSetting.class, "calcObject_1499", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListSetting.class, "calcObject_1500", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

