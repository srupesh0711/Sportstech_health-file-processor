package com.sportstech.healthfile.processor.metrics.handler;

import org.springframework.stereotype.Component;

import com.sportstech.config.model.Event;
import com.sportstech.model.healthfile.HealthFileDailyMetrics;

@Component
public class FitbitDailyMetricsDataProcessorHandler extends AbstractDailyMetricsDataProcessorHandler {

	@Override
	public boolean supports(Event<HealthFileDailyMetrics> event) {
		return "FITBIT".equalsIgnoreCase(event.getData().getSource());
	}

	@Override
	public void processData(Event<HealthFileDailyMetrics> event) {
		updateHealthFileMetricsData(event.getData());
	}

}
