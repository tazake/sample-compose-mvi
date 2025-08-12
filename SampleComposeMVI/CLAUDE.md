# CLAUDE.md

必ず日本語で回答してください。

This file provides guidance to Claude Code (claude.ai/code) when working with code in this
repository.

## Project Overview

This is an Android Compose application using MVI architecture pattern, built with Kotlin and Jetpack
Compose. The project follows a single-module structure with modern Android development practices.

## Architecture

- **UI Framework**: Jetpack Compose with Material3 design system
- **Architecture Pattern**: MVI (Model-View-Intent) - implied by project name
- **Language**: Kotlin with Java 11 target
- **Package Structure**: `com.example.tazake.samplecomposemvi`
- **Theme System**: Custom theme implementation in `ui.theme` package

## Development Commands

### Building

- Build debug APK: `./gradlew assembleDebug`
- Build release APK: `./gradlew assembleRelease`
- Clean build: `./gradlew clean`

### Testing

- Run unit tests: `./gradlew test`
- Run instrumented tests: `./gradlew connectedAndroidTest`
- Run specific test class: `./gradlew test --tests "*.ExampleUnitTest"`

### Code Quality

- Run Detekt static analysis: `./gradlew detekt`
- Detekt configuration is customized for Compose development in `config/detekt/detekt.yml`
- Custom Detekt Compose rules are included via `detekt-compose-0.4.22-all.jar`

### Installation

- Install debug build: `./gradlew installDebug`
- Uninstall: `./gradlew uninstallDebug`

## Key Configuration

### Android Configuration

- **Compile SDK**: 36
- **Target SDK**: 36
- **Min SDK**: 29
- **Namespace**: `com.example.tazake.samplecomposemvi`

### Dependencies Management

- Uses Gradle Version Catalog (`gradle/libs.versions.toml`)
- Compose BOM manages Compose library versions
- Standard Android testing framework with Espresso

### Code Style

- Detekt rules customized for Compose:
    - Relaxed complexity rules for `@Composable` functions
    - Special naming conventions for Compose functions (PascalCase allowed)
    - Preview functions exempt from certain rules
- Kotlin code style configuration in `config/kotlin_code_style.xml`

## Project Structure

```
app/src/main/
├── AndroidManifest.xml
├── java/com/example/tazake/samplecomposemvi/
│   ├── MainActivity.kt
│   └── ui/theme/
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
└── res/
    ├── values/
    ├── drawable/
    └── mipmap-*/
```

## コーディング規約とルール

### MVI アーキテクチャパターン

**必須**: 以下のMVIパターンに厳密に従ってください：

1. **State（状態）**
   - すべてのUI状態は`data class`で定義
   - Immutableオブジェクトのみ使用
   - デフォルト値を必ず設定

2. **Intent（意図）**
   - ユーザーアクションは`sealed class`で定義
   - 各Intentは明確な名前を持つ（例：`LoadData`, `UpdateUser`）

3. **ViewModel**
   - StateFlowを使用して状態管理
   - Intentを受け取り、状態を更新する純粋関数として実装
   - 副作用（API呼び出し等）は明確に分離

### Kotlin コーディングスタイル

**ベーススタイル**: `config/kotlin_code_style.xml`のKotlin Official準拠

**命名規則**:
- クラス名: PascalCase（例：`UserViewModel`）
- 関数名: camelCase（例：`loadUserData`）
- プロパティ名: camelCase（例：`userName`）
- Composable関数: PascalCase（例：`UserProfileScreen`）
- 定数: UPPER_SNAKE_CASE（例：`MAX_RETRY_COUNT`）
- パッケージ名: 小文字とピリオド（例：`com.example.feature`）

**インデントとフォーマット**:
- インデント: 4スペース（タブ使用禁止）
- 継続インデント: 4スペース
- 行の最大長: 120文字
- 末尾の空白文字削除必須

**列挙型（Enum）のスタイル**:
- 各定数は新しい行に配置（`ENUM_CONSTANTS_WRAP = 2`準拠）
```kotlin
enum class UserState {
    LOADING,
    SUCCESS,
    ERROR
}
```

**クラスとプロパティ**:
- クラス宣言時のコンストラクタは同じ行
- プライマリコンストラクタのパラメータが複数行の場合は各パラメータを新しい行に
- プロパティの初期化は宣言と同じ行

**関数のスタイル**:
- 単一式関数は`=`を使用
- パラメータが複数行になる場合は各パラメータを新しい行に配置
- 戻り値の型は明示的に記述（推論可能でも）

**Import文の順序**:
1. Android標準ライブラリ
2. サードパーティライブラリ
3. 自プロジェクトのパッケージ
- 各グループ間に空行を追加
- アルファベット順にソート

**Composable関数のルール**:
- プレビュー用関数には必ず`@Preview`アノテーション
- パラメータにはデフォルト値を設定
- 状態管理は`remember`と`rememberSaveable`を適切に使い分け
- 副作用は`LaunchedEffect`、`DisposableEffect`等を使用
- Modifierパラメータは必ず`modifier: Modifier = Modifier`として定義

**XMLリソースファイルのスタイル**:
- `xmlns:android`を最初に配置
- その他の`xmlns`宣言をアルファベット順で配置
- `android:id`属性を最初に配置
- `android:name`属性を次に配置
- その他のAndroid属性はAndroid標準順序に従う
- カスタム属性は最後にアルファベット順で配置

### Detekt準拠事項

**基本設定**: `config/detekt/detekt.yml`の設定に厳密に従う

**複雑度制限**:
- 認知複雑度: 20以下
- 循環的複雑度: 15以下
- 関数長: 60行以内（`@Composable`関数は例外）
- パラメータ数: 関数10個、コンストラクタ11個以内（`@Composable`、`@Preview`は例外）
- 複雑な条件文: ネスト4階層以下

**命名規則**:
- 関数名: `[a-zA-Z][a-zA-Z0-9]*`（`@Composable`関数は例外でPascalCase）
- Boolean プロパティ: `^(is|can|has)[A-Z][A-Za-z0-9]*`
- 関数名の最大長: 45文字

**コードスタイル**:
- 最大行長: 120文字
- if文の波括弧: 単行は必要時のみ、複数行は必須
- when文の波括弧: 単行は禁止、複数行は必須
- マジックナンバー使用禁止（enum、プロパティ宣言、Companionオブジェクトは例外）
- ループには必須波括弧
- 式形式の関数本体を推奨
- return文は関数あたり3つまで

**禁止事項**:
- `STOPSHIP:`、`HACK:`コメント禁止
- 分解宣言は5つまで
- ワイルドカードimport使用禁止
- 未使用プライベートメンバー（`@Preview`は例外）

### Jetpack Compose 専用ルール

**状態管理（State Hoisting）**:
```kotlin
// ✅ 良い例: 状態を上位に持ち上げ
@Composable
fun UserScreen(
    userState: UserState,
    onUserAction: (UserAction) -> Unit,
    modifier: Modifier = Modifier
) { /* ... */ }

// ❌ 悪い例: Composable内で状態を直接操作
@Composable
fun UserScreen(viewModel: UserViewModel) { /* ... */ }
```

**Composable関数の命名とパラメータ**:
- Unit返却のComposable: PascalCase（例：`UserProfileCard`）
- 値返却のComposable: camelCase（例：`rememberUserState`）
- イベントパラメータ: 現在形（`onClick`、`onChange`）
- Preview関数: `private`修飾子必須

**パラメータの順序**:
1. 必須パラメータ
2. `modifier: Modifier = Modifier`（必須）
3. オプショナルパラメータ
4. コンテンツ/スロットパラメータ（trailing lambda）

**状態とEffect使用ルール**:
- 状態作成時は必ず`remember`使用
- `MutableState`をパラメータとして渡すことを禁止
- 型固有の状態バリアント使用（`mutableIntStateOf`等）
- 依存関係を明示的に記述

**Modifierルール**:
- 全てのComposableに`modifier: Modifier = Modifier`パラメータ必須
- 最上位レイアウトにModifierを適用
- Modifierの再利用禁止
- 正しいModifier順序を遵守

**パフォーマンス要件**:
- 不安定なコレクションの使用禁止
- Immutableデータ構造を使用
- kotlinx.collections.immutableライブラリ推奨
- Composable内の副作用に注意

**CompositionLocal使用制限**:
- 可能な限りCompositionLocal使用を避ける
- 状態を明示的にパラメータで渡す
- ViewModelの直接転送を避ける

### テスト実装ルール

**Unit Tests**:
- ViewModelのテストは必須
- 状態変化のテストを含める
- Mock使用時は`mockk`ライブラリを使用

**UI Tests**:
- 主要な画面遷移をテスト
- Compose Testing APIを使用
- `@get:Rule val composeTestRule = createComposeRule()`

### パフォーマンスガイドライン

**Compose最適化**:
- 不要なリコンポジションを避ける
- `derivedStateOf`を適切に使用
- 重い処理は`LaunchedEffect`内で実行

**メモリ使用量**:
- ViewModelでのContext参照を避ける
- 画像読み込みは適切なライブラリ（Coil等）を使用

### セキュリティ要件

**データ保護**:
- 機密情報はSharedPreferencesに平文保存しない
- API キーは`BuildConfig`からのみ読み込み
- ログ出力に個人情報を含めない

## Development Notes

- The project uses edge-to-edge display with `enableEdgeToEdge()`
- Compose tooling and preview support is fully configured
- ProGuard rules are set up but minification is disabled for debug builds
- Test instrumentation runner configured for Android testing
