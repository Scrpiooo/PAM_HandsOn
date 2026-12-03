package com.itera.pam.p2

import kotlinx.coroutines.*

// Hands-on 1: Coroutines Dasar
// Tugas: Ambil data dari 2 sumber secara PARALEL menggunakan async/await,
// lalu gabungkan hasilnya. Total waktu eksekusi harus < 2 detik (bukan ~1800ms
// yang akan terjadi jika dijalankan secara sequential).

suspend fun fetchUserProfile(userId: String): String {
    delay(1000) // Simulasi network delay
    return "User: John Doe"
}

suspend fun fetchUserPosts(userId: String): List<String> {
    delay(800) // Simulasi network delay
    return listOf("Post 1", "Post 2", "Post 3")
}

fun main() = runBlocking {
    // TODO 1: Jalankan fetchUserProfile dan fetchUserPosts secara PARALEL dengan async
    val userProfile = async {
        fetchUserProfile("123")
    }

    val userPosts = async {
        fetchUserPosts("123")
    }

    // TODO 2: Tunggu kedua hasil dengan await(), lalu tampilkan dengan println
    println(userProfile.await())
    println("Posts: ${userPosts.await()}")

    // TODO 3: Ukur waktu eksekusi (harus mendekati 1000ms, bukan 1800ms)
    val startTime = System.currentTimeMillis()

    println(userProfile.await())
    println("Posts: ${userPosts.await()}")

    val endTime = System.currentTimeMillis()
    println("Waktu: ${endTime - startTime}ms")
}
