class KamarKos(
    private val nomorKamar: String,
    private var harga: Int,
    var isTersedia: Boolean = true
) {
    fun tampilkanInfo() {
        val status = if (isTersedia) "Kosong" else "Terisi"
        println("Kamar $nomorKamar | Harga: Rp$harga | Status: $status")
    }

    fun ubahStatusKamar(): Boolean {
        isTersedia = !isTersedia
        return isTersedia
    }
}

fun main() {
    val kamarA1 = KamarKos("A-01", 1500000)
    kamarA1.tampilkanInfo() // Ini akan berjalan normal
    //kamarA1.harga = 2000000
}