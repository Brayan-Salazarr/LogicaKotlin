fun main(){
    var num1: Int = 19;
    var num2: Double = 1.75;
    val nombre: String = "Brayan";
    val opcion: Boolean = true;
    val algo: Char = '2';

    println("Hola me llamo $nombre tengo $num1 años mido $num2 de estatura, tengo $algo hermanos y todo esto es $opcion");

    println("<<<<<<<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>>>>>>")

    print("Ingrese la temperatura");
    val temperatura = readLine()!!.toDouble();
    val resultado = convertirTemperatura(temperatura);
    print("");
    println("La temperatura en Fahrenheit es = $resultado °F");
    println("<<<<<<<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>>>>>>")

    esPar(2)

    println("<<<<<<<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>>>>>>")

    val numero = mayorDeTres(7,1,10);
    println("El numero mayor es $numero");

    println("<<<<<<<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>>>>>>")

    println(clasificarNota(90))

    println("<<<<<<<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>>>>>>")

    val ls = listOf<String>("Brayan", "Laura", "Alejo", "Santiago")
    mostrarNombres(ls)

    println("<<<<<<<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>>>>>>")

    val numeros = listOf(1, 2, 3, 4, 5, 6)
    val resul = procesarNumeros(numeros)
    println("La suma de los cuadrados de los números pares es: $resul")

    println("<<<<<<<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>>>>>>")

    val suma = operar(5, 3) { a, b -> a + b }
    val resta = operar(10, 4) { a, b -> a - b }
    val multiplicacion = operar(6, 7) { a, b -> a * b }

    println("Suma: $suma")
    println("Resta: $resta")
    println("Multiplicación: $multiplicacion")

    println("<<<<<<<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>>>>>>")

    val usuarios = listOf(
        Usuario("Laura", 27),
        Usuario("Alejo", 20),
        Usuario("Brayan", 19)
    )

    usuarios.forEach { usuario ->
        println(descripcion(usuario))
    }
}
fun convertirTemperatura(celsius: Double): Double{
    return (celsius * 9 / 5) + 32;
}

fun esPar(numero: Int): Boolean{
    var numero1 = numero;
    if (numero1 %2 == 0){
        println("El numero $numero1 es par");
    }
    return true;
}

fun mayorDeTres(a: Int, b: Int, c: Int): Int{
    var mayor = a;
    if(b > mayor){
        mayor = b;
    } else if (c > mayor){
        mayor = c;
    }
    return mayor;
}

fun clasificarNota(nota: Int): String{

    val clasificar = when (nota){
        in 90..100 -> "Exelente"
        in 70..89 -> "Buenas"
        in 50..69 -> "Regular"
        else -> "Insuficiente"
    }

    return clasificar;
}

fun mostrarNombres(lista: List<String>){
    for (nombre in lista){
        println(nombre.uppercase()+" ")

    }
}

fun procesarNumeros(lista: List<Int>): Int {
    val pares = lista.filter { it % 2 == 0 }
    println();
    println("Los numeros pares son $pares");

    val cuadrados = pares.map { it * it }
    println("Los numeros elevados al cuadrado $cuadrados");

    val suma = cuadrados.sum()
    return suma
}

fun operar(a: Int, b: Int, operacion: (Int, Int) -> Int): Int{
    return operacion(a,b);
}

// Clase de datos
data class Usuario(val nombre: String, val edad: Int)

// Función que genera una descripción
fun descripcion(usuario: Usuario): String {
    return "${usuario.nombre} tiene ${usuario.edad} años."
}