package api;

import com.intuit.karate.Results;
import com.intuit.karate.Runner;
import org.junit.Assert;
import org.junit.Test;

public class ApiRunner {

    @Test
    public void testPetStoreApi() {
        Results results = Runner.path("src/test/java/api/featuresapi")
                .parallel(1);

        Assert.assertEquals(results.getErrorMessages(), 0, results.getFailCount());
    }
}