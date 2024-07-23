package com.sportstech.healthfile.processor.metrics.handler;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sportstech.config.model.Event;
import com.sportstech.model.healthfile.HealthFileDailyMetrics;

@Service
public class HealthFileDailyMetricsDataProcessorHandler {

	@Autowired
	private List<DailyMetricsDataProcessorHandler> implementations;

	public void processData(Event<HealthFileDailyMetrics> event) {
		Optional<DailyMetricsDataProcessorHandler> implementation = implementations.stream()
				.filter(impl -> impl.supports(event)).findFirst();
		if (implementation.isPresent()) {
			implementation.get().processData(event);
		}
	}

}
