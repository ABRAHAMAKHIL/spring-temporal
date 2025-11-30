package com.temporal.techie.activities;

import com.temporal.techie.dto.TravelRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class  TravelActivitiesImpl implements TravelActivities {
  @Override
  public void bookHotel(TravelRequest travelRequest) {

    log.info(
        "Hotel booked for user: {} at destination: {} on date; {}",
        travelRequest.getUserId(),
        travelRequest.getDestination(),
        travelRequest.getTravelDate());
  }

  @Override
  public void bookFlight(TravelRequest travelRequest) {

    log.info(
        "Flighted booked for user: {} at destination: {} on date; {}",
        travelRequest.getUserId(),
        travelRequest.getDestination(),
        travelRequest.getTravelDate());
  }

  @Override
  public void arrangeTransport(TravelRequest travelRequest) {

    log.info(
        "Travel Arranged for user: {} at destination: {} on date; {}",
        travelRequest.getUserId(),
        travelRequest.getDestination(),
        travelRequest.getTravelDate());
  }
}
