package Results;

import java.util.ArrayList;
import java.util.List;

/*
Class StepResult:
    - encapsulates result of each step during simulation
        - what page was called for
        - what frame list looks like
        - whether a page fault occurred or not
 */

public class StepResult {
    private final int referencedPage;
    private final List<Integer> framesSnapshot;
    private final boolean pageFault;

    public StepResult(int referencedPage, List<Integer> framesSnapshot, boolean pageFault) {
        this.referencedPage = referencedPage;
        this.framesSnapshot = new ArrayList<>(framesSnapshot);
        this.pageFault = pageFault;
    }

    public int getReferencedPage() {
        return referencedPage;
    }

    public List<Integer> getFramesSnapshot() {
        return framesSnapshot;
    }

    public boolean isPageFault() {
        return pageFault;
    }
}