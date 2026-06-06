import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    
    val words = listOf("pirate", "kotlin", "computer", "function", "developer", "variable")
    val targetWord = words.random().lowercase()
    val guessedWord = CharArray(targetWord.length) { '_' }
    var attempts = 6
    val usedLetters = mutableSetOf<Char>()

    println("..:: Guesser ::..")
    println("I have chosen a word with ${targetWord.length} letters. Try to guess it!")

    while (attempts > 0 && guessedWord.contains('_')) {
        println("\nWord: ${guessedWord.joinToString(" ")}")
        println("Attempts left: $attempts")
        println("Used letters: ${usedLetters.joinToString(", ")}")
        print("Enter a letter or the full word: ")
        
        val input = scanner.nextLine().trim().lowercase()

        if (input.isEmpty()) {
            println("You didn't enter anything. Please try again.")
            continue
        }

        if (input.length > 1) {
            if (input == targetWord) {
                for (i in targetWord.indices) {
                    guessedWord[i] = targetWord[i]
                }
                break
            } else {
                println("Incorrect word!")
                attempts--
                continue
            }
        }

        val letter = input[0]

        if (usedLetters.contains(letter)) {
            println("You have already used the letter '$letter'!")
            continue
        }

        usedLetters.add(letter)

        if (targetWord.contains(letter)) {
            println("Correct! The letter '$letter' is in the word.")
            for (i in targetWord.indices) {
                if (targetWord[i] == letter) {
                    guessedWord[i] = letter
                }
            }
        } else {
            println("Unfortunately, the letter '$letter' is not in the word.")
            attempts--
        }
    }

    println("\n======================================")
    if (!guessedWord.contains('_')) {
        println("CONGRATULATIONS! You won! The word was: $targetWord")
    } else {
        println("GAME OVER! You've run out of attempts.")
        println("The correct word was: $targetWord")
    }
    println("======================================")
}
