package io.temporal.samples.aaa.base_code;

import io.temporal.workflow.UpdateMethod;
import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface TestWorkflow {

  @WorkflowMethod
  String testWorkflow(String input, String activityTaskQueue);

  @UpdateMethod
  String testUpdate(String input);
}
