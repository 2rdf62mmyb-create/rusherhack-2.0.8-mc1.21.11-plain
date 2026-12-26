RusherHack 2.0.8 (MC 1.21.11, CN_awa 版) 可读源码树
=====================================================

来源：final26 的可运行 jar（RusherHack-2.0.8-MC1.21.11-plain-CN_awa.jar）用 CFR 0.152 反编译
      org/rusherhack/** 共 1398 个 .java（1413 个类，含内部类）。

名字处理：
  * 模组自身的类名/方法名/字段名已全部是明文（这一步在 jar 里就完成了）。
  * Minecraft 的 intermediary 名（class_243 / field_1352 / method_1025）已按 Mojang 官方映射
    换成可读名：class_243 -> Vec3、field_1352 -> x、method_1025 -> getX。
    映射链：intermediary -> official(mappings.tiny) -> Mojang(client-mappings.txt)。
    成员名全部 44,881 条无歧义（同一个 intermediary 名只对应一个可读名），类名 10,201 条。
  * 还剩 6,505 处 method_NNN 与 25 处 field_NNN 没有官方名（Mojang 映射里就没有），保留原名。
  * 少数模组字段本身就叫 class_243 之类，替换后会出现 "private Vec3 Vec3;" 这种同名字段，属正常。

已知不完美：
  * 443 个类的部分方法被 CFR 标注 "Unable to fully structure code"，原因是控制流被压平
    （blockNN: { ... break blockNN; } 结构）。这些位置是原始 goto 链，不是反编译器的 bug。
    Vineflower 能强行输出成 labelNNN: 块，但会引入错误的强制转换（局部变量槽位复用），
    因此这里用 CFR 版本。
  * 反编译源码不能直接编译（缺 MC 依赖与构建脚本），用途是阅读、定位、改逻辑、做汉化。
