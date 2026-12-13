package com.cjade.service;

import com.cjade.dto.GioHangDTO;
import org.springframework.http.ResponseEntity;

public interface GioHangService {

	GioHangDTO findByKhachHangId(Long i);

	void capNhatTongTien(Long i);

	int tinhTienGioHangTheoMaGioHangChiTiet(long[] idGioHangChiTiet);

	ResponseEntity<String> addToCart(Long sanPhamId, Long mauSacId, Long kichCoId, Integer soLuong);

	void xoaSachGioHang(long id);
}
