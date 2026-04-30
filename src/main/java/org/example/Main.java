package org.example;

import Algorithms.*;
import Util.*;
import Results.*;

import java.util.*;

public class Main {

    public static void main(String[] args) {
//        preTest();
        mainTest();
    }

    public static void preTest(){
        String filename = "PreTestData.txt";

        List<List<Integer>> testCases = ReferenceStringFileReader.readFromFile(filename, 30);

        List<PageReplacementAlgorithm> algorithms = Arrays.asList(
                new FIFO(),
                new LRU(),
                new OPT()
        );

        int[] frameSizes = {3, 4, 5, 6};

        SummaryReport summaryReport = new SummaryReport(algorithms, frameSizes);

        int caseNumber = 1;
        for (List<Integer> referenceString : testCases) {
            System.out.println("============================================================");
            System.out.println("Test Case #" + caseNumber);
            System.out.println("Reference String: " + ReferenceStringFileReader.referenceToString(referenceString));
            System.out.println("============================================================");

            for (int frameSize : frameSizes) {
                for (PageReplacementAlgorithm algorithm : algorithms) {
                    SimulationResult result = algorithm.simulate(referenceString, frameSize);

                    //print current sim result
                    ResultPrinter.printDetailedResult(result);
                    //add sim data to overall summary
                    summaryReport.record(result);
                }
            }

            caseNumber++;
        }

        //print results of entire test
        ResultPrinter.printSummary(summaryReport, testCases.size());
    }

    public static void mainTest(){
        String filename = "TestingData.txt";

        //generate reference String file
        ReferenceStringGenerator.generateToFile(filename, 50, 30, 8);

        //load reference strings from file
        List<List<Integer>> testCases = ReferenceStringFileReader.readFromFile(filename, 30);

        List<PageReplacementAlgorithm> algorithms = Arrays.asList(
                new FIFO(),
                new LRU(),
                new OPT()
        );

        int[] frameSizes = {3, 4, 5, 6};

        SummaryReport summaryReport = new SummaryReport(algorithms, frameSizes);

        int caseNumber = 1;
        for (List<Integer> referenceString : testCases) {
            System.out.println("============================================================");
            System.out.println("Test Case #" + caseNumber);
            System.out.println("Reference String: " + ReferenceStringFileReader.referenceToString(referenceString));
            System.out.println("============================================================");

            for (int frameSize : frameSizes) {
                for (PageReplacementAlgorithm algorithm : algorithms) {
                    SimulationResult result = algorithm.simulate(referenceString, frameSize);

                    //print current sim result
                    ResultPrinter.printDetailedResult(result);
                    //add sim data to overall summary
                    summaryReport.record(result);
                }
            }

            caseNumber++;
        }

        //print results of entire test
        ResultPrinter.printSummary(summaryReport, testCases.size());
    }
}