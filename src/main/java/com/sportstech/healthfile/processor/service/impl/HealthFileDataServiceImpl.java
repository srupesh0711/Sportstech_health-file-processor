package com.sportstech.healthfile.processor.service.impl;

import java.time.Instant;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sportstech.config.util.AuthUtil;
import com.sportstech.healthfile.processor.controller.dto.UserHealthFileDataAnalyticsDTO;
import com.sportstech.healthfile.processor.jpa.repository.HealthFileDataRepository;
import com.sportstech.healthfile.processor.jpa.repository.dto.TotalAnalyticsDTO;
import com.sportstech.healthfile.processor.service.HealthFileDataService;

@Service
public class HealthFileDataServiceImpl implements HealthFileDataService {

	@Autowired
	private HealthFileDataRepository healthFileDataRepository;

	@Override
	public UserHealthFileDataAnalyticsDTO userTotalHistoryAnalyticsData(Long from, Long to) {
		Long userId = AuthUtil.getUserPrincipal().getUserId();
		if (from == null) {
			from = (long) 0000000000;
			to = Instant.now().getEpochSecond();
		}
		TotalAnalyticsDTO healthFileAnalytics = healthFileDataRepository.findHealthFileAnalyticsData(userId, from, to);
		UserHealthFileDataAnalyticsDTO res = new UserHealthFileDataAnalyticsDTO();
		if (!Objects.isNull(healthFileAnalytics)) {
			res = UserHealthFileDataAnalyticsDTO.builder().totalCalories(healthFileAnalytics.getTotalCalories())
					.totalDistance(healthFileAnalytics.getTotalDistance())
					.totalElapsedTime(healthFileAnalytics.getTotalDuration()).avgBpm(healthFileAnalytics.getAvgBpm()).build();
		}
		return res;
	}

}
