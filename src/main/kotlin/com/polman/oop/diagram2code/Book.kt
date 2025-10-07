package com.polman.oop.diagram2code

/**
 * class Book: Loanable {
 *  +id: String
 *  +title: String
 *  +author: String
 *  +year: Int
 *  +totalCount: Int
 *  -availableCount: Int
 *  +inStock(): Boolean
 *  +loan(to: Member): Boolean
 *  +returnOne(): void
 *  +available(): Int
 *  +info() : String
 * }
 *
 * invarian:
 * - 0 <= availableCount <= totalCount
 * - year = [1400..2100]
 * - loan(): false jika stok habis
 * - returnOne(): tidak boleh melebihi totalCount (lempar exception)
 */

class Book(
    val id: String,
    val title: String,
    val author: String,
    val year: Int,
    val totalCount: Int
) : Loanable {

    // Simpan stok tersedia saat ini (private), inisialisasi = totalCount
    private var availableCount: Int = totalCount

    init {
        // validasi awal
        require(id.isNotBlank()) { "id tidak boleh kosong" }
        require(title.isNotBlank()) { "title tidak boleh kosong" }
        require(author.isNotBlank()) { "author tidak boleh kosong" }
        require(year in 1400..2100) { "year harus antara 1400..2100" }
        require(totalCount >= 0) { "totalCount tidak boleh negatif" }

        // pastikan availableCount sesuai invarian
        availableCount = totalCount
        require(availableCount in 0..totalCount) { "availableCount harus di antara 0 dan totalCount" }
    }

    fun inStock(): Boolean {
        return availableCount > 0
    }

    override fun loan(to: Member): Boolean {
        // jika tersedia, kurangi stok dan return true
        if (!inStock()) return false
        availableCount--
        require(availableCount >= 0) { "availableCount tidak boleh negatif" }
        return true
    }

    fun returnOne() {
        // tambah stok, tapi jangan melebihi totalCount
        if (availableCount >= totalCount) {
            throw IllegalArgumentException("Stok penuh — tidak bisa menambah lagi")
        }
        availableCount++
        require(availableCount <= totalCount) { "availableCount tidak boleh melebihi totalCount" }
    }

    fun available(): Int {
        return availableCount
    }

    fun info(): String {
        return "Book[id=$id, title=$title, author=$author, year=$year, stock=$availableCount/$totalCount]"
    }
}
