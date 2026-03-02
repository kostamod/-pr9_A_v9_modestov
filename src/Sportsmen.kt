class Sportsmen : Student {  // класс наследник
    var lvl: String = ""
    var nagrady: Int = 0

    constructor() : super() // первичный пустой констр.

    constructor(f: String, i: String, s: String) : this() { //доп свой конструктор
        this.fam = f
        this.imya = i
        this.sport = s
    }

    override fun pokazat() {
        super.pokazat()
        println("Lvl: $lvl, Медали: $nagrady") // функция переопределения вывода
    }

    fun checkPro(): Boolean = lvl == "pro" // проверка про или нет

    fun win() { nagrady++ } // функция увеличение наград
}
