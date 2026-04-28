package Algorithms;

import java.util.List;
import Results.*;

public interface PageReplacementAlgorithm {
    String getName();
    SimulationResult simulate(List<Integer> referenceString, int frameSize);
}