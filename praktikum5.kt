fun main (){
    cek_nama_hari()
    cek_khodam()

}

fun cek_nama_hari(){
    val hari = 4 

        val namaHari = when (hari){
            1-> "senin"
            2-> "selasa"
            3-> "rabu"
            4-> "kamis"
            5-> "jum'at"
            6-> "sabtu"
            7-> "minggu"
            else -> "input hari salah"
        }

        println("Hari ini adalah $namaHari")
} 

fun cek khodam(){

    val khodam = "januari" 

    when (khodam){
        "januari", "februari", "maret", -> println ("khodam anda adalah harimau")
        "april =", "mei", "juli" -> println ("khodam anda adalah kucing")
        "agustus", "september", "oktober" -> println ("khodam anda adalah macan ciremai")
        "nevember", "desember" -> println ("khodam anda adalah hiu pantai selatan")
        else -> println ("anda tidak punya khodam")

    }
}