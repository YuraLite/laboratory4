import java.io.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ПРОГРАМА ДЛЯ ОБРОБКИ ТЕКСТОВОГО ФАЙЛУ ===");

        // 1. Отримання шляхів до файлів від користувача
        System.out.print("Введіть повний шлях до ВХІДНОГО файлу (наприклад, input.txt): ");
        String inputFilePath = scanner.nextLine();

        System.out.print("Введіть повний шлях до ВИХІДНОГО файлу (наприклад, output.txt): ");
        String outputFilePath = scanner.nextLine();

        System.out.println("\n[ІНФО] Початок роботи з файлами...");

        // Використовуємо try-with-resources для автоматичного закриття потоків
        try (
                BufferedReader reader = new BufferedReader(new FileReader(inputFilePath));
                BufferedWriter writer = new BufferedWriter(new FileWriter(outputFilePath))
        ) {
            System.out.println("[ІНФО] Файли успішно відкрито. Починаємо обробку даних...");

            int currentChar;
            boolean isStartOfSentence = true;
            boolean isStartOfWord = true;
            int charactersProcessed = 0;

            // 2. Читання та обробка по одному символу (щоб зберегти стан між рядками)
            while ((currentChar = reader.read()) != -1) {
                char c = (char) currentChar;
                char processedChar = c;

                if (Character.isLetter(c)) {
                    if (isStartOfSentence) {
                        // Перша літера речення стає маленькою
                        processedChar = Character.toLowerCase(c);
                        isStartOfSentence = false;
                        isStartOfWord = false; // Вона вже оброблена, тому це не початок слова для наступних перевірок
                    } else if (isStartOfWord) {
                        // Перша літера будь-якого іншого слова стає великою
                        processedChar = Character.toUpperCase(c);
                        isStartOfWord = false;
                    }
                } else {
                    // Якщо це не літера (пробіл, розділовий знак, цифра)

                    // Кінець речення визначаємо за крапкою, знаком оклику чи питання
                    if (c == '.' || c == '!' || c == '?') {
                        isStartOfSentence = true;
                    }

                    // Будь-який символ, що не є літерою (наприклад, пробіл чи дефіс),
                    // означає, що наступна літера буде початком нового слова.
                    isStartOfWord = true;
                }

                // 3. Запис обробленого символу у вихідний файл
                writer.write(processedChar);
                charactersProcessed++;
            }

            System.out.println("[ІНФО] Обробку завершено. Оброблено символів: " + charactersProcessed);
            System.out.println("[ІНФО] Дані успішно збережено у файл: " + outputFilePath);

        } catch (FileNotFoundException e) {
            System.err.println("[ПОМИЛКА] Вхідний файл не знайдено. Перевірте правильність введеного шляху.");
        } catch (IOException e) {
            System.err.println("[ПОМИЛКА] Сталася помилка вводу/виводу при роботі з файлами: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("=== РОБОТУ ПРОГРАМИ ЗАВЕРШЕНО ===");
        }
    }
}