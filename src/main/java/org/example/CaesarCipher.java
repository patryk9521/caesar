package org.example;

public class CaesarCipher {
    public String encrypt(String text, int key) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {

            if (c == ' ') {
                result.append(' ');

            } else if (c >= 'a' && c <= 'z') {
                int offset = (c - 'a' + key) % 26;
                if (offset < 0) offset += 26;

                result.append((char) ('a' + offset));

            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
}
