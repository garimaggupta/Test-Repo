package io.temporal.samples.aaa.base_code;

import io.temporal.client.WorkflowClient;
import io.temporal.serviceclient.WorkflowServiceStubs;
import java.time.Instant;

public class Main {
  public static void main(String[] args) {
    var workflowServiceStubs = WorkflowServiceStubs.newLocalServiceStubs();
    var workflowClient = WorkflowClient.newInstance(workflowServiceStubs);
    for (String id :
        new String[] {
          "HelloActivityWorkflow", "HelloActivityWorkflow2", "HelloActivityWorkflow3"
        }) {
      var stub = workflowClient.newUntypedWorkflowStub(id);
      var describe = stub.describe();
      var pendingActivitiesList = describe.getRawDescription().getPendingActivitiesList();
      for (var pendingActivityInfo : pendingActivitiesList) {
        System.out.println(
            "WorkflowId: "
                + id
                + " : Activity Id : "
                + pendingActivityInfo.getActivityId()
                + " : ScheduledTime : "
                + Instant.ofEpochSecond(pendingActivityInfo.getScheduledTime().getSeconds())
                + " : NextScheduledTime : "
                + Instant.ofEpochSecond(
                    pendingActivityInfo.getNextAttemptScheduleTime().getSeconds()));
      }
    }
  }
}
