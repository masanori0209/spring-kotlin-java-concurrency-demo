package dev.m2lab.concurrency

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class SpringKotlinJavaConcurrencyDemoApplication

fun main(args: Array<String>) {
	runApplication<SpringKotlinJavaConcurrencyDemoApplication>(*args)
}
