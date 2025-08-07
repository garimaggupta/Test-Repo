package io.temporal.samples.aaa.use_update_for_cancellation;

import io.temporal.client.WorkflowClient;
import io.temporal.samples.aaa.base_code.TestWorkflow;
import io.temporal.serviceclient.WorkflowServiceStubs;

public class MainUpdate {
    public static void main(String[] args) {
        var workflowServiceStubs = WorkflowServiceStubs.newLocalServiceStubs();
        var workflowClient = WorkflowClient.newInstance(workflowServiceStubs);

        // NOTE: Use updateHandle to make sure update is registered on server
        var testWorkflow = workflowClient.newWorkflowStub(TestWorkflow.class, "test_workflow_id");
        var s = testWorkflow.testUpdate("lets wait for some time");
        System.out.println(s);
    }
}
