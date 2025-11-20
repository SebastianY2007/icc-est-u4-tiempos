import java.util.concurrent.Callable;

import models.Results;

public class BenchMarcking {
 public static Results medirTiempo(Callable func, int sampleSize, String functionName) {
        try {
            long inicio = System.nanoTime();
            func.call();
            long fin = System.nanoTime();
    
            Results result = new Results(sampleSize, functionName, (fin - inicio) / 1_000_000_000.0);

            return result;
        } catch (Exception e) {
            throw new RuntimeException("Error midiendo tiempo ", e);
        }
    }
}
