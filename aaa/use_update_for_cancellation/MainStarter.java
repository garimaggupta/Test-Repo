package io.temporal.samples.aaa.use_update_for_cancellation;

import io.temporal.samples.aaa.base_code.TestStarter;

public class MainStarter extends TestStarter {
  @Override
  public String workflowTaskQueue() {
    return "random_task_queue";
  }

  public static void main(String[] args) {
    new MainStarter().runWorkflow("hello_world");
  }
}
