package dev.m2lab.concurrency.work

import org.springframework.beans.factory.annotation.Value
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class ModeController(
	@Value("\${concurrency.mode:unknown}") private val mode: String,
	@Value("\${spring.threads.virtual.enabled:false}") private val virtualThreadsEnabled: Boolean,
) {

	@GetMapping("/api/mode")
	fun mode(): Map<String, Any> = mapOf(
		"mode" to mode,
		"virtualThreadsEnabled" to virtualThreadsEnabled,
		"endpoint" to "/api/work?tasks=50&delayMs=20",
	)
}
