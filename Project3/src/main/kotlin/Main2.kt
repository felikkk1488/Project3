fun main() {
    // Заданный симметричный массив 5x5
    val matrix = arrayOf(
        intArrayOf(5, 9, 6, 7, 2),
        intArrayOf(9, 8, 4, 5, 3),
        intArrayOf(6, 4, 3, 8, 7),
        intArrayOf(7, 5, 8, 4, 8),
        intArrayOf(2, 3, 7, 8, 1)
    )

    // Выводим массив для наглядности
    println("Массив 5x5:")
    printMatrix(matrix)

    // Проверяем симметричность
    val isSymmetric = isMatrixSymmetric(matrix)

    if (isSymmetric) {
        println("Массив симметричен относительно главной диагонали")
    } else {
        println("Массив НЕ симметричен относительно главной диагонали")
    }
}

fun isMatrixSymmetric(matrix: Array<IntArray>): Boolean {
    val n = matrix.size

    // Проверяем симметричность
    for (i in 0 until n) {
        for (j in i + 1 until n) {
            if (matrix[i][j] != matrix[j][i]) {
                println("Найдены несимметричные элементы:")
                println("matrix[$i][$j] = ${matrix[i][j]} != matrix[$j][$i] = ${matrix[j][i]}")
                return false
            }
        }
    }

    return true
}

fun printMatrix(matrix: Array<IntArray>) {
    for (i in matrix.indices) {
        for (j in matrix[i].indices) {
            print("${matrix[i][j]}\t")
        }
        println()
    }
    println()
}