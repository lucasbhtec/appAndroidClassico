//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//fun main() {
//
//    println("Digite uma cor")
//    var cor: String = readLine()!!.toString()
//    println(cor)
//
//    if (cor == "verde") {
//        println("sinal aberto")
//    } else {
//        if (cor == "amarelo") {
//            println("ateção")
//        } else {
//            if (cor == "vermelho") {
//                println("pare")
//            } else {
//                println("cor invalida")
//            }
//        }
//    }
//}
//fun main() {
//
//    println("Digite uma cor")
//    var cor: String = readLine()!!.toString()
//
//
//    if (cor == "verde") {
//        println("sinal aberto")
//        if (cor == "amarelo") {
//            println("atençao")
//            if (cor == "vermelho") {
//                println("pare")
//            } else {
//                println("invslida")
//            }
//        }
//    }
//}

//fun main() {
//
//    println("Digite uma cor")
//    var cor = readln().lowercase()
//    when (cor) {
//        "verde" -> println("Sinal aberto")
//        "amarelo" -> println("Atenção")
//        "vermelho" -> println("Pare")
//        else -> println("cor invalida")
//
//    }
//}

//fun main(){
//    println("digite um numero ")
//    var num1 = readln().toInt()
//    println("digite um outro numero ")
//    var num2 = readln().toInt()
//    if (num1 > num2) {
//        println("o numero um $num1 é maior doque o numero dois $num2")
//    } else {
//        println("o numero dois $num2 é maior doque o numero um $num1")
//    }
//}

fun main(){
    println("Digite um numero de 1 a 10")
    val num = readln().toInt()
    if (num % 2 == 0){
        println("par")
    } else{
        println("impar")
    }
}