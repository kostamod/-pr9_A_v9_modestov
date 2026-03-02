typealias Profik = Sportsmen
typealias Abroad = Inostranec
open class Student {
    var imya: String = ""
    var otch: String = ""
    var fam: String = ""
    var pol: String = ""
    var gr: String = ""
    var dr: String = ""
    var rost: Int = 0
    var ves: Int = 0
    var sport: String = ""

    open fun pokazat() {
        println("ФИО: $fam $imya $otch")
        println("Группа: $gr, Sport: $sport")
    }

    fun vesNorm(): Boolean = ves in 50..95
}





