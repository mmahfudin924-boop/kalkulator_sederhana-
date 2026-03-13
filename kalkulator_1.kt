class Kalkulator {

    fun tambahNilai(a: Double, b: Double) = a + b
    fun kurangNilai(a: Double, b: Double) = a - b
    fun kaliNilai(a: Double, b: Double) = a * b
    fun bagiNilai(a: Double, b: Double) = a / b
}

fun formatAngka(x: Double): String {
    return if (x % 1.0 == 0.0) x.toInt().toString() else x.toString()
}

fun main() {

    val k = Kalkulator()

    println("Masukkan operasi")
    val data = readLine()!!.split(" ").toMutableList()

    var i = 0
    while (i < data.size) {

        if (data[i] == "*" || data[i] == "/") {

            val a = data[i - 1].toDouble()
            val b = data[i + 1].toDouble()

            val hasil = if (data[i] == "*") k.kaliNilai(a, b) else k.bagiNilai(a, b)

            println("${formatAngka(a)} ${data[i]} ${formatAngka(b)} = ${formatAngka(hasil)}")

            data[i - 1] = hasil.toString()
            data.removeAt(i)
            data.removeAt(i)

            i = 0
        } else {
            i++
        }
    }

    var hasil = data[0].toDouble()
    i = 1

    while (i < data.size) {

        val angka = data[i + 1].toDouble()

        hasil = if (data[i] == "+") {
            val h = k.tambahNilai(hasil, angka)
            println("${formatAngka(hasil)} + ${formatAngka(angka)} = ${formatAngka(h)}")
            h
        } else {
            val h = k.kurangNilai(hasil, angka)
            println("${formatAngka(hasil)} - ${formatAngka(angka)} = ${formatAngka(h)}")
            h
        }

        i += 2
    }

    println("Hasil akhir = ${formatAngka(hasil)}")
}