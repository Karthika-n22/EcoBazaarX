package com.project.ecobazaarx.service;

import com.project.ecobazaarx.model.CarbonReport;
import com.project.ecobazaarx.repository.CarbonReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarbonReportService {
    
    @Autowired
    private CarbonReportRepository carbonReportRepository;
    
    public List<CarbonReport> getReportsByUserId(Long userId) {
        return carbonReportRepository.findByUserId(userId);
    }
    
    public CarbonReport getReportByUserIdAndMonth(Long userId, String month) {
        return carbonReportRepository.findByUserIdAndMonth(userId, month)
                .orElse(null);
    }
    
    public List<CarbonReport> getAllReports() {
        return carbonReportRepository.findAll();
    }
}
