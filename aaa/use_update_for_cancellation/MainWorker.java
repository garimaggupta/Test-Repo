package io.temporal.samples.aaa.use_update_for_cancellation;

import io.temporal.samples.aaa.base_code.TestWorker;
import java.util.List;

public class MainWorker extends TestWorker {
  public static void main(String[] args) {
    new MainWorker().start();
  }

  @Override
  public String taskQueue() {
    return "random_task_queue";
  }

  @Override
  public List<Class<?>> getWorkflows() {
    return List.of(TestWorkflowImpl.class);
  }

  @Override
  public List<Object> getActivities() {
    return List.of(new TestActivityImpl());
  }
}
