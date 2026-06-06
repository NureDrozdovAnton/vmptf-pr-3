import java.io.File
import java.io.FileInputStream
import java.security.MessageDigest
import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    print("Path to dir:")
    val dirPath = scanner.nextLine().trim()

    val directory = File(dirPath)

    if (!directory.exists() || !directory.isDirectory) {
        println("Error: The specified path does not exist or is not a directory.")
        return
    }

    val files = directory.listFiles { file -> file.isFile }

    if (files == null || files.isEmpty()) {
        println("Error: No files found in the specified directory.")
        return
    }

    val seenHashes = HashMap<String, File>()
    var duplicatesCount = 0

    println("\nScanning directory...")

    for (file in files) {
        try {
            val hash = getFileChecksum(file)

            if (seenHashes.containsKey(hash)) {
                val originalFile = seenHashes[hash]
                println("Duplicate found: '${file.name}' is a copy of '${originalFile?.name}'")
                
                // if (file.delete()) {
                //     println("-> File '${file.name}' successfully deleted.")
                //     duplicatesCount++
                // } else {
                //     println("-> Failed to delete file '${file.name}'.")
                // }
            } else {
                seenHashes[hash] = file
            }
        } catch (e: Exception) {
            println("Failed to process file '${file.name}': ${e.message}")
        }
    }

    println("\nOperation completed!")
    println("Total duplicates removed: $duplicatesCount")
}

fun getFileChecksum(file: File): String {
    val digest = MessageDigest.getInstance("MD5")
    val fis = FileInputStream(file)
    val byteArray = ByteArray(1024)
    var bytesCount: Int

    while (fis.read(byteArray).also { bytesCount = it } != -1) {
        digest.update(byteArray, 0, bytesCount)
    }
    fis.close()

    val bytes = digest.digest()
    val sb = StringBuilder()

    for (i in bytes.indices) {
        sb.append(Integer.toString((bytes[i].toInt() and 0xff) + 0x100, 16).substring(1))
    }

    return sb.toString()
}
