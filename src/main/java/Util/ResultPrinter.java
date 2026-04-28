package Util;

import java.util.*;
import Results.*;
import Algorithms.*;

/*
Class ResultPrinter:
    - handles detailed printing of all result types
        - simulation result
        - step result
        - summary result
 */

public class ResultPrinter {

    public static void printDetailedResult(SimulationResult result) {
        System.out.println();
        System.out.println("Algorithm: " + result.getAlgorithmName() + " | Frame Size: " + result.getFrameSize());
        printHeader(result.getFrameSize());

        for (StepResult step : result.getSteps()) {
            printStep(step, result.getFrameSize());
        }

        System.out.println("Total Page Faults = " + result.getPageFaultCount());
    }

    private static void printHeader(int frameSize) {
        System.out.print("Ref\t");
        for (int i = 1; i <= frameSize; i++) {
            System.out.print("F" + i + "\t");
        }
        System.out.println("Fault");
    }

    private static void printStep(StepResult step, int frameSize) {
        System.out.print(step.getReferencedPage() + "\t");

        List<Integer> frames = step.getFramesSnapshot();
        for (int i = 0; i < frameSize; i++) {
            if (i < frames.size()) {
                System.out.print(frames.get(i) + "\t");
            } else {
                System.out.print("-\t");
            }
        }

        System.out.println(step.isPageFault() ? "*" : "");
    }

    public static void printSummary(SummaryReport report, int numberOfTests) {
        System.out.println();
        System.out.println("============================================================");
        System.out.println("PERFORMANCE SUMMARY");
        System.out.println("Average Page Faults over " + numberOfTests + " reference strings");
        System.out.println("============================================================");

        Map<String, Map<Integer, Integer>> totalFaults = report.getTotalFaults();

        System.out.print("Frame Size\t");
        for (String algorithm : totalFaults.keySet()) {
            System.out.print(algorithm + "\t\t");
        }
        System.out.println();

        Set<Integer> frameSizes = new LinkedHashSet<>();
        for (Map<Integer, Integer> inner : totalFaults.values()) {
            frameSizes.addAll(inner.keySet());
        }

        for (int frameSize : frameSizes) {
            System.out.print(frameSize + "\t\t");
            for (String algorithm : totalFaults.keySet()) {
                int total = totalFaults.get(algorithm).get(frameSize);
                double average = (double) total / numberOfTests;
                System.out.printf("%.2f\t\t", average);
            }
            System.out.println();
        }
    }
}