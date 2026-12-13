package com.cjade.service;

import com.cjade.dto.BestSellerDTO;
import com.cjade.dto.DoanhSoChart;
import com.cjade.dto.DoanhSoDTO;

import java.time.LocalDate;
import java.util.List;

public interface ThongKeService {
    List<DoanhSoChart> getDoanhSoChart(LocalDate startDate, LocalDate endDate);
    DoanhSoDTO getDoanhSoData();
    DoanhSoDTO getDoanhSoDataDate(LocalDate startDate, LocalDate endDate);
    List<BestSellerDTO> getMatHangBanChay();
}
