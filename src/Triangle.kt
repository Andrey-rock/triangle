import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.sqrt

class Triangle(val firstPoint: Point, val secondPoint: Point, val thirdPoint: Point) {

    constructor(name: String, x1: Double, y1: Double, x2: Double, y2: Double, x3: Double, y3: Double) : this(
        Point(x1, y1, name[0].toString()),
        Point(x2, y2, name[1].toString()),
        Point(x3, y3, name[2].toString())
    )

    init {
        require(!firstPoint.isCollinear(secondPoint, thirdPoint)) {
            "Вершины треугольника не должны лежать на одной прямой"
        }
    }

    val ab = getLengthSide(firstPoint, secondPoint)
    val ac = getLengthSide(firstPoint, thirdPoint)
    val bc = getLengthSide(secondPoint, thirdPoint)

    fun print() {
        println(
            """
            Треугольник ${getName()}
            Вершины:
            $firstPoint
            $secondPoint
            $thirdPoint
        """.trimIndent()
        )
    }

    fun calcPerimeter(): Double {
        return ab + ac + bc
    }

    fun calcArea(): Double {
        val dx1 = firstPoint.x - secondPoint.x
        val dy1 = firstPoint.y - secondPoint.y
        val dx2 = firstPoint.x - thirdPoint.x
        val dy2 = firstPoint.y - thirdPoint.y

        return abs(dx1 * dy2 - dx2 * dy1) / 2.0
    }

    fun turnByAngle(angle: Double): Triangle {

        val centre = centroid()

        return Triangle(
            firstPoint.rotateAround(centre, angle),
            secondPoint.rotateAround(centre, angle),
            thirdPoint.rotateAround(centre, angle)
        )
    }

    private fun centroid(): Point {

        val xc = (firstPoint.x + secondPoint.x + thirdPoint.x) / 3
        val yc = (firstPoint.y + secondPoint.y + thirdPoint.y) / 3

        return Point(xc, yc)
    }

    private fun getLengthSide(a: Point, b: Point): Double {
        return sqrt((a.x - b.x).pow(2.0) + (a.y - b.y).pow(2.0))
    }

    private fun getName(): String {
        return "${firstPoint.name}${secondPoint.name}${thirdPoint.name}"
    }
}
