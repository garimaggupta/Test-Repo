package io.temporal.samples.aaa.use_update_for_cancellation;

import io.temporal.activity.Activity;
import io.temporal.samples.aaa.base_code.TestActivity;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public class TestActivityImpl implements TestActivity {
    @Override
    public String testActivity(String input) {
        var workflowId = Activity.getExecutionContext().getInfo().getWorkflowId();
        String filePath = "/tmp/" + workflowId + ".txt";
        System.out.println("use touch " + filePath);

        var path = Path.of(filePath);
        while (!Files.exists(path)) {
            try {
                Thread.sleep(Duration.ofSeconds(1).toMillis());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
        }
        try {
            Files.deleteIfExists(path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "done " + input;
    }
}
