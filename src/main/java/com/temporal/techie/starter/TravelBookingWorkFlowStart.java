package com.temporal.techie.starter;

import com.temporal.techie.dto.TravelRequest;
import com.temporal.techie.workerflow.TravelWorkFlow;
import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.serviceclient.WorkflowServiceStubs;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TravelBookingWorkFlowStart {

  @Autowired private WorkflowServiceStubs serviceStubs;

  private WorkflowClient client;

  @PostConstruct
  public void init() {
    this.client = WorkflowClient.newInstance(serviceStubs);
  }

  public void startWorkFlow(TravelRequest travelRequest) {

    TravelWorkFlow workFlow =
        client.newWorkflowStub(
            TravelWorkFlow.class,
            WorkflowOptions.newBuilder()
                .setTaskQueue("TRAVEL_TASK_QUEUE")
                .setWorkflowId("travel_" + travelRequest.getUserId())
                .build());

    WorkflowClient.start(workFlow::bookTrip, travelRequest);
  }
}
