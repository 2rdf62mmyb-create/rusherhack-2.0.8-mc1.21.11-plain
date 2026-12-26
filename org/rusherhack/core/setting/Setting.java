/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting$1;
import org.rusherhack.local.LocalAccess;

public abstract class Setting<T>
implements IFeature,
IHideable,
JsonSerializable {
    public T defaultValue;
    public boolean shouldSerialize;
    public String displayName;
    public Setting<?> parent;
    public boolean hidden;
    public IFeature attachedFeature;
    public BooleanSupplier visibilityTest;
    public boolean shouldHaveCommand;
    public final List<Setting<?>> subSettings;
    public Consumer<T> consumer;
    public T value;
    public String description;
    public final String name;
    private static boolean boolValue;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public abstract T parseValue(String var1, boolean var2);

    public Consumer<T> getConsumer() {
        long l = longValue ^ 0x53037CF39D97L;
        return this.consumer;
    }

    public void reset(boolean bl) {
        Setting setting;
        long l = longValue ^ 0x6B1B183852E3L;
        boolean bl2 = bl;
        Setting setting2 = setting = this;
        setting2.setValue(setting2.defaultValue);
        if (bl2) {
            Iterator<Setting<?>> iterator;
            Iterator<Setting<?>> iterator2 = iterator = setting.subSettings.iterator();
            while (iterator2.hasNext()) {
                iterator.next().reset(5 >> 2);
                iterator2 = iterator;
            }
        }
    }

    public Setting(String object, String string, T t) {
        long l = longValue ^ 0x3797AD41D6C9L;
        Setting setting = object2;
        Object object2 = object;
        Object object3 = object = setting;
        Object object4 = object;
        Object object5 = object;
        object();
        ((Setting)object5).displayName = "";
        ((Setting)object5).description = "";
        ((Setting)object4).hidden = 3 & 4;
        Object object6 = object;
        ((Setting)object4).subSettings = new ArrayList();
        ((Setting)object4).parent = null;
        ((Setting)object3).attachedFeature = null;
        ((Setting)object3).consumer = null;
        ((Setting)object3).visibilityTest = () -> (4 ^ 5) != 0;
        Object object7 = object;
        Object object8 = object;
        ((Setting)object8).shouldSerialize = 3 >> 1;
        ((Setting)object8).shouldHaveCommand = 3 >> 1;
        ((Setting)object7).displayName = object2;
        ((Setting)object7).name = ((String)object2).toLowerCase().replace(" ", "_");
        ((Setting)object).description = string;
        ((Setting)object).defaultValue = t;
        ((Setting)object).value = ((Setting)object).defaultValue;
    }

    public Setting<T> onChange(Runnable object) {
        long l = longValue ^ 0x5073869102FCL;
        Setting setting = object2;
        Object object2 = object;
        object = setting;
        return ((Setting)object).onChange(arg_0 -> Setting.lambda$onChange$1((Runnable)object2, arg_0));
    }

    public void setAttachedFeature(IFeature iFeature) {
        long l = longValue ^ 0x16116C32EAF2L;
        Setting setting = this;
        setting.attachedFeature = iFeature;
        Object object = this = setting.getSubSettings().iterator();
        while (object.hasNext()) {
            ((Setting)this.next()).setAttachedFeature(iFeature);
            object = this;
        }
    }

    @Override
    public boolean reset() {
        long l = longValue ^ 0x752A4F37A9A9L;
        boolean bl = 3 >> 1;
        this.reset(bl);
        return bl;
    }

    public Setting<T> setShouldHaveCommand(boolean bl) {
        long l = longValue ^ 0xC7A83A0D85AL;
        boolean bl2 = bl;
        Setting setting = this;
        setting.shouldHaveCommand = bl2;
        return setting;
    }

    public void setValueObj(Object object) {
        long l = longValue ^ 0x4EE52BCCF28CL;
        Setting setting = object2;
        Object object2 = object;
        object = setting;
        ((Setting)object).setValue(object2);
    }

    /*
     * WARNING - void declaration
     */
    private boolean calcBool_186(JsonElement object) {
        boolean bl;
        block11: {
            void var7_5;
            Object object2;
            long l = longValue ^ 0x688DE09DFBEDL;
            boolean bl2 = BooleanSetting.getBool_12();
            Setting setting = object2;
            object2 = object;
            object = setting;
            boolean bl3 = object2.isJsonArray();
            if (bl2) {
                if (!bl3) {
                    return (2 & 5) != 0;
                }
                bl3 = false;
            }
            boolean bl4 = bl3;
            object2 = object2.getAsJsonArray().iterator();
            block0: while (true) {
                Object object3 = object2;
                while (object3.hasNext()) {
                    int n;
                    boolean bl5;
                    Object object4;
                    JsonElement jsonElement;
                    JsonElement jsonElement2 = (JsonElement)object2.next();
                    if (bl2) {
                        bl = jsonElement2.isJsonObject();
                        if (!bl2) break block11;
                        if (!bl) {
                            object3 = object2;
                            continue;
                        }
                        jsonElement2 = jsonElement;
                    }
                    JsonObject jsonObject = jsonElement2.getAsJsonObject();
                    long cfr_ignored_0 = 0x673A309D7CDD1AB0L ^ l;
                    String string = "name";
                    if (bl2) {
                        if (!jsonObject.has(string)) continue block0;
                        jsonObject = object4;
                        long cfr_ignored_1 = 0x3F89CBC8F8FC1F7AL ^ l;
                        string = "name";
                    }
                    object4 = jsonObject.get(string).getAsString();
                    Iterator<Setting<?>> iterator = ((Setting)object).subSettings.iterator();
                    block2: while (true) {
                        if (!iterator.hasNext()) continue block0;
                        Setting<?> setting2 = iterator.next();
                        bl5 = setting2.getName().equalsIgnoreCase((String)object4);
                        do {
                            if (!bl5) continue block2;
                            bl5 = setting2.deserialize(jsonElement);
                        } while (!bl2);
                        break;
                    }
                    if (bl2) {
                        if (!bl5) continue block0;
                        n = 4 ^ 5;
                    }
                    var7_5 = n;
                    if (!bl2) break block0;
                    continue block0;
                }
                break;
            }
            bl = var7_5;
        }
        return bl;
    }

    public List<Setting<?>> getSubSettings() {
        long l = longValue ^ 0xEF54F50ABB3L;
        return this.subSettings;
    }

    @Override
    public String getDescription() {
        long l = longValue ^ 0x4F121109AC3DL;
        return this.description;
    }

    public void setParent(Setting<?> setting) {
        long l = longValue ^ 0x6E0803D3681CL;
        Setting<?> setting2 = setting3;
        Setting<?> setting3 = setting;
        setting = setting2;
        setting.parent = setting3;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean deserialize(JsonElement var1_1) {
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

    private JsonElement getJsonElement() {
        long l = longValue ^ 0x6FBD8CF8DFACL;
        Setting setting = iterator;
        JsonArray jsonArray = new JsonArray();
        Iterator<Setting<?>> iterator = setting.subSettings.iterator();
        boolean bl = BooleanSetting.getBool_12();
        block0: while (true) {
            boolean bl2 = iterator.hasNext();
            while (bl2) {
                Setting setting2 = (Setting)iterator.next();
                bl2 = setting2.shouldSerialize(5 >> 3);
                if (!bl) continue;
                if (!bl2) continue block0;
                jsonArray.add(setting2.serialize());
                if (!bl) break block0;
                continue block0;
            }
            break;
        }
        return jsonArray;
    }

    public Setting(String string, T object) {
        Setting setting = setting2;
        Setting<T> setting2 = object;
        object = setting;
        super(string, "", (Setting)setting2);
    }

    public String getFullName() {
        long l = longValue ^ 0x7B3ADF010483L;
        boolean bl = BooleanSetting.getBool_12();
        Setting setting = this.parent;
        if (bl) {
            if (setting != null) {
                return this.parent.getFullName() + "." + this.name;
            }
            setting = this;
        }
        return setting.name;
    }

    public AbstractCommand createCommand(AbstractCommand iHideable) {
        Setting setting = iFeature;
        IFeature iFeature = iHideable;
        IHideable iHideable2 = iHideable = setting;
        return new Setting$1((Setting)iHideable2, (AbstractCommand)iFeature, (Setting)iHideable2);
    }

    @Override
    public JsonElement serialize() {
        block3: {
            Setting setting;
            String string;
            Setting setting2;
            block2: {
                long l = longValue ^ 0x26DCA5D5CB4DL;
                Setting setting3 = setting4;
                Setting setting4 = new JsonObject();
                boolean bl = BooleanSetting.getBool_12();
                long cfr_ignored_0 = 0x79E096A058763AFL ^ l;
                Setting setting5 = setting4;
                setting2 = setting5;
                long cfr_ignored_1 = 0x79C65390623F6714L ^ l;
                setting5.addProperty("name", setting3.getName());
                string = "$#''";
                setting = setting3;
                if (!bl) break block2;
                setting2.add(string, setting.serializeValue());
                if (setting.subSettings.isEmpty()) break block3;
                setting2 = setting4;
                long cfr_ignored_2 = 0x292D7BC570FE0584L ^ l;
                string = "subSettings";
                setting = setting3;
            }
            setting2.add(string, setting.getJsonElement());
        }
        return setting4;
    }

    public void addSubSettings(Setting<?> ... settingArray) {
        int n;
        long l = longValue ^ 0x4D2BF62B751L;
        Setting<?>[] settingArray2 = settingArray3;
        Setting<?>[] settingArray3 = settingArray;
        settingArray = settingArray2;
        settingArray.subSettings.addAll(Arrays.asList(settingArray3));
        int n2 = settingArray3.length;
        int n3 = n = 3 ^ 3;
        while (n3 < n2) {
            settingArray3[n++].parent = settingArray;
            n3 = n;
        }
    }

    public abstract boolean deserializeValue(JsonElement var1);

    public Setting<T> setVisibility(BooleanSupplier object) {
        long l = longValue ^ 0x4FB7AA00348FL;
        Setting setting = object2;
        Object object2 = object;
        object = setting;
        ((Setting)object).visibilityTest = object2;
        return object;
    }

    public Setting<T> onChange(Consumer<T> object) {
        long l = longValue ^ 0x3E737E5CE7BDL;
        Setting setting = object2;
        Object object2 = object;
        object = setting;
        ((Setting)object).consumer = object2;
        return object;
    }

    public T getDefaultValue() {
        long l = longValue ^ 0x1D6927C9AF36L;
        return this.defaultValue;
    }

    public Setting<T> setDescription(String object) {
        long l = longValue ^ 0x1B9348EEBD8CL;
        Setting setting = object2;
        Object object2 = object;
        object = setting;
        ((Setting)object).description = object2;
        return object;
    }

    @Override
    public String getName() {
        long l = longValue ^ 0x6CC1F2ACE703L;
        return this.name;
    }

    public Setting<?> getSubSetting(String string) {
        long l = longValue ^ 0x73F1D1E91C89L;
        Setting setting = iterator;
        long cfr_ignored_0 = 0x32455953537681F7L ^ l;
        String[] stringArray = string.replace(":", ".").split("\\.");
        String string2 = stringArray[3 >> 2];
        Iterator<Setting<?>> iterator = setting.subSettings.iterator();
        boolean bl = BooleanSetting.isEnabled_2530();
        while (iterator.hasNext()) {
            Setting setting2 = (Setting)iterator.next();
            int n = setting2.getName().equalsIgnoreCase(string2);
            while (n != 0) {
                n = stringArray.length;
                if (bl) continue;
                if (n > 3 >> 1) {
                    return setting2.getSubSetting(string.substring(string2.length() + (3 >> 1)));
                }
                return setting2;
            }
        }
        return null;
    }

    public Setting<?> getParent() {
        long l = longValue ^ 0x646AA8D070AAL;
        return this.parent;
    }

    @Deprecated
    public Setting<T> setChangeAction(Runnable object) {
        long l = longValue ^ 0x708AA9D2366BL;
        Setting setting = object2;
        Object object2 = object;
        object = setting;
        return ((Setting)object).onChange((Runnable)object2);
    }

    public List<Setting<?>> getAllSubSettings() {
        long l = longValue ^ 0x10539BA7E995L;
        Setting setting = this;
        ArrayList arrayList = new ArrayList(setting.subSettings);
        Object object = this = setting.subSettings.iterator();
        while (object.hasNext()) {
            Setting setting2 = (Setting)this.next();
            object = this;
            arrayList.addAll(setting2.getAllSubSettings());
        }
        return arrayList;
    }

    @Override
    public String getReferenceKey() {
        long l = longValue ^ 0x1F0C7D7DF6EFL;
        Setting setting = stringBuilder;
        StringBuilder stringBuilder = new StringBuilder();
        if (setting.attachedFeature != null) {
            stringBuilder.append(setting.attachedFeature.getReferenceKey()).append(".");
        }
        long cfr_ignored_0 = 0x2C7CEB85AB49A022L ^ l;
        return stringBuilder.append("setting.").append(setting.getFullName()).toString();
    }

    private static /* synthetic */ void lambda$onChange$1(Runnable object, Object object2) {
        long l = longValue ^ 0x278B65665D2L;
        Runnable runnable = object;
        object = object2;
        object2 = runnable;
        object2.run();
    }

    @Override
    public String getDisplayName() {
        long l = longValue ^ 0x104FE6B68143L;
        return this.displayName;
    }

    public T getValue() {
        long l = longValue ^ 0x71018B40AF67L;
        return this.value;
    }

    @Override
    public boolean isHidden() {
        boolean bl;
        block4: {
            block5: {
                boolean bl2;
                block2: {
                    block3: {
                        long l = longValue ^ 0x66E2F5254304L;
                        boolean bl3 = BooleanSetting.getBool_12();
                        bl2 = this.hidden;
                        if (!bl3) break block2;
                        if (bl2) break block3;
                        bl = this.visibilityTest.getAsBoolean();
                        if (!bl3) break block4;
                        if (bl) break block5;
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    public boolean shouldHaveCommand() {
        long l = longValue ^ 0x55C3DA2B01CBL;
        return this.shouldHaveCommand;
    }

    public boolean isHiddenByDefault() {
        long l = longValue ^ 0x739852C9507EL;
        return this.hidden;
    }

    public Setting<T> setHidden(boolean bl) {
        long l = longValue ^ 0x5249D53EC566L;
        boolean bl2 = bl;
        Setting setting = this;
        setting.hidden = bl2;
        return setting;
    }

    public void setValue(T object) {
        block3: {
            Consumer<Setting> consumer;
            block4: {
                Object object2;
                boolean bl;
                block2: {
                    long l = longValue ^ 0x2B8A32643441L;
                    bl = BooleanSetting.isEnabled_2530();
                    Setting setting = setting2;
                    Setting<T> setting2 = object;
                    object2 = object = setting;
                    if (bl) break block2;
                    if (((Setting)object2).value == setting2) break block3;
                    object2 = object;
                    ((Setting)object).value = setting2;
                }
                consumer = ((Setting)object2).consumer;
                if (bl) break block4;
                if (consumer == null) break block3;
                consumer = ((Setting)object).consumer;
            }
            consumer.accept(setting2);
        }
    }

    public Setting<T> setShouldSerialize(boolean bl) {
        long l = longValue ^ 0x57C9253BEEFBL;
        boolean bl2 = bl;
        Setting setting = this;
        setting.shouldSerialize = bl2;
        return setting;
    }

    @Override
    public boolean shouldSerialize(boolean bl) {
        long l = longValue ^ 0x343DF99E8A85L;
        boolean bl2 = bl;
        Setting setting = this;
        return setting.shouldSerialize;
    }

    public void setDisplayName(String object) {
        long l = longValue ^ 0x771704159407L;
        Setting setting = object2;
        Object object2 = object;
        object = setting;
        ((Setting)object).displayName = object2;
    }

    public abstract String getDisplayValue();

    public abstract JsonElement serializeValue();

    public static void setBool_49(boolean bl) {
        boolValue = bl;
    }

    public static boolean isEnabled_2549() {
        return boolValue;
    }

    public static boolean isEnabled_2550() {
        boolean bl = Setting.isEnabled_2549();
        return !bl;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                Setting.longValue = VectorUtil.calcUtil3_2(1671508469960309665L, 6361696257606964326L, MethodHandles.lookup().lookupClass()).calcLong_10(226422395352926L);
                var9 = Setting.longValue ^ 42533303858106L;
                Setting.listOfObject = new Object[91];
                Setting.listOfString_2 = new String[91];
                Setting.doVoid_1202();
                Setting.map = new HashMap<K, V>(13);
                Setting.setBool_49(false);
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
                var7_3 = new String[11];
                var5_4 = 0;
                var4_5 = "am\u0085\u00dd\u0098\u009f\u00a3<\u008b\u00cft\u009ahI\u00fdK\u0010\f\n\u00d5\u00b0\r\u00faNOO\u00d2\u009e2m\u0080S\u0007\u0010\n\f\u00e1\u00ca]A\u001d+g\u00e6\u0004\u001d(\u0088\u00e1- \u00b4\u00abo\u0015P\u008e*\u00e64{\u000e\n\u00a4o`mS\u00f1,^\u00c0\u000f[\u00beG\u008d\u008cmk\u00a3W\u0017\u0010\u00b2\u00fb\u00d6\u00d2\t\u00dd\u00e0\u0082\u00ae\u00e7A\u00cb\u00aeff\u00ce\u0010\u00bf\b\u00bf\u00c1\u0018\u008aQ2\u00d9\n#>\u00b7x\u00a9\n \u00a3\u00cf:*B\u00a5\u00cf^\u00a6\u00ea9\u00cc6\u00c0\u00dc\u00d4\u00c9H\u00d7D\u009d\u008a\u007f\u00e3\u008c\u00dfN\u0015s\u00dd\u00b0$ \u00a3\u009e%\u00f9T\u0016\u00a7+\u0011\u0017\u00df2\u0093\u0084_\u00b9\u00fa\u00ff#\u00bem\u0089\u00bfr\u007f\u001b\u00f15\u00d3\u0013\u00fb\u00c2\u0010;\u00cb\u00b3K<W~\u00d6r\u009a0\u00d3\u00e5M\u00f8[";
                var6_6 = "am\u0085\u00dd\u0098\u009f\u00a3<\u008b\u00cft\u009ahI\u00fdK\u0010\f\n\u00d5\u00b0\r\u00faNOO\u00d2\u009e2m\u0080S\u0007\u0010\n\f\u00e1\u00ca]A\u001d+g\u00e6\u0004\u001d(\u0088\u00e1- \u00b4\u00abo\u0015P\u008e*\u00e64{\u000e\n\u00a4o`mS\u00f1,^\u00c0\u000f[\u00beG\u008d\u008cmk\u00a3W\u0017\u0010\u00b2\u00fb\u00d6\u00d2\t\u00dd\u00e0\u0082\u00ae\u00e7A\u00cb\u00aeff\u00ce\u0010\u00bf\b\u00bf\u00c1\u0018\u008aQ2\u00d9\n#>\u00b7x\u00a9\n \u00a3\u00cf:*B\u00a5\u00cf^\u00a6\u00ea9\u00cc6\u00c0\u00dc\u00d4\u00c9H\u00d7D\u009d\u008a\u007f\u00e3\u008c\u00dfN\u0015s\u00dd\u00b0$ \u00a3\u009e%\u00f9T\u0016\u00a7+\u0011\u0017\u00df2\u0093\u0084_\u00b9\u00fa\u00ff#\u00bem\u0089\u00bfr\u007f\u001b\u00f15\u00d3\u0013\u00fb\u00c2\u0010;\u00cb\u00b3K<W~\u00d6r\u009a0\u00d3\u00e5M\u00f8[".length();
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
                    var7_3[var5_4++] = Setting.calcString_1241(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "b\u0091\u0006\u00c02?\u00ad\u0002\u0091a\u0099\u00cd\u00f4#97 `\u00ba\u00cf\u00bf\u0000\u008dC\u00c6v\u0014&\u0018(\u00a0%\u0014\u00a5\u0084\u00ef\u00f5\u00cd\u00fb\u00b5\u00e6~\u00d7\u00ce\u00ccUP\u00bcZ";
                    var6_6 = "b\u0091\u0006\u00c02?\u00ad\u0002\u0091a\u0099\u00cd\u00f4#97 `\u00ba\u00cf\u00bf\u0000\u008dC\u00c6v\u0014&\u0018(\u00a0%\u0014\u00a5\u0084\u00ef\u00f5\u00cd\u00fb\u00b5\u00e6~\u00d7\u00ce\u00ccUP\u00bcZ".length();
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
                    var7_3[var5_4++] = Setting.calcString_1241(var8_9).intern();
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
        Setting.listOfString = var7_3;
        Setting.listOfString_1 = new String[11];
        Setting.listOfString[0] = "\u00cc\u00b6\u00ea/\u008c\u00a9Y\u00ea";
        Setting.listOfString[1] = "\u0084\u00d8/\\&\u00d0,\u0098";
        Setting.listOfString[10] = "Q\u00bf\u00f4\u00e89o\u00e8\u00fd\u0092\u009e\u00d4k1\u008b\u00d56";
        Setting.listOfString_2[1] = "java/lang/Boolean";
        Setting.listOfString_2[2] = "java/lang/Void";
        Setting.listOfString_2[16] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_581(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1241(byte[] byArray) {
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

    private static String calcString_1242(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4D5B;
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
            Setting.listOfString_1[n2] = Setting.calcString_1241(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1512(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Setting.calcString_1242(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1718(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1493(long l, long l2) {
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
            case 0 -> 24;
            case 1 -> 51;
            case 2 -> 38;
            case 3 -> 21;
            case 4 -> 54;
            case 5 -> 11;
            case 6 -> 6;
            case 7 -> 19;
            case 8 -> 27;
            case 9 -> 63;
            case 10 -> 10;
            case 11 -> 53;
            case 12 -> 36;
            case 13 -> 12;
            case 14 -> 3;
            case 15 -> 1;
            case 16 -> 31;
            case 17 -> 44;
            case 18 -> 26;
            case 19 -> 34;
            case 20 -> 60;
            case 21 -> 55;
            case 22 -> 8;
            case 23 -> 43;
            case 24 -> 48;
            case 25 -> 62;
            case 26 -> 7;
            case 27 -> 52;
            case 28 -> 2;
            case 29 -> 13;
            case 30 -> 42;
            case 31 -> 4;
            case 32 -> 14;
            case 33 -> 28;
            case 34 -> 20;
            case 35 -> 30;
            case 36 -> 58;
            case 37 -> 22;
            case 38 -> 39;
            case 39 -> 5;
            case 40 -> 18;
            case 41 -> 56;
            case 42 -> 23;
            case 43 -> 35;
            case 44 -> 41;
            case 45 -> 50;
            case 46 -> 33;
            case 47 -> 17;
            case 48 -> 9;
            case 49 -> 57;
            case 50 -> 29;
            case 51 -> 32;
            case 52 -> 59;
            case 53 -> 46;
            case 54 -> 45;
            case 55 -> 61;
            case 56 -> 15;
            case 57 -> 0;
            case 58 -> 16;
            case 59 -> 40;
            case 60 -> 47;
            case 61 -> 37;
            case 62 -> 25;
            default -> 49;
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
        Setting.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1202() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "<|v>m\u0007 ftbw\u00130e?sp\u00006 buk\u0006:`v>L\u0017'zx~x";
        objectArray[1] = Boolean.TYPE;
        Setting.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        Setting.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "4GD,\u0007U8OEgN]$GG,*I8Fln\u0005W2F]";
        objectArray[4] = "N?\u001fQ)\u0006E0\u000e\u001eT\u001eV7\u0007W";
        objectArray[5] = "\u0010\f\\H/\u0019\f\u0016^\u00145\r\u001c\u0015\u0015\u00051\u0005\u001a\u0010OH4\u0001\u000f\u0012\u0015\u03ee";
        objectArray[6] = "\u0017?(!=&\t72nZ'\u0018,?4|!";
        objectArray[7] = "pO)_[^{@8\u0010:PpK<J";
        objectArray[8] = "\u0014A*H`\u0019\u0018I+\u0003)\u0011\u0004A)HM\u0005\u0018@\u0006\u0014u\u0017\u000e";
        objectArray[9] = "(R5F`\u0016$Z4\r)\u001e8R6FM\n$S\u0017\nm\u001c(I";
        objectArray[10] = "\u0017]9xOq\u000bG;$Ue\u001bDp5Rv\u001d\u0001-3Ip\u0011A9x\u007fk\u0017C;7SW\u001d[*?Sc";
        objectArray[11] = "IcI\u001c\u0001\u0014WkSSc\bPv";
        objectArray[12] = "\u000b\"\u0006O!G\u00178\u0004\u0013;S\u0007;O\u0002?[\u0001>\u0015O:_\u0014<O\u00a0";
        objectArray[13] = "\u0017\u0000@b\u0000m\u0017\u0000W>\fb\rKW \fw\n:\u0005y\\";
        objectArray[14] = "RHX]@\u001f'hSRQPZp@UX\u00192";
        objectArray[15] = ";Xz!\u000040Wknm00K_%_-4Wo%";
        objectArray[16] = Integer.TYPE;
        Setting.listOfString_2[16] = "java/lang/Integer";
        objectArray[17] = "ugSg\nx~hB(w`moKafavjAcV";
        objectArray[18] = "^1Ha \u001aB+J=:\u000eR(\u0001,=\u001dTmI*3\u001bD1Ja\u001b)T\"[: \n";
        objectArray[19] = "\u0013\rbG\u00132\u0018\u0002s\bo+\u0017\u0002uDQ;";
        objectArray[20] = "}\\\u000eQJ\u0014cT\u0014\u001e\u0002\u0014y^\fY\u000b\u000f9\u007f\u0017_\b\u0004vS+E\u0014\u0011{T\u001dB";
        objectArray[21] = "yfGY\u0017\u001agn]\u0016_\u001a}dEQV\u0001=D^VJ\u001a~bC";
        objectArray[22] = "&hF5T\u00018`\\z;\u0006>hI'";
        objectArray[23] = "c\t\\+TS\u0016)W$E\u001cw'\\/AF\u0003";
        objectArray[24] = "d^RS[dzVH\u001c6~bSAQ\u0001xaQ";
        objectArray[25] = "\u0016xN@|\u0003\u0014uG\u0006\u001a\u001cU!\u0017C\u001a\\\u0010}\tY~^\u001dtO?+\u0015\u0010'NMu[Jxv";
        objectArray[26] = "$m\r\u001cKg pD-L0\u007fgKHJ-\u0019qML@n)b\\ON";
        objectArray[27] = "\u0011~/RI@\u0015cfcI\u001dBfi\u0007Y.Eki\u000e%M\u0012k*\\B\u0012\u00125+";
        objectArray[28] = "\u0007C=!L\u0016Z]-:3\n<\u0004z}L\u0014X\u0006wt\nr\u0007\u0002\u007f:U\u0016\u0005\u000fv|3";
        objectArray[29] = "z#)\"h.x\u007fiy\u0011z+)\u0010 st'7v}`v&E)kvp$%(x)hG";
        objectArray[30] = ";o\r\u0013H^f|\u000f\u0012:Wlq#\bxCfk-\u0019XUjqjMYEy4\u0014\u0017HS=\r";
        objectArray[31] = "o\u0004T$\u0012p5\u0015B`+g=\u000b)g\u00166.\u0001Me\u001b?hg\u0013>Ln#\u0001N-NoQ^X;Hm1_KdP\u000e";
        objectArray[32] = "\nGNKY.L]B\u0014?2IPJ@C4O=\fHU)J\f\rM\u0005?5";
        objectArray[33] = "\"4T).@&)\u001d\u00189\u0010x8\u000bt\u0002\u0019a($\u007f'\u0015v#\u0003\u0018{H&+T}\"\t|\"";
        objectArray[34] = "\u0019\u0013\u001cFPY_\t\u0010\u00196MJ\u0005+@R$I\u0015\u001b\u001cW[YV\rB6\u001d\u001eP\f\u001fSD_\n\u0005$";
        objectArray[35] = "I3A\u0010J\u0014M.\b!\u01c2$MzCO\u001dA\u0014;\u0019F&\u001d\u0005%\u0019BF\u001c\u0016z\u0001!";
        objectArray[36] = "&oiq\u0017\u0015\"r @\u0011%*~#;\u001c]\"&;/{\u0014{o)'\u0003\u001c#w=@";
        objectArray[37] = "bCF=\u001e\u0015,_\u0019b\"\u02d1]\u001bN>LV8B\u000fdEm";
        objectArray[38] = "\u0001 \u0013\u000b\u0019\"\u0005=Z:\u001a\u007f@\u001fU^\u0011TU4E:N/\u0004.N^L\"\rh(";
        objectArray[39] = "\u0019rF~b}\u001b\u007fO8\u0004b_%\u0005}~xD ~k~dS4En8iDOE<<fD+G15 \"";
        objectArray[40] = "E&Q'(SA;\u0018\u0016>\u000e\u0003:\u0016\u0016}[A9Qs$\u001a\u001b0j/5\u0004\u001b4\n.&[\u0003W";
        objectArray[41] = "h_MJ,\u001clB\u0004{ M9B\u001b\u001d@\u0015m\u0017\u0018@%L,M\u0011";
        objectArray[42] = "+\u0014\u0017`o\u0003/\t^Ql^j>Q;X^j\u0019M7lH\u0016ZV/aUk\u001cL#>3";
        objectArray[43] = "-\u0003\u0003o;9)\u001eJ^;dk\u0019B?/uq\u0015^^l4(\r^:n9!K";
        objectArray[44] = "w\f\u001cuam*\u001f\u001et\u0013j6,\u0000ruL'\f\u0016~o\u000btVB{(n-\u0017\u0018r\u0013";
        objectArray[45] = "N$\u0014\b\\g\u00145\u0002Lep\u001c+1\n\u0002a\u001d=\u0015\u0001e\"M\u007f\u0016\u0016\u0001 @vPp^$H8\u000f\u0014\\)A~iI\u0014~\u0013$\tH\u0007!\u000bG";
        objectArray[46] = "LcM\u0019WeNnD_1}\u0010\u001a\u0012\u0019\\{<7\u000e\u000b1:Jf\n\u0000U8GoLf";
        objectArray[47] = "\u0004|-B\t!Ro,\tt$\u0011TuB\bM\u0005r(\u0003\r7\u0001lp[tr\u0010nv_\t4\nb)9";
        objectArray[48] = "\n\u0002*`24\u000e\u001fcQ\u01eb\u0004\r\u0011v1,bP\u0002t0^=\u000fJ\u007fj;dN\u0010vQ";
        objectArray[49] = "E0\u000b\t]x\u0018#\t\b/q\u0012.%\u0012me\u00184%\u0013Uw\u000eRQ\u000f\u0016&\u0006oSSV}\u007f";
        objectArray[50] = ",h\u000e@AU.e\u0007\u0006'Uz3YCG1}/KN\\\nxiFY'";
        objectArray[51] = "e\fi<3\fa\u0011 \r3Q#\u0010(l6X9\u000f?\re^?\u001d k8M=\u001cR4g\u00056F7m&_?}";
        objectArray[52] = "hM7\u000fK\\lP~>@\n\u001e\\eXH\u0001UPpB[]>XsUYlhM7\u000fK\\lP~>";
        objectArray[53] = ">)@(NI6*W*\u007fX/3<m\u000eE16\\l\u001d\u001a)U";
        objectArray[54] = "A\u0010U\u0014y\u001cE\r\u001c%\u01c4,F\u0003\tEgJ\u001b\u0010\u000bD\u0015";
        objectArray[55] = "E\u001c\u0006Dep\u0018\u000f\u0004E\u0017w\u0004<\u001aCqP\u0002\u001a\u0005$..F\u0010ZAwo\u001c\u0019a";
        objectArray[56] = "v\u0013A3\ryr\u000e\b\u0002\u0019 1\u000f\u001c~at:YKnQp'\u0010";
        objectArray[57] = "e5%\u001f$,a(l.3q\"%wJ)n5D$L/|*\"y_-}X";
        objectArray[58] = "tL\u0018bn\u000bpQQS|R-@NS?\u0005-\u0003\u001c4`\u0005s\u0002";
        objectArray[59] = "BID\u000b,\u0018\u001fZF\n^\u0011\u0015Wj\u0010\u0005\u0002\u0002JE\u0004^EE\u0013\\\r:GH\u001a\u001ak";
        objectArray[60] = "\u0018k`ViX\u001afi\u0010\u000fQZ+1Mt}L0?SbwJ-5)4\u0001\u001b)>M6\f\u0012oX\u00107\u0005Mm=Iv_DV";
        objectArray[61] = "13G\u000fN\u001e5.\u000e>KRp+\u0017^OBB/\u0015B_TaB\u0017L\u001c\u0016n(D\u0001\u001a_";
        objectArray[62] = "hqTJs;it\u0004\\\fl9`B0140.\u0001Wn4n/>";
        objectArray[63] = "e\u00143>c\u00118\u00071?\u0011\u0016$4/9w>%\f=/\u0011NgO:et\u0017&\u00153^";
        objectArray[64] = "\\aR}S\b^=\u0012&*T\u001dj\u0011,VR\u001b\u0007W$@O\u001e6V!\u0010Ya";
        objectArray[65] = "]t_\u0016D.Yi\u0016'Nw\u0005hd\u001c\u0015&\u001fc\u0000\u001e\u0018/Y";
        objectArray[66] = "<7\u001fO\u001c48*V~\u000bdf;@\u0012+i{'M\u001a\u0011vlF\u001dFIj:#D\u0007\u0013c\u0001\u007f\u001cG\u001e?d&]\u001d\u0017\u0004";
        objectArray[67] = "\t\u007f?kEiOe34#uMH$q_e6<y0M/Se8jD\u0014";
        objectArray[68] = "I!OX4\u007fK,F\u001eRa\u001fd\u0013N9vru\bY?uOu\u0013W0\u001b\u001bc\tJ<&\u001bx\u0007ER O$\bA6\"B-N'";
        objectArray[69] = "?g@\u0007c{tx^_\t\u04b3\u000f.\f\u0005v#k,\u0001\f0E4(\tBo!6%\u0000\u0004\t";
        objectArray[70] = "\u0017~1\u0012&I\u0013cx#4\u0018Qn`B.\u0018V~VN1\u0005*bj\u001b0\u001dF7u\u001d!";
        objectArray[71] = "*T]\tM\u0015+Q\r\u001f2D\u007fNq\u001eBX\u0016\f\u000fJ\\\u001fsUN\u0010U$";
        objectArray[72] = "M%kl9\u0013\u0018:m}]\u0010M9\u001am\u0017\u0018G!>\u007f;\u007f\u0019}jxf\u001a@<0q]";
        objectArray[73] = "7u(u\u000b\u007f3haD\b\"vMw <2`_~8\u001b.lkhDX5tfu9\u001e/x9\u0013";
        objectArray[74] = "-*/uj4)7fDjek#p-wBy>yD=9($r ?4!b";
        objectArray[75] = "Zm%=XdI|&3a=\\})\"\u001dT\n( d^3U(~eamFq'9\u0001lU.?Z";
        objectArray[76] = "k\u0001'\u000e]fo\u001cn?];-\u001df^X27\u0002qaX2+\u001d\u001c\u0005S16\u0002zX@37p%\u0007\b8m\u0015|FR1V";
        objectArray[77] = "*\u0003yQ\u000b*.\u001e0`\u001czp\u000f&\f<wm\u0013+\u0004\u0006hzr{X^t,\u0017\"\u0019\u0004}";
        objectArray[78] = "Dl\u0016\u0006`)@q_7wt\u0005TQKer\u0019pAyap\u0005`WZ\fr\u000b#\u0015Uf!F%\\75h\u001e~NW4{Af-";
        objectArray[79] = "OB\u0000{tAB\u001a\u0016g\u001b]C\"\u0001szGKyF4#^B\u001dD9*\u0018$";
        objectArray[80] = "d^\u0000+_t`CI\u001aH)%qR~N)Y\u0012\u0005~\r{>M\u0005 \fD`^\\yP$aM\u0003a3";
        objectArray[81] = "J^O\u001aOqNC\u0006+L,\u000bt\tAx,\u000bS\u0015MLAL\u0012LTE%N\u001fE\u0012#|\u0006\u0014EG\u0013x\u001b]t";
        objectArray[82] = "SQ\u001eX\r\u0000WLWi\u000e]\u0012fL\f\f0U\u001d\u001d\u0016\u0007TW\u0010\u0014Pa";
        objectArray[83] = "\u0013RZ(K\"ICLlr3@M'kOdRWCiBm\u00141\u001d2\u0015<_W@!\u0017=-";
        objectArray[84] = "R\r}I\u0012!_UkU}(ANm]\u0011A\u0002\u000b8D\u001b%\u0000\u00061\u0002}*\u0002KrT\u001d'Z]n;";
        objectArray[85] = "4ME\u0000h\u0005g\u0000CI\n\u00002C!Ud\u0002%R\u001dSg,2N{\u00037W Y\u001f\u0001:^f?";
        objectArray[86] = "+vmW\u001e\u001a/k$f\u0015L]g?\u0000\u001dG\u0016j-\u0007\u0015\u0013&y<\u0004\u001b*+vmW\u001e\u001a/k$f";
        objectArray[87] = "\u0012\bP\u000f\u001fb\\\u0014\u000fP#{-PX\fM!H\t\u0019VD\u001a";
        objectArray[88] = "W\fQkmb\r\u001dG/T|\u0000\u0014,(i$\u0016\tH*d-Po\u0015+mrR\nLj7{i";
        objectArray[89] = "E\u000fl8sIA\u0012%\td\u0014\u0002\u001f>m~\u000b\u0015 >mb\u0014xD5n\u007f\u000b\u001e\u0019&l~y";
        Object[] objectArray2 = objectArray;
        objectArray[90] = "4M\u000069}0PI\u0007.0cgV{),oS@\u0007j7w^]z,-{\u0001";
    }

    private static Class calcClass_1083(long l, long l2) {
        Class<?> clazz = null;
        int n = Setting.calcInt_1493(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Setting.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3249(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3250(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3251(long l, long l2) {
        int n = Setting.calcInt_1493(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Setting.calcClass_1083(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Setting.calcClass_1083(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Setting.calcField_3249(clazz3, string2, clazz2)) != null) {
                    Setting.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Setting.calcField_3250(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Setting.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Setting.calcClass_1083(526385615395183L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3249(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3250(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3251(long l, long l2) {
        int n = Setting.calcInt_1493(l, l2);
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
                clazz3 = Setting.calcClass_1083(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Setting.calcClass_1083(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Setting.calcMethod_3249(clazz, string, clazz2, n2, classArray2)) != null) {
                        Setting.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Setting.calcClass_1083(526385615395183L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Setting.calcMethod_3250(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Setting.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Setting.calcClass_1083(526385615395183L, 0L);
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

    private static MethodHandle calcMethodHandle_1083(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e8' || c == '\u00d9' || c == '\u00d6' || c == '\u00d4') {
                field = Setting.calcField_3251(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Setting.calcMethod_3251(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1513(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Setting.calcMethodHandle_1083(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1719(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Setting.class, "calcObject_1512", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Setting.class, "calcObject_1513", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

