package Util;

import java.io.*;
import java.util.*;

public class ReferenceStringFileReader {

    public static List<List<Integer>> readFromFile(String filename, int length) {
        List<List<Integer>> allData = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = reader.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }
                if (line.length() != length) {
                    System.out.println("Skipping invalid line (length not " + length + "): " + line);
                    continue;
                }

                List<Integer> pages = new ArrayList<>();
                boolean valid = true;

                for (char c : line.toCharArray()) {
                    if (c < '0' || c > '7') {
                        valid = false;
                        break;
                    }
                    pages.add(c - '0');
                }

                //if line contained only valid digits: good to go; otherwise, skip
                if (valid) {
                    allData.add(pages);
                } else {
                    System.out.println("Skipping invalid line (must contain allowed digits only): " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return allData;
    }

    public static String referenceToString(List<Integer> referenceString) {
        StringBuilder sb = new StringBuilder();
        for (int page : referenceString) {
            sb.append(page);
        }
        return sb.toString();
    }
}