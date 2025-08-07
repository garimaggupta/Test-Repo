package io.temporal.samples.aaa.base_code;

import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.serviceclient.WorkflowServiceStubs;

public abstract class TestStarter {
  public final String runWorkflow(String input) {
    var workflowServiceStubs = WorkflowServiceStubs.newLocalServiceStubs();
    var workflowClient = WorkflowClient.newInstance(workflowServiceStubs);
    var testWorkflow = workflowClient.newWorkflowStub(TestWorkflow.class, workflowOptions());
    return testWorkflow.testWorkflow(input, activityTaskQueue());
  }

  public abstract String workflowTaskQueue();

  public String activityTaskQueue() {
    return workflowTaskQueue();
  }

  public WorkflowOptions workflowOptions() {
    return WorkflowOptions.newBuilder()
        .setWorkflowId("test_workflow_id")
        .setTaskQueue(workflowTaskQueue())
        .build();
  }
}
