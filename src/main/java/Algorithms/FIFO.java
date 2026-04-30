package Algorithms;

import java.util.*;
import Results.*;

public class FIFO implements PageReplacementAlgorithm {

    @Override
    public String getName() {
        return "FIFO";
    }

    @Override
    public SimulationResult simulate(List<Integer> referenceString, int frameSize) {
        List<Integer> frameList = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        List<StepResult> steps = new ArrayList<>();
        int pageFaultCount = 0;

        for (int page : referenceString) {
            boolean fault = false;

            if (!frameList.contains(page)) { //page is not in frame list
                fault = true;
                pageFaultCount++;

                if (frameList.size() < frameSize) { // frame list not full
                    frameList.add(page);
                    q.offer(page);
                } else { //frame list is full: replace
                    //victim is head of q
                    int victim = q.poll();
                    int victimIndex = frameList.indexOf(victim);
                    frameList.set(victimIndex, page);
                    q.offer(page);
                }
            }

            steps.add(new StepResult(page, frameList, fault));
        }

        return new SimulationResult(getName(), frameSize, referenceString, steps, pageFaultCount);
    }
}