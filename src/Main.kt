import kotlin.math.sqrt

open class RightTriangle {
    var leg1: Double
    var leg2: Double

    constructor() {
        this.leg1 = 3.0
        this.leg2 = 4.0
    }

    constructor(leg1: Double, leg2: Double) {
        this.leg1 = leg1
        this.leg2 = leg2
    }

    fun calculateHypotenuse(): Double {
        return sqrt(leg1 * leg1 + leg2 * leg2)
    }

    fun calculateArea(): Double {
        return (leg1 * leg2) / 2
    }

    fun calculatePerimeter(): Double {
        return leg1 + leg2 + calculateHypotenuse()
    }

    open fun getInfo(): String {
        return "ПРЯМОУГОЛЬНЫЙ ТРЕУГОЛЬНИК:\n" +
                "Катет 1: $leg1, Катет 2: $leg2\n" +
                "Гипотенуза: ${"%.2f".format(calculateHypotenuse())}\n" +
                "Площадь: ${"%.2f".format(calculateArea())}\n" +
                "Периметр: ${"%.2f".format(calculatePerimeter())}"
    }
}

class TriangularPrism : RightTriangle {
    var height: Double

    constructor() : super() {
        this.height = 5.0
    }

    constructor(leg1: Double, leg2: Double, height: Double) : super(leg1, leg2) {
        this.height = height
    }

    fun sumOfAllEdges(): Double {
        val basePerimeter = calculatePerimeter()
        return (2 * basePerimeter) + (3 * height)
    }

    fun calculateVolume(): Double {
        return calculateArea() * height
    }
    override fun getInfo(): String {
        return "ПРИЗМА С ПРЯМОУГОЛЬНЫМ ТРЕУГОЛЬНИКОМ В ОСНОВАНИИ:\n" +
                "Основание: катеты $leg1, $leg2, высота: $height\n" +
                "Гипотенуза: ${"%.2f".format(calculateHypotenuse())}\n" +
                "Сумма всех ребер: ${"%.2f".format(sumOfAllEdges())}\n" +
                "Объем: ${"%.2f".format(calculateVolume())}"
    }
}

fun main() {
    println("=== ДЕМОНСТРАЦИЯ КЛАССОВ ===")
    println("\n1. КЛАСС-РОДИТЕЛЬ:")
    val triangle = RightTriangle(6.0, 8.0)
    println(triangle.getInfo())
    println("\n2. КЛАСС-ПОТОМОК:")
    val prism = TriangularPrism(6.0, 8.0, 10.0)
    println(prism.getInfo())
    println("\n3. ФУНКЦИЯ ОБРАБОТКИ ДАННЫХ:")
    println("Сумма всех ребер призмы: ${"%.2f".format(prism.sumOfAllEdges())}")
    println("\n4. НЕСКОЛЬКО ОБЪЕКТОВ:")

    val prisms = listOf(
        TriangularPrism(3.0, 4.0, 5.0),
        TriangularPrism(5.0, 12.0, 8.0),
        TriangularPrism()
    )

    prisms.forEachIndexed { index, prism ->
        println("Призма ${index + 1}:")
        println(prism.getInfo())
        println()
    }
}