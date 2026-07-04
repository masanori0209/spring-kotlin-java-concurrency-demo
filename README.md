# spring-kotlin-java-concurrency-demo

Spring Boot 3.5 / Java 21 で、**同じ `/api/work` API** を次の 2 通りで実装して比較するデモです。

| profile | 実装 | 有効化 |
|---|---|---|
| `virtual-threads` | Java + `Executors.newVirtualThreadPerTaskExecutor()` | `spring.threads.virtual.enabled=true` |
| `coroutines` | Kotlin + `suspend` + `async(Dispatchers.IO)` | `kotlinx-coroutines-reactor` が classpath に必要 |

## 要件

- JDK 21+
- curl（ベンチ用）

## 起動

```bash
git clone https://github.com/masanori0209/spring-kotlin-java-concurrency-demo.git
cd spring-kotlin-java-concurrency-demo
chmod +x gradlew scripts/*.sh

# Java 仮想スレッド版
./scripts/run-virtual-threads.sh

# Kotlin コルーチン版（別ターミナル）
./scripts/run-coroutines.sh
```

デフォルトポートは **18080** です（8080 が埋まっている環境向け）。

```bash
curl http://127.0.0.1:18080/api/mode
curl "http://127.0.0.1:18080/api/work?tasks=50&delayMs=20"
```

## スモーク / ベンチ

```bash
./scripts/run-all.sh
./scripts/bench.sh 50 20 5
```

## 記事

- Zenn: https://zenn.dev/m2lab/articles/spring-kotlin-coroutines-java-virtual-threads
