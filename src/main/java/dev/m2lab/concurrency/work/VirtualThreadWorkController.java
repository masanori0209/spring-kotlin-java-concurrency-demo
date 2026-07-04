package dev.m2lab.concurrency.work;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.IntStream;

import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Profile("virtual-threads")
public class VirtualThreadWorkController {

	@GetMapping("/api/work")
	public WorkResponse work(
			@RequestParam(defaultValue = "50") int tasks,
			@RequestParam(defaultValue = "20") int delayMs) {
		int safeTasks = Math.clamp(tasks, 1, 500);
		int safeDelayMs = Math.clamp(delayMs, 1, 5_000);

		long startNs = System.nanoTime();
		int successful = runConcurrentBlockingWork(safeTasks, safeDelayMs);
		long elapsedMs = (System.nanoTime() - startNs) / 1_000_000;

		return new WorkResponse(
				"virtual-threads",
				safeTasks,
				safeDelayMs,
				elapsedMs,
				successful);
	}

	private static int runConcurrentBlockingWork(int tasks, int delayMs) {
		try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
			List<Future<Integer>> futures = IntStream.range(0, tasks)
					.mapToObj(i -> executor.submit(() -> {
						BlockingWork.INSTANCE.simulateIoWait(delayMs);
						return i;
					}))
					.toList();

			int count = 0;
			for (Future<Integer> future : futures) {
				future.get();
				count++;
			}
			return count;
		} catch (Exception ex) {
			throw new IllegalStateException("virtual thread work failed", ex);
		}
	}
}
