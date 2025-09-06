fun main() {
    println("Приложение подсчитывает количество подряд идущих одинаковых символов во введенной строке.")
    print("Введите строку символов: ")
    val text = readLine() ?: ""
    if (text.isEmpty()) {
        println("Вы ввели пустую строку :(")
        return
    }
    var result = ""
    var currentChar = text[0]
    var count = 1
    for (i in 1 until text.length){
        if (text[i] == currentChar){
            count++
        } else{
            result += currentChar
            if (count > 1) result += count
            currentChar = text[i]
            count = 1
        }
    }
    result += currentChar
    if (count > 1) result += count
    println("Результат: $result")
}
