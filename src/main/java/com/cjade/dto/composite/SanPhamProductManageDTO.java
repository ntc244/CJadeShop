package com.cjade.dto.composite;

import java.util.List;

import com.cjade.entity.SanPham;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SanPhamProductManageDTO {
	private SanPham sanPham;
	
	private int tongSoLuong;
	
	private List<String> anhChinhs;
}
