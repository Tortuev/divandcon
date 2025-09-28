package metrics.algoritm;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class CsvWrite implements AutoCloseable {
    private final PrintWriter out;

    public CsvWrite(String filename) throws IOException {
        this.out = new PrintWriter(new FileWriter(filename));
        // header
        out.println("algo,n,time_ms,comparisons,swaps,allocations,maxDepth,extra");
    }

    public void write(Metrics m) {
        m.stop();
        out.printf("%s,%d,%d,%d,%d,%d,%d,%s%n",
                m.getAlgo(),
                m.getN(),
                m.getElapsedTime(),
                m.getComparisons(),
                m.getSwaps(),
                m.getAllocations(),
                m.getMaxDepth(),
                m.getExtra()
        );
        out.flush();
    }

    @Override
    public void close() {
        out.close();
    }
}

