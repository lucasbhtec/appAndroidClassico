open class Post(val autor: String) {
    open fun formatarParaFeed(): String {
        return "Post genérico de $autor"
    }
}

class PostTexto(autor: String, val mensagem: String) : Post(autor) {
    // TODO: Sobrescreva 'formatarParaFeed' para retornar: "Texto: [mensagem] - por [autor]"
    override fun formatarParaFeed(): String {
        return "Texto: $mensagem - por [$autor]"
    }
}

class PostFoto(autor: String, val filtro: String) : Post(autor) {
    // TODO: Sobrescreva 'formatarParaFeed' para retornar: "Foto com filtro [filtro] - por [autor]"
    override fun formatarParaFeed(): String {
        return "Foto com filtro [$filtro] - por [$autor]"
    }
}

fun main() {
    val listaFeed: List<Post> = listOf(
        PostTexto("João", "Olá mundo!"),
        PostFoto("Maria", "Sépia")
    )

    for (p in listaFeed) {
        println(p.formatarParaFeed())
    }
}

