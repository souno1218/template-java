# プロジェクト名

<このプロジェクトの目的を1〜2文で>

## テンプレートから作るとき

最初に、次の場所をプロジェクト名に合わせて書き換える。

| 場所 | 書き換え前 | 例 |
|---|---|---|
| `settings.gradle.kts` の `rootProject.name` | `project-name` | `order-service` |
| `build.gradle.kts` の `group` | `com.example` | `jp.example` |
| パッケージ（フォルダ名と `package` 文） | `com.example.projectname` | `jp.example.order` |
| `build.gradle.kts` の `mainClass` | `com.example.projectname.App` | `jp.example.order.App` |
| README の題 | `# プロジェクト名` | `# order-service` |

書き換えたら `./gradlew build` を実行して、通ることを確かめる。

## セットアップ

Java 21 と uv が要る。Gradle はラッパーが取ってくるので、入れなくてよい。

```bash
uvx pre-commit install   # commit・commit message・push の 3 つのフックが入る
```

重複の検出（jscpd）は Node で動く。Node が無いときは、検査を飛ばして警告する。

## 実行

```bash
./gradlew run
```

## 開発

```bash
uv run --no-project python tools/quality/check.py              # 検査 (push まで)
uv run --no-project python tools/quality/check.py --fix        # 整形などを直してから検査する
uv run --no-project python tools/quality/check.py --list       # 有効な検査の一覧
uv run --no-project python tools/quality/review_prompt.py      # チャット型の AI に渡すレビュー依頼文 (review.md)
./gradlew spotlessApply                                        # 整形だけ
```

フックで動く検査は次のとおり。中身はすべて `tools/quality/` にあり、Java の検査は `tools/quality/profiles/java.toml` にある。

| いつ | 検査 |
|---|---|
| commit | `check.py --stage commit`（Spotless・Checkstyle・PMD・Error Prone・NullAway、重複、AI 向け指示ファイルの食い違い、OKF の検証） |
| commit message を書いたあと | `guard.py`（理由のない抑制コメント、検査の設定を弱める変更、テストの削除） |
| push | `check.py --only-stage push`（テスト、変更した行のカバレッジ、push する commit すべての guard） |

- 抑制には理由を書く（例: `@SuppressWarnings("unchecked") // -- 外部 API の型のため`）。
- 検査を弱める変更が本当に必要なときは、確認したうえで commit message に `Quality-Ack: <理由>` の行を書く。
- 変更した行のカバレッジの基準と、比べる branch は `tools/quality/config.toml` にある。

```bash
# コミット時にフックがファイルを書き換えたら（Failed になる）、
# 修正後のファイルを add してからコミットし直す
git add -u
git commit
```

CI は GitHub Actions（`.github/workflows/ci.yml`）と GitLab CI（`.gitlab-ci.yml`）の両方を用意している。使わないほうは消してよい。GitLab の Runner が使えないあいだは `.gitlab-ci.yml` を置かない。

## ドキュメント

知識ドキュメント（提案・判断・実験・設計・参照）は `.okf/` にあります（Open Knowledge Format）。入口は [.okf/index.md](.okf/index.md)、AI エージェント向けの規約は [AGENTS.md](AGENTS.md) を参照（`CLAUDE.md` はこれを読み込むだけ）。
