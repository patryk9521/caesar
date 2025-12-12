package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("podaj tekst (małe litery i spacje): ");
        String text = scanner.nextLine();

        System.out.print("podaj klucz (może być dodatni lub ujemny): ");
        int key = scanner.nextInt();

        CaesarCipher cipher = new CaesarCipher();
        String encrypted = cipher.encrypt(text, key);

        System.out.println("zaszyfrowany tekst:");
        System.out.println(encrypted);

        scanner.close();
    }
}
