package com.sportstech.healthfile.processor.metrics.handler;

import com.sportstech.config.model.Event;
import com.sportstech.model.healthfile.HealthFileDailyMetrics;

public interface DailyMetricsDataProcessorHandler {

	boolean supports(Event<HealthFileDailyMetrics> event);

	void processData(Event<HealthFileDailyMetrics> event);

}
