package com.sportstech.healthfile.processor.jpa.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.sportstech.config.jpa.repository.SportstechRepository;
import com.sportstech.model.healthfile.HealthFileDailyMetrics;

@RepositoryRestResource(exported = false)
public interface HealthFileDailyMetricsRepository extends SportstechRepository<HealthFileDailyMetrics, Long> {

	@Query(value = "SELECT * FROM health_file_daily_metrics WHERE activity_id = :activityId", nativeQuery = true)
	Optional<HealthFileDailyMetrics> findByActivityId(@Param("activityId") String activityId);

}
