

data class Pulperia(var nombre: String, var precio: Double, var cantidad: Double)


fun main(args: Array<String>) {

   val pulperia = Pulperia(nombre = "arroz ", precio = 10.0, cantidad = 5.0)
   val pulperia2 = Pulperia(nombre = "frijoles", precio = 334.0, cantidad = 54.0)
   val pulperia3 = Pulperia(nombre = "azucar", precio = 5657.0, cantidad = 55.0)
   val pulperia4 = Pulperia(nombre = "aceite", precio = 454.0, cantidad = 65.0)
   val pulperia5 = Pulperia(nombre = "jabon", precio = 232.0, cantidad = 75.0)
    println(pulperia)
    println(pulperia2)
    println(pulperia3)
    println(pulperia4)
    println(pulperia5)

    println("""
Nombre: ${pulperia.nombre}
Precio: ${pulperia.precio}
Cantidad: ${pulperia.cantidad}
""")
}