# Dependency Audit Report

## Scope
Reviewed:
- `build.gradle.kts`
- `app/build.gradle.kts`
- `gradle/libs.versions.toml`
- `gradle/wrapper/gradle-wrapper.properties`
- app source and resource usage under `app/src/main`

## High-level summary
This project is **Compose-first**, but it still carries several **legacy XML-era dependencies and resources**. The biggest upgrade risk is the **Kotlin + Compose compiler** pairing. The second risk is the **Material3 / Compose BOM** upgrade path, because the app already uses newer Material3 APIs such as `SearchBar` and `TopAppBar`.

No known CVEs were found for the checked dependencies.

## Dependencies / versions that are worth upgrading carefully

| Dependency / setting | Current version | Why it matters | Breaking-change risk |
|---|---:|---|---|
| `org.jetbrains.kotlin.android` | `1.9.0` | This is the most sensitive toolchain pin in the project. | **High** — moving to Kotlin 2.x usually requires Compose compiler migration and build script changes. |
| `composeOptions.kotlinCompilerExtensionVersion` | `1.5.1` | This is tied to the older Compose compiler configuration style. | **High** — Kotlin 2.x uses the new Compose compiler plugin flow; this is a breaking build change. |
| `androidx.compose:compose-bom` | `2024.04.01` | All Compose UI libraries are aligned through this BOM. | **Medium/High** — newer BOMs can change Material3 APIs and deprecate older patterns. |
| `androidx.compose.material3:material3` | `1.3.0` | The app uses Material3 UI heavily. The catalog also declares a separate versioned `material3` alias. | **Medium/High** — Material3 upgrades can require UI code changes, especially around `SearchBar`, menus, and top bars. |
| `androidx.navigation:navigation-compose` | `2.8.7` | Navigation is used in `MainActivity`. | **Medium** — major navigation upgrades can affect back-stack and saved-state behavior. |
| `androidx.lifecycle` family | `2.8.6` | `viewModel()` and Compose state collection depend on it. | **Medium** — lifecycle upgrades are usually safe, but should be aligned together. |

## Legacy or likely-unused dependencies
These are not necessarily deprecated, but they look like leftovers from the XML implementation and are good candidates for removal once the app is fully Compose-based.

| Dependency | Evidence in codebase | Recommendation |
|---|---|---|
| `androidx.appcompat:appcompat` | No `AppCompatActivity` usage found. No XML screen depends on AppCompat widgets. | Likely removable. |
| `androidx.constraintlayout:constraintlayout` | `activity_main.xml` exists, but no Kotlin code references `R.layout.activity_main` or `setContentView(...)`. | Likely removable if the XML layout is truly abandoned. |
| `de.hdodenhof:circleimageview` | No `CircleImageView` usage found in Kotlin or XML. | Remove unless another hidden layout uses it. |
| `androidx.compose.material3:material3` alias in `libs.versions.toml` | The project uses `implementation(libs.androidx.material3)` from the BOM, not the versioned `material3` alias. | Remove the duplicate alias or switch to one strategy only. |
| `androidx.compose.material3:material3-adaptive-navigation-suite` | No usage found anywhere in the app. | Remove; it only adds dependency noise. |
| `androidx.activity:activity` | Current code uses `ComponentActivity` and `setContent`, which are already covered by the Compose activity stack. | Verify before removing; may be redundant. |

## Important resource-level findings
These are relevant because they explain why some dependencies still exist:
- `app/src/main/res/values/themes.xml` uses `Theme.Material3.DayNight.NoActionBar`, so `com.google.android.material:material` is still relevant for the XML theme layer.
- `app/src/main/res/layout/activity_main.xml` is present, but it is **not referenced** from the current Kotlin entry points.
- The UI at runtime is driven by Compose activities (`MainActivity`, `SplashActivity`, `AboutActivity`), not XML inflation.

## What will likely break if you upgrade

### 1) Kotlin 2.x / Compose compiler migration
If you upgrade Kotlin from `1.9.0` to `2.x`, expect build-breaking changes unless you also update the Compose compiler setup.

Likely required changes:
- Replace the old `composeOptions.kotlinCompilerExtensionVersion` approach with the Kotlin Compose compiler plugin flow.
- Re-test all Compose screens.
- Verify `activity-compose`, `navigation-compose`, and Material3 compatibility together.

### 2) Material3 / Compose BOM upgrade
Upgrading Compose BOM beyond the current pin may require source changes in:
- `SearchBar`
- `TopAppBar`
- `DropdownMenuItem`
- other Material3 components and typography usage

This project already uses newer Compose APIs, so a BOM jump should be treated as a code migration, not just a version bump.

### 3) XML cleanup removal
If you remove legacy dependencies like `constraintlayout`, `appcompat`, or `circleimageview`, make sure there are no remaining XML screens that depend on them.

Right now, `activity_main.xml` looks unused, so cleanup should be safe **after verification**.

## Recommended upgrade order
1. **Clean the catalog**: remove clearly unused aliases (`material3-adaptive-navigation-suite`, duplicate `material3` alias if unused).
2. **Remove abandoned XML dependencies**: `appcompat`, `constraintlayout`, `circleimageview` if no XML screens need them.
3. **Migrate the Kotlin/Compose toolchain**: Kotlin 2.x + Compose compiler plugin update.
4. **Upgrade Compose BOM / Material3** and fix any API changes.
5. **Align lifecycle/navigation versions** after the Compose migration.
6. **Then** consider AGP / Gradle wrapper upgrades if needed for the new toolchain.

## Short list of the main breaking-change candidates
- `kotlin = 1.9.0` → Kotlin 2.x
- `composeOptions.kotlinCompilerExtensionVersion = 1.5.1` → new Compose compiler plugin flow
- `androidx.compose:compose-bom = 2024.04.01` → newer BOMs / Material3 API churn
- Legacy XML dependency cleanup (`appcompat`, `constraintlayout`, `circleimageview`) if you want a Compose-only app

## Final note
The codebase is already mostly Compose-based, so the safest path is to **delete the unused XML stack first**, then do the **Kotlin + Compose migration** as a dedicated breaking change rather than mixing it with cleanup.

