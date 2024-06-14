package com.sportstech.healthfile.processor.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.jayway.jsonpath.JsonPath;
import com.sportstech.config.kafka.AbstractKafkaConsumer;
import com.sportstech.config.model.Event;
import com.sportstech.healthfile.processor.handler.HealthFileDataProcessorHandler;
import com.sportstech.model.healthfile.HealthFileData;

@Component
@KafkaListener(id = "#{'${kafka.consumer.health.file.data.processor}'}", topics = "#{'${kafka.topic.health.file.data.processor}'}")
public class HealthFileFormattedDataConsumer extends AbstractKafkaConsumer<HealthFileData> {

	@Autowired
	private HealthFileDataProcessorHandler healthFileDataProcessorHandler;

	@Override
	public void handle(Event<HealthFileData> event) {
		healthFileDataProcessorHandler.processData(event);
	}

	@Override
	public HealthFileData convertData(String message) {
		return objectMapper.convertValue(JsonPath.read(message, "$.data"), HealthFileData.class);
	}

}
