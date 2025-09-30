fun main() {
    // Алфавит из 31 буквы
    val alphabet = listOf(
        'А', 'Б', 'В', 'Г', 'Д', 'Е', 'Ж', 'З', 'И', 'К', 'Л', 'М',
        'Н', 'О', 'П', 'Р', 'С', 'Т', 'У', 'Ф', 'Х', 'Ц', 'Ч', 'Ш',
        'Щ', 'Ъ', 'Ы', 'Ь', 'Э', 'Ю', 'Я'
    )

    // === 1. Создаём типовую таблицу ===
    val table = mutableMapOf<Pair<Char, Char>, String>()
    var num = 1
    for (row in alphabet) {
        for (col in alphabet) {
            table[row to col] = String.format("%03d", num)
            num++
        }
    }

    // === 2. Выводим ПОЛНУЮ таблицу СРАЗУ ===
    println("Шифровальная таблица (31×31):")

    // Заголовок — буквы по горизонтали
    print("    ")
    for (letter in alphabet) {
        print("${letter}   ")
    }
    println()

    // Строки таблицы
    for (row in alphabet) {
        print("${row}  ")
        for (col in alphabet) {
            print("${table[row to col]} ")
        }
        println()
    }

    // === 3. Ввод сообщения и вспомогательного символа ===
    print("\nВведите сообщение: ")
    val input = readLine() ?: ""

    print("Введите вспомогательный символ (одна буква из алфавита): ")
    var filler = readLine()?.uppercase()?.getOrNull(0)

    // Проверка: символ должен быть в алфавите
    if (filler !in alphabet) {
        println("Недопустимый символ. Используем 'Я' по умолчанию.")
        filler = 'Я'
    }

    // === 4. Очистка сообщения ===
    val clean = StringBuilder()
    for (ch in input.uppercase()) {
        if (ch == 'Ё') clean.append('Е')
        else if (ch == 'Й') clean.append('И')
        else if (ch in alphabet) clean.append(ch)
    }
    var message = clean.toString()

    if (message.isEmpty()) {
        println("Сообщение не содержит допустимых букв.")
        return
    }

    // === 5. Добавляем вспомогательный символ, если длина нечётная ===
    if (message.length % 2 == 1) {
        message += filler
    }

    val bigrams = mutableListOf<String>()
    for (i in 0 until message.length step 2) {
        bigrams.add(message.substring(i, i + 2))
    }


    val encrypted = bigrams.map { pair ->
        table[pair[0] to pair[1]] ?: "???"
    }


    println("\nИсходное сообщение (по парам):")
    println(bigrams.joinToString(" "))

    println("Зашифрованное сообщение:")
    println(encrypted.joinToString(" "))

    println("\nСопоставление:")
    println(bigrams.joinToString(" "))
    println(encrypted.joinToString(" "))
}