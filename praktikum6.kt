fun main (){
    println ("===== loping for =====")
    cetak_angka_for()
    println ("===== luping while =====")
    cetak_angka_while()
    println ("===== loping do-while =====")
    cetak_angka_do_while()

}

fun cetak_angka_for (){
    var i=1
    println ("===== print angka 1-5 dengan for=====")
    for (i in 1..5){
        println(i)
    }
}

fun cetak_angka_while(){
    var i=1 
    println ("===== print angka dengan while 1 sampei 5")
    while (i<=5){
        println(i)
        i++
    }
}

fun cetak_angka_do_while (){
    var i=1 
    println("===== print angka dengan do while 1 sampai 5")
    do {
        println(i)
        i++
    } while (i<=5) 
}