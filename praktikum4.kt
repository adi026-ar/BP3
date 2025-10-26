fun main (){
    cek_login ()
}

fun cek_login(){

    val username = "admin"
    val password = "FkomJuara1"

    if (username == "admin" && password == "FkomJuara1"){
        println ("anda berhasil masuk ")
    } else {
        println ("kombinasi username dan password anda salah")
    }
}