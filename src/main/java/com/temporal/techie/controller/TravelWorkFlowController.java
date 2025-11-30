package com.temporal.techie.controller;

import com.temporal.techie.dto.TravelRequest;
import com.temporal.techie.starter.TravelBookingWorkFlowStart;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/travel")
public class TravelWorkFlowController {
  public final TravelBookingWorkFlowStart travelBookingWorkFlowStart;

  public TravelWorkFlowController(TravelBookingWorkFlowStart travelBookingWorkFlowStart) {
    this.travelBookingWorkFlowStart = travelBookingWorkFlowStart;
  }

  @PostMapping("/book")
  public ResponseEntity<String> bookTravel(@RequestBody TravelRequest travelRequest) {
    travelBookingWorkFlowStart.startWorkFlow(travelRequest);
    return ResponseEntity.ok("Travel booking workflow for user" + travelRequest.getUserId());
  }
}
