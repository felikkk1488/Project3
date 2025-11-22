fun main() {
    // Запрашиваем количество строк и столбцов
    println("Введите количество строк:")
    val rows = readln().toIntOrNull() ?: 0

    println("Введите количество столбцов:")
    val cols = readln().toIntOrNull() ?: 0

    if (rows <= 0 || cols <= 0) {
        println("Некорректные размеры массива")
        return
    }

    // Создаем двумерный массив
    val matrix = Array(rows) { IntArray(cols) }

    // Заполняем массив трехзначными числами
    println("Введите $rows строк по $cols трехзначных чисел:")
    for (i in 0 until rows) {
        for (j in 0 until cols) {
            while (true) {
                val input = readln().toIntOrNull()
                if (input != null && input in 100..999) {
                    matrix[i][j] = input
                    break
                } else {
                    println("Ошибка! Введите трехзначное число:")
                }
            }
        }
    }

    // Выводим массив
    println("\nВведенный массив:")
    for (i in 0 until rows) {
        for (j in 0 until cols) {
            print("${matrix[i][j]}\t")
        }
        println()
    }
    // Подсчитываем количество различных цифр
    val uniqueDigits = countUniqueDigits(matrix)

    // Выводим результат
    println("\nВ массиве использовано $uniqueDigits различных цифр")
}

fun countUniqueDigits(matrix: Array<IntArray>): Int {
    val digits = mutableSetOf<Char>()

    for (row in matrix) {
        for (number in row) {
            // Преобразуем число в строку и добавляем каждую цифру в множество
            number.toString().forEach { digit ->
                digits.add(digit)
            }
        }
    }

    return digits.size
}
