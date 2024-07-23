package com.sportstech.healthfile.processor.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.jayway.jsonpath.JsonPath;
import com.sportstech.config.kafka.AbstractKafkaConsumer;
import com.sportstech.config.model.Event;
import com.sportstech.healthfile.processor.metrics.handler.HealthFileDailyMetricsDataProcessorHandler;
import com.sportstech.model.healthfile.HealthFileDailyMetrics;

@Component
@KafkaListener(id = "#{'${kafka.consumer.health.file.daily.metrics.data.processor}'}", topics = "#{'${kafka.topic.health.file.daily.metrics.data.processor}'}")
public class HealthFileDailyMetricsFormattedDataConsumer extends AbstractKafkaConsumer<HealthFileDailyMetrics> {

	@Autowired
	private HealthFileDailyMetricsDataProcessorHandler healthFileDailyMetricsDataProcessorHandler;

	@Override
	public HealthFileDailyMetrics convertData(String message) {
		return objectMapper.convertValue(JsonPath.read(message, "$.data"), HealthFileDailyMetrics.class);
	}

	@Override
	public void handle(Event<HealthFileDailyMetrics> event) {
		healthFileDailyMetricsDataProcessorHandler.processData(event);
	}

}
