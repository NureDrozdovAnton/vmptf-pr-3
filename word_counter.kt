import java.io.File
import java.io.FileNotFoundException
import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    print("Path to file: ")
    val filePath = scanner.nextLine().trim()

    try {
        val file = File(filePath)
        
        if (!file.exists() || !file.isFile) {
            throw FileNotFoundException("File not found at the specified path.")
        }

        var wordCount = 0

        val fileScanner = Scanner(file)
        while (fileScanner.hasNext()) {
            fileScanner.next()
            wordCount++
        }
        fileScanner.close()

        println("\nSuccessfully processed!")
        println("Total number of words in the file: $wordCount")

    } catch (e: FileNotFoundException) {
        println("Error: ${e.message}")
    } catch (e: Exception) {
        println("An unexpected error occurred: ${e.message}")
    }
}
