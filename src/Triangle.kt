import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.sqrt

class Triangle(val firstPoint:Point, val secondPoint:Point, val thirdPoint: Point) {

    constructor(name: String, x1: Int, y1: Int, x2: Int, y2: Int, x3: Int, y3: Int) : this(
        Point(x1, y1, name[0].toString()),
        Point(x2, y2, name[1].toString()),
        Point(x3, y3, name[2].toString())
    )

    init {
        require(!firstPoint.isCollinear(secondPoint, thirdPoint)) {
            "Вешины треугольника не должны лежать на одной прямой"
        }
    }

    val ab = getLengthSide(firstPoint, secondPoint)
    val ac = getLengthSide(firstPoint, thirdPoint)
    val bc = getLengthSide(secondPoint, thirdPoint)

    fun print() {
        println("""
            Треугольник ${getName()}
            Вершины:
            $firstPoint
            $secondPoint
            $thirdPoint
        """.trimIndent())
    }

    fun calcPerimeter(): Double {
        return ab + ac + bc
    }

    fun calcArea(): Double {
        val dx1 = firstPoint.x - secondPoint.x
        val dy1 = firstPoint.y - secondPoint.y
        val dx2 = firstPoint.x - thirdPoint.x
        val dy2 = firstPoint.x - thirdPoint.x

        return abs(dx1 * dy2 - dx2 * dy1) / 2.0
    }

    private fun getLengthSide(a: Point, b: Point): Double {
        return sqrt((a.x - b.x).toDouble().pow(2.0) + (a.y - b.y).toDouble().pow(2.0))
    }

    private fun getName(): String {
        return "${firstPoint.name}${secondPoint.name}${thirdPoint.name}"
    }
}