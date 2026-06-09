
// Especificar dps o que a funcao faz
fun saudacaoInicial():Int = TODO()//define a saldaçao ao iniciar o codigo

//detalhar depois como a funçao gera segredos aleatorios
fun gerarSegredo():String = "ABCD"//define a palavra senha

//verifica se texto nas tentativas
fun respostaSegura() = readlnOrNull() ?: error("Sua resposta esta incorreta, desculpa")

/*
*recebe as tentativas do usuario
* */
fun playGames(segredo : String,tamanhoPalavra : Int, maxTentativas : Int){
    saudacaoInicial()
    do {
        println("por favor, entre com a sua suposição. Ela deve ter $tamanhoPalavra letras")
        val suposicao:String = respostaSegura()
    }while (!estaCerto(segredo,suposicao))
}

fun  parcialAcerto(segredo: String, suposicao:String):Int{
    val acertos = minOf(
        segredo.filter { it in suposicao }.length,
        suposicao.filter {it in segredo}.length
    )
    return acertos - exatoAcertos(segredo, suposicao)
}

fun exatoAcertos(segredo: String, suposicao: String):Int{
    return suposicao.filterIndexed{indce, letra -> letra == segredo[indce]}.length
}

//verificar se esta ceto mas apenas se todas estiverem certas
fun estaCerto(segredo: String, suposicao: String):Boolean = true

fun  voceVenceu(maxTentativas: Int, tentativas: Int){
    return if (maxTentativas < tentativas and estarCerto == true){
        println("Você Venceu!!!")
    }
}

fun vocePerdeu(tentativas: Int, maxTentativas: Int){
    return if(maxTentativas > tentativas and estaCerto == false){
        println("Voce Perdeu!!!")
    }
}

fun mostrarResultados

//
fun main(){
    val tamanhoPalavra: Int = 4
    val maxTentativas: Int = 5
    val exemploSegredo:String = "VACA"
    saudacaoInicial(tamanhoPalavra,maxTentativas,exemploSegredo)
    playGames(gerarSegredo(),maxTentativas,tamanhoPalavra)
}

/*
* Atividade para hoje
* Função estaAcerto() //Semana passada
* Função voceVenceu, retorna verdadeiro se maximoTentativas for menor que tentativas, e recebe estaAcerto(), tentativas:Inteiro, maximoDeTentativas:Inteiro
* Função vocePerdeu retorna falso se maximoTentativas for maior que tentativas, e recebe estaAcerto(), tentativas:Inteiro, maximoDeTentativas:Inteiro
* Função Mostrar Resultados, mostra quantos acerto parciais e de posição em texto legal
* Demais funções completas e comentadas
* */