package com.temporal.techie.workerflow;

import com.temporal.techie.dto.TravelRequest;
import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface TravelWorkFlow {

    @WorkflowMethod
    void bookTrip(TravelRequest travelRequest);

}
