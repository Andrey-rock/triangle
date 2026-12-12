class Point(val x: Int, val y:Int, val name: String) {

    fun isCollinear(b: Point, c: Point): Boolean {
        val dx1 = b.x - x
        val dy1 = b.y - y
        val dx2 = c.x - x
        val dy2 = c.y - y

        return dx1 * dy2 == dx2 * dy1
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as Point

        if (x != other.x) return false
        if (y != other.y) return false

        return true
    }

    override fun hashCode(): Int {
        var result = x
        result = 31 * result + y
        return result
    }

    override fun toString(): String {
        return "$name: ($x, $y)"
    }
}