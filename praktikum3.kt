fun ucapkan_salam(){ // Perbaikan: nama fungsi tidak boleh ada spasi
    println("assalamualaikum... selamat siang warga fkom semuanya")
}

fun salam(nama : String) { // Perbaikan: Tipe data 'String' diawali huruf kapital
    println("helo nama saya, $nama")
}

fun kali (a:Int, b:Int): Int { // Perbaikan: Tipe data 'Int' diawali huruf kapital
    return a*b
}

fun tambah (a:Int, b:Int) = a+b

// Perbaikan: 'Fload' menjadi 'Float' dan logika pembagiannya salah (sebelumnya pengurangan)
fun bagi (a: Float, b: Float) {
    println ("pembagian antara $a dan $b adalah ${a/b}")
}

// Penambahan: Fungsi 'kurang' yang sebelumnya belum ada
fun kurang(a: Int, b: Int) {
    println("hasil pengurangan dari $a dan $b adalah ${a-b}")
}


fun main (){
    println ("====== Fungsi standar kotlin =======")
    ucapkan_salam ()
    salam("adi")

    // Perbaikan: Typo 'anrata' menjadi 'antara'
    print("hasil perkalian antara 3 dan 10 adalah = ")
    println (kali(3,10))
    println ("hasil pertambahan dari 20 dan 10 adalah = ${tambah(20,10)}")
    bagi (20f,4f)
    kurang(13,9)
}