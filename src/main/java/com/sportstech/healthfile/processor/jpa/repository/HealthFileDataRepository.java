package com.sportstech.healthfile.processor.jpa.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.sportstech.config.jpa.repository.SportstechRepository;
import com.sportstech.healthfile.processor.jpa.repository.dto.TotalAnalyticsDTO;
import com.sportstech.model.healthfile.HealthFileData;

@RepositoryRestResource(exported = false)
public interface HealthFileDataRepository extends SportstechRepository<HealthFileData, Long> {

	@Query(value = "SELECT * FROM health_file_data WHERE activity_id = :activityId", nativeQuery = true)
	Optional<HealthFileData> findByActivityId(@Param("activityId") String activityId);

	@Query(value = "SELECT SUM(hfd.calories) as totalCalories, SUM(hfd.distance) as totalDistance, SUM(hfd.duration) as totalDuration, AVG(hfd.avg_bpm) as avgBpm FROM health_file_data hfd WHERE user_id = :userId and start_time >= to_timestamp(:from) and start_time <= to_timestamp(:to)", nativeQuery = true)
	TotalAnalyticsDTO findHealthFileAnalyticsData(Long userId, Long from, Long to);

}
