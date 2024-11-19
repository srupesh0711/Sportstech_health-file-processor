package com.sportstech.healthfile.processor.consumer;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.jayway.jsonpath.JsonPath;
import com.sportstech.config.kafka.AbstractKafkaConsumer;
import com.sportstech.config.model.Event;
import com.sportstech.healthfile.processor.handler.HealthFileDataProcessorHandler;
import com.sportstech.model.healthfile.HealthFileData;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@KafkaListener(id = "#{'${kafka.consumer.health.file.data.processor}'}", topics = "#{'${kafka.topic.health.file.data.processor}'}")
public class HealthFileFormattedDataConsumer extends AbstractKafkaConsumer<HealthFileData> {

	@Autowired
	private HealthFileDataProcessorHandler healthFileDataProcessorHandler;

	@Autowired
	private RedissonClient redisClient;

	@Override
	public void handle(Event<HealthFileData> event) {
		RLock lock = redisClient.getLock("HealthFileData:" + event.getData().getActivityId());
		try {
			lock.lock(20, TimeUnit.SECONDS);
			log.info("Acquired lock for activity ID: {}", event.getData().getActivityId());
			healthFileDataProcessorHandler.processData(event);
		} finally {
			if (Objects.nonNull(lock) && lock.isLocked() && lock.isHeldByCurrentThread()) {
				lock.unlock();
				log.info("Released lock for activity ID: {}", event.getData().getActivityId());
			}
		}
	}

	@Override
	public HealthFileData convertData(String message) {
		return objectMapper.convertValue(JsonPath.read(message, "$.data"), HealthFileData.class);
	}

}
