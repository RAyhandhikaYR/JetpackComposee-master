package com.example.jetpackcompose.data

import com.example.jetpackcompose.model.Quote

object QuoteRepository {
    fun getQuotes(): List<Quote> {
        return listOf(
            Quote("Saya tidak pernah terlambat, jamnya saja yang terlalu cepat.", "Anonim Karyawan Teladan"),
            Quote("Diet saya sederhana, kalau lapar saya makan… kalau kenyang ya tetap makan.", "Chef Random"),
            Quote("Belajar itu penting, tapi jangan sampai lupa password Wi-Fi.", "Mahasiswa Abadi"),
            Quote("Saya olahraga tiap hari… olahraga pikiran, mikirin kerjaan yang nggak kelar-kelar.", "Pak Bos"),
            Quote("Bahagia itu sederhana: scroll TikTok sampai lupa tugas.", "Generasi Rebahan")
        )
    }
}
