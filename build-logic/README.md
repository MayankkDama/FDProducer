# Convention Plugins

The `build-logic` folder defines project-specific convention plugins, used to keep a single
source of truth for common module configurations.

This approach is heavily based on
[Now in android build-logic](https://github.com/android/nowinandroid/tree/main/build-logic)
Some more references to learn
[Sharing build logic between subprojects Sample](https://docs.gradle.org/current/samples/sample_convention_plugins.html)
[Developing Custom Gradle Plugins](https://docs.gradle.org/current/userguide/custom_plugins.html)

By setting up convention plugins in `build-logic`, we can avoid duplicated build script setup,
messy `subproject` configurations, without the pitfalls of the `buildSrc` directory.

`build-logic` is an included build, as configured in the root
[`settings.gradle.kts`](../settings.gradle.kts).

Inside `build-logic` is a `convention` module, which defines a set of plugins that all normal
modules can use to configure themselves.

`build-logic` also includes a set of `Kotlin` files used to share logic between plugins themselves,
which is most useful for configuring Android components (libraries vs applications) with shared
code.

These plugins are *additive* and *composable*, and try to only accomplish a single responsibility.
Modules can then pick and choose the configurations they need.
If there is one-off logic for a module without shared code, it's preferable to define that directly
in the module's `build.gradle`, as opposed to creating a convention plugin with module-specific
setup.

## Git pre-commit hooks

Git pre-commit hooks should be installed after every clone of the repository.

To install it, run `./gradlew installGitHooks` command from root project terminal.

To delete it, run `./gradlew deleteGitHooks` command from root project terminal.

For technical implementation
see [GitHooksConventionPlugin](build-logic/convention/src/main/kotlin/GitHooksConventionPlugin.kt)
and [pre-commit.sh](git-hooks/pre-commit.sh)