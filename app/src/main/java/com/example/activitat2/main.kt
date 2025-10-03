data class Persona(val name: String, val age: Int, val entreteniments: List<String>)

fun main() {
    botDeSeguretat()
}

fun botDeSeguretat() {
    val me = Persona("Alex", 25, listOf("Coding", "Football", "Reading"))


    if (me.name != "Alex") {
        println("Error: nom incorrect, accés denegat")
        return
    } else {
        println("Nom correcte, accés autoritzat")
    }


    when (me.age) {
        in 0..17 -> {
            println("Menor d’edat, accés denegat")
            return
        }
        in 65..100 -> {
            println("Massa major, accés denegat")
            return
        }
        in 18..64 -> {
            println("Accés permès, benvingut!")
        }
        else -> {
            println("Edat no vàlida")
            return
        }
    }


    println("Entreteniments:")
    for (ent in me.entreteniments) {
        println("- $ent")
    }
}
