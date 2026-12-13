package com.cjade.convertor;

import org.springframework.stereotype.Component;

import com.cjade.dto.SanPhamChiTietDTO;
import com.cjade.entity.SanPhamChiTiet;

@Component
public class SanPhamChiTietConvertor {

	public SanPhamChiTietDTO toDTO(SanPhamChiTiet entity) {
		SanPhamChiTietDTO dto = new SanPhamChiTietDTO();
		dto.setDaXoa(entity.getDaXoa());
		dto.setId(entity.getId());
		dto.setTenKichCo(entity.getKichCo().getTenKichCo());
		dto.setTenMauSac(entity.getMauSac().getTenMauSac());
		dto.setSoLuong(entity.getSoLuong());
		return dto ;
	}
}
