package io.temporal.samples.aaa.base_code;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;

@ActivityInterface
public interface TestActivity {
  @ActivityMethod
  String testActivity(String input);
}
