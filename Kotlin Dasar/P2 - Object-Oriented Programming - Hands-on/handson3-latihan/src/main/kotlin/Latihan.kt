// Hands-on 3: Sealed Class untuk State
// Tugas: Modelkan hasil pemanggilan network sebagai sealed class NetworkResult
// dengan 3 kemungkinan state: Loading, Success (membawa data), dan Error (membawa pesan).
//
// CATATAN: File ini belum bisa di-compile sampai kamu melengkapi semua TODO
// di bawah — itu normal untuk latihan ini!

// TODO 1: Ubah menjadi "sealed class NetworkResult" (bukan class biasa).
sealed class NetworkResult {

// TODO 2: Buat NetworkResult.Loading sebagai "object" (tidak butuh data tambahan),
    object Loading : NetworkResult()

// TODO 3: Buat NetworkResult.Success sebagai "data class" yang membawa property
    data class Success(val data: String) : NetworkResult()

// TODO 4: Buat NetworkResult.Error sebagai "data class" yang membawa property
    data class Error(val message: String) : NetworkResult()
}
fun describe(result: NetworkResult): String {
    // TODO 5: Gunakan `when` exhaustive (tanpa "else") untuk menangani ketiga
    return when (result) {
        is NetworkResult.Loading -> "Sedang memuat..."
        is NetworkResult.Success -> "Berhasil: ${result.data}"
        is NetworkResult.Error -> "Gagal: ${result.message}"
    }
}

fun main() {
    println(describe(NetworkResult.Loading))
    println(describe(NetworkResult.Success("Data pengguna berhasil diambil")))
    println(describe(NetworkResult.Error("Koneksi terputus")))
}
