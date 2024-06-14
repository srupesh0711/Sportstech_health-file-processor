package com.sportstech.healthfile.processor.handler;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import com.sportstech.config.model.Event;
import com.sportstech.config.util.KafkaUtil;
import com.sportstech.healthfile.processor.jpa.repository.HealthFileDataRepository;
import com.sportstech.model.healthfile.HealthFileData;
import com.sportstech.model.healthfile.kafka.SyncDataUpdateEventData;

import lombok.extern.slf4j.Slf4j;

@Slf4j
abstract class AbstractDataProcessorHandler implements DataProcessorHandler {

	@Value("${kafka.topic.health.file.sync.data.update}")
	private String syncDataUpdateTopic;

	@Autowired
	private KafkaUtil kafkaUtil;

	@Autowired
	protected HealthFileDataRepository healthFileDataRepository;

	protected void sendSyncUpdate(String deviceName, String status) {
		SyncDataUpdateEventData data = SyncDataUpdateEventData.builder().deviceName(deviceName).syncStatus(status).build();
		Event<SyncDataUpdateEventData> updateEvent = Event.<SyncDataUpdateEventData>builder()
				.name("health-file-sync-data-update").data(data).build();
		kafkaUtil.sendMessage(syncDataUpdateTopic, updateEvent);
	}

	protected void updateHealthFileData(HealthFileData data) {
		Optional<HealthFileData> existingEntityData = healthFileDataRepository.findByActivityId(data.getActivityId());
		HealthFileData existingEntity = data;
		if (existingEntityData.isPresent()) {
			existingEntity = existingEntityData.get();
			existingEntity.setActivityId(data.getActivityId());
			existingEntity.setActivityName(data.getActivityName());
			existingEntity.setAvgBpm(data.getAvgBpm());
			existingEntity.setCalories(data.getCalories());
			existingEntity.setDistance(data.getDistance() != null ? data.getDistance() * 1000 : data.getDistance());
			existingEntity.setDuration(data.getDuration() != null ? data.getDuration() / 1000 : data.getDuration());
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
		// String[] ignoredProperties = {};
		log.info("existingEntity =============: {}", existingEntity.getActivityId());
		// BeanUtils.copyProperties(data, existingEntity, ignoredProperties);
		// log.info("existingEntity =============: {}", existingEntity.getId());

		healthFileDataRepository.save(existingEntity);
	}

}
