package com.cjade.service;

import com.cjade.entity.GiaoDich;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface GiaoDichService {
    List<GiaoDich> getChiTietHoaDon(int trangThai, Long hoaDonId);
}
