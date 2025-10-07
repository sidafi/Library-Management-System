package com.polman.oop.diagram2code

/**
 *  class Librarian: Person {
 *      +staffCode: String
 *      +showInfo(): String
 *      +calculateFee(daysLate; Int): Double
 *  }
 *
 *  Catatan:
 *  - staffCode non-blank
 *  - calculateFee() selalu 0.0
 */

class Librarian(
    id: String,
    name: String,
    val staffCode: String
) : Person(id, name) {

    init {
        // validasi staffCode non-blank
        require(staffCode.isNotBlank()) { "staffCode tidak boleh kosong" }
    }

    override fun showInfo(): String {
        // kembalikan string informatif
        return "Librarian[id=$id, name=$name, staffCode=$staffCode]"
    }

    override fun calculateFee(daysLate: Int): Double {
        // Librarian tidak kena denda -> selalu 0.0
        return 0.0
    }
}
