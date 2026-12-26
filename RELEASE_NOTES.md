# RusherHack 2.0.8 — MC 1.21.11 全明文版（final27）

- 文件：`RusherHack-2.0.8-MC1.21.11-plain-CN_awa.jar`（16,201,372 B）
- SHA-256：`4fd2442bf6f99271bab5f5eb51ce35757539b4deddeb441024ef55a9f06b1c7b`
- 元数据保持原样：`authors: CN_awa`、`description: RusherHack deobf and cracked by CN_awa,enjoy!`、HUD 水印 `rusherhack cracked by CN_awa [v2.0.8]`

## 运行环境
- Minecraft **1.21.11**（Fabric）
- Fabric Loader **≥ 0.19.5**，Java **≥ 21**（class 版本 65）

## 本轮改动（相对上一版）
1. **baritone 兼容打通**：Meteor 官方分发的 `baritone-meteor 1.21.11-SNAPSHOT` 在 1.21.11 可用（下载：`https://meteorclient.com/api/downloadBaritone?version=1.21.11`，1,610,665 B，`id=baritone-meteor`，465 个类，intermediary 映射）。放入 `mods/` 后与本模组共存运行正常。**不再需要回避 baritone。**
2. **反射包装多还原 37 个**：借 baritone 到位后重新做了一遍运行期求值（真实 seed → `calcField_/calcMethod_` → 描述符逐字相等才接受），新增 37 条**双证**（种子求值 + 字符串表解码两条独立路径结论一致，0 冲突）。直连包装 **211 → 248**，仍反射 176（原 213）。
3. 另有 24 条只能拿到“种子求值”单一证据（`ItemStackUtil/ItemStackUtil2/CipherUtil13/GoalBlockUtil2` 里的包装，指向 `AutoSorter.getString()` 等），**已主动剔除不写入** —— 单证不够，宁可留着反射壳也不猜。

## 各层处理结果（累计）
| 层 | 状态 |
|---|---|
| 类名 | 2,266 类全明文（864 条 Unicode→ASCII 映射），SourceFile 保留原名便于追溯 |
| 方法名 | 本体 0 个短名（第三方库 jsvg/JNA/discordipc 按要求未动） |
| 字段名 | 仅剩 11 个短名，全为枚举常量真名（`Stage.ON`、`AntiAimMode.UP` 等），改动等于改 API |
| 成员访问 | 24,770 方法/10,820 字段的 `plainSite_*` 反射包装：248 直连、176 保留（可运行） |
| 字符串 | 27,378 处 DES 密文经实机插桩验证为诱饵数据（只 2 个类被调用，解出 base36 随机串）；可见文本走 `<clinit>` UTF-8 池，本就是明文 |
| invokedynamic | 1,611 处全部为 javac 标准产物（LambdaMetafactory 1,029 / StringConcat 419 / ObjectMethods 154 / typeSwitch 1 / altMeta 8），自定义 BSM 0 个，非混淆 |
| 控制流 | 清假 try/catch 22,196、删死块 76,736、压栈-弹栈配对 193,211、谓词折叠 31 处/条件跳转 134 处；余下 443 类的 goto 压平已证静态不可折（守卫数组有真实 PUTSTATIC 与 setter 调用，不是恒 null） |

## 实机验证（Xvfb + llvmpipe 软件渲染，Fabric 0.19.5 + Temurin 21）
| 场景 | 结果 |
|---|---|
| 带 `baritone-meteor 1.21.11-SNAPSHOT` | 15 个 `Created:` 资源创建完成、0 崩溃、0 VerifyError、未掉线；baritone 正常初始化 |
| 不带 baritone | 15 个 `Created:`、0 崩溃、0 VerifyError、未掉线；直接引用 baritone 的包装体未执行时不触发类加载，启动不受影响 |

## 已知限制
1. **176 个 `plainSite_*` 反射包装仍在**：其 (K, K2) 在本进程里求不出成员（`calcField_/calcMethod_` 返回 null，或形状对不上），运行没问题，反编译看仍是 `MethodHandle.invokeExact`。
2. **443 个类 CFR 报 `Unable to fully structure code`**：`if (getter() != null) break blockNNN;` 式守卫 + goto 压平。已逐一核查 30 个守卫 getter：每个体是 `GETSTATIC list; ARETURN`，每个 list 在全 jar 恰好 1 处 PUTSTATIC 且配有 setter 且被调用 0–2 次 —— 不是恒 null，静态证明不了，不能折。
3. **第三方库未反混淆**（按要求）：jsvg、JNA、discordipc、newsclub 共 40 个短方法 + 191 个短字段保持原样。
4. **AutoDisconnect 模块的断线是它本身的功能**：健康/条件触发时会主动断开，在软件渲染的慢环境里这次断开可能正好撞上原版 `class_310` 的 `singleplayerServer == null` 空指针（该崩点在上一版也复现，和本轮改动无关）。

## 安装
1. 装 Fabric Loader ≥ 0.19.5（MC 1.21.11），Java ≥ 21。
2. 把 jar 丢进 `.minecraft/mods/`。
3. 需要寻路（AutoHole / AutoSorter / `.travel`）时，再放 `baritone-meteor 1.21.11-SNAPSHOT` 进 `mods/`。

## 校验
```bash
sha256sum -c SHA256SUMS.txt
```
