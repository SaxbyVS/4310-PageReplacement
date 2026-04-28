package Util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class ReferenceStringGenerator {

    public static void generateToFile(String filename, int numberOfStrings, int length, int numberOfPages) {
        Random random = new Random();

        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (int i = 0; i < numberOfStrings; i++) {
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < length; j++) {
                    sb.append(random.nextInt(numberOfPages));
                }
                writer.println(sb);
            }

        } catch (IOException e) {
            System.out.println("Error generating testing data: " + e.getMessage());
        }
    }
}