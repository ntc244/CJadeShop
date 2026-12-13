package com.cjade.dto.composite;

import java.math.BigDecimal;
import java.util.List;

import com.cjade.entity.KichCo;
import com.cjade.entity.MauSac;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShowSanPhamTaiQuayDTO {
	private Long sanPhamId;
	
	private String tenSanPham;
	
	private BigDecimal gia;

	private Long loaiSanPhamId;
	
	private List<String> anhChinhs;
	
	private List<KichCo> lstKichCo;
	
	private List<MauSac> lstMauSac;
	
	private int soLuongConLai;
}
