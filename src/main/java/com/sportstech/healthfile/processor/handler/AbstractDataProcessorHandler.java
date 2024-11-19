package com.sportstech.healthfile.processor.handler;

import java.util.Optional;

import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import com.sportstech.config.model.Event;
import com.sportstech.config.util.AuthUtil;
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
	private RedissonClient redissonClient;

	@Autowired
	protected HealthFileDataRepository healthFileDataRepository;

	protected void sendSyncUpdate(String deviceName, String status, Long userId) {
		SyncDataUpdateEventData data = SyncDataUpdateEventData.builder().deviceName(deviceName).syncStatus(status)
				.userId(userId).build();
		Event<SyncDataUpdateEventData> updateEvent = Event.<SyncDataUpdateEventData>builder()
				.name("health-file-sync-data-update").token(AuthUtil.getAuthToken()).data(data).build();
		kafkaUtil.sendMessage(syncDataUpdateTopic, updateEvent);
	}

	protected void updateHealthFileData(HealthFileData data) {

		Optional<HealthFileData> existingHealthFileData = healthFileDataRepository.findByActivityId(data.getActivityId());
		if (existingHealthFileData.isPresent()) {
			HealthFileData healthFileData = existingHealthFileData.get();
			healthFileData.setActivityId(data.getActivityId());
			healthFileData.setActivityName(data.getActivityName());
			healthFileData.setAvgBpm(data.getAvgBpm());
			healthFileData.setCalories(data.getCalories());
			healthFileData.setDistance(data.getDistance());
			healthFileData.setDuration(data.getDuration());
			healthFileData.setEndTime(data.getEndTime());
			healthFileData.setFrequency(data.getFrequency());
			healthFileData.setIncline(data.getIncline());
			healthFileData.setPace(data.getPace());
			healthFileData.setPowerConsumption(data.getPowerConsumption());
			healthFileData.setResistance(data.getResistance());
			healthFileData.setRpm(data.getRpm());
			healthFileData.setSpeed(data.getSpeed());
			healthFileData.setSpm(data.getSpm());
			healthFileData.setSteps(data.getSteps());
			healthFileData.setClient(data.getClient());
			healthFileData.setCategoryName(data.getCategoryName());
			healthFileData.setCategoryConstant(data.getCategoryConstant());
			log.info("updating health file data : {}", data.getActivityId());
			healthFileDataRepository.save(healthFileData);
		} else {
			log.info("saving new health file data : {}", data.getActivityId());
			healthFileDataRepository.save(data);
		}

	}

}
