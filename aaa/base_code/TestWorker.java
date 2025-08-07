package io.temporal.samples.aaa.base_code;

import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowClientOptions;
import io.temporal.serviceclient.WorkflowServiceStubs;
import io.temporal.serviceclient.WorkflowServiceStubsOptions;
import io.temporal.worker.WorkerFactory;
import io.temporal.worker.WorkerFactoryOptions;
import io.temporal.worker.WorkerOptions;
import java.util.List;

public abstract class TestWorker {
  public void start() {
    var workflowServiceStubs = WorkflowServiceStubs.newServiceStubs(workflowServiceStubsOptions());
    var workflowClient = WorkflowClient.newInstance(workflowServiceStubs, workflowClientOptions());
    var workerFactory = WorkerFactory.newInstance(workflowClient, workerFactoryOptions());

    var worker = workerFactory.newWorker(taskQueue(), workerOptions());

    worker.registerWorkflowImplementationTypes(getWorkflows().toArray(new Class[0]));
    worker.registerActivitiesImplementations(getActivities().toArray(new Object[0]));
    workerFactory.start();
  }

  public abstract String taskQueue();

  public abstract List<Class<?>> getWorkflows();

  public abstract List<Object> getActivities();

  public WorkflowServiceStubsOptions workflowServiceStubsOptions() {
    return WorkflowServiceStubsOptions.getDefaultInstance();
  }

  public WorkerOptions workerOptions() {
    return null;
  }

  public WorkflowClientOptions workflowClientOptions() {
    return WorkflowClientOptions.getDefaultInstance();
  }

  public WorkerFactoryOptions workerFactoryOptions() {
    return WorkerFactoryOptions.getDefaultInstance();
  }
}
