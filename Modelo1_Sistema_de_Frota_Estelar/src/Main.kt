import kotlin.math.max
import kotlin.math.min

abstract class Nave(val nome: String, capacidadeCombustivel: Double) {
    var combustivel: Double = capacidadeCombustivel
        protected set
    var integridadeDoCasco: Int = 100
        protected set
    var modoEmergencia: Boolean = false
        protected set

    abstract fun viajar(distancia: Double)

    open fun sofrerDano(impacto: Int) {
        integridadeDoCasco = max(0, integridadeDoCasco - impacto)
        if (integridadeDoCasco < 20) {
            modoEmergencia = true
            println("ALERTA: $nome em Modo de Emergência!")
        }
    }

    fun reparar() {
        integridadeDoCasco = min(100, integridadeDoCasco + 15)
        println("SUA $nome foi reparada.")
        if (integridadeDoCasco >= 20 && modoEmergencia) {
            modoEmergencia = false
            println("A $nome saiu do Modo de Emergência!")
        }
    }

    fun status() {
        println("Nave: $nome | Casco: $integridadeDoCasco% | Combustível: $combustivel | Emergência: $modoEmergencia")
    }
}

class NaveGuerra(nome: String) : Nave(nome, 500.0) {
    var escudosAtivos: Boolean = true
        private set

    override fun viajar(distancia: Double) {
        val taxaDeConsumo = if (modoEmergencia) 2.0 else 1.0
        val consumo = (distancia / 10.0) * taxaDeConsumo

        if (combustivel >= consumo) {
            combustivel -= consumo
            println("$nome viajou $distancia km. Combustível gasto: $consumo")
        } else {
            println("Sem combustível suficiente na $nome!")
        }
    }

    override fun sofrerDano(impacto: Int) {
        val danoReal = if (escudosAtivos) {
            println("Escudos da $nome absorveram metade do dano!")
            impacto / 2
        } else {
            impacto
        }
        super.sofrerDano(danoReal)
    }

    fun alternarEscudos() {
        escudosAtivos = !escudosAtivos
        println("Escudos da $nome estão ${if (escudosAtivos) "ATIVOS" else "DESATIVADOS"}.")
    }
}

class NaveCientifica(nome: String) : Nave(nome, 300.0) {
    var pontosDescoberta: Int = 0
        private set
    var sensorCalibrado: Boolean = true

    override fun viajar(distancia: Double) {
        val multiplicadorConsumo = if (sensorCalibrado) 0.5 else 1.0
        val consumo = (distancia / 10.0) * multiplicadorConsumo

        if (combustivel >= consumo) {
            combustivel -= consumo
            val pontosGanhos = (distancia / 5.0).toInt()
            pontosDescoberta += pontosGanhos

            println("$nome viajou $distancia km. Consumo: $consumo | Pontos de Descoberta ganhos: $pontosGanhos.")
        } else {
            println("$nome não tem combustível suficiente!")
        }
    }
}

fun main() {
    println("--- INICIANDO SIMULAÇÃO DA FROTA ESTELAR ---\n")

    val guerrilha = NaveGuerra("Brasuca Bomber")
    val exploradora = NaveCientifica("Cien")

    guerrilha.status()
    guerrilha.viajar(150.0)
    guerrilha.sofrerDano(40)
    guerrilha.alternarEscudos()
    guerrilha.sofrerDano(70)
    guerrilha.viajar(50.0)
    guerrilha.reparar()
    guerrilha.reparar()

    println("\n-----------------------------------------------\n")

    exploradora.status()
    exploradora.viajar(200.0)
    println("Total de pontos da ${exploradora.nome}: ${exploradora.pontosDescoberta}")
    exploradora.status()
}