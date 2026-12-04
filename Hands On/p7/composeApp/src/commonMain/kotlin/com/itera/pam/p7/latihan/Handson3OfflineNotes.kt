package com.itera.pam.p7.latihan

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

// Hands-on 3: Offline-First — Tampilkan & Hapus Catatan
// Gunakan CatatanRepository dari Handson2Repository.kt (yang sudah kamu
// lengkapi) untuk menampilkan daftar catatan dalam LazyColumn, form untuk
// menambah catatan baru, dan tombol hapus per item.
//
// CATATAN: layar ini SENGAJA belum menampilkan apa pun (hanya placeholder
// di bawah) sampai semua TODO dilengkapi.

@Composable
fun Handson3Screen(database: AppDatabase) {
    // TODO 1: Buat repository
    val repository = remember { CatatanRepository(database) }

    // TODO 2: Ambil data catatan sebagai Compose state
    val catatanList by repository.getAll()
        .collectAsState(initial = emptyList())

    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 3: Offline-First - Catatan")

        Spacer(modifier = Modifier.height(12.dp))

        // TODO 4: Form tambah catatan
        OutlinedTextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul Catatan") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = isi,
            onValueChange = { isi = it },
            label = { Text("Isi Catatan") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                if (judul.isNotBlank() && isi.isNotBlank()) {
                    repository.tambah(judul, isi)
                    judul = ""
                    isi = ""
                }
            }
        ) {
            Text("Tambah")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // TODO 3: Tampilkan daftar catatan
        LazyColumn {
            items(catatanList) { catatan ->
                Column(modifier = Modifier.padding(8.dp)) {
                    Text("Judul: ${catatan.judul}")
                    Text("Isi: ${catatan.isi}")

                    Button(
                        onClick = {
                            repository.hapus(catatan.id)
                        }
                    ) {
                        Text("Hapus")
                    }
                }
            }
        }
    }
}

