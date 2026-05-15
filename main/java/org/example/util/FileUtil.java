package org.example.util;

import java.io.*;

public class FileUtil {
    public static void save(String text) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("shop.txt"))) {
            writer.write(text);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
