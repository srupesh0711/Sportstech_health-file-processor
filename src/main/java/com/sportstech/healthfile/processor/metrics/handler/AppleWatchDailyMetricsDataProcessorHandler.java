package com.sportstech.healthfile.processor.metrics.handler;

import org.springframework.stereotype.Component;

import com.sportstech.config.model.Event;
import com.sportstech.model.healthfile.HealthFileDailyMetrics;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class AppleWatchDailyMetricsDataProcessorHandler extends AbstractDailyMetricsDataProcessorHandler {

	@Override
	public boolean supports(Event<HealthFileDailyMetrics> event) {
		return "APPLE_WATCH".equalsIgnoreCase(event.getData().getSource());
	}

	@Override
	public void processData(Event<HealthFileDailyMetrics> event) {
		log.info("update health file daily metrics data");
		updateHealthFileMetricsData(event.getData());
	}

}
