package com.polman.oop.diagram2code

/**
 * Sesuai Diagram:
 * abstract class Person {
 *      +id: String
 *      +name: String
 *      #validateName(name: String): void
 *      +showInfo(): String
 *      +calculateFee(daysLate: Int): Double
 * }
 *
 * Invarian:
 *      - id non-blank
 *      - name 2..100 chars (trim), validateName() dipanggil di init/setter
 */

abstract class Person(
    val id: String,
    name: String
) {
    var name: String = name
        set(value) {
            validateName(value)
            field = value.trim()
        }

    init {
        require(id.isNotBlank()) { "id tidak boleh kosong" }
        validateName(name)
        this.name = name.trim()
    }

    /**
     * Validasi nama:
     * - tidak kosong setelah trim
     * - panjang 2..100
     * Lempar IllegalArgumentException jika tidak valid.
     */
    protected fun validateName(n: String) {
        val trimmed = n.trim()
        require(trimmed.isNotBlank()) { "name tidak boleh kosong" }
        require(trimmed.length in 2..100) { "name harus 2..100 karakter" }
    }

    /** Ringkasan identitas untuk audit/log. */
    abstract fun showInfo(): String

    /**
     * Hitung denda keterlambatan:
     * - Kontrak: daysLate >= 0 hasil >= 0.0
     * - implementasi di subclass (polimorfik).
     */
    abstract fun calculateFee(daysLate: Int): Double
}
