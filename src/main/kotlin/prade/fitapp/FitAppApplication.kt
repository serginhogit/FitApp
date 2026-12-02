package prade.fitapp

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class FitAppApplication

fun main(args: Array<String>) {
    runApplication<FitAppApplication>(*args)
}
