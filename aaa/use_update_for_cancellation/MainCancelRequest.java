package io.temporal.samples.aaa.use_update_for_cancellation;

import io.temporal.client.WorkflowClient;
import io.temporal.serviceclient.WorkflowServiceStubs;

public class MainCancelRequest {
  public static void main(String[] args) {
    var workflowServiceStubs = WorkflowServiceStubs.newLocalServiceStubs();
    var workflowClient = WorkflowClient.newInstance(workflowServiceStubs);

    var testWorkflow = workflowClient.newUntypedWorkflowStub("test_workflow_id");
    testWorkflow.cancel("Canceling the workflow");
  }
}
