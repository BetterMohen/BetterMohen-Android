# 业务类反编译验收报告（com.mohen.*）

- APK：墨痕教育智慧课堂-com.mohen.edu.main-Foxconn8.1-40534.apk（149MB，classes.dex ×3 共约 24MB）
- 工具：jadx 1.5.7（~/jadx/bin/jadx），Java OpenJDK 21
- 命令：`JAVA_OPTS='-Xmx4g' jadx --no-res --show-bad-code --threads-count 4 --log-level ERROR -d jadx_work/out_full <apk>`
- 内存说明：机器仅 7.7G RAM（可用约 2.2G），交接文档的 `-Xmx8g` 不可用，改用 `-Xmx4g`；jadx 启动脚本自带 `-Xms4G`（~/jadx/bin/jadx:205），因此 JVM 实际 -Xms4G/-Xmx4G，峰值占用约 2.4G，运行稳定。
- 注意：jadx 退出码 3（finished with errors），属预期，不代表业务包损坏。

## 1. com.mohen.* 产出统计

| 包 | Java 文件数 |
|---|---|
| com.mohen.edu | 675 |
| com.mohen.practice | 180 |
| com.mohen.ink | 18 |
| com.mohen.webview | 5 |
| com.mohen.secret | 2 |
| **合计** | **880** |

共 171,653 行 Java 代码。全量输出位于 `jadx_work/out_full/sources/com/mohen/`。

## 2. 关键类清单（节选）

- `jadx_work/out_full/sources/com/mohen/ink/InkPresenter.java`（723 行 / 30KB）
- `jadx_work/out_full/sources/com/mohen/ink/`：InkView、InkStroke、InkStrokeContainer、InkStrokeBuilder、InkPoint、InkInputMode、InkPlayer、InkPlayerListener、InkBackgroundBitmap、InkDataCodec 等 18 个类齐全
- `jadx_work/out_full/sources/com/mohen/edu/main/MoHenApplication.java`（应用入口）
- `jadx_work/out_full/sources/com/mohen/edu/main/`：93 个顶层 Activity（AchievementQueryActivity、AssiActivity、BaseActivity、BasicParentActivity、BatteryInfoActivity、BookQueryActivity 等）及 action/adapter/aidl/application/bean/bc/board 等子包
- `jadx_work/out_full/sources/com/mohen/edu/control`、`com/mohen/practice`（180 个文件）、`com/mohen/webview`

## 3. InkPresenter.onTouchEvent 验收（交接文档重点项）

- 存在：是，`InkPresenter.java:103`：`protected boolean onTouchEvent(MotionEvent motionEvent, InkView.OnDrawListener onDrawListener)`
- 方法体：完整真实代码（行 103–239），非 throw 占位。包含：压力处理（<=0.001f 时取 0.5f 默认值）、ACTION_DOWN（0）→ onDrawListener.down() + InkStroke 创建、ACTION_UP（1）→ onDrawListener.end() + 笔画收尾绘制、MOVE/CANCEL（2/3）共享擦除/绘制逻辑，结尾 `this.isModified = z2; return z2;` 完整收尾。
- 标记：方法上方有 1 处 `/* Code decompiled incorrectly, please refer to instructions dump. */` 注释 —— `--show-bad-code` 模式下对未完全还原方法的预期标记，须记录。结构瑕疵：行 205 附近 `if (action != 3) {}` 空 then 分支，是 jadx 还原大 switch 时的跳转痕迹（MOVE 与 CANCEL 分支共享逻辑），语义可读性未受实质影响。
- 单类重跑验证：`jadx --single-class com.mohen.ink.InkPresenter --show-bad-code`（输出 `jadx_work/out_ink/InkPresenter.java`）结果一致，同样仅此 1 处标记 —— 该方法是函数本身跳转复杂所致，非环境/参数问题。
- 错误占位检查：全包 `grep` `decompilation error / UnsupportedOperationException / Code generation error / Failed to decompile` 均 **0 命中**。

## 4. 业务类相关 ERROR 列表

**0 条。** 日志中 118 个失败方法（去重后 82 个唯一方法）全部位于第三方库：kotlinx.coroutines（channels 34 + flow 17 + 其他）、com.alibaba.fastjson（6）、fasterxml.jackson（2）、google.zxing（2）、itextpdf（2）、bouncycastle（1）、libvlc（1）、exoplayer（2，位于 org.mozilla.thirdparty）、GeckoView（1）等，与交接文档第 4 节"已知预期失败"清单吻合。明细见 `jadx_work/error_summary.txt`。

`com.mohen.*` 全树仅 InkPresenter.java 携带 1 处 bad-code 注释（见上），其余 879 个文件无任何错误/坏代码标记。

## 5. 是否使用 smali 兜底

**未使用。** 验收标准（文件存在非空、方法签名存在、方法体非纯 throw）全部满足，关键类唯一瑕疵是 onTouchEvent 的可读标记，无需 apktool。本机亦未安装 apktool（如后续需要深挖该方法的精确跳转结构，可安装后对照 `smali*/com/mohen/ink/InkPresenter$.smali`）。

## 6. 交付物清单

| 文件 | 说明 |
|---|---|
| `jadx_work/jadx_version.txt` | jadx 1.5.7 |
| `jadx_work/jadx_help.txt` | 参数清单（--single-class 等均可用） |
| `jadx_work/jadx_full.log` | 全量反编译日志（progress 级，118 errors, exit 3） |
| `jadx_work/jadx_errors_raw.log` | ERROR 级重跑日志（含 118 个失败节点明细） |
| `jadx_work/error_summary.txt` | 按库分组的失败方法清单 |
| `jadx_work/business_classes_report.md` | 本报告 |
| `jadx_work/out_full/sources/com/mohen/` | 业务包反编译结果（880 文件） |
| `jadx_work/out_ink/InkPresenter.java` | 单类重跑结果 |
