object Lista1 {

  // Zadanie 1
  def foo(n: Int): Unit = {
    for (i <- 1 to n) {
      if (i % 15 == 0) println("trzypiec")
      else if (i % 3 == 0) println("trzy")
      else if (i % 5 == 0) println("piec")
      else println(i)
    }
  }

  // Zadanie 2
  def isPalindrome(word: String): Boolean = {
    val lower = word.toLowerCase
    lower == lower.reverse
  }

  // Zadanie 3
  def printPascal(height: Int): Unit = {
    for (i <- 0 until height) {
      print(" " * (height - i))

      var value = 1
      for (j <- 0 to i) {
        print(value + " ")
        value = value * (i - j) / (j + 1)
      }
      println()
    }
  }

  // Zadanie 4
  def isPerfect(number: Int): String = {
    val aliquotSum =
      (1 until number)
        .filter(number % _ == 0)
        .sum

    if (aliquotSum == number) "perfect"
    else if (aliquotSum > number) "abundant"
    else "deficient"
  }

  // Zadanie 5
  def checkArmstrong(number: Int): Boolean = {
    val digits = number.toString.map(_.asDigit)
    val power = digits.length

    digits.map(d => math.pow(d, power).toInt).sum == number
  }

  // Zadanie 6
  def isPrime(number: Int): Boolean = {
    if (number < 2) false
    else !(2 to math.sqrt(number).toInt).exists(number % _ == 0)
  }

  // Zadanie 7
  def sumEven(n: Int): Int = {
    (1 to n).filter(_ % 2 == 0).sum
  }

  // Zadanie 8
  def countVowels(word: String): Int = {
    val vowels = Set('a', 'e', 'i', 'o', 'u', 'y')
    word.toLowerCase.count(vowels.contains)
  }

  def main(args: Array[String]): Unit = {

    // Zadanie 1
    println("Zadanie 1:")
    foo(15)

    // Zadanie 2
    println("\nZadanie 2:")
    val word1 = "abba"
    println(isPalindrome(word1))

    // Zadanie 3
    println("\nZadanie 3:")
    printPascal(4)

    // Zadanie 4
    println("\nZadanie 4:")
    println(isPerfect(28))
    println(isPerfect(12))
    println(isPerfect(8))

    // Zadanie 5
    println("\nZadanie 5:")
    println(checkArmstrong(153))

    // Zadanie 6
    println("\nZadanie 6:")
    println(isPrime(17))

    // Zadanie 7
    println("\nZadanie 7:")
    println(sumEven(10))

    // Zadanie 8
    println("\nZadanie 8:")
    println(countVowels("Programowanie"))
  }
}