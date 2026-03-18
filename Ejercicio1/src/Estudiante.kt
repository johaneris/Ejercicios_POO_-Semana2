

class Estudiante {
    var nombre: String = ""
    var carnet: String = ""
    var carrera: String = ""
    var año : Int?= null


    fun mostrarDatos(): String{
        return "El estudiante $nombre con el carnet  $carnet, es de la carrera $carrera e ingreso el año $año"
    }
}

fun main(){
    val estudiante = Estudiante()
    estudiante.nombre = "johaneris"
    estudiante.carnet = "122332"
    estudiante.carrera = "negocios"
    estudiante.año = 2282

    val estudiante2 = Estudiante()

    estudiante2.nombre = "gabruiel"
    estudiante2.carnet = "322323"
    estudiante2.carrera = "contabilidad "
    estudiante2.año = 2323

    val estudiante3 = Estudiante()
    estudiante3.nombre = "steven"
    estudiante3.carnet = "232332"
    estudiante3.carrera = "marketing"
    estudiante3.año = 23232

    println(estudiante.mostrarDatos())
    println(estudiante2.mostrarDatos())
    println(estudiante3.mostrarDatos())
}