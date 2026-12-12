fun main() {

    val a = Point(0, 0, "A")
    val b = Point(0, 3, "B")
    val c = Point(4, 0, "C")

    val tr = Triangle(a, b, c)

    tr.print()
    println()
    println("Периметр ${tr.calcPerimeter()}")
    println("Площадь ${tr.calcArea()}")
}