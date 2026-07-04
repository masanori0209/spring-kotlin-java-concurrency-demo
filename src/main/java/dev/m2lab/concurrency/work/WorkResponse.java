package dev.m2lab.concurrency.work;

public record WorkResponse(
		String mode,
		int tasks,
		int delayMs,
		long elapsedMs,
		int successfulTasks) {
}
