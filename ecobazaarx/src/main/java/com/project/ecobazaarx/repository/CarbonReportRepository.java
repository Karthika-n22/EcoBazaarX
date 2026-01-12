package com.project.ecobazaarx.repository;

import com.project.ecobazaarx.model.CarbonReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CarbonReportRepository extends JpaRepository<CarbonReport, Long> {
    List<CarbonReport> findByUserId(Long userId);
    Optional<CarbonReport> findByUserIdAndMonth(Long userId, String month);
}
