fun main() {
    // Русский алфавит (33 символа)
    val alphabet = listOf(
        'А', 'Б', 'В', 'Г', 'Д', 'Е', 'Ё', 'Ж', 'З', 'И', 'Й', 'К', 'Л', 'М', 'Н',
        'О', 'П', 'Р', 'С', 'Т', 'У', 'Ф', 'Х', 'Ц', 'Ч', 'Ш', 'Щ', 'Ь', 'Ы', 'Ъ', 'Э', 'Ю', 'Я'
    )

    // Произвольные номера символов (от 1 до 33)
    val charNumbers = listOf(
        21, 13, 4, 20, 22, 1, 25, 12, 24, 14, 2, 28, 9, 23, 3,
        29, 6, 16, 15, 11, 26, 5, 30, 27, 8, 18, 10, 33, 31, 32, 19, 7, 17
    )

    println("Выберите действие:")
    println("1 - Зашифровать текст")
    println("2 - Расшифровать текст")

    val choice = readln().toIntOrNull() ?: 1

    println("Введите ключевое слово:")
    val keyWord = readln().uppercase()

    println("Введите текст:")
    val text = readln().uppercase()

    when (choice) {
        1 -> {
            val encrypted = encrypt(text, keyWord, alphabet, charNumbers)
            println("Зашифрованный текст: $encrypted")
        }
        2 -> {
            val decrypted = decrypt(text, keyWord, alphabet, charNumbers)
            println("Расшифрованный текст: $decrypted")
        }
        else -> println("Неверный выбор")
    }
}

fun encrypt(text: String, keyWord: String, alphabet: List<Char>, charNumbers: List<Int>): String {
    val result = StringBuilder()
    var keyIndex = 0

    for (char in text) {
        // Шаг 1: Обработка пробелов
        if (char == ' ') {
            result.append(' ')
            continue
        }

        // Шаг 2: Поиск индекса текущего символа в алфавите
        val currentCharIndex = alphabet.indexOf(char)
        if (currentCharIndex == -1) {
            result.append(char) // Символы не из алфавита остаются как есть
            continue
        }

        // Шаг 3: Получение символа ключа (циклически)
        val keyChar = keyWord[keyIndex % keyWord.length]

        // Шаг 4: Поиск индекса символа ключа в алфавите
        val keyCharIndex = alphabet.indexOf(keyChar)

        // Шаг 5: Вычисление сдвига
        val shift = charNumbers[keyCharIndex] - 1 // Перевод из 1-33 в 0-32

        // Шаг 6: Вычисление нового индекса с закольцованностью
        val newIndex = (currentCharIndex + shift) % alphabet.size

        // Шаг 7: Добавление зашифрованного символа в результат
        result.append(alphabet[newIndex])

        // Шаг 8: Переход к следующему символу ключа
        keyIndex++
    }

    return result.toString()
}

fun decrypt(text: String, keyWord: String, alphabet: List<Char>, charNumbers: List<Int>): String {
    val result = StringBuilder()
    var keyIndex = 0

    for (char in text) {
        // Шаг 1: Обработка пробелов
        if (char == ' ') {
            result.append(' ')
            continue
        }

        // Шаг 2: Поиск индекса зашифрованного символа в алфавите
        val currentCharIndex = alphabet.indexOf(char)
        if (currentCharIndex == -1) {
            result.append(char) // Символы не из алфавита остаются как есть
            continue
        }

        // Шаг 3: Получение символа ключа (циклически)
        val keyChar = keyWord[keyIndex % keyWord.length]

        // Шаг 4: Поиск индекса символа ключа в алфавите
        val keyCharIndex = alphabet.indexOf(keyChar)

        // Шаг 5: Вычисление сдвига
        val shift = charNumbers[keyCharIndex] - 1 // Перевод из 1-33 в 0-32

        // Шаг 6: Вычитание сдвига для дешифровки
        val newIndex = (currentCharIndex - shift + alphabet.size) % alphabet.size

        // Шаг 7: Добавление расшифрованного символа в результат
        result.append(alphabet[newIndex])

        // Шаг 8: Переход к следующему символу ключа
        keyIndex++
    }

    return result.toString()
}