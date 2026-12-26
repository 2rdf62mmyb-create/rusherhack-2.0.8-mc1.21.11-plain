/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import net.minecraft.IdentifierException;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.CipherUtil;
import org.rusherhack.client.impl.render.Vec3Util;
import org.rusherhack.client.impl.render.Vec3class_2350sData;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Vec3Util2 {
    private final HashSet<AABB> hashSet;
    private final ArrayList<Vec3class_2350sData> arrayList;
    private final HashSet<Vec3Util> hashSet_1;
    private static String[] listOfString;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString_1;

    public void setVec3Util2Array(Vec3Util2 ... vec3Util2Array) {
        block2: {
            int n;
            long l = longValue ^ 0x7C45793F4EACL;
            Vec3Util2 vec3Util2 = this;
            int n2 = vec3Util2Array.length;
            String[] stringArray = Vec3Util2.getStringArray_8();
            int n3 = n = 3 & 4;
            while (n3 < n2) {
                Vec3Util2 vec3Util22 = vec3Util2Array[n];
                ++n;
                vec3Util2.hashSet.addAll(vec3Util22.hashSet);
                if (stringArray == null) {
                    n3 = n;
                    continue;
                }
                break block2;
            }
            vec3Util2.doVoid_341();
        }
    }

    public void doVoid_340() {
        long l = longValue ^ 0x7F177D47D9L;
        Vec3Util2 vec3Util2 = this;
        vec3Util2.hashSet_1.clear();
        vec3Util2.hashSet.clear();
        vec3Util2.arrayList.clear();
    }

    private void doclass_238(AABB InfestedBlock, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        long l = longValue ^ 0x221D36718D56L;
        boolean bl7 = bl6;
        Vec3Util2 vec3Util2 = this;
        AABB WritableRegistry = InfestedBlock;
        double d = WritableRegistry.minX;
        double d2 = WritableRegistry.minY;
        double d3 = WritableRegistry.minZ;
        double d4 = WritableRegistry.maxX;
        double d5 = WritableRegistry.maxY;
        double d6 = WritableRegistry.maxZ;
        String[] stringArray = Vec3Util2.getStringArray_8();
        boolean bl8 = bl3;
        if (stringArray == null) {
            if (bl8) {
                vec3Util2.hashSet_1.add(new Vec3Util(new Vec3(d, d2, d3), new Vec3(d4, d2, d3), new Vec3(d, d5, d3), new Vec3(d4, d5, d3), Direction.NORTH));
            }
            bl8 = bl4;
        }
        if (stringArray == null) {
            if (bl8) {
                vec3Util2.hashSet_1.add(new Vec3Util(new Vec3(d, d2, d6), new Vec3(d4, d2, d6), new Vec3(d, d5, d6), new Vec3(d4, d5, d6), Direction.SOUTH));
            }
            bl8 = bl5;
        }
        if (stringArray == null) {
            if (bl8) {
                vec3Util2.hashSet_1.add(new Vec3Util(new Vec3(d, d2, d3), new Vec3(d, d2, d6), new Vec3(d, d5, d3), new Vec3(d, d5, d6), Direction.WEST));
            }
            bl8 = bl7;
        }
        if (stringArray == null) {
            if (bl8) {
                vec3Util2.hashSet_1.add(new Vec3Util(new Vec3(d4, d2, d3), new Vec3(d4, d2, d6), new Vec3(d4, d5, d3), new Vec3(d4, d5, d6), Direction.EAST));
            }
            bl8 = bl2;
        }
        if (stringArray == null) {
            if (bl8) {
                vec3Util2.hashSet_1.add(new Vec3Util(new Vec3(d, d2, d3), new Vec3(d4, d2, d3), new Vec3(d, d2, d6), new Vec3(d4, d2, d6), Direction.DOWN));
            }
            bl8 = bl;
        }
        if (stringArray == null && bl8) {
            bl8 = vec3Util2.hashSet_1.add(new Vec3Util(new Vec3(d, d5, d3), new Vec3(d4, d5, d3), new Vec3(d, d5, d6), new Vec3(d4, d5, d6), Direction.UP));
        }
    }

    public Iterable<Vec3class_2350sData> getIterable() {
        long l = longValue ^ 0x32B843299630L;
        return this.arrayList;
    }

    public void setclass_238(AABB object) {
        long l = longValue ^ 0x452968FD498EL;
        Vec3Util2 vec3Util2 = vec3Util22;
        Vec3Util2 vec3Util22 = object;
        object = vec3Util2;
        object.hashSet.add((AABB)vec3Util22);
    }

    public Iterable<Vec3Util> getIterable_2() {
        long l = longValue ^ 0x57EDF6D9C9F4L;
        return this.hashSet_1;
    }

    public Vec3Util2() {
        Vec3Util2 vec3Util2 = this;
        this.hashSet = new HashSet();
        Vec3Util2 vec3Util22 = this;
        vec3Util2.hashSet_1 = new HashSet();
        Vec3Util2 vec3Util23 = this;
        this.arrayList = new ArrayList();
    }

    public void setclass_238_2(AABB object) {
        long l = longValue ^ 0x3407C384376FL;
        Vec3Util2 vec3Util2 = vec3Util22;
        Vec3Util2 vec3Util22 = object;
        object = vec3Util2;
        object.hashSet.remove(vec3Util22);
    }

    public void doVoid_341() {
        long l = longValue ^ 0x4796F21675BBL;
        this.hashSet.forEach(InfestedBlock -> {
            boolean bl;
            boolean bl2;
            boolean bl3;
            boolean bl4;
            boolean bl5;
            boolean bl6;
            Vec3Util2 vec3Util2;
            Vec3Util2 vec3Util22;
            block11: {
                int n;
                Vec3Util2 vec3Util23;
                long l = longValue ^ 0x118FAA8A887BL;
                vec3Util22 = vec3Util23;
                int bl62 = 3 ^ 3;
                int n2 = 3 >> 2;
                int n3 = 3 & 4;
                int n4 = 3 >> 2;
                int n5 = 3 & 4;
                int n6 = 2 & 5;
                Direction[] class_2350Array = Direction.values();
                int n7 = class_2350Array.length;
                String[] stringArray = Vec3Util2.getStringArray_8();
                int n8 = n = 2 & 5;
                while (n8 < n7) {
                    block13: {
                        block12: {
                            vec3Util23 = class_2350Array[n];
                            AABB WritableRegistry = InfestedBlock.method_989((double)vec3Util23.method_10148(), (double)vec3Util23.method_10164(), (double)vec3Util23.method_10165());
                            vec3Util2 = vec3Util22;
                            if (stringArray != null) break block11;
                            n8 = vec3Util2.hashSet.contains(WritableRegistry) ? 1 : 0;
                            if (stringArray != null) break block12;
                            if (n8 != 0) break block13;
                            n8 = CipherUtil.CONST_765[((Enum)((Object)vec3Util23)).ordinal()];
                        }
                        if (stringArray != null) continue;
                        switch (n8) {
                            case 1: {
                                bl6 = true;
                                if (stringArray == null) break;
                            }
                            case 2: {
                                bl5 = true;
                                if (stringArray == null) break;
                            }
                            case 3: {
                                bl4 = true;
                                if (stringArray == null) break;
                            }
                            case 4: {
                                bl3 = true;
                                if (stringArray == null) break;
                            }
                            case 5: {
                                bl2 = true;
                                break;
                            }
                            case 6: {
                                bl = true;
                            }
                        }
                    }
                    n8 = ++n;
                }
                vec3Util2 = vec3Util22;
            }
            AABB JukeboxBlock = InfestedBlock;
            vec3Util22.doclass_238(JukeboxBlock, bl6, bl5, bl4, bl3, bl2, bl);
            vec3Util2.doclass_238_1(JukeboxBlock, bl6, bl5, bl4, bl3, bl2, bl);
        });
    }

    public static String calcString_208(String string) {
        long l = longValue ^ 0x491B7FE4E1AAL;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (5 >> 2);
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ 4 << (3 & 5);
        int cfr_ignored_0 = 4 << 3 ^ (3 ^ 5);
        int n4 = n2;
        int n5 = (3 ^ 5) << 3 ^ 5;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(string2.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(string2.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public void doclass_238_1(AABB InfestedBlock, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        String[] stringArray;
        block72: {
            boolean bl7;
            double d;
            double d2;
            double d3;
            double d4;
            Vec3Util2 vec3Util2;
            block71: {
                block69: {
                    block70: {
                        double d5;
                        block67: {
                            block68: {
                                boolean bl8;
                                block65: {
                                    block66: {
                                        block63: {
                                            block64: {
                                                double d6;
                                                block61: {
                                                    block62: {
                                                        block59: {
                                                            block60: {
                                                                block57: {
                                                                    block58: {
                                                                        block55: {
                                                                            block56: {
                                                                                block53: {
                                                                                    block54: {
                                                                                        block51: {
                                                                                            block52: {
                                                                                                block49: {
                                                                                                    block50: {
                                                                                                        long l = longValue ^ 0x6BBF949EDD0BL;
                                                                                                        bl8 = bl6;
                                                                                                        vec3Util2 = this;
                                                                                                        AABB WritableRegistry = InfestedBlock;
                                                                                                        d4 = WritableRegistry.minX;
                                                                                                        d3 = WritableRegistry.minY;
                                                                                                        d5 = WritableRegistry.minZ;
                                                                                                        d2 = WritableRegistry.maxX;
                                                                                                        d6 = WritableRegistry.maxY;
                                                                                                        d = WritableRegistry.maxZ;
                                                                                                        stringArray = Vec3Util2.getStringArray_8();
                                                                                                        bl7 = bl;
                                                                                                        if (stringArray != null) break block49;
                                                                                                        if (!bl7) break block50;
                                                                                                        bl7 = bl3;
                                                                                                        if (stringArray != null) break block49;
                                                                                                        if (bl7) {
                                                                                                            Direction[] class_2350Array = new Direction[2];
                                                                                                            class_2350Array[3 & 4] = Direction.UP;
                                                                                                            class_2350Array[4 ^ 5] = Direction.NORTH;
                                                                                                            vec3Util2.arrayList.add(new Vec3class_2350sData(new Vec3(d4, d6, d5), new Vec3(d2, d6, d5), class_2350Array));
                                                                                                        }
                                                                                                    }
                                                                                                    bl7 = bl;
                                                                                                }
                                                                                                if (stringArray != null) break block51;
                                                                                                if (!bl7) break block52;
                                                                                                bl7 = bl4;
                                                                                                if (stringArray != null) break block51;
                                                                                                if (bl7) {
                                                                                                    Direction[] class_2350Array = new Direction[2];
                                                                                                    class_2350Array[2 & 5] = Direction.UP;
                                                                                                    class_2350Array[2 ^ 3] = Direction.SOUTH;
                                                                                                    vec3Util2.arrayList.add(new Vec3class_2350sData(new Vec3(d4, d6, d), new Vec3(d2, d6, d), class_2350Array));
                                                                                                }
                                                                                            }
                                                                                            bl7 = bl;
                                                                                        }
                                                                                        if (stringArray != null) break block53;
                                                                                        if (!bl7) break block54;
                                                                                        bl7 = bl5;
                                                                                        if (stringArray != null) break block53;
                                                                                        if (bl7) {
                                                                                            Direction[] class_2350Array = new Direction[2];
                                                                                            class_2350Array[3 ^ 3] = Direction.UP;
                                                                                            class_2350Array[2 ^ 3] = Direction.WEST;
                                                                                            vec3Util2.arrayList.add(new Vec3class_2350sData(new Vec3(d4, d6, d5), new Vec3(d4, d6, d), class_2350Array));
                                                                                        }
                                                                                    }
                                                                                    bl7 = bl;
                                                                                }
                                                                                if (stringArray != null) break block55;
                                                                                if (!bl7) break block56;
                                                                                bl7 = bl8;
                                                                                if (stringArray != null) break block55;
                                                                                if (bl7) {
                                                                                    Direction[] class_2350Array = new Direction[2];
                                                                                    class_2350Array[3 ^ 3] = Direction.UP;
                                                                                    class_2350Array[2 ^ 3] = Direction.EAST;
                                                                                    vec3Util2.arrayList.add(new Vec3class_2350sData(new Vec3(d2, d6, d5), new Vec3(d2, d6, d), class_2350Array));
                                                                                }
                                                                            }
                                                                            bl7 = bl8;
                                                                        }
                                                                        if (stringArray != null) break block57;
                                                                        if (!bl7) break block58;
                                                                        bl7 = bl3;
                                                                        if (stringArray != null) break block57;
                                                                        if (bl7) {
                                                                            Direction[] class_2350Array = new Direction[2];
                                                                            class_2350Array[3 ^ 3] = Direction.EAST;
                                                                            class_2350Array[4 ^ 5] = Direction.NORTH;
                                                                            vec3Util2.arrayList.add(new Vec3class_2350sData(new Vec3(d2, d3, d5), new Vec3(d2, d6, d5), class_2350Array));
                                                                        }
                                                                    }
                                                                    bl7 = bl3;
                                                                }
                                                                if (stringArray != null) break block59;
                                                                if (!bl7) break block60;
                                                                bl7 = bl5;
                                                                if (stringArray != null) break block59;
                                                                if (bl7) {
                                                                    Direction[] class_2350Array = new Direction[2];
                                                                    class_2350Array[3 & 4] = Direction.NORTH;
                                                                    class_2350Array[5 >> 2] = Direction.WEST;
                                                                    vec3Util2.arrayList.add(new Vec3class_2350sData(new Vec3(d4, d3, d5), new Vec3(d4, d6, d5), class_2350Array));
                                                                }
                                                            }
                                                            bl7 = bl5;
                                                        }
                                                        if (stringArray != null) break block61;
                                                        if (!bl7) break block62;
                                                        bl7 = bl4;
                                                        if (stringArray != null) break block61;
                                                        if (bl7) {
                                                            Direction[] class_2350Array = new Direction[2];
                                                            class_2350Array[3 & 4] = Direction.WEST;
                                                            class_2350Array[2 ^ 3] = Direction.SOUTH;
                                                            vec3Util2.arrayList.add(new Vec3class_2350sData(new Vec3(d4, d3, d), new Vec3(d4, d6, d), class_2350Array));
                                                        }
                                                    }
                                                    bl7 = bl4;
                                                }
                                                if (stringArray != null) break block63;
                                                if (!bl7) break block64;
                                                bl7 = bl8;
                                                if (stringArray != null) break block63;
                                                if (bl7) {
                                                    Direction[] class_2350Array = new Direction[2];
                                                    class_2350Array[3 ^ 3] = Direction.SOUTH;
                                                    class_2350Array[5 >> 2] = Direction.EAST;
                                                    vec3Util2.arrayList.add(new Vec3class_2350sData(new Vec3(d2, d3, d), new Vec3(d2, d6, d), class_2350Array));
                                                }
                                            }
                                            bl7 = bl2;
                                        }
                                        if (stringArray != null) break block65;
                                        if (!bl7) break block66;
                                        bl7 = bl5;
                                        if (stringArray != null) break block65;
                                        if (bl7) {
                                            Direction[] class_2350Array = new Direction[2];
                                            class_2350Array[2 & 5] = Direction.DOWN;
                                            class_2350Array[3 & 5] = Direction.WEST;
                                            vec3Util2.arrayList.add(new Vec3class_2350sData(new Vec3(d4, d3, d5), new Vec3(d4, d3, d), class_2350Array));
                                        }
                                    }
                                    bl7 = bl2;
                                }
                                if (stringArray != null) break block67;
                                if (!bl7) break block68;
                                bl7 = bl8;
                                if (stringArray != null) break block67;
                                if (bl7) {
                                    Direction[] class_2350Array = new Direction[2];
                                    class_2350Array[2 & 5] = Direction.DOWN;
                                    class_2350Array[3 & 5] = Direction.EAST;
                                    vec3Util2.arrayList.add(new Vec3class_2350sData(new Vec3(d2, d3, d5), new Vec3(d2, d3, d), class_2350Array));
                                }
                            }
                            bl7 = bl2;
                        }
                        if (stringArray != null) break block69;
                        if (!bl7) break block70;
                        bl7 = bl3;
                        if (stringArray != null) break block69;
                        if (bl7) {
                            Direction[] class_2350Array = new Direction[2];
                            class_2350Array[3 >> 2] = Direction.DOWN;
                            class_2350Array[3 & 5] = Direction.NORTH;
                            vec3Util2.arrayList.add(new Vec3class_2350sData(new Vec3(d4, d3, d5), new Vec3(d2, d3, d5), class_2350Array));
                        }
                    }
                    bl7 = bl2;
                }
                if (stringArray != null) break block71;
                if (!bl7) break block72;
                bl7 = bl4;
            }
            if (stringArray == null && bl7) {
                Direction[] class_2350Array = new Direction[2];
                class_2350Array[3 >> 2] = Direction.DOWN;
                class_2350Array[3 >> 1] = Direction.SOUTH;
                bl7 = vec3Util2.arrayList.add(new Vec3class_2350sData(new Vec3(d4, d3, d), new Vec3(d2, d3, d), class_2350Array));
            }
        }
        if (stringArray != null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public static void setStringArray_8(String[] stringArray) {
        listOfString = stringArray;
    }

    public static String[] getStringArray_8() {
        return listOfString;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-1618621489839370974L, 774556622507381967L, MethodHandles.lookup().lookupClass()).calcLong_10(152264789660593L);
        long l = longValue ^ 0x7D005AA31182L;
        listOfObject = new Object[61];
        listOfString_1 = new String[61];
        Vec3Util2.doVoid_342();
        if (Vec3Util2.getStringArray_8() != null) {
            Vec3Util2.setStringArray_8(new String[3]);
        }
    }

    private static IdentifierException calcclass_151_159(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_353(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_1[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 18;
            case 1 -> 21;
            case 2 -> 1;
            case 3 -> 8;
            case 4 -> 57;
            case 5 -> 0;
            case 6 -> 4;
            case 7 -> 33;
            case 8 -> 30;
            case 9 -> 14;
            case 10 -> 40;
            case 11 -> 19;
            case 12 -> 44;
            case 13 -> 35;
            case 14 -> 3;
            case 15 -> 52;
            case 16 -> 47;
            case 17 -> 15;
            case 18 -> 22;
            case 19 -> 42;
            case 20 -> 54;
            case 21 -> 6;
            case 22 -> 5;
            case 23 -> 11;
            case 24 -> 26;
            case 25 -> 31;
            case 26 -> 29;
            case 27 -> 24;
            case 28 -> 23;
            case 29 -> 46;
            case 30 -> 12;
            case 31 -> 50;
            case 32 -> 36;
            case 33 -> 55;
            case 34 -> 45;
            case 35 -> 17;
            case 36 -> 10;
            case 37 -> 48;
            case 38 -> 53;
            case 39 -> 13;
            case 40 -> 63;
            case 41 -> 16;
            case 42 -> 39;
            case 43 -> 7;
            case 44 -> 28;
            case 45 -> 25;
            case 46 -> 9;
            case 47 -> 27;
            case 48 -> 32;
            case 49 -> 51;
            case 50 -> 20;
            case 51 -> 61;
            case 52 -> 59;
            case 53 -> 62;
            case 54 -> 60;
            case 55 -> 58;
            case 56 -> 49;
            case 57 -> 56;
            case 58 -> 2;
            case 59 -> 38;
            case 60 -> 34;
            case 61 -> 41;
            case 62 -> 43;
            default -> 37;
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
        Vec3Util2.listOfString_1[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_342() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001bC\f9k6\u0007Y\u000eeq\"\u0017ZEtu*\u0011_\u001f9p.\u0004]Ee|-\u0010T\u00199\u0538";
        objectArray[1] = "\u0018w!2\\B\u0006\u007f;}:V\u0001~\u00046\u0006";
        objectArray[2] = ")5Ag]-7=[(2*15NJ\u001a+7";
        objectArray[3] = Void.TYPE;
        Vec3Util2.listOfString_1[3] = "java/lang/Void";
        objectArray[4] = "Li\u001a`\u001c6Gf\u000b/}8Lm\u000fu";
        objectArray[5] = Boolean.TYPE;
        Vec3Util2.listOfString_1[5] = "java/lang/Boolean";
        objectArray[6] = "\u001b~$gL7\u001b~3;@8\u000153%@-\u0006Dbz\u0019";
        objectArray[7] = Double.TYPE;
        Vec3Util2.listOfString_1[7] = "java/lang/Double";
        objectArray[8] = "N}?:*\u0007N}(f&\bT6(x&\u001dSGy'r^";
        objectArray[9] = "\u0010,\u0015b\u0012e\u0010,\u0002>\u001ej\ng\u0002 \u001e\u007f\r\u0016PyN";
        objectArray[10] = "\b\u0010a\u001e\u0001/\u0014\ncB\u001b;\u0004\t(S\u001c(\u0002LuU\u0007.\u000e\fa\u001e ?\u0013\u0016o^\u0014";
        objectArray[11] = "\u0016):_\u0002\u001cc\t1P\u0013S\u001e\u0011\"W\u001a\u001av";
        objectArray[12] = "\u0002k'\u0010,\u0001\u001cc=_A\u001b\u0004f4\u0012v\u001d\u0007d";
        objectArray[13] = "\u0011[<\u001f|_d{7\u0010m\u0010\u0019c$\u0017dYq";
        objectArray[14] = "Oj</`&Qb&`(&Kh>'!=\u000bH% =&Hn8";
        objectArray[15] = Integer.TYPE;
        Vec3Util2.listOfString_1[15] = "java/lang/Integer";
        objectArray[16] = "^\u007f\u0005\u001c\u001dKhZ\u0005\u001c\n\u0017dU\u001fW\n\td@\u0018&[V0\u0003P";
        objectArray[17] = "2.\u0011<)\u0006.4\u0013`3\u0012>7Xq7\u001a82\u0002<2\u001e-0X`>\u001d99\u0004<\u0089";
        objectArray[18] = "w\u001c";
        objectArray[19] = "<dPk7>7kA$J&$lHm";
        objectArray[20] = Character.TYPE;
        Vec3Util2.listOfString_1[20] = "java/lang/Character";
        objectArray[21] = "S#,b\u0014)U:;X\u02ee\u0011I 8%MxPq;";
        objectArray[22] = "XN)\u0007bU^W>=\u03dem\u0007C?ElVVQdS\u0000V\\Oa^1\u0001\u000b\u001db=;\nX\u00168\fl]\n\u0015[\u0006g\u000e\u0001OjQ0\\\u0002,`ZcWX\u001d7\r1T;\u0017<^:\u000e\n@k\f9m\u0000K8\u0007c\\W\u001cj\u0004\u0000W\\R0BxP]S+=";
        objectArray[23] = "bv}d6y3ru3\u000bj<#rt\u000b;?0pqs<>1k\u000e";
        objectArray[24] = "\\n(0`F\rj g]W\n:Na`\u0004\u001a=,>eP\u001dVu=>\u0004\u0005g\"jl\u0007f";
        objectArray[25] = "\u0002O:e5B\u0004V-_\u04f3z[J64(\u0002\\K7/W";
        objectArray[26] = "\u0013-iiBh\u0016>,`}}G0jg\u0006\u0003DkgvC:E6gr}";
        objectArray[27] = "lMQK3\u007fr\u0012P^Wy`COh+\u0012iTV^4hl[\u0005\\W\u007f?H\r[2xk\u001bO!";
        objectArray[28] = "\u000bkK(\u001a\u0010Zy\u0010>vEViK<!\u0012\f>\u0013PK\u0016]jL>\u000fWS=";
        objectArray[29] = "YAJ~Aj_X]D\u00c7R\u000b\u001f[x\u0012?[G@|#";
        objectArray[30] = ">&I7}];5\f>BXb2S8\u0015\u000f:g\feB\u000bz!Tk)\u000eid]";
        objectArray[31] = "wP\u0018\u0015C\u007f3Y\u0003W.\u01f2H\u000b\u0007\u000f\u0014uy\\P]\u0017\u0016rW\u001e\u0007QnuV\u001f\u001c.";
        objectArray[32] = "O$\\$\u0017[J7\u0019-(U\u001f!B DgKe\u001by\u00150\u001b#A8KJ\u001e,\u0012:(";
        objectArray[33] = "}4\u0019}AXde\u001a\u0000\u0011Vb)\u0016a\u001cJ\u0004nB:\u0006Zf1Gn\u00011?2\u001c:\u0019\u0000heN9z";
        objectArray[34] = ",\u001dASx<)\u000e\u0004ZG2|\u0018_W+\u0000(\\\u0006\u000e{Wx\u001a\\O$-}\u0015\u000fMG";
        objectArray[35] = "\"T|0-\u0002sF'&AW\u007fV|$\u0016\u0000%\u0001\"H|\u0004tU{&8Ez\u0002";
        objectArray[36] = "\u0019\u0007 L\u00017\u0000V#1S2\ff}\f\u0000\"\u000b\u0004\"\tT%`]!R\u0000=Q\nv\u0000\u0003^";
        objectArray[37] = "e\u0012u_\u0011$4\u0000.I}z4\u0001q@\u0011HhM '@\"3\u0013rI\u0004c=D\u0011\u001a@u7\u001e\u007f^\u0001{`},\u001a\u0017q:\u0013h[\u0019&YA~C\u0005sb\u0010l\u0018\u0013\u001f";
        objectArray[38] = "$-e8\u0004Nu?>.h\u001by/e,?L#x<@UHr,b.\u0011\t|{";
        objectArray[39] = "~Cq8ngg\u0012rE;i}o~.5\u000e6Pp}1q?\u0012e>U4`\\|:-3a]gE";
        objectArray[40] = "\u0013H\u00073u\u0017\u0016[B:J\u0012O\\\u001d<\u001dE\u0017\tBnJAWO\u001ao!DD\n\u0013";
        objectArray[41] = "IO=\u0014b\u000eOV*.i6\u0014C#A|[Q\u0014?C\u0000\bDA RmM\u0013]\".";
        objectArray[42] = "M2z<\u00156H!?5*3\u0011&`3}dIs?d*`\t5g`Ae\u001apn";
        objectArray[43] = ">m-k*\u001d8t:Q\u0165%$n9,sL=?:";
        objectArray[44] = "\"3\u001a@x{' _IGur6\u0004D+G&r]\u001fw\u0010v4\u0007\\$js;T^G";
        objectArray[45] = "y\u0004.\u007fi!\u007f\u001d9E\u024a\u0019&\t8=g\"w\u001bc+\u000b\"}\u0005f&:u*WeE0~y\\?tg)+_\\~lz \u0005m);(#fg\"h#yW0u: \u001a];&1z+\nlt2\u0019!\u0001?\u007fh(vVm|\u000b#}\u00187:s$|\u0019,E";
        objectArray[46] = "[@R#\u001bP]YE\u0019\u04dah\u0002\u001aFsD\u0010S\u001eN$";
        objectArray[47] = "zs'\u0018,\u001a>z<ZA\u03a8E(8\u0002{\u0010t\u007foPxs";
        objectArray[48] = "B\u0010~\u0011\u0000n\u0013\u0002%\u0007l;\u001f\u0012~\u0005;lEE#iQh\u0014\u0011y\u0007\u0015)\u001aF";
        objectArray[49] = "\u0001(vx5A\u00071aB\u008cySvg~f\u0014\u0003.|zWC\u00054o=/D\u00045tB";
        objectArray[50] = "i{VH&\u001fp*U5t\u001a|STQ\u001dFpkMY%\t.|P5&\u0011s S\u0004qF!#0";
        objectArray[51] = "{(]\u000e\u001c6*:\u0006\u0018pc&*]\u001a'4|}\u0001vM0-)Z\u0018\tq#~";
        objectArray[52] = "Q\u0019\u0017Dp\u0013HH\u001491\u0017M\u001f\u000fTKA\u0015B\rR)\u001e\u0010\u0016\n9p\u001dKB\u0012\b'J\u0019Aq";
        objectArray[53] = "Q\t%a\u0002$HX&\u001cR)E\u00019\u001c\u0003*V\u0003<d\u0004+W\u0018C";
        objectArray[54] = "6H1u?\u001d3[t|\u0000\u0011q].pi\u0012\u000bX1u\u007f\u0015q]>&}v";
        objectArray[55] = "\u0012Ge\u0005IT\f\u0018d\u0010-]\u0013Fn\u0013M9\u0017^b\u0010NC\u0012Q1\u0012-";
        objectArray[56] = "E-u|5r@>0u\nw\u00199os] Al7$\n$\u0001*h a!\u0012oa";
        objectArray[57] = "XX\"+pk]Kg\"On\u0004L8$\u00189\\\u0019guO=\u001c_?w$8\u000f\u001a6";
        objectArray[58] = "e\f7\u001bL^`\u001fr\u0012s[9\u0018-\u0014$\faMrDs\b!\u000b*G\u0018\r2N#";
        objectArray[59] = "b:\f\u000e\u001d 3(W\u0018qu?8\f\u001a&\"eoSvL&4;\u000b\u0018\bg:l";
        Object[] objectArray2 = objectArray;
        objectArray[60] = "[\t#v\boL\u000b%:s\u02471\u001d&}CmU\u0017b6\u000b";
    }

    private static Class calcClass_307(long l, long l2) {
        Class<?> clazz = null;
        int n = Vec3Util2.calcInt_353(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Vec3Util2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_1[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_921(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_922(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_923(long l, long l2) {
        int n = Vec3Util2.calcInt_353(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_1[n];
            int n2 = string.indexOf(8);
            Class clazz = Vec3Util2.calcClass_307(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Vec3Util2.calcClass_307(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Vec3Util2.calcField_921(clazz3, string2, clazz2)) != null) {
                    Vec3Util2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Vec3Util2.calcField_922(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Vec3Util2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Vec3Util2.calcClass_307(319006033045624L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_921(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_922(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_923(long l, long l2) {
        int n = Vec3Util2.calcInt_353(l, l2);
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
                String string2 = listOfString_1[n];
                int n3 = string2.indexOf(8);
                clazz3 = Vec3Util2.calcClass_307(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Vec3Util2.calcClass_307(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Vec3Util2.calcMethod_921(clazz, string, clazz2, n2, classArray2)) != null) {
                        Vec3Util2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Vec3Util2.calcClass_307(319006033045624L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Vec3Util2.calcMethod_922(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Vec3Util2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Vec3Util2.calcClass_307(319006033045624L, 0L);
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

    private static MethodHandle calcMethodHandle_307(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'f' || c == 't' || c == '\u00c7' || c == '\u00d2') {
                field = Vec3Util2.calcField_923(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'f' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 't' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c7' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Vec3Util2.calcMethod_923(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_377(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Vec3Util2.calcMethodHandle_307(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_399(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Vec3Util2.class, "calcObject_377", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

