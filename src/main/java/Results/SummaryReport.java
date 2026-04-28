package Results;

import Algorithms.*;

import java.util.*;

/*
Class SummaryReport:
    - creates map of algorithms linked with map of framesize to total page faults
    - used to summarize result of all simulations
 */

public class SummaryReport {
    private final Map<String, Map<Integer, Integer>> totalFaults = new LinkedHashMap<>();

    public SummaryReport(List<PageReplacementAlgorithm> algorithms, int[] frameSizes) {
        for (PageReplacementAlgorithm algorithm : algorithms) {
            Map<Integer, Integer> faultsByFrameSize = new LinkedHashMap<>();
            for (int frameSize : frameSizes) {
                faultsByFrameSize.put(frameSize, 0);
            }
            totalFaults.put(algorithm.getName(), faultsByFrameSize);
        }
    }

    //add result of individual simulation
    public void record(SimulationResult result) {
        String algorithm = result.getAlgorithmName();
        int frameSize = result.getFrameSize();
        int current = totalFaults.get(algorithm).get(frameSize);
        totalFaults.get(algorithm).put(frameSize, current + result.getPageFaultCount());
    }

    public Map<String, Map<Integer, Integer>> getTotalFaults() {
        return totalFaults;
    }
}