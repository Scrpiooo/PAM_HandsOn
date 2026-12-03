package com.itera.pam.p2

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlin.random.Random

// Hands-on 2: Flow dengan Operators
// Tugas: Buat Flow yang mensimulasikan sensor suhu, filter suhu di atas 30°C,
// dan tampilkan warning dengan format yang bagus.

fun temperatureSensor(): Flow<Int> = flow {
    repeat(10) {
        delay(500)
        val temp = Random.nextInt(20, 40)
        emit(temp)
    }
}

fun main() = runBlocking {
    temperatureSensor()
        .filter { it > 30 }
        .map { temp ->
            "⚠️ WARNING: Suhu tinggi terdeteksi: ${temp}°C"
        }
        .collect { warning ->
            println(warning)
        }
}
