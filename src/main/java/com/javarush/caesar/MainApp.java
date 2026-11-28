package com.javarush.caesar;

import com.javarush.caesar.core.BruteForce;
import com.javarush.caesar.core.Cipher;
import com.javarush.caesar.exception.CipherException;
import com.javarush.caesar.service.FileManager;
import com.javarush.caesar.service.Validator;

import java.io.IOException;
import java.util.Scanner;

public class MainApp {

    private static final char[] ALPHABET = {
            'а', 'б', 'в', 'г', 'д', 'е', 'ё', 'ж', 'з', 'и', 'й', 'к', 'л', 'м', 'н', 'о', 'п',
            'р', 'с', 'т', 'у', 'ф', 'х', 'ц', 'ч', 'ш', 'щ', 'ъ', 'ы', 'ь', 'э', 'ю', 'я',
            '.', ',', '«', '»', '"', '\'', ':', '!', '?', ' '
    };

    private final Scanner scanner = new Scanner(System.in);
    private final FileManager fileManager = new FileManager();
    private final Validator validator = new Validator();
    private final Cipher cipher = new Cipher(ALPHABET);
    private final BruteForce bruteForce = new BruteForce();

    public static void main(String[] args) {
        new MainApp().run();
    }

    private void run() {
        System.out.println("Шифр Цезаря: шифрование и расшифровка файлов");
        while (true) {
            printMenu();
            String choice = ask("Выберите действие: ");
            try {
                switch (choice) {
                    case "1":
                        encryptFile();
                        break;
                    case "2":
                        decryptFile();
                        break;
                    case "3":
                        bruteForceFile();
                        break;
                    case "0":
                    case "exit":
                        System.out.println("До свидания!");
                        return;
                    default:
                        System.out.println("Нет такого пункта: " + choice);
                }
            } catch (CipherException | IOException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1. Зашифровать файл");
        System.out.println("2. Расшифровать файл с ключом");
        System.out.println("3. Взломать перебором ключей");
        System.out.println("0. Выход (или exit)");
    }

    private void encryptFile() throws CipherException, IOException {

        String sourceFile = ask("Введите адрес исходного файла: ");
        int key;

        while (true) {
            String keyInput = ask("Введите ключ: ");

            try {
                key = Integer.parseInt(keyInput);

                if (validator.isValidKey(key, ALPHABET)) {
                    break;
                }

                System.out.println("Ключ должен быть от 0 до " + (ALPHABET.length - 1));

            } catch (NumberFormatException e) {
                System.out.println("Ключ должен быть целым числом от 0 до " + (ALPHABET.length - 1));
            }
        }

        String destinationFile = ask("Введите адрес файла для записи: ");

        fileManager.checkIfPathIsDifferent(sourceFile, destinationFile);

        if (validator.isFileExists(sourceFile)) {
            fileManager.writeFile(
                    cipher.encrypt(fileManager.readFile(sourceFile), key),
                    destinationFile
            );
        } else {
            System.out.println("Исходный файл не найден или путь не указывает на файл: " + sourceFile);
        }
    }

    private void decryptFile() throws CipherException {

        String sourceFile = ask("Введите адрес файла с текстом: ");
        int key;

        while (true) {
            String keyInput = ask("Введите ключ: ");

            try {
                key = Integer.parseInt(keyInput);

                if (validator.isValidKey(key, ALPHABET)) {
                    break;
                }

                System.out.println("Ключ должен быть от 0 до " + (ALPHABET.length - 1));

            } catch (NumberFormatException e) {
                System.out.println("Ключ должен быть целым числом от 0 до " + (ALPHABET.length - 1));
            }
        }

        String destinationFile = ask("Введите адрес файла для записи: ");

        fileManager.checkIfPathIsDifferent(sourceFile, destinationFile);

        if (validator.isFileExists(sourceFile)) {
            fileManager.writeFile(
                    cipher.decrypt(fileManager.readFile(sourceFile), key),
                    destinationFile
            );
        } else {
            System.out.println("Исходный файл не найден или путь не указывает на файл: " + sourceFile);
        }

    }

    private void bruteForceFile() throws CipherException {
        String sourceFile = ask("Введите адрес файла с текстом: ");
        String destinationFile = ask("Введите адрес файла для записи: ");

        fileManager.checkIfPathIsDifferent(sourceFile, destinationFile);

        if (validator.isFileExists(sourceFile)) {
            String encryptedText = fileManager.readFile(sourceFile);
            String decryptedText = bruteForce.decryptByBruteForce(encryptedText, ALPHABET);
            fileManager.writeFile(decryptedText, destinationFile);
        } else {
            throw new CipherException("Исходный файл не найден");
        }
    }

    private String ask(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
