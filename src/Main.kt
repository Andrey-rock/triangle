fun main() {

    val a = Point(0.0, 0.0, "A")
    val b = Point(0.0, 3.0, "B")
    val c = Point(4.0, 0.0, "C")

    val tr = Triangle(a, b, c)

    tr.print()
    println()
    println("Периметр ${tr.calcPerimeter()}")
    println("Площадь ${tr.calcArea()}")

    val trRot = tr.turnByAngle(90.0)

    println()

    trRot.print()
    println()
    println("Периметр ${trRot.calcPerimeter()}")
    println("Площадь ${trRot.calcArea()}")

    val tr1 = Triangle("MNK", 0.0, 0.0, 2.0, 2.0, 3.0, 3.0)
    tr1.print()
}