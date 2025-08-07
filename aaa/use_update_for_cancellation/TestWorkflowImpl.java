package io.temporal.samples.aaa.use_update_for_cancellation;

import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.samples.aaa.base_code.TestActivity;
import io.temporal.samples.aaa.base_code.TestWorkflow;
import io.temporal.workflow.CancellationScope;
import io.temporal.workflow.Workflow;
import java.time.Duration;
import org.slf4j.Logger;

public class TestWorkflowImpl implements TestWorkflow {
  static final Logger DEFAULT_LOGGER = Workflow.getLogger(TestWorkflowImpl.class);

  private final TestActivity activities =
      Workflow.newActivityStub(
          TestActivity.class,
          ActivityOptions.newBuilder()
              .setStartToCloseTimeout(Duration.ofDays(1))
              .setRetryOptions(RetryOptions.newBuilder().setMaximumAttempts(1).build())
              .build());
  private boolean isActivityFinished = false;
  private boolean isCanceled = false;
  private String cancellationReason = "";

  @Override
  public String testWorkflow(String input, String activityTaskQueue) {
    try {
      // Billable action
      var s = activities.testActivity(input);
      isActivityFinished = true;
      return s;
    } finally {
      var previous = CancellationScope.current();
      CancellationScope detached =
          Workflow.newDetachedCancellationScope(
              () -> {
                DEFAULT_LOGGER.info(
                    "isCancelRequest: {}; isDetached: {}; getReason: {}",
                    previous.isCancelRequested(),
                    previous.isDetached(),
                    previous.getCancellationReason());
                cancellationReason = previous.getCancellationReason();
                isCanceled = previous.isCancelRequested();
                Workflow.await(Workflow::isEveryHandlerFinished);
              });
      detached.run();
    }
  }

  @Override
  public String testUpdate(String input) {
    Workflow.await(() -> isActivityFinished || isCanceled);
    DEFAULT_LOGGER.info(
        "isActivityFinished: {}; isCanceled: {}; reason: {}",
        isActivityFinished,
        isCanceled,
        cancellationReason);
    return "Done with " + cancellationReason;
  }
}
