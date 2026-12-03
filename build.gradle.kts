// 検査の設定 (整形・lint・null 安全・カバレッジ) は buildSrc の quality-conventions にまとめてある。
// この plugins の行を消すと、検査がすべて外れる (tools/quality/guard.py が止める)。
plugins {
    id("quality-conventions")
    application
}

group = "com.example"
version = "0.1.0"

dependencies {
    // プロジェクトで使うライブラリをここに書く
}

application {
    mainClass = "com.example.projectname.App"
}
