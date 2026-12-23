# 反编译逆向交接（reverse-handoff）

面向 BetterMohen 新开发 session 的浓缩上下文。来源：对墨痕教育智慧课堂 APK 的 jadx 反编译与字节码审计（2026-12-23 完成）。

## 1. 参考代码在哪

- **mohen-main-ori** 仓库：`git@github.com:BetterMohen/mohen-main-ori.git`，jadx 1.5.7 导出的可读源码，136 MiB / 13933 文件（commit `42dea3f`）。**只读参考，不可编译**：缺 android/厂商 classpath、有 bad-code 占位、Kotlin 已还原成 Java（不可逆）。
- 磁盘上的完整导出（含 lib/assets 二进制，未入 git）在 `/home/liziyu352/mohen-main-ori`，工作区 513M。
- 原 APK：`/home/liziyu352/BetterMohen-Android/*.apk`（149MB，已被 gitignore，不入库）。

## 2. 业务包地图（com.mohen.*，880 文件 / 171,653 行）

- 分布：edu 675 / practice 180 / ink 18 / webview 5 / secret 2。
- `com.mohen.ink.InkPresenter.java:88`：手写核心。`onTouchEvent` 按 smali 重写修正过（UP=抬笔=CANCEL=多指抬起，action 1/3/6 在字节码里共用同一方法体 0x17b；CANCEL 体带 pointerId 守卫与 `size() > 0` 守卫；压力 <=0.001f 兜底 0.5f）。
- `CloseFingerWirte`：防误触（掌压禁写），edu/main/view 与 practice/view 有两份重复实现——重写时合并成一份。
- `com.mohen.edu.main.newbc.DeviceUtil.java:81`：读 `/sys/block/mmcblk*` 做设备指纹。
- mohen 自有 JNI 只有 `screencap_jni`（HardwareProperties.java:12）。

## 3. 触控笔结论（开发前必读）

驱动/固件逻辑**不在 APK 里**：笔走标准 Android 输入管线（kernel digitizer → MotionEvent），全库无 USB/Serial/HID/ioctl 代码、无固件文件。BetterMohen 重写同样直接吃 MotionEvent（toolType + pressure）即可，不要去找厂商驱动接口。

墨水文档格式 `.hand`/`.isf` 由 `com.ebensz.widget.inkBrowser` + `libhandparser.so`/`libisfparser.so` 解析——厂商闭源 SDK，无 maven 坐标。

## 4. 第三方库清单要点

- 有 maven 坐标可直接换：bouncycastle、itextpdf、fastjson、jackson、zxing、okhttp/rx、kotlin/kotlinx、opencv、webrtc、libvlc、snakeyaml、JLatexMath(tianshaokai)、nostra13 等。
- 厂商 SDK 无坐标：**ebensz（墨水，92 文件）、seewo、jlink、knc**——重写时要么换开源方案、要么自建接口层。
- GeckoView + libxul.so 122MB 占 APK 体积 82%，是"史山"的主因。

## 5. jadx 实操备忘（下次反编译别的 APK 直接抄）

- `~/jadx/bin/jadx`（1.5.7）脚本内置 `-Xms4G`；本机 7.7G RAM 必须用 `JAVA_OPTS='-Xms256m -Xmx4g'`，否则 initial>max 直接崩。
- 命令：`jadx --no-res --show-bad-code --threads-count 4 -d out APK`；全量约 2.5 分钟。
- **exit 3 = 正常**（有 ERROR 也算成功），必须检查输出文件 + `--log-level ERROR` 重跑拿明细，不能只看退出码。
- 82 个失败方法全在第三方（kotlinx.coroutines 53、fastjson 6、jackson/zxing/itext 各 2 等）；`com.mohen` 仅 InkPresenter 1 处注释级告警。调 type updates limit 无收益（ECPoint.Fp.add 5321→34049 仍失败），别再试。

## 6. 导出代码已知问题清单

- com.mohen 880 文件 javac 解析 **0 语法错误**（修复 7 个 `??` 占位后）；全树剩 70 个 ?? 文件全在第三方库，属类型推断极限，不用管。
- 改名已还原：`p007bc`→`bc`、`C0799R/C1380R/C1388R/C1534R/C1539R`→`R`、`C1299L`→`L`，外部引用同步替换，grep 验证 0 残留。
- InkPresenter 的 onTouchEvent 是字节码裁决重写版（非 CLI 原样导出）——这是有意修正，不是污染。
- InkDataCodec 的 catch 差异：CLI 吞异常版与导出 rethrow 版均为合法重排，采用 CLI 版。

## 7. 仓库状态

- `BetterMohen/BetterMohen-Android`：`e79a0af`（干净仓库 + 本文档）。
- `BetterMohen/mohen-main-ori`：`42dea3f`（code only，lib/assets/png 已排除）。
- DeepWiki 索引：BetterMohen-Android 已被索引（GitHub 集成页手滑点的，DeepWiki 连仓库历史里的 jadx_work 源码一起爬了，架构页覆盖 com.mohen.edu/ink/practice）。注意：wiki 的 InkPresenter 描述基于 CLI 反编译原版（保留控制流 gap），**权威触控逻辑以本文档第 2/3 节与 mohen-main-ori 为准**。确认方式：DSH 桥接调 ask_wiki_question 会超时（deepwiki 答题要几分钟），直接 curl https://mcp.deepwiki.com/mcp 走 streamable-HTTP（initialize → notifications/initialized → tools/call；该端点无状态，SID 为空也能用）。

## 8. 下一步

新 session 做 BetterMohen 的设计与开发，以上结论作为选型依据：输入管线吃 MotionEvent、墨水格式自定或找开源替代、厂商 SDK 全部自建接口。
