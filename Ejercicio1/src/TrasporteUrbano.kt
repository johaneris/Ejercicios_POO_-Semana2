

class Bus{
    var numeroRuta : Int? = null
    var capacidad : Int? = null
    var conductor : String = ""

    fun iniciarRuta():String{
        return "lA RUTA #$numeroRuta con la capacidad $capacidad y el conductor asignado $conductor ha iniciado"
    }
}


fun main(args: Array<String>) {
    var bus = Bus()
    bus.numeroRuta = 4
    bus.capacidad = 2
    bus.conductor = "Nicolas"

    var bus2 = Bus()
    bus2.numeroRuta = 3
    bus2.capacidad = 55
    bus2.conductor = "joah"

    var bus3 = Bus()
    bus3.numeroRuta = 43
    bus3.capacidad = 22
    bus3.conductor = "noshe"

    println(bus.iniciarRuta())
    println(bus2.iniciarRuta())
    println(bus3.iniciarRuta())
}