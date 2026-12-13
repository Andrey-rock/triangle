import kotlin.math.cos
import kotlin.math.sin

class Point(val x: Double, val y: Double, val name: String = "") {

    fun isCollinear(b: Point, c: Point): Boolean {
        val dx1 = b.x - x
        val dy1 = b.y - y
        val dx2 = c.x - x
        val dy2 = c.y - y

        return dx1 * dy2 == dx2 * dy1
    }

    fun rotateAround(centre: Point, degrees: Double): Point {

        val rad = Math.toRadians(degrees)
        val s = sin(rad)
        val c = cos(rad)
        val dx = (x - centre.x)
        val dy = (y - centre.y)
        val xr = centre.x + dx * c - dy * s
        val yr = centre.y + dx * s + dy * c

        return Point(xr, yr, name)
    }

    override fun toString(): String {
        return "$name: ($x, $y)"
    }
}
