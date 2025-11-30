package com.temporal.techie.activities;

import com.temporal.techie.dto.TravelRequest;
import io.temporal.activity.ActivityInterface;

@ActivityInterface
public interface TravelActivities {

  void bookHotel(TravelRequest travelRequest);

  void bookFlight(TravelRequest travelRequest);

  void arrangeTransport(TravelRequest travelRequest);
}
