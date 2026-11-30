本库master分支初始版本来自fluent库开发分支1b1e3f68229deee3d6c9fbcf0b224bd32109a47f [1b1e3f6]节点，
代码几乎是原库中最新的，远新于发布了0.1.0版本的 286004d34311c83fd136b094a98cf27497660415 [286004d] 节点，
原库[286004d]节点0.1.0版本，相较于0.0.1-dev.8版本做了破坏性改动，将包名由com.konyaco.fluent改为io.github.composefluent
本库代码新于原库的0.1.0版本，但仍以0.0.1-dev.8作为第一个发布版本，且本库改变了原作者组件库坐标，并将包名改回com.konyaco.fluent


master分支发布稳定版，master分支第一个稳定版本 0.0.1-dev.8
每次更新compose版本都需建立新的开发分支，并在开发分支上修复更新带来的问题，发布开发版，版本带dev后缀，
稳定之后合并进master产生稳定版本，新的稳定版本将从0.0.2开始递增，不带dev后缀

## 2026-11-27
将原库中dev分支 2d25a051 复制到compose1.12分支 85acd995 de下一个提交节点
并适配了compose1.12版本、升级haze到2.1


This is a Kotlin Multiplatform project targeting Desktop (JVM).

* [/shared](./shared/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./shared/src/commonMain/kotlin) is for code that’s common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./shared/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./shared/src/jvmMain/kotlin)
    folder is the appropriate location.

### Running the apps

Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and options:

- Desktop app:
  - Hot reload: `./gradlew :desktopApp:hotRun --auto`
  - Standard run: `./gradlew :desktopApp:run`

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…
