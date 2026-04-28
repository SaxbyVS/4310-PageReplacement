package Algorithms;

import java.util.*;
import Results.*;

public class OPT implements PageReplacementAlgorithm {

    @Override
    public String getName() {
        return "OPT";
    }

    @Override
    public SimulationResult simulate(List<Integer> referenceString, int frameSize) {
        List<Integer> frameList = new ArrayList<>();
        List<StepResult> steps = new ArrayList<>();
        int pageFaultCount = 0;

        for (int i = 0; i < referenceString.size(); i++) {
            int page = referenceString.get(i);
            boolean fault = false;

            if (!frameList.contains(page)) {
                fault = true;
                pageFaultCount++;

                if (frameList.size() < frameSize) {
                    frameList.add(page);
                } else {
                    int victim = findVictim(frameList, referenceString, i);
                    int victimIndex = frameList.indexOf(victim);
                    frameList.set(victimIndex, page);
                }
            }

            steps.add(new StepResult(page, frameList, fault));
        }

        return new SimulationResult(getName(), frameSize, referenceString, steps, pageFaultCount);
    }

    private int findVictim(List<Integer> frames, List<Integer> referenceString, int currentIndex) {
        int victim = -1;
        int farthestNextUse = -1;

        for (int page : frames) {
            int nextUse = Integer.MAX_VALUE;

            for (int j = currentIndex + 1; j < referenceString.size(); j++) {
                if (referenceString.get(j) == page) {
                    nextUse = j;
                    break;
                }
            }

            if (nextUse == Integer.MAX_VALUE) {
                return page;
            }

            if (nextUse > farthestNextUse) {
                farthestNextUse = nextUse;
                victim = page;
            }
        }

        return victim;
    }
}