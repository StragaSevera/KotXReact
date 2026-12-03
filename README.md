# KotXReact

KotXReact adds component observation to Kotlin/JS React apps. When developing against local checkouts, include both builds in your application's `settings.gradle.kts` so the Kotlin/JS npm tasks can resolve them.

```kotlin
includeBuild("../KotX")
includeBuild("../KotXReact")
```

Add the library to `jsMain.dependencies`.

```kotlin
implementation("ru.ought.kotx:kotx-react:0.0.1")
```

For standalone library builds, KotXReact includes the sibling `KotX` checkout when present. Apps that use KotX state APIs also declare `ru.ought.kotx:kotx` as a direct dependency. See the [React To-Do example](../Examples/ReactToDo/README.md) for the full setup.

## Use GitHub sources

Add the GitHub repositories to your application's `settings.gradle.kts` with the [Git Include settings plugin](https://melix.github.io/includegit-gradle-plugin/latest/index.html). The plugin fetches both sources when Gradle configures the build.

```kotlin
import me.champeau.gradle.igp.gitRepositories

plugins {
    id("me.champeau.includegit") version "0.3.2"
}

gitRepositories {
    checkoutsDirectory.set(file(".gradle/kotx-sources"))
    include("kotx") {
        uri.set("https://github.com/StragaSevera/KotX.git")
        branch.set("master")
    }
    include("kotx-react") {
        uri.set("https://github.com/StragaSevera/KotXReact.git")
        branch.set("master")
    }
}
```

Both repositories are checked out from their `master` branches. If pinning releases instead, use a matching pair of tags and the artifact name documented for those tags. The plugin registers them as included builds so Gradle can resolve KotX core for KotXReact and the Kotlin/JS npm tasks.

In your application's `build.gradle.kts`, add KotXReact to the `jsMain` dependencies. Keep the direct core dependency if your app uses KotX state APIs.

```kotlin
kotlin {
    sourceSets.jsMain.dependencies {
        implementation("ru.ought.kotx:kotx-react:0.0.1")
        implementation("ru.ought.kotx:kotx:0.0.1") // For apps that use KotX state APIs.
    }
}
```

## Observe KotX state

Define components that render KotX state with `ru.ought.kotx.react.ObservingFC`. Read KotX state as ordinary Kotlin properties anywhere in the render body.

```kotlin
val Title = ObservingFC {
    h1 { +store.title }
}
```

`ObservingFC` accepts typed props and an optional display name, just like `FC`. To add observation to an existing function component, import `ru.ought.kotx.react.observing` and wrap its render body in an unconditional `observing { ... }` call.

The component subscribes to the sources read synchronously by the last committed render and releases them on unmount. A newly subscribed source triggers a follow-up render to catch writes between render and subscription. Keep the observable sources stable across renders so this follow-up can settle.

Run the browser tests with `./gradlew jsBrowserTest`. Tests use Kotlin's experimental Playwright browser runner with headless Chromium. Playwright downloads the required browser on the first run; a system Chrome installation is not required.
