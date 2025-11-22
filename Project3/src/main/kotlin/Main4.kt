fun main() {
    // Запрос и чтение первого массива
    println("Введите первый массив чисел через пробел:")
    val array1 = readln().split(" ").mapNotNull { it.toIntOrNull() }

    // Запрос и чтение второго массива
    println("Введите второй массив чисел через пробел:")
    val array2 = readln().split(" ").mapNotNull { it.toIntOrNull() }

    // Нахождение пересечения массивов
    val intersection = findIntersection(array1, array2)

    // Вывод результатов
    println("Первый массив: ${array1.toList()}")
    println("Второй массив: ${array2.toList()}")
    println("Пересечение: ${intersection.toList()}")
}

fun findIntersection(array1: List<Int>, array2: List<Int>): List<Int> {
    // Создаем изменяемую копию второго массива для удаления элементов
    val list2 = array2.toMutableList()
    val result = mutableListOf<Int>()

    // Проходим по всем элементам первого массива
    for (num in array1) {
        // Ищем текущее число во втором массиве
        val index = list2.indexOf(num)
        if (index != -1) {
            // Если нашли, добавляем в результат и удаляем из второго массива
            result.add(num)
            list2.removeAt(index) // Удаляем чтобы не использовать повторно
        }
    }

    return result
}