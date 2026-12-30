# LANFileReceiver · 局域网文件与文本共享

在 Android 手机上启动接收服务，用电脑浏览器打开手机显示的地址，就能互传文件、照片和文字。两台设备连到同一个 Wi-Fi 或使用手机热点即可。网页随 APK 一起安装，电脑无需安装客户端，也不需要云服务。

**v0.4 新增快捷文本共享区。** 在电脑上粘贴一段地址、链接或多行笔记，点「发送」，就能在手机上直接复制。手机也可以发回电脑。

Share files and text between Android and a desktop browser over Wi-Fi or a phone hotspot. Open the address shown on the phone, enter the four-digit token and use **共享文本** (Shared text) to send a note in either direction. The web interface runs on the phone and works offline.

<p align="center">
  <a href="docs/screenshots/android-text.png"><img src="docs/screenshots/android-text.png" width="36%" alt="Android 端的共享文本、文件选择按钮和两条已完成的传输记录"></a>
  &nbsp;
  <a href="docs/screenshots/browser.png"><img src="docs/screenshots/browser.png" width="56%" alt="电脑浏览器已上传骑行计划与装备清单，共享文本中显示同一段骑行通知"></a>
</p>

<p align="center"><sub>Android 16 模拟器与 Chrome 实际运行截图。点击图片查看原图。</sub></p>

## 快速开始 / Quick start

1. 手机和电脑连接同一个允许设备互访的 Wi-Fi，或让电脑连上手机热点。
2. 打开手机上的「局域网文件接收」，点 **启动文件接收**，找到「电脑访问地址」和 4 位 **访问 Token**。
3. 在电脑浏览器中打开手机显示的完整地址（含 `http://` 和端口），输入这 4 位数字。默认端口是 `8080`，可在手机设置中修改，重启接收服务后生效。
4. 在两端使用「共享文本」或传输文件。用完后在手机上点 **停止文件接收**。

<details>
<summary>在哪里查看手机的访问地址和 Token？</summary>

截图中的地址属于模拟器，示例 Token 已失效。请使用自己手机上显示的值。

<img src="docs/screenshots/android-connect.png" width="340" alt="启动接收后，手机显示当前访问地址、四位 Token 和其他可用地址">

</details>

> **仅在可信局域网内使用。** HTTP 传输未加密。通过验证的设备都能读写共享文本、上传文件，并下载你在手机上选中的文件。请勿共享密码等敏感信息。

## 快捷文本共享区 / Shared text

| 操作 | 效果 |
| --- | --- |
| 输入或粘贴文字，点「发送」 | 整段替换共享文本。网页在前台时每 2 秒检查一次更新。 |
| 点「复制」 | 复制当前输入框里的文字，包括尚未发送的编辑。 |
| 点「恢复最新」 | 放弃本机草稿，显示其他设备最近发送的内容。 |
| 点「清空」，再点「发送空白」 | 第一步只清空本机输入框，第二步才清除共享内容。 |

每次启动服务都会创建一份空白文本，最多 **64 KiB**（按 UTF-8 字节数计算）。多台设备同时编辑时，未发送的草稿会保留在本机。如果其他设备已更新，界面会提示覆盖风险。最后一次成功发送的内容生效，系统不会自动合并。

共享文本只保存在服务内存中。**停止服务前请复制需要保留的内容。** 停止服务会清空共享文本并使浏览器会话失效，已保存到手机的文件会保留。

Tap **发送** (Send) to replace the shared text or **复制** (Copy) to copy the current field. Unsent edits stay local. The last successful send wins. The phone clears the shared text when the service stops.

## 双向文件传输 / File transfer

| 方向 | 操作 |
| --- | --- |
| 电脑 → 手机 | 拖入文件或点「选择文件」。支持多选，网页依次上传并显示进度、速度和预计剩余时间。 |
| 手机 → 电脑 | 在「发送文件到电脑」中点「选择照片」或「选择文件」。在网页的「手机上的文件」中预览图片、单独下载或点「全部下载」。 |

手机收到的文件保存在 **`Download/LANTransfer/`**。同名文件会自动编号，例如 `计划 (1).txt`。传输记录和供下载的文件列表仅保存在应用内存中，进程结束后会清空。目前不支持断点续传。

Drag files into the browser to upload them to `Download/LANTransfer/`. To download from Android, select photos or files on the phone, then find them under **手机上的文件** (Files on the phone) in your browser.

## 后台接收与连接排查 / Troubleshooting

- **打不开页面**　确认电脑和手机能互相访问，浏览器地址使用 `http://`。有多个网卡时，试试手机列出的「其他可用地址」。访客 Wi-Fi 可能隔离设备，可改用手机热点。
- **重新要求输入 Token**　每次启动服务都会生成新的 4 位数字。浏览器会话最长有效 12 小时，重启服务后需要重新验证。同一 IP 连续输错 10 次，需等待 30 秒再试。
- **熄屏后传输暂停**　服务运行时应用会请求保持 CPU 唤醒，屏幕仍可关闭。可点「允许后台运行」，按系统提示调整电池优化，并检查手机热点是否自动关闭。强行停止应用或断开网络会中断传输。
- **结束传输**　允许通知后也能从通知栏停止服务。长时间等待连接会增加耗电，建议用完即停。

## 构建与安装 / Build

项目使用 Kotlin、Jetpack Compose 和 Gradle Wrapper，支持 Android 7.0 及以上（`minSdk 24`，`targetSdk 36`）。在 Windows 上准备 JDK 17 或兼容的新版 JDK、Android SDK Platform 36 和 Platform-Tools。设置 `ANDROID_HOME` 或在 `local.properties` 中指定 `sdk.dir`。

在项目根目录运行以下 PowerShell 命令。安装前先启动模拟器，或连接已启用 USB 调试的手机。

```powershell
.\gradlew.bat :app:assembleDebug
adb install -r .\app\build\outputs\apk\debug\app-debug.apk
```

<details>
<summary>小米 / Redmi 出现 <code>INSTALL_FAILED_USER_RESTRICTED</code></summary>

检查手机的 USB 安装设置和授权提示，再尝试手动安装。

```powershell
adb push .\app\build\outputs\apk\debug\app-debug.apk /data/local/tmp/lan.apk
adb shell pm install -r -t /data/local/tmp/lan.apk
```

</details>

## HTTP 接口 / API

网页、脚本和样式随应用打包。浏览器向 `/api/auth` 提交 Token 后使用会话 Cookie，Token 不出现在网址中。脚本也可直接用 `X-Auth-Token` 请求头访问受保护的接口。

| 方法 | 路径 | 用途 |
| --- | --- | --- |
| GET | `/`、`/app.js`、`/style.css` | 公开网页与静态资源 |
| POST | `/api/auth` | 提交 4 位 Token，获取会话 Cookie |
| GET | `/api/status` | 服务状态、版本、设备名、地址和端口 |
| GET | `/api/text` | 读取当前 UTF-8 纯文本 |
| POST | `/api/text` | 用请求体替换文本，空请求体清空。成功返回 `204`，超过 65,536 字节返回 `413` |
| GET | `/api/transfers` | 读取传输记录 |
| POST | `/api/upload` | 通过 `multipart/form-data` 流式上传文件 |
| GET | `/api/files` | 列出手机上选中的文件 |
| GET | `/api/files/{id}` | 下载原始文件 |
| GET | `/api/files/{id}/thumb` | 获取图片缩略图，非图片返回 `415` |

## 实现与权限 / Implementation

应用使用 Coroutines 和 StateFlow 更新界面。内置 HTTP 服务和 `multipart/form-data` 解析器按块处理上传内容，文件写入缓冲区为 256 KiB，无需将整个文件读入内存。

- Android 10 及以上通过 `MediaStore.Downloads` 保存文件，写完后解除 `IS_PENDING` 状态。Android 9 及以下需要 `WRITE_EXTERNAL_STORAGE`，先写入临时文件，再重命名。
- 网络访问与地址检测使用 `INTERNET`、`ACCESS_NETWORK_STATE`、`ACCESS_WIFI_STATE`。跨设备前台服务声明 `CHANGE_NETWORK_STATE`、`FOREGROUND_SERVICE` 和 `FOREGROUND_SERVICE_CONNECTED_DEVICE`。
- `WAKE_LOCK` 用于熄屏接收，`REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` 用于打开系统授权界面。Android 13 及以上会请求 `POST_NOTIFICATIONS`，方便从通知栏停止服务。

## 版本 / Versions

| 版本 | 主要功能 |
| --- | --- |
| **v0.4** | 手机和网页双向共享文本，保留本机草稿，支持后台与熄屏接收 |
| v0.3 | 手机可选择任意文件供电脑下载，接口由 `/api/photos` 更名为 `/api/files` |
| v0.2 | 网页输入 Token，使用会话 Cookie 验证 |
| v0.1 | 支持从手机下载照片到电脑，Token 改为 4 位数字 |
| v0 | 电脑浏览器拖拽上传文件到手机 |

可用 `git switch --detach v0.4` 查看对应版本，执行 `git switch main` 返回主分支。
