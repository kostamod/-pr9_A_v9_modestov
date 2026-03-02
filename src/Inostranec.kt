class Inostranec  : Student {  // класс наследник
    var strana: String = ""
    var viza: Boolean = true



    constructor(f: String, s: String) : super() { //доп свой конструктор
        this.fam = f
        this.strana = s

    }

    override fun pokazat() {
        super.pokazat()
        println("Страна: $strana  , Viza: $viza ") // функция переопределения вывода
    }

    fun checkViza() = viza
    fun changeStrana ( nova: String) { strana= nova}


}
