import java.awt.desktop.AboutEvent

fun main() {
    val mas = Array(3) { Sportsmen() }
 try {
     for (i in 0..2) {
         println("--- Cтудент ${i + 1} ---")
         print("Фамилия: ")
         mas[i].fam = readLine() ?: ""
         print("Имя: ")
         mas[i].imya = readLine() ?: ""
         print("Спорт: ")
         mas[i].sport = readLine() ?: ""
         print("Lvl: ")
         mas[i].lvl = readLine() ?: ""
         print("Медали (кол-во): ")
         mas[i].nagrady = readLine()?.toIntOrNull() ?: 0

         mas[i].win()
         mas[i].ves = 70
         println()
     }
 }
 catch (E: Exception)
 {
     println("ошибка ввода")
 }
    println("\n=== Результат===")
    for (s in mas) {
        s.pokazat()
        println("Pro? ${s.checkPro()}")
        println("---")
    }
//псвеводноим использование
    println("\n ОБЪЕКТ через alias:")
    val p: Profik = Profik("Ведерников", "димас", "Box")
    p.lvl = "pro"
    p.win()
    p.pokazat()


    val forestud: Abroad = Abroad(" kitaez", " kitay")
    forestud.pokazat()
}
