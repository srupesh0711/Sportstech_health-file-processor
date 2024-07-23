package com.sportstech.healthfile.processor.metrics.handler;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.sportstech.healthfile.processor.jpa.repository.HealthFileDailyMetricsRepository;
import com.sportstech.model.healthfile.HealthFileDailyMetrics;

import lombok.extern.slf4j.Slf4j;

@Slf4j
abstract class AbstractDailyMetricsDataProcessorHandler implements DailyMetricsDataProcessorHandler {

	@Autowired
	protected HealthFileDailyMetricsRepository healthFileDailyMetricsRepository;

	protected void updateHealthFileMetricsData(HealthFileDailyMetrics data) {
		Optional<HealthFileDailyMetrics> existingEntityData = healthFileDailyMetricsRepository
				.findByActivityId(data.getActivityId());
		HealthFileDailyMetrics existingEntity = data;
		log.info("HealthFileDailyMetrics : {}", data.getActivityId());
		if (existingEntityData.isPresent()) {
			log.info("HealthFileDailyMetrics is present ");
			existingEntity = existingEntityData.get();
			existingEntity.setActivityId(data.getActivityId());
			existingEntity.setActivityName(data.getActivityName());
			existingEntity.setAvgBpm(data.getAvgBpm());
			existingEntity.setCalories(data.getCalories());
			existingEntity.setDistance(data.getDistance());
			existingEntity.setDuration(data.getDuration());
			existingEntity.setEndTime(data.getEndTime());
			existingEntity.setFrequency(data.getFrequency());
			existingEntity.setIncline(data.getIncline());
			existingEntity.setPace(data.getPace());
			existingEntity.setPowerConsumption(data.getPowerConsumption());
			existingEntity.setResistance(data.getResistance());
			existingEntity.setRpm(data.getRpm());
			existingEntity.setSpeed(data.getSpeed());
			existingEntity.setSpm(data.getSpm());
			existingEntity.setSteps(data.getSteps());
		}
		healthFileDailyMetricsRepository.save(existingEntity);
	}

}
