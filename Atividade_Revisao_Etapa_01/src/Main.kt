class Atleta(val nome: String) {

    // atributos privados
    private var peso: Double = 0.0
    private var altura: Double = 0.0

    // bloco init
    init {
        println("Atleta $nome matriculado!")
    }

    // atualizar dados
    fun atualizarDados(p: Double, a: Double) {
        if (p <= 0 || a <= 0) {
            println("Dados inválidos")
        } else {
            peso = p
            altura = a
        }
    }

    // cálculo do IMC com retorno implícito
    fun calcularIMC() = peso / (altura * altura)

    // categoria usando if como expressão
    fun verificarCategoria() =
        if (calcularIMC() < 18.5) {
            "Abaixo do peso"
        } else if (calcularIMC() < 25.0) {
            "Peso normal"
        } else {
            "Sobrepeso"
        }
}

fun main() {

    print("Digite o nome do atleta: ")
    val nome = readln()

    print("Digite o peso: ")
    val peso = readln().toDouble()

    print("Digite a altura: ")
    val altura = readln().toDouble()

    val atleta = Atleta(nome)

    atleta.atualizarDados(peso, altura)

    println("Nome: $nome")
    println("IMC: ${atleta.calcularIMC()}")
    println("Categoria: ${atleta.verificarCategoria()}")
}
