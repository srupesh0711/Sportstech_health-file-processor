package com.sportstech.healthfile.processor.service;

import com.sportstech.healthfile.processor.controller.dto.UserHealthFileDataAnalyticsDTO;

public interface HealthFileDataService {

	UserHealthFileDataAnalyticsDTO userTotalHistoryAnalyticsData(Long from, Long to);

}
