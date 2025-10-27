package com.ecommerce.util;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileUtil {
    public static List<String> readAllLines(String path) throws IOException {
        return Files.readAllLines(Path.of(path));
    }

    public static void appendLine(String path, String line) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path, true))) {
            bw.write(line);
            bw.newLine();
        }
    }
}
