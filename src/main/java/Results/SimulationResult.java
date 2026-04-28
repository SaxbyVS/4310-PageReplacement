package Results;

import java.util.List;

/*
Class SimulationResult;
    - holds results for individual simulation
        -per algorithm per framesize
 */

public class SimulationResult {
    private final String algorithmName;
    private final int frameSize;
    private final List<Integer> referenceString;
    private final List<StepResult> steps;
    private final int pageFaultCount;

    public SimulationResult(String algorithmName, int frameSize, List<Integer> referenceString,
                            List<StepResult> steps, int pageFaultCount) {
        this.algorithmName = algorithmName;
        this.frameSize = frameSize;
        this.referenceString = referenceString;
        this.steps = steps;
        this.pageFaultCount = pageFaultCount;
    }

    public String getAlgorithmName() {
        return algorithmName;
    }

    public int getFrameSize() {
        return frameSize;
    }

    public List<Integer> getReferenceString() {
        return referenceString;
    }

    public List<StepResult> getSteps() {
        return steps;
    }

    public int getPageFaultCount() {
        return pageFaultCount;
    }
}