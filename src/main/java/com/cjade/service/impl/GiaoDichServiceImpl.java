package com.cjade.service.impl;

import com.cjade.entity.GiaoDich;
import com.cjade.repository.GiaoDichRepository;
import com.cjade.service.GiaoDichService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GiaoDichServiceImpl implements GiaoDichService {
    private GiaoDichRepository giaoDichRepository;
    @Override
    public List<GiaoDich> getChiTietHoaDon(int trangThai, Long hoaDonId) {
        return giaoDichRepository.findByTrangThaiIdAndHoaDonId(trangThai, hoaDonId);
    }
}
