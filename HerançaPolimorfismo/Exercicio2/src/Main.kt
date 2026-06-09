open class Post(val autor: String, val timestamp: Long)

// TODO: Crie a classe 'PostVideo' que herda de 'Post'
// Deve ter uma propriedade extra: 'urlVideo' (String)
// Deve ter uma propriedade extra: 'duracaoSegundos' (Int)

class PostVideo(
    autor: String,
    timestamp: Long,
    val urlVideo: String,
    val duracaoSegundos: Int
) : Post(autor, timestamp)

fun main() {
    val video = PostVideo(
        "Dev Mobile",
        1672531200,
        "https://video.mp4",
        60
    )

    println("Vídeo postado por: ${video.autor}")
}
