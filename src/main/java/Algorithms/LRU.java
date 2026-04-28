package Algorithms;

import java.util.*;
import Results.*;

public class LRU implements PageReplacementAlgorithm {

    @Override
    public String getName() {
        return "LRU";
    }

    @Override
    public SimulationResult simulate(List<Integer> referenceString, int frameSize) {
        List<Integer> frameList = new ArrayList<>();
        Map<Integer, Integer> lastUsed = new HashMap<>();
        List<StepResult> steps = new ArrayList<>();
        int pageFaultCount = 0;

        for (int i = 0; i < referenceString.size(); i++) {
            int page = referenceString.get(i);
            boolean fault = false;

            if (frameList.contains(page)) { // page is in frame list
                lastUsed.put(page, i);
            } else { // page not in frame list
                fault = true;
                pageFaultCount++;

                if (frameList.size() < frameSize) { // frame list not full
                    frameList.add(page);
                    lastUsed.put(page, i);
                } else { //frame list full: replace
                    int victim = frameList.get(0);
                    int oldestIndex = lastUsed.get(victim);

                    for (int framePage : frameList) {
                        if (lastUsed.get(framePage) < oldestIndex) {
                            oldestIndex = lastUsed.get(framePage);
                            victim = framePage;
                        }
                    }

                    int victimIndex = frameList.indexOf(victim);
                    frameList.set(victimIndex, page);
                    lastUsed.remove(victim);
                    lastUsed.put(page, i);
                }
            }

            steps.add(new StepResult(page, frameList, fault));
        }

        return new SimulationResult(getName(), frameSize, referenceString, steps, pageFaultCount);
    }
}