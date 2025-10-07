package com.polman.oop.diagram2code

/**
 * class Number : Person {
 *      +level:MemberLevel
 *      +showInfo():String
 *      +calculateFee(daysLate: Int): Double
 * }
 */

class Member (
    id: String,
    name: String,
    val level: MemberLevel
) : Person(id, name) {

    override fun showInfo(): String {
        // TODO: kembalikan string informatif, mis: "Member[id=...,name=..., level=...]"
        return "Member[id=$id, name=$name, level=$level]"
        TODO("implement Member showInfo()")
    }

    override fun calculateFee(daysLate: Int): Double {
        // TODO: implement kebijakan denda per level,
        // Contoh (boleh disesuaikan, tapi konsisten di semua pengujian):
         if (daysLate <= 0) return 0.0
         val rate = when(level) {
         MemberLevel.REGULAR -> 2000.0
         MemberLevel.GOLD -> 1500.0
         MemberLevel.PLATINUM -> 1000.0
         }
         return rate * daysLate
        TODO("implement Member.calculateFee (Polimorfik)")
    }
}