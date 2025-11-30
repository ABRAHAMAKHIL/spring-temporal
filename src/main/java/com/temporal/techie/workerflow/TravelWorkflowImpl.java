package com.temporal.techie.workerflow;

import com.temporal.techie.activities.TravelActivities;
import com.temporal.techie.dto.TravelRequest;
import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.workflow.Workflow;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@Slf4j
public class TravelWorkflowImpl implements TravelWorkFlow {
  @Override
  public void bookTrip(TravelRequest travelRequest) {

    log.info("Started travel Booking for user: {}", travelRequest.getUserId());

    TravelActivities travelActivities =
        Workflow.newActivityStub(
            TravelActivities.class,
            ActivityOptions.newBuilder()
                .setStartToCloseTimeout(Duration.ofSeconds(10))
                .setRetryOptions(RetryOptions.newBuilder().setMaximumAttempts(3).build())
                .build());
    travelActivities.bookFlight(travelRequest);
    travelActivities.bookHotel(travelRequest);
    travelActivities.arrangeTransport(travelRequest);

    log.info("Successfully travel Booked for user: {}", travelRequest.getUserId());
  }
}
