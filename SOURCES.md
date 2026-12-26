# 源码包说明（RusherHack-2.0.8-sources-readable.zip）

CFR 反编译 `org/rusherhack/**`（1,413 个类）得到的可读 Java 源码树，**1,528 个文件 / 45 MB 未压缩**，Minecraft 的 intermediary 名已换成 Mojang 官方名。

源码包已解压到仓库根目录；源码位于 `org/rusherhack/`，包内说明和汇总分别位于 `README.txt` 与 `summary.txt`。

- **不可直接编译**：缺少 Minecraft / Fabric 依赖与构建脚本，用途是阅读、定位逻辑、改功能、做汉化。
- 反编译：CFR（`--comments false`）。Vineflower 也试过，能把 443 个 `Unable to fully structure code` 的类强行结构化成 `labelNNN:` 形式，但局部变量槽复用导致类型错乱，比 CFR 更误导，因此弃用。
- 名称映射链：`intermediary → official（mappings.tiny）→ Mojang（client-mappings.txt）`。类名 **10,201** 条、成员名 **44,881** 条，且做过唯一性校验：同一个 intermediary 名只对应一个可读名，**歧义 0 条**。
- 效果：`class_243` → `Vec3`、`field_1352` → `x`、`method_1025` → `getX`、`net.minecraft.class_310` → `net.minecraft.client.Minecraft`。
- 仍保留原名：`method_NNN` 6,505 处、`field_NNN` 25 处（Mojang 映射里本就没有这些名字）。
- zip 内附 `README.txt`，同样说明来源与已知不完美处。

## 读源码时会看到的三处“仍然很乱”，都是已证过、不再动的地方

1. **反射包装 `plainSite_*`**：全 jar 424 个，其中 248 个已还原成一行直接访问，剩余 176 个仍是 `MethodHandle.invokeExact` + `(long K, long K2)` 形态。能在运行期解出真实成员的（272 个）已按“描述符逐字相等”的闸门写回；解不出的不猜。
2. **`Unable to fully structure code`**（443 个类）：典型形态是
   ```java
   int[] a = SomeClass.getIntArray_18();
   if (a != null) break block205;   // 看着像不透明谓词
   ```
   逐个核过 30 个此类 getter：方法体都是 `GETSTATIC list; ARETURN`，每个 `list` 在全 jar 恰好 1 处 `PUTSTATIC`（在 `<clinit>` 里 new 出来），且都配有 `setIntArray_XX(int[])` 且被调用 0–2 次 —— **不是恒 null**，是否 null 取决于运行顺序，静态证明不了。
3. **串常量**：`<clinit>` 里的 UTF-8 池本来就是明文；27,378 处 DES/CBC 密文经实机插桩验证是诱饵数据（只有 `BigIntegerUtil`、`GCMParameterSpecUtil` 两个类会被调用，解出来是 base36 随机串）。

## 与 jar 的对应关系

源码树基于上一版 jar（final26）。final27 只多做了：37 个 `plainSite_*` 包装从反射变成直接访问，24 个单证包装保持反射不变；其余字节相同。

## 校验

```bash
sha256sum RusherHack-2.0.8-sources-readable.zip
# eda4102b5a362baf34409354c73e31b8a40cde4df5766bf479632e596aa38d40
```
