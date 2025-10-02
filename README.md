## Android 库发布-模板工程

```
通过修改 包名、group、version 即可快速创建 maven 发布库的工程。
```

**打包发布**

```shell
# 发布所有模块
./gradlew publish

# 发布指定模块
./gradlew :lib:publish
```

### 配置 

在 `lib` 模块下 `build.gradle`的 `publishing` 中，修改 `pom` 配置 和 仓库 配置 和 仓库。
