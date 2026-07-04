package dev.m2lab.concurrency.work

/**
 * JDBC や RestTemplate のような「ブロッキング I/O 待ち」を模す。
 * Java / Kotlin どちらの実装も同じ sleep を使う。
 */
object BlockingWork {
	fun simulateIoWait(delayMs: Int) {
		Thread.sleep(delayMs.toLong())
	}
}
