package dev.m2lab.concurrency.work

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import org.springframework.context.annotation.Profile
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@Profile("coroutines")
class CoroutineWorkController {

	@GetMapping("/api/work")
	suspend fun work(
		@RequestParam(defaultValue = "50") tasks: Int,
		@RequestParam(defaultValue = "20") delayMs: Int,
	): WorkResponse {
		val safeTasks = tasks.coerceIn(1, 500)
		val safeDelayMs = delayMs.coerceIn(1, 5_000)

		val startNs = System.nanoTime()
		val successful = runConcurrentBlockingWork(safeTasks, safeDelayMs)
		val elapsedMs = (System.nanoTime() - startNs) / 1_000_000

		return WorkResponse(
			"coroutines",
			safeTasks,
			safeDelayMs,
			elapsedMs,
			successful,
		)
	}

	private suspend fun runConcurrentBlockingWork(tasks: Int, delayMs: Int): Int = coroutineScope {
		(0 until tasks)
			.map { index ->
				async(Dispatchers.IO) {
					BlockingWork.simulateIoWait(delayMs)
					index
				}
			}
			.awaitAll()
			.size
	}
}
